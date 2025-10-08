package com.tencent.tavkit.component;

import com.tencent.tav.asset.Asset;
import com.tencent.tav.core.AssetExportSession;
import com.tencent.tav.coremedia.CMTime;
import com.tencent.tav.coremedia.CMTimeRange;
import com.tencent.tav.decoder.EncoderWriter;
import com.tencent.tav.decoder.logger.Logger;
import com.tencent.tavkit.composition.TAVComposition;
import com.tencent.tavkit.composition.TAVSource;
import com.tencent.tavkit.composition.builder.TAVCompositionBuilder;
import java.io.File;
import java.io.IOException;

/* loaded from: classes13.dex */
public class TAVExporter {
    public static final int VIDEO_EXPORT_HEIGHT = 1280;
    public static final int VIDEO_EXPORT_WIDTH = 720;
    private final String TAG = "GameTemplateExporter@" + Integer.toHexString(hashCode());
    private EncoderWriter.OutputConfig defaultOutputConfig;
    private ExportListener exportListener;
    private AssetExportSession exportSession;
    private volatile boolean isCanceled;
    private volatile boolean isExporting;

    /* renamed from: com.tencent.tavkit.component.TAVExporter$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$tencent$tav$core$AssetExportSession$AssetExportSessionStatus;

        static {
            int[] iArr = new int[AssetExportSession.AssetExportSessionStatus.values().length];
            $SwitchMap$com$tencent$tav$core$AssetExportSession$AssetExportSessionStatus = iArr;
            try {
                iArr[AssetExportSession.AssetExportSessionStatus.AssetExportSessionStatusExporting.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$tencent$tav$core$AssetExportSession$AssetExportSessionStatus[AssetExportSession.AssetExportSessionStatus.AssetExportSessionStatusCompleted.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$tencent$tav$core$AssetExportSession$AssetExportSessionStatus[AssetExportSession.AssetExportSessionStatus.AssetExportSessionStatusFailed.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$tencent$tav$core$AssetExportSession$AssetExportSessionStatus[AssetExportSession.AssetExportSessionStatus.AssetExportSessionStatusUnknown.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$tencent$tav$core$AssetExportSession$AssetExportSessionStatus[AssetExportSession.AssetExportSessionStatus.AssetExportSessionStatusCancelled.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public interface ExportListener {
        void onExportCancel();

        void onExportCompleted(String str);

        void onExportError(int i16, Throwable th6);

        void onExportStart();

        void onExporting(float f16);
    }

    public TAVExporter() {
        EncoderWriter.OutputConfig outputConfig = new EncoderWriter.OutputConfig();
        this.defaultOutputConfig = outputConfig;
        outputConfig.VIDEO_TARGET_WIDTH = VIDEO_EXPORT_WIDTH;
        outputConfig.VIDEO_TARGET_HEIGHT = 1280;
        outputConfig.VIDEO_FRAME_RATE = 25;
    }

    private File newOutputFile(String str) {
        File file = new File(str);
        if (file.exists()) {
            return file;
        }
        try {
            if (file.createNewFile()) {
                return file;
            }
            throw new RuntimeException("\u521b\u5efa\u8f93\u51fa\u6587\u4ef6\u5931\u8d25");
        } catch (IOException e16) {
            Logger.e(this.TAG, "export: ", e16);
            throw new RuntimeException("\u521b\u5efa\u8f93\u51fa\u6587\u4ef6\u5931\u8d25", e16);
        }
    }

    public void cancelExport() {
        if (this.exportSession != null) {
            this.isCanceled = true;
            this.exportSession.cancelExport();
        }
        this.isExporting = false;
    }

    public void export(TAVComposition tAVComposition, final String str, EncoderWriter.OutputConfig outputConfig) {
        if (tAVComposition == null) {
            return;
        }
        AssetExportSession assetExportSession = this.exportSession;
        if (assetExportSession != null) {
            assetExportSession.cancelExport();
            this.exportSession = null;
        }
        if (outputConfig == null) {
            outputConfig = this.defaultOutputConfig;
        }
        TAVCompositionBuilder tAVCompositionBuilder = new TAVCompositionBuilder(tAVComposition);
        tAVCompositionBuilder.setVideoTracksMerge(false);
        TAVSource tAVSourceBuildSource = tAVCompositionBuilder.buildSource();
        Asset asset = tAVSourceBuildSource.getAsset();
        AssetExportSession assetExportSession2 = new AssetExportSession(asset, outputConfig);
        this.exportSession = assetExportSession2;
        assetExportSession2.setTimeRange(new CMTimeRange(CMTime.CMTimeZero, asset.getDuration()));
        this.exportSession.setAudioMix(tAVSourceBuildSource.getAudioMix());
        Logger.i(this.TAG, "export composition duration: " + asset.getDuration());
        this.exportSession.setOutputFilePath(newOutputFile(str).getAbsolutePath());
        this.exportSession.setOutputFileType("mp4");
        this.exportSession.setVideoComposition(tAVSourceBuildSource.getVideoComposition());
        this.exportSession.exportAsynchronouslyWithCompletionHandler(new AssetExportSession.ExportCallbackHandler() { // from class: com.tencent.tavkit.component.TAVExporter.1
            @Override // com.tencent.tav.core.AssetExportSession.ExportCallbackHandler
            public void handlerCallback(AssetExportSession assetExportSession3) {
                int i16 = AnonymousClass2.$SwitchMap$com$tencent$tav$core$AssetExportSession$AssetExportSessionStatus[assetExportSession3.getStatus().ordinal()];
                if (i16 == 1) {
                    if (TAVExporter.this.exportListener != null) {
                        Logger.i(TAVExporter.this.TAG, "export progress: " + assetExportSession3.getProgress());
                        if (!TAVExporter.this.isExporting) {
                            TAVExporter.this.exportListener.onExportStart();
                        }
                        TAVExporter.this.exportListener.onExporting(assetExportSession3.getProgress());
                    }
                    TAVExporter.this.isExporting = true;
                    return;
                }
                if (i16 == 2) {
                    Logger.i(TAVExporter.this.TAG, "export progress finished");
                    if (TAVExporter.this.exportListener != null) {
                        TAVExporter.this.exportListener.onExportCompleted(str);
                    }
                    TAVExporter.this.isExporting = false;
                    return;
                }
                if (i16 == 3 || i16 == 4) {
                    Logger.i(TAVExporter.this.TAG, "export error");
                    if (TAVExporter.this.exportListener != null) {
                        TAVExporter.this.exportListener.onExportError(assetExportSession3.getErrCode(), assetExportSession3.getThrowable());
                    }
                    TAVExporter.this.isExporting = false;
                    return;
                }
                if (i16 != 5) {
                    return;
                }
                Logger.i(TAVExporter.this.TAG, "export cancel");
                if (TAVExporter.this.exportListener != null && TAVExporter.this.isCanceled) {
                    TAVExporter.this.isCanceled = false;
                    TAVExporter.this.exportListener.onExportCancel();
                }
                TAVExporter.this.isExporting = false;
            }
        });
    }

    public AssetExportSession getExportSession() {
        return this.exportSession;
    }

    public boolean isExporting() {
        return this.isExporting;
    }

    public void setExportListener(ExportListener exportListener) {
        this.exportListener = exportListener;
    }

    public void setOutputConfig(EncoderWriter.OutputConfig outputConfig) {
        this.defaultOutputConfig = outputConfig;
    }

    public void export(TAVComposition tAVComposition, String str) {
        export(tAVComposition, str, this.defaultOutputConfig);
    }
}

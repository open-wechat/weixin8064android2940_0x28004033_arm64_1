package com.tencent.mm.plugin.mmsight.segment;

import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.mmsight.model.CaptureMMProxy;
import com.tencent.mm.sdk.platformtools.m2;
import vn.v1;

/* loaded from: classes10.dex */
public class n1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VideoCompressUI f140258d;

    public n1(VideoCompressUI videoCompressUI) {
        this.f140258d = videoCompressUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        VideoTransPara snsAlbumVideoTransPara = CaptureMMProxy.getInstance().getSnsAlbumVideoTransPara();
        VideoCompressUI videoCompressUI = this.f140258d;
        videoCompressUI.f140161m = snsAlbumVideoTransPara;
        if (videoCompressUI.f140161m != null) {
            v1.a(CaptureMMProxy.getInstance().getDeviceInfoConfig());
            ot4.d.b(videoCompressUI.f140165q, "video_remuxing_if_needed");
        } else {
            m2.e("MicroMsg.VideoCompressUI", "VideoSendPreprocessTask para is null", null);
            videoCompressUI.setResult(0);
            videoCompressUI.finish();
        }
    }
}

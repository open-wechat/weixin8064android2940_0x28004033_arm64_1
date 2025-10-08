package org.libpag;

import android.content.res.AssetManager;
import android.text.TextUtils;

/* loaded from: classes9.dex */
public class PAGFile extends PAGComposition {

    public interface LoadListener {
        void onLoad(PAGFile pAGFile);
    }

    static {
        fn5.a.a("pag");
        nativeInit();
    }

    private PAGFile(long j16) {
        super(j16);
    }

    public static PAGFile Load(String str) {
        if (TextUtils.isEmpty(str) || !(str.startsWith("http://") || str.startsWith("https://"))) {
            return LoadFromPath(str);
        }
        byte[] bArrA = b.a(str);
        if (bArrA == null) {
            return null;
        }
        return LoadFromBytes(bArrA, bArrA.length, str);
    }

    public static void LoadAsync(final String str, final LoadListener loadListener) {
        NativeTask.Run(new Runnable() { // from class: org.libpag.PAGFile$$a
            @Override // java.lang.Runnable
            public final void run() {
                PAGFile.a(str, loadListener);
            }
        });
    }

    private static native PAGFile LoadFromAssets(AssetManager assetManager, String str);

    private static native PAGFile LoadFromBytes(byte[] bArr, int i16, String str);

    private static native PAGFile LoadFromPath(String str);

    public static native int MaxSupportedTagLevel();

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(String str, LoadListener loadListener) {
        PAGFile pAGFileLoad = Load(str);
        if (loadListener != null) {
            loadListener.onLoad(pAGFileLoad);
        }
    }

    private static final native void nativeInit();

    public native PAGFile copyOriginal();

    public native int[] getEditableIndices(int i16);

    public native PAGLayer[] getLayersByEditableIndex(int i16, int i17);

    public native PAGText getTextData(int i16);

    public native void nativeReplaceImage(int i16, long j16);

    public native void nativeReplaceImageByName(String str, long j16);

    public native int numImages();

    public native int numTexts();

    public native int numVideos();

    public native String path();

    public void replaceImage(int i16, PAGImage pAGImage) {
        if (pAGImage == null) {
            nativeReplaceImage(i16, 0L);
        } else {
            nativeReplaceImage(i16, pAGImage.nativeContext);
        }
    }

    public void replaceImageByName(String str, PAGImage pAGImage) {
        if (pAGImage == null) {
            nativeReplaceImageByName(str, 0L);
        } else {
            nativeReplaceImageByName(str, pAGImage.nativeContext);
        }
    }

    public native void replaceText(int i16, PAGText pAGText);

    public native void setDuration(long j16);

    public native void setTimeStretchMode(int i16);

    public native int tagLevel();

    public native int timeStretchMode();

    public static PAGFile Load(byte[] bArr) {
        return LoadFromBytes(bArr, bArr.length, "");
    }

    public static PAGFile Load(AssetManager assetManager, String str) {
        return LoadFromAssets(assetManager, str);
    }
}

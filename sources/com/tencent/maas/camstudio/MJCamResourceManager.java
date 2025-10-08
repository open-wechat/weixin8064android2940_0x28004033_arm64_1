package com.tencent.maas.camstudio;

import android.os.Handler;
import com.facebook.jni.HybridData;
import com.tencent.maas.instamovie.base.MJError;
import com.tencent.maas.internal.NativeCallbackManager;
import com.tencent.maas.model.MJMusicInfo;
import com.tencent.maas.model.MJTemplateMetadata;
import java.util.List;

/* loaded from: classes15.dex */
public class MJCamResourceManager {

    /* renamed from: a */
    public final NativeCallbackManager f29405a;
    private final HybridData mHybridData;

    public MJCamResourceManager(Handler handler) {
        NativeCallbackManager nativeCallbackManager = new NativeCallbackManager(handler.getLooper());
        this.f29405a = nativeCallbackManager;
        this.mHybridData = initHybrid(handler, nativeCallbackManager);
    }

    public static boolean f(String str, long j16, String str2) {
        return nativeIsLocalTemplateExists(str, j16, str2);
    }

    private native HybridData initHybrid(Handler handler, NativeCallbackManager nativeCallbackManager);

    private native void nativeCancelAll();

    private native void nativeCancelLoad(int i16);

    private native void nativeCancelLoadMaterial(int i16);

    private native void nativeCancelLoadMaterialPack(int i16);

    private native void nativeCancelLoadMusic(int i16);

    private native void nativeCancelSelectAndLoadMusic();

    private native MJBeautyAdjustmentDesc nativeGetBeautyAdjustmentDesc(String str);

    private native String nativeGetMusicFilePath(String str);

    private native MJCamTemplateInfo nativeGetTemplateInfo(String str, long j16);

    private static native boolean nativeIsLocalTemplateExists(String str, long j16, String str2);

    private native boolean nativeIsMusicLoaded(String str);

    private native boolean nativeIsTemplateLoaded(String str, long j16);

    private native int nativeLoadBuiltinCommonResources(int i16);

    private native int nativeLoadMaterial(String str, int i16, int i17);

    private native int nativeLoadMaterialByInfo(String str, long j16, String str2, int i16, int i17);

    private native int nativeLoadMaterialPack(int i16, int i17);

    private native int nativeLoadMusic(String str, int i16, int i17);

    private native int nativeLoadTemplate(String str, int i16, int i17, int i18);

    private native int nativeLoadTemplateByMeta(MJTemplateMetadata mJTemplateMetadata, int i16, int i17, int i18);

    private native void nativeRegisterLocalMusic(MJMusicInfo mJMusicInfo, String str);

    private native void nativeRegisterLocalStickerMaterialIfNeeded(String str, long j16, String str2, int i16);

    private static native MJError nativeRegisterLocalTemplate(String str, long j16, String str2, String str3);

    private native boolean nativeRemoveTemplate(String str, long j16);

    private native void nativeSelectAndLoadMusic(List<String> list, int i16, int i17);

    public static MJError o(String str, long j16, String str2, String str3) {
        return nativeRegisterLocalTemplate(str, j16, str2, str3);
    }

    public void a() {
        nativeCancelAll();
    }

    public void b(int i16) {
        nativeCancelLoad(i16);
    }

    public MJBeautyAdjustmentDesc c(String str) {
        return nativeGetBeautyAdjustmentDesc(str);
    }

    public String d(String str) {
        return nativeGetMusicFilePath(str);
    }

    public MJCamTemplateInfo e(String str, long j16) {
        return nativeGetTemplateInfo(str, j16);
    }

    public boolean g(String str, long j16) {
        return nativeIsTemplateLoaded(str, j16);
    }

    public int h(q qVar) {
        int iRegisterCallback;
        if (qVar != null) {
            iRegisterCallback = this.f29405a.registerCallback(new u(this, qVar));
        } else {
            iRegisterCallback = -1;
        }
        return nativeLoadBuiltinCommonResources(iRegisterCallback);
    }

    public int i(String str, long j16, String str2, t tVar, q qVar) {
        NativeCallbackManager nativeCallbackManager = this.f29405a;
        if (tVar == null) {
            return nativeLoadMaterialByInfo(str, j16, str2, -1, qVar != null ? nativeCallbackManager.registerCallback(new u(this, qVar)) : -1);
        }
        int[] iArrRegisterProgressWithComplete = nativeCallbackManager.registerProgressWithComplete(new x(this, tVar, false), new u(this, qVar));
        return nativeLoadMaterialByInfo(str, j16, str2, iArrRegisterProgressWithComplete[0], iArrRegisterProgressWithComplete[1]);
    }

    public int j(String str, t tVar, q qVar) {
        NativeCallbackManager nativeCallbackManager = this.f29405a;
        if (tVar == null) {
            return nativeLoadMaterial(str, -1, qVar != null ? nativeCallbackManager.registerCallback(new u(this, qVar)) : -1);
        }
        int[] iArrRegisterProgressWithComplete = nativeCallbackManager.registerProgressWithComplete(new x(this, tVar, false), new u(this, qVar));
        return nativeLoadMaterial(str, iArrRegisterProgressWithComplete[0], iArrRegisterProgressWithComplete[1]);
    }

    public int k(com.tencent.maas.material.g gVar, r rVar) {
        int iRegisterCallback;
        if (rVar != null) {
            iRegisterCallback = this.f29405a.registerCallback(new v(this, rVar));
        } else {
            iRegisterCallback = -1;
        }
        return nativeLoadMaterialPack(gVar.f29698d, iRegisterCallback);
    }

    public int l(String str, t tVar, q qVar) {
        int[] iArrRegisterProgressWithComplete = this.f29405a.registerProgressWithComplete(new x(this, tVar, false), new w(this, qVar));
        return nativeLoadMusic(str, iArrRegisterProgressWithComplete[0], iArrRegisterProgressWithComplete[1]);
    }

    public int m(String str, p pVar, t tVar, q qVar) {
        int[] iArrRegisterProgressWithComplete = this.f29405a.registerProgressWithComplete(new x(this, tVar, false), new u(this, qVar));
        return nativeLoadTemplate(str, pVar.f29486d, iArrRegisterProgressWithComplete[0], iArrRegisterProgressWithComplete[1]);
    }

    public void n(MJMusicInfo mJMusicInfo, String str) {
        nativeRegisterLocalMusic(mJMusicInfo, str);
    }

    public void p() {
        this.mHybridData.resetNative();
    }

    public void q(List list, t tVar, s sVar) {
        int[] iArrRegisterProgressWithComplete = this.f29405a.registerProgressWithComplete(new x(this, tVar, false), new w(this, sVar));
        nativeSelectAndLoadMusic(list, iArrRegisterProgressWithComplete[0], iArrRegisterProgressWithComplete[1]);
    }
}

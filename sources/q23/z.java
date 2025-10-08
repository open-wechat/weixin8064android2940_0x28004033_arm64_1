package q23;

import com.tencent.mm.libwxaudio.WxAudioNative;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;

/* loaded from: classes8.dex */
public final class z implements WxAudioNative.NativeCallBackInterface {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b1 f332660a;

    public z(b1 b1Var) {
        this.f332660a = b1Var;
    }

    @Override // com.tencent.mm.libwxaudio.WxAudioNative.NativeCallBackInterface
    public String getFilePath(String src) {
        kotlin.jvm.internal.o.g(src, "src");
        b1 b1Var = this.f332660a;
        m2.j(b1Var.L, "wxAudio: getFilePath ".concat(src), null);
        if (wk5.i0.w(src, "file://", false)) {
            src = src.substring(7);
            kotlin.jvm.internal.o.f(src, "substring(...)");
        } else if (wk5.i0.w(src, "data:audio", false) && wk5.n0.y(src, "base64", false)) {
            String strSubstring = src.substring(wk5.n0.I(src, "base64,", 0, false, 6, null) + 7);
            kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
            src = x91.d.b(wk5.n0.q0(strSubstring).toString());
            kotlin.jvm.internal.o.f(src, "writeToFile(...)");
        } else if (wk5.i0.w(src, "wxblob://", false)) {
            j23.t tVar = b1Var.f332565p;
            if (tVar == null) {
                kotlin.jvm.internal.o.o("pkgManagement");
                throw null;
            }
            r6 privateAbsoluteFile = tVar.b().getPrivateAbsoluteFile(src);
            if (privateAbsoluteFile != null && privateAbsoluteFile.m()) {
                src = privateAbsoluteFile.o();
                kotlin.jvm.internal.o.f(src, "getAbsolutePath(...)");
            }
        } else if (!wk5.i0.w(src, "http://", false) && !wk5.i0.w(src, "https://", false)) {
            j23.t tVar2 = b1Var.f332565p;
            if (tVar2 == null) {
                kotlin.jvm.internal.o.o("pkgManagement");
                throw null;
            }
            r6 absoluteFile = tVar2.b().getAbsoluteFile(src);
            if (absoluteFile != null && absoluteFile.m()) {
                src = absoluteFile.o();
                kotlin.jvm.internal.o.f(src, "getAbsolutePath(...)");
            }
        }
        m2.j(b1Var.L, "wxAudio: getFilePath ret = ".concat(src), null);
        return src;
    }

    @Override // com.tencent.mm.libwxaudio.WxAudioNative.NativeCallBackInterface
    public void onCallBack(long j16, String str) {
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (vs4.c.a()) {
            b43.g0 g0Var = b43.g0.f11874a;
            y yVar = y.f332657d;
            g0Var.getClass();
            ((rd5.t0) rd5.t0.f344539d).p(new b43.d0(yVar));
        }
    }
}

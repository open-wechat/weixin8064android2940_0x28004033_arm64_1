package rw;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public interface w extends bv4.m {
    static /* synthetic */ String B5(w wVar, String str, String str2, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getUrlPath");
        }
        if ((i16 & 2) != 0) {
            str2 = "";
        }
        return ((tw.a) wVar).f(str, str2);
    }

    static /* synthetic */ boolean U4(w wVar, String str, String str2, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: isExist");
        }
        if ((i16 & 2) != 0) {
            str2 = "";
        }
        return ((tw.a) wVar).l(str, str2);
    }

    static Object u9(w wVar, String str, boolean z16, String str2, int i16, int i17, String str3, di5.p pVar, Continuation continuation, int i18, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fromUrl");
        }
        boolean z17 = (i18 & 2) != 0 ? false : z16;
        String str4 = (i18 & 4) != 0 ? "" : str2;
        int i19 = (i18 & 8) != 0 ? 0 : i16;
        int i26 = (i18 & 16) != 0 ? 0 : i17;
        String str5 = (i18 & 32) != 0 ? "" : str3;
        di5.p pVar2 = (i18 & 64) != 0 ? v.f350249d : pVar;
        tw.w wVarB = ((tw.a) wVar).b();
        int iRandom = (int) (Math.random() * 10000);
        m2.j("Download.SuperDownloaderWrapCore", "#getResourceFromUrl " + iRandom + " isNeedUnzip=" + z17 + " url=" + str + " md5=" + str4 + " appType=" + i19 + " fileType=" + i26 + " nameAppendix=" + str5, null);
        return str == null || str.length() == 0 ? new oh5.o(Boolean.FALSE, "", "") : kotlinx.coroutines.l.g(sd5.a.f354954f, new tw.n(wVarB, str, iRandom, str4, i19, i26, str5, pVar2, z17, null), continuation);
    }
}

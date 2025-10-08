package mx;

import bv4.m;

/* loaded from: classes7.dex */
public interface e extends m {
    static /* synthetic */ lx.b e3(e eVar, String str, int i16, String str2, byte[] bArr, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkC2CAppMsgPath");
        }
        if ((i17 & 4) != 0) {
            str2 = null;
        }
        if ((i17 & 8) != 0) {
            bArr = null;
        }
        return ((at1.a) eVar).Ca(str, i16, str2, bArr);
    }

    static /* synthetic */ lx.b qf(e eVar, String str, int i16, String str2, byte[] bArr, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkC2CPath");
        }
        if ((i17 & 4) != 0) {
            str2 = null;
        }
        if ((i17 & 8) != 0) {
            bArr = null;
        }
        return ((at1.a) eVar).Ia(str, i16, str2, bArr);
    }
}

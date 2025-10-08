package rt2;

/* loaded from: classes10.dex */
public interface z0 extends d05.c {
    static /* synthetic */ void v1(z0 z0Var, String str, boolean z16, String str2, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: switchFolderByName");
        }
        if ((i16 & 2) != 0) {
            z16 = true;
        }
        if ((i16 & 4) != 0) {
            str2 = "";
        }
        ((o) z0Var).N3(str, z16, str2);
    }
}

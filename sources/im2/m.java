package im2;

import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.fg4;

/* loaded from: classes2.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public static final m f271005a = new m();

    public final boolean a(String username) {
        fg4 fg4Var;
        kotlin.jvm.internal.o.g(username, "username");
        q12.b bVarT = k12.a.T(k12.b.f285577e, username, false, 2, null);
        int integer = (bVarT == null || (fg4Var = (fg4) bVarT.D0().getCustom(37)) == null) ? 0 : fg4Var.getInteger(1);
        a20 a20Var = a20.f118939a;
        boolean z16 = ((Number) ((o32.g) ((oh5.n) a20.A3).getValue()).p()).intValue() == 1;
        m2.j("LogPost.FinderPostChecker", "checkSupportAudio isShowAudioLink:" + integer + ", debugOk:" + z16, null);
        return z16 || integer == 1;
    }

    public final boolean b(String username) {
        fg4 fg4Var;
        kotlin.jvm.internal.o.g(username, "username");
        q12.b bVarT = k12.a.T(k12.b.f285577e, username, false, 2, null);
        int integer = (bVarT == null || (fg4Var = (fg4) bVarT.D0().getCustom(37)) == null) ? 0 : fg4Var.getInteger(0);
        a20 a20Var = a20.f118939a;
        boolean z16 = ((Number) ((o32.g) ((oh5.n) a20.f119317z3).getValue()).p()).intValue() == 1;
        m2.j("LogPost.FinderPostChecker", "checkSupportMusic isShowMusicLink:" + integer + ", debugOk:" + z16, null);
        return z16 || integer == 1;
    }

    public final boolean c(String username) {
        kotlin.jvm.internal.o.g(username, "username");
        q12.b bVarT = k12.a.T(k12.b.f285577e, username, false, 2, null);
        int i16 = bVarT != null ? bVarT.field_extFlag : 0;
        boolean z16 = (2097152 & i16) != 0;
        a20 a20Var = a20.f118939a;
        boolean z17 = ((Number) ((o32.g) ((oh5.n) a20.f119302y3).getValue()).p()).intValue() == 1;
        m2.j("LogPost.FinderPostChecker", "checkSupportWindowProduct extFlag:" + i16 + ", ret " + z16 + ", debugOk:" + z17, null);
        if (z17) {
            return true;
        }
        return z16;
    }
}

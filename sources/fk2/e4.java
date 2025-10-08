package fk2;

import com.tencent.mm.autogen.mmdata.rpt.FinderSnsPostStruct;
import nt0.kc;

/* loaded from: classes4.dex */
public final class e4 {

    /* renamed from: a */
    public static final e4 f230297a = new e4();

    /* renamed from: b */
    public static String f230298b;

    public static void a(e4 e4Var, String sessionID, int i16, String wording, boolean z16, boolean z17, long j16, int i17, Object obj) {
        if ((i17 & 4) != 0) {
            wording = "";
        }
        if ((i17 & 8) != 0) {
            z16 = true;
        }
        if ((i17 & 16) != 0) {
            z17 = true;
        }
        if ((i17 & 32) != 0) {
            j16 = 0;
        }
        e4Var.getClass();
        kotlin.jvm.internal.o.g(sessionID, "sessionID");
        kotlin.jvm.internal.o.g(wording, "wording");
        FinderSnsPostStruct finderSnsPostStruct = new FinderSnsPostStruct();
        String str = f230298b;
        if (str != null) {
            sessionID = str;
        }
        finderSnsPostStruct.f54998d = finderSnsPostStruct.b("SessinId", sessionID, true);
        f230298b = null;
        finderSnsPostStruct.f54999e = i16;
        finderSnsPostStruct.f55000f = kc.c();
        finderSnsPostStruct.f55003i = finderSnsPostStruct.b("FinderFeedId", ((f3) bv4.n0.c(f3.class)).sa(j16), true);
        finderSnsPostStruct.f55004j = z16 ? 1L : 0L;
        finderSnsPostStruct.f55005k = z17 ? 1L : 0L;
        finderSnsPostStruct.f55006l = finderSnsPostStruct.b("Wording", wording, true);
        finderSnsPostStruct.k();
        ((f3) bv4.n0.c(f3.class)).Dg(finderSnsPostStruct);
    }
}

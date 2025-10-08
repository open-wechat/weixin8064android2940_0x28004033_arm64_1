package ti1;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.c9;
import com.tencent.mm.ui.chatting.u8;
import nt0.s9;
import r53.l3;
import wq4.pa4;

/* loaded from: classes7.dex */
public class v0 implements l3 {

    /* renamed from: d, reason: collision with root package name */
    public static mv0.g f364745d;

    /* renamed from: e, reason: collision with root package name */
    public static mp.e f364746e;

    public static void a() {
        mv0.g gVarK = ((cu1.h) ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa()).K();
        if (gVarK == null) {
            return;
        }
        if (f364745d != gVarK || f364746e == null) {
            mp.e eVar = new mp.e();
            f364746e = eVar;
            eVar.a(gVarK);
        }
        f364745d = gVarK;
    }

    @Override // r53.l3
    public void d(pa4 pa4Var, i8 i8Var) {
        if (x8.K0(pa4Var.f407232i)) {
            pa4Var.f407232i = i8Var.G;
        }
        if (i8Var.getType() == 1) {
            oh5.l lVar = c9.f186884t;
            u8 u8VarC = (lVar == null || ((Long) lVar.f319907d).longValue() != i8Var.getMsgId()) ? null : (u8) c9.f186884t.f319908e;
            if (u8VarC == null) {
                a();
                u8VarC = c9.c(i8Var.j(), f364745d, f364746e);
            }
            if (u8VarC != null) {
                c9.f186884t = new oh5.l(Long.valueOf(i8Var.getMsgId()), u8VarC);
            }
            int i16 = u8VarC != null ? u8VarC.f190231d : 1;
            String str = pa4Var.f407232i;
            String strValueOf = String.valueOf(i16);
            int i17 = s9.f314453a;
            String strB = s9.b(str, "eggIncluded", zs4.b.h(strValueOf, "eggIncluded"));
            pa4Var.f407232i = strB;
            if (u8VarC == null) {
                if (!x8.K0(strB)) {
                    strB = strB.replaceAll("(?s)<eggSeed[^>]*>.*?</eggSeed>", "");
                }
                pa4Var.f407232i = strB;
            }
        }
    }
}

package r12;

import bv4.n0;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import g32.i4;
import kotlin.jvm.internal.o;
import org.json.JSONObject;
import pp2.f5;
import qp2.j;
import sp2.f;
import wq4.kd;
import wq4.n61;
import wq4.nh5;
import wq4.o61;
import wq4.oh5;

/* loaded from: classes9.dex */
public final class c extends j {

    /* renamed from: t */
    public final String f341476t;

    /* renamed from: u */
    public f f341477u;

    /* renamed from: v */
    public final JSONObject f341478v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(String source) {
        super(null, null, 3, null);
        o.g(source, "source");
        String str = "Cgi.FinderInit#" + source + '@' + hashCode();
        this.f341476t = str;
        this.f341477u = f.f357892f;
        l lVar = new l();
        n61 n61Var = new n61();
        n61Var.set(2, i4.f235504a.a(3930));
        k12.b bVar = k12.b.f285577e;
        nh5 nh5Var = (nh5) bVar.u1().d().getCustom(1);
        n61Var.set(1, nh5Var == null ? new nh5() : nh5Var);
        g byteString = bVar.u1().d().getByteString(29);
        n61Var.set(3, byteString == null ? new g(new byte[0], 0, 0) : byteString);
        n61Var.set(5, Integer.valueOf(((w6) ((f5) n0.c(f5.class))).ke().V0()));
        oh5.l lVarLd = ((w6) ((f5) n0.c(f5.class))).Ld(true);
        n61Var.set(6, Float.valueOf(((Number) lVarLd.f319907d).floatValue()));
        n61Var.set(7, Float.valueOf(((Number) lVarLd.f319908e).floatValue()));
        lVar.f66574a = n61Var;
        o61 o61Var = new o61();
        o61Var.set(0, new kd());
        kd kdVar = (kd) o61Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = o61Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderinit";
        lVar.f66577d = 3930;
        k(lVar.a());
        m2.j(str, "[CgiFinderInit]", null);
        this.f341478v = new JSONObject();
    }

    @Override // qp2.j, sp2.j
    public JSONObject C() {
        return this.f341478v;
    }

    @Override // qp2.j, com.tencent.mm.modelbase.i
    public ma5.g j() {
        m2.j(this.f341476t, "[run]... ", null);
        return super.j();
    }

    @Override // qp2.j, sp2.j
    public f x() {
        return this.f341477u;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:508:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:512:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:522:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:584:0x05bf  */
    /* JADX WARN: Removed duplicated region for block: B:588:0x0608  */
    /* JADX WARN: Removed duplicated region for block: B:594:0x0625  */
    /* JADX WARN: Removed duplicated region for block: B:613:0x075f  */
    /* JADX WARN: Removed duplicated region for block: B:619:0x077a  */
    /* JADX WARN: Removed duplicated region for block: B:622:0x078e  */
    /* JADX WARN: Removed duplicated region for block: B:626:0x0818  */
    /* JADX WARN: Removed duplicated region for block: B:632:0x0832  */
    /* JADX WARN: Removed duplicated region for block: B:633:0x0838  */
    /* JADX WARN: Removed duplicated region for block: B:635:0x083b  */
    /* JADX WARN: Removed duplicated region for block: B:636:0x0848  */
    /* JADX WARN: Removed duplicated region for block: B:639:0x085f  */
    /* JADX WARN: Removed duplicated region for block: B:640:0x0865  */
    /* JADX WARN: Removed duplicated region for block: B:642:0x0868  */
    /* JADX WARN: Removed duplicated region for block: B:643:0x086e  */
    /* JADX WARN: Removed duplicated region for block: B:647:0x08cd  */
    /* JADX WARN: Removed duplicated region for block: B:659:0x0937  */
    /* JADX WARN: Removed duplicated region for block: B:671:0x0992  */
    /* JADX WARN: Removed duplicated region for block: B:693:0x0a49  */
    /* JADX WARN: Removed duplicated region for block: B:696:0x0a81  */
    /* JADX WARN: Removed duplicated region for block: B:697:0x0a86  */
    /* JADX WARN: Removed duplicated region for block: B:700:0x0a9d  */
    /* JADX WARN: Removed duplicated region for block: B:701:0x0aa5  */
    /* JADX WARN: Removed duplicated region for block: B:703:0x0aa8  */
    /* JADX WARN: Removed duplicated region for block: B:704:0x0aaa  */
    /* JADX WARN: Removed duplicated region for block: B:707:0x0ace  */
    /* JADX WARN: Removed duplicated region for block: B:708:0x0ad4  */
    /* JADX WARN: Removed duplicated region for block: B:711:0x0aec  */
    /* JADX WARN: Removed duplicated region for block: B:712:0x0af5  */
    /* JADX WARN: Removed duplicated region for block: B:721:0x0b69  */
    /* JADX WARN: Removed duplicated region for block: B:724:0x0b7a  */
    /* JADX WARN: Removed duplicated region for block: B:725:0x0b84  */
    /* JADX WARN: Removed duplicated region for block: B:728:0x0b95  */
    /* JADX WARN: Removed duplicated region for block: B:729:0x0b9f  */
    /* JADX WARN: Removed duplicated region for block: B:735:0x0bbf  */
    /* JADX WARN: Removed duplicated region for block: B:748:0x0c50  */
    /* JADX WARN: Removed duplicated region for block: B:754:0x0c70  */
    /* JADX WARN: Removed duplicated region for block: B:760:0x0c94  */
    /* JADX WARN: Removed duplicated region for block: B:766:0x0cb4  */
    /* JADX WARN: Removed duplicated region for block: B:772:0x0cdd  */
    /* JADX WARN: Removed duplicated region for block: B:775:0x0cea  */
    /* JADX WARN: Removed duplicated region for block: B:776:0x0cef  */
    /* JADX WARN: Removed duplicated region for block: B:785:0x0d57 A[LOOP:24: B:783:0x0d51->B:785:0x0d57, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:810:0x03ea A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:818:0x03cb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:828:0x061e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:834:0x0775 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:837:0x082d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:840:0x08e3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:843:0x094c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:847:0x0a31 A[EDGE_INSN: B:847:0x0a31->B:690:0x0a31 BREAK  A[LOOP:18: B:669:0x098c->B:848:?], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v42 */
    /* JADX WARN: Type inference failed for: r4v43 */
    /* JADX WARN: Type inference failed for: r4v91 */
    @Override // qp2.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void z(int r38, int r39, java.lang.String r40, com.tencent.mm.protobuf.f r41, com.tencent.mm.modelbase.n1 r42) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 3599
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r12.c.z(int, int, java.lang.String, com.tencent.mm.protobuf.f, com.tencent.mm.modelbase.n1):void");
    }
}

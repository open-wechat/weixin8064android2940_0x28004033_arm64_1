package t42;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.NativeInfo;
import java.util.Map;
import wq4.al2;

/* loaded from: classes2.dex */
public final class k implements oq1.b {

    /* renamed from: a */
    public final /* synthetic */ l f361031a;

    /* renamed from: b */
    public final /* synthetic */ long f361032b;

    /* renamed from: c */
    public final /* synthetic */ boolean f361033c;

    /* renamed from: d */
    public final /* synthetic */ Object f361034d;

    /* renamed from: e */
    public final /* synthetic */ al2 f361035e;

    public k(l lVar, long j16, boolean z16, Object obj, al2 al2Var) {
        this.f361031a = lVar;
        this.f361032b = j16;
        this.f361033c = z16;
        this.f361034d = obj;
        this.f361035e = al2Var;
    }

    @Override // oq1.b
    public final void a(long j16, String str, Map map) {
        FinderJumpInfo finderJumpInfo;
        NativeInfo native_info;
        FinderJumpInfo finderJumpInfo2;
        l lVar = this.f361031a;
        y42.l0 l0Var = lVar.f12658g;
        boolean z16 = (l0Var == null || (finderJumpInfo2 = l0Var.f429607a) == null || finderJumpInfo2.getRed_packet_type() != 1) ? false : true;
        Object obj = this.f361034d;
        long j17 = this.f361032b;
        if (z16) {
            lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
            oh5.l[] lVarArr = new oh5.l[3];
            lVarArr[0] = new oh5.l("feed_id", ah0.v.t(j17));
            lVarArr[1] = new oh5.l("get_red_button_type", Integer.valueOf(this.f361033c ? 2 : 1));
            lVarArr[2] = new oh5.l("report_extra_data", obj);
            ((kq1.a) vVar).hc("get_red_button", str, ph5.c1.j(lVarArr), 25496);
            return;
        }
        y42.l0 l0Var2 = lVar.f12658g;
        if ((l0Var2 == null || (finderJumpInfo = l0Var2.f429607a) == null || (native_info = finderJumpInfo.getNative_info()) == null || native_info.getNative_type() != 50) ? false : true) {
            lq1.v vVar2 = (lq1.v) bv4.n0.c(lq1.v.class);
            oh5.l[] lVarArr2 = new oh5.l[5];
            al2 al2Var = this.f361035e;
            lVarArr2[0] = new oh5.l("finder_tab_context_id", al2Var != null ? al2Var.getString(2) : null);
            lVarArr2[1] = new oh5.l("finder_context_id", al2Var != null ? al2Var.getString(1) : null);
            lVarArr2[2] = new oh5.l("comment_scene", al2Var != null ? Integer.valueOf(al2Var.getInteger(5)) : null);
            lVarArr2[3] = new oh5.l("feed_id", ah0.v.t(j17));
            lVarArr2[4] = new oh5.l("report_extra_data", obj);
            ((kq1.a) vVar2).hc("finder_set_state", str, ph5.c1.j(lVarArr2), 25496);
        }
    }
}

package c52;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderFeedDislikeEvent;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.widget.dialog.v1;
import d05.z;
import fk2.f3;
import g32.d0;
import g32.i4;
import iw1.f0;
import java.util.List;
import lq1.v;
import oh5.x;
import ph5.c1;
import pp2.k9;
import tw4.u7;
import wk5.i0;
import wq4.ak2;
import wq4.al2;
import wq4.as0;
import wq4.rq0;

/* loaded from: classes2.dex */
public final class q {

    /* renamed from: a */
    public static final q f19659a = new q();

    public static /* synthetic */ void e(q qVar, Context context, long j16, String str, boolean z16, int i16, Object obj) {
        if ((i16 & 8) != 0) {
            z16 = false;
        }
        qVar.d(context, j16, str, z16);
    }

    public final void a(Context context, long j16, boolean z16, di5.l lVar, di5.a aVar) {
        kotlin.jvm.internal.o.g(context, "context");
        as0 as0Var = new as0();
        i4 i4Var = i4.f235504a;
        as0Var.set(1, i4Var.a(11026));
        as0Var.set(2, Long.valueOf(j16));
        as0Var.set(3, 0);
        as0Var.set(6, Integer.valueOf(z16 ? 2 : 0));
        jz jzVar = context instanceof MMFragmentActivity ? (jz) z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        int integer = jzVar != null ? jzVar.J3().getInteger(5) : 0;
        as0Var.set(4, ((f3) n0.c(f3.class)).Md(j16, integer));
        String string = as0Var.getString(4);
        if (string != null) {
            i4Var.i((rq0) as0Var.getCustom(1), j16, string);
        }
        StringBuilder sb6 = new StringBuilder("fetchDislikeReasons refCommentScene=");
        sb6.append(integer);
        sb6.append(" session_buffer=");
        sb6.append(as0Var.getString(4) != null);
        m2.j("Finder.NoInterestedLogic", sb6.toString(), null);
        ma5.g gVarJ = as0Var.d().j();
        gVarJ.K(new k(lVar, aVar));
        gVarJ.m((MMActivity) context);
    }

    public final void b(Context context, long j16, String objectNonceId, Boolean bool, List list) {
        al2 al2Var;
        String userName;
        g42.d dVarR;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(objectNonceId, "objectNonceId");
        m2.j("Finder.NoInterestedLogic", "handleNoInterested with feedId:" + ((Object) x.a(j16)) + ", subTypeItems:" + list, null);
        fz fzVar = jz.f126821y1;
        jz jzVarF = fzVar.f(context);
        new d0(j16, objectNonceId, 1, 2, jzVarF != null ? jzVarF.J3() : null, bool, list).j().H(new l(j16));
        ql3.f fVar = ql3.f.INSTANCE;
        fVar.idkeyStat(1278L, 9L, 1L, false);
        f3 f3Var = (f3) n0.c(f3.class);
        String simpleName = context.getClass().getSimpleName();
        f3Var.getClass();
        FinderItem finderItemLd = f3Var.Ld(j16);
        if (finderItemLd != null) {
            FinderObject feedObject = finderItemLd.getFeedObject();
            String str = ((by1.g) ((f0) n0.c(f0.class))).ya() + ',' + simpleName + ',' + f3Var.sa(feedObject.getId()) + ',' + feedObject.getUsername() + ',' + finderItemLd.getMediaType() + ',' + feedObject.getRecommendType() + ',' + feedObject.getLikeCount() + ',' + feedObject.getCommentCount() + ',' + feedObject.getFriendLikeCount() + ",0,0,0,2";
            al2Var = null;
            m2.j("Finder.FinderReportLogic", "18946 " + str, null);
            fVar.kvStat(18946, str);
        } else {
            al2Var = null;
        }
        jz jzVarF2 = fzVar.f(context);
        if (jzVarF2 != null && (dVarR = k9.R(jzVarF2, 0, 1, al2Var)) != null) {
            dVarR.a(new g42.a(12, j16));
        }
        jz jzVarF3 = fzVar.f(context);
        al2 al2VarJ3 = jzVarF3 != null ? jzVarF3.J3() : al2Var;
        if (al2VarJ3 != null) {
            String strR = i0.r(((f3) n0.c(f3.class)).Md(j16, al2VarJ3.getInteger(5)), ",", ";", false);
            FinderItem finderItemLd2 = ((f3) n0.c(f3.class)).Ld(j16);
            v vVar = (v) n0.c(v.class);
            oh5.l[] lVarArr = new oh5.l[7];
            lVarArr[0] = new oh5.l("feed_id", ah0.v.t(j16));
            lVarArr[1] = new oh5.l("finder_context_id", al2VarJ3.getString(1));
            lVarArr[2] = new oh5.l("finder_tab_context_id", al2VarJ3.getString(2));
            lVarArr[3] = new oh5.l("comment_scene", Integer.valueOf(al2VarJ3.getInteger(5)));
            lVarArr[4] = new oh5.l("session_buffer", strR);
            if (finderItemLd2 == null || (userName = finderItemLd2.getUserName()) == null) {
                userName = "";
            }
            lVarArr[5] = new oh5.l("finder_username", userName);
            lVarArr[6] = new oh5.l("extra_info", al2VarJ3.getString(11));
            ((kq1.a) vVar).gc("no_interest", "view_clk", c1.j(lVarArr), 1, false);
        }
    }

    public final void c(Context context, long j16, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        FinderFeedDislikeEvent finderFeedDislikeEvent = new FinderFeedDislikeEvent();
        finderFeedDislikeEvent.f51622g.f212922a = j16;
        finderFeedDislikeEvent.e();
        if (z16) {
            ak2 ak2Var = (ak2) k12.b.f285577e.u1().d().getCustom(26);
            boolean z17 = false;
            if (ak2Var != null && ak2Var.getInteger(0) == 1) {
                z17 = true;
            }
            String string = z17 ? context.getResources().getString(R.string.f1q) : context.getResources().getString(R.string.f1p);
            kotlin.jvm.internal.o.d(string);
            u7.i(context, string, R.raw.icons_filled_done);
        }
    }

    public final void d(Context context, long j16, String objectNonceId, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(objectNonceId, "objectNonceId");
        a20 a20Var = a20.f118939a;
        if (((Number) ((o32.g) ((oh5.n) a20.f119173p9).getValue()).p()).intValue() == 1) {
            if (new g(context, j16, objectNonceId, z16).b()) {
                c(context, j16, false);
                return;
            }
        } else if (((Boolean) ((o32.g) ((oh5.n) a20.f119128m9).getValue()).p()).booleanValue() && new g(context, j16, objectNonceId, z16).b()) {
            return;
        }
        oh5.g gVar = a20.f119113l9;
        ((o32.g) ((oh5.n) gVar).getValue()).j();
        if (((Number) ((o32.g) ((oh5.n) gVar).getValue()).p()).intValue() == 0 || z16) {
            c(context, j16, true);
            b(context, j16, objectNonceId, Boolean.valueOf(z16), null);
            return;
        }
        v1 v1Var = new v1(context);
        View viewInflate = ad.b(context).inflate(R.layout.dhr, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        v1Var.k(viewInflate);
        TextView textView = (TextView) viewInflate.findViewById(R.id.qh0);
        kotlin.jvm.internal.o.d(textView);
        sj.a(textView);
        viewInflate.findViewById(R.id.qgy).setOnClickListener(new m(v1Var));
        View viewFindViewById = viewInflate.findViewById(R.id.m8m);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        i iVar = new i();
        iVar.f19642f = new n(context, j16, objectNonceId, z16, v1Var);
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        recyclerView.setAdapter(iVar);
        a(context, j16, z16, new o(iVar, j16, v1Var), new p(context, j16, objectNonceId, z16));
    }
}

package pj2;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import b32.g1;
import bv4.n0;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.finder.viewmodel.component.x;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import fj0.d;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.o;
import lq1.v;
import oe2.o1;
import oe2.p1;
import oe2.w;
import oh5.l;
import ph5.c1;
import pp2.f5;
import pp2.la;
import w90.e;
import wq4.mj;

/* loaded from: classes2.dex */
public final class a extends r {
    @Override // c75.r
    public int e() {
        return R.layout.b6n;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        FinderAuthInfo authInfo;
        String authProfession;
        x item = (x) cVar;
        o.g(holder, "holder");
        o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        TextView textView = (TextView) holder.n(R.id.gax);
        oj.p0(textView.getPaint());
        x90.x xVar = (x90.x) n0.c(x90.x.class);
        FinderContact finderContact = item.f128233d;
        String nickname = finderContact.getNickname();
        ((e) xVar).getClass();
        Context context = holder.f20431e;
        textView.setText(a0.i(context, nickname));
        TextView textView2 = (TextView) holder.n(R.id.gau);
        p1 p1Var = p1.f319052a;
        d dVarA = p1Var.a();
        w wVar = new w(finderContact.getHeadUrl(), f40.W);
        View viewN = holder.n(R.id.gaw);
        o.f(viewN, "getView(...)");
        dVarA.c(wVar, (ImageView) viewN, p1Var.h(o1.f319029h));
        FinderAuthInfo authInfo2 = finderContact.getAuthInfo();
        Integer numValueOf = authInfo2 != null ? Integer.valueOf(authInfo2.getAuthIconType()) : null;
        if ((numValueOf != null && numValueOf.intValue() == 1) || (numValueOf != null && numValueOf.intValue() == 2)) {
            mj mjVarB = b32.d.b(finderContact, false);
            if (mjVarB == null || (authInfo = b32.d.e(mjVarB)) == null) {
                authInfo = finderContact.getAuthInfo();
            }
            FinderAuthInfo finderAuthInfo = authInfo;
            ((f5) n0.c(f5.class)).getClass();
            g1 g1Var = g1.f11555a;
            View viewN2 = holder.n(R.id.gav);
            o.f(viewN2, "getView(...)");
            la.a(g1Var, (ImageView) viewN2, finderAuthInfo, 0, 4, null);
            FinderAuthInfo authInfo3 = finderContact.getAuthInfo();
            if (authInfo3 != null && (authProfession = authInfo3.getAuthProfession()) != null) {
                textView2.setText(context.getResources().getString(R.string.cq8, authProfession));
            }
        } else {
            textView2.setText(item.f128234e);
        }
        o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        MMActivity mMActivity = (MMActivity) context;
        v vVar = (v) n0.c(v.class);
        View view = holder.itemView;
        l[] lVarArr = new l[8];
        fz fzVar = jz.f126821y1;
        jz jzVarF = fzVar.f(mMActivity);
        lVarArr[0] = new l("finder_tab_context_id", jzVarF != null ? jzVarF.f126836q : null);
        jz jzVarF2 = fzVar.f(mMActivity);
        lVarArr[1] = new l("finder_context_id", jzVarF2 != null ? jzVarF2.f126832o : null);
        jz jzVarF3 = fzVar.f(mMActivity);
        lVarArr[2] = new l("behaviour_session_id", jzVarF3 != null ? jzVarF3.f126833p : null);
        jz jzVarF4 = fzVar.f(mMActivity);
        lVarArr[3] = new l("comment_scene", jzVarF4 != null ? Integer.valueOf(jzVarF4.f126830m) : null);
        lVarArr[4] = new l("finder_username", np2.c.e(context));
        lVarArr[5] = new l("recommend_source_finder_username", finderContact.getUsername());
        lVarArr[6] = new l("recommended_reason", textView2.getText().toString());
        lVarArr[7] = new l("recommended_finder_index", Integer.valueOf(i16 + 1));
        Map mapJ = c1.j(lVarArr);
        kq1.a aVar = (kq1.a) vVar;
        aVar.pe(view, "recommend_account");
        aVar.Xd(view, mapJ);
        aVar.ae(view, 40, 25496);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        o.g(recyclerView, "recyclerView");
        o.g(holder, "holder");
        super.i(recyclerView, holder, i16);
    }
}

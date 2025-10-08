package cc2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.sj;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;
import wq4.py1;
import y62.ta;

/* loaded from: classes.dex */
public final class t1 extends dc2.g {

    /* renamed from: h */
    public final int f22650h;

    /* renamed from: i */
    public final String f22651i;

    /* renamed from: j */
    public final List f22652j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22650h = helper.G;
        this.f22651i = k() ? "anchorlive.more.morefunction" : "startlive.more.morefunction";
        this.f22652j = ph5.c0.k(new m1(helper, i16), new c1(helper, i16), new r3(helper, i16), new c4(helper, i16), new y0(helper, i16), new t0(helper, i16), new j0(helper, i16), new h0(helper, i16), new h(helper, i16), new f0(helper, i16), new k3(helper, i16), new f4(helper, i16), new u2(helper, i16), new d(helper, i16));
        if (md2.k4.f304092a.s()) {
            dc2.g.v(this, 24010, 0, "live_more_more_function", 2, null);
        }
    }

    @Override // dc2.e
    public List f() {
        return this.f22652j;
    }

    @Override // dc2.e
    public String g() {
        return this.f22651i;
    }

    @Override // dc2.e
    public boolean l() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00b9  */
    @Override // dc2.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void s(cc2.p8 r19, tw4.g4 r20) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 283
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cc2.t1.s(cc2.p8, tw4.g4):void");
    }

    @Override // dc2.g
    public int u() {
        return this.f22650h;
    }

    @Override // dc2.g
    public void x(p8 p8Var) throws JSONException {
        e8 e8Var;
        d7 d7Var;
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        MMActivity mMActivity = p8Var.f22521d;
        int i16 = (int) (mMActivity.getResources().getDisplayMetrics().heightPixels * 0.75d);
        com.tencent.mm.plugin.finder.view.w2 w2Var = new com.tencent.mm.plugin.finder.view.w2(mMActivity);
        View viewInflate = LayoutInflater.from(mMActivity).inflate(R.layout.am9, (ViewGroup) null);
        com.tencent.mm.sdk.platformtools.m2.j(p8Var.f22515a, "showAnchorMoreCommentSettingPanel peekHeight:" + i16, null);
        if (p8Var.h()) {
            w2Var.g(viewInflate, new FrameLayout.LayoutParams(mMActivity.getResources().getDisplayMetrics().heightPixels, -2));
        } else {
            if (i16 <= 0) {
                i16 = -1;
            }
            w2Var.g(viewInflate, new FrameLayout.LayoutParams(-1, i16));
        }
        View view = w2Var.f125216f;
        TextView textView = (TextView) view.findViewById(R.id.odf);
        if (textView != null) {
            sj.a(textView);
        }
        View viewFindViewById = view.findViewById(R.id.jrn);
        viewFindViewById.setOnClickListener(new r1(w2Var));
        viewFindViewById.setContentDescription(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.dkw));
        View viewFindViewById2 = view.findViewById(R.id.mcm);
        md2.k4 k4Var = md2.k4.f304092a;
        Context context = view.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        if (k4Var.Z1(context)) {
            viewFindViewById2.setPadding(viewFindViewById2.getPaddingLeft(), viewFindViewById2.getPaddingTop(), viewFindViewById2.getPaddingRight(), 40);
        }
        w2Var.c(true);
        w2Var.b();
        if (k() && (e8Var = p8Var.f22525f) != null && (d7Var = e8Var.f22200a) != null) {
            ((m8) d7Var).c();
        }
        int i17 = 2;
        if (k()) {
            c7.a(c7.f22139a, 6, 2, null, 4, null);
        } else {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("element", 6);
            jSONObject.put("type", 2);
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa qaVar = (qa) mVarC;
            yc2.a1 a1Var = yc2.a1.f433727e;
            qa.wf(qaVar, 37L, jSONObject.toString(), null, 4, null);
        }
        for (dc2.e eVar : this.f22652j) {
            dc2.c cVar = eVar instanceof dc2.c ? (dc2.c) eVar : null;
            if (cVar != null) {
                dc2.c.p(cVar, w2Var, null, i17, null);
            }
            ViewGroup viewGroup = (ViewGroup) viewInflate.findViewById(R.id.qlz);
            if (viewGroup != null) {
                int childCount = viewGroup.getChildCount();
                boolean z16 = false;
                for (int i18 = 0; i18 < childCount; i18++) {
                    View childAt = viewGroup.getChildAt(i18);
                    kotlin.jvm.internal.o.f(childAt, "getChildAt(...)");
                    z16 = z16 || childAt.getVisibility() == 0;
                }
                viewGroup.setVisibility(z16 ? 0 : 8);
                View viewFindViewById3 = viewInflate.findViewById(R.id.tgw);
                if (viewFindViewById3 != null) {
                    int visibility = viewGroup.getVisibility();
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(Integer.valueOf(visibility));
                    Collections.reverse(arrayList);
                    ie0.a.d(viewFindViewById3, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/moreaction/AnchorMoreFunctionOption", "onItemClicked", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById3.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/live/moreaction/AnchorMoreFunctionOption", "onItemClicked", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
            i17 = 2;
        }
        w2Var.f125225r = new s1(this);
        w2Var.i();
        p8 p8Var2 = this.f209953a;
        ta taVar = (ta) p8Var2.e(ta.class);
        if (taVar != null && taVar.R3(py1.FINDER_LIVE_QUEST_COMM_TARGET_TYPE_SET_LIVE_COVER)) {
            y62.da daVar = ta.f431769x;
            tb2.e eVar2 = p8Var2.f22517b;
            ta taVar2 = (ta) p8Var2.e(ta.class);
            daVar.a(eVar2, 2, 7, taVar2 != null ? taVar2.f431776s : null, 37);
        }
    }
}

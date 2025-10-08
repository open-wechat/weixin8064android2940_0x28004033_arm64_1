package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.pe0;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import wq4.oj1;

/* loaded from: classes3.dex */
public final class se extends n0 implements View.OnClickListener {
    public final View A;
    public final View B;
    public final TextView C;
    public final View D;
    public final TextView E;
    public final TextView F;

    /* renamed from: z */
    public final View f113130z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public se(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f113130z = LayoutInflater.from(context).inflate(R.layout.aqb, (ViewGroup) this, false);
        View viewFindViewById = getRoot().findViewById(R.id.drg);
        this.A = viewFindViewById;
        View viewFindViewById2 = getRoot().findViewById(R.id.dre);
        this.B = viewFindViewById2;
        this.C = (TextView) getRoot().findViewById(R.id.dri);
        this.D = getRoot().findViewById(R.id.krc);
        this.E = (TextView) getRoot().findViewById(R.id.ds6);
        TextView joinBtn = (TextView) getRoot().findViewById(R.id.hp5);
        this.F = joinBtn;
        viewFindViewById.setOnClickListener(this);
        viewFindViewById2.setOnClickListener(this);
        joinBtn.setOnClickListener(this);
        kotlin.jvm.internal.o.f(joinBtn, "joinBtn");
        setTextBold(joinBtn);
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.n0
    public void c() {
        if (!getNeedPurcahse()) {
            kotlinx.coroutines.l.d(this.f112556i, null, null, new j0(this, null), 3, null);
            return;
        }
        d();
        di5.l joinClickListener = getJoinClickListener();
        if (joinClickListener != null) {
            joinClickListener.invoke(getFromScene());
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.n0
    public void e(tb2.e business, boolean z16, pe0 fromScene) throws JSONException {
        String string;
        kotlin.jvm.internal.o.g(business, "business");
        kotlin.jvm.internal.o.g(fromScene, "fromScene");
        setBuContext(business);
        setNeedPurcahse(z16);
        setFromGiftPanel(fromScene == pe0.f107837g);
        setFromScene(fromScene);
        b32.s1 s1VarB = b32.h.f11556a.b(((zd2.v0) business.a(zd2.v0.class)).f444185n);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = getRoot().getContext();
        Context context2 = getRoot().getContext();
        Object[] objArr = new Object[2];
        String str = "";
        objArr[0] = s1VarB != null ? s1VarB.G0() : "";
        oj1 oj1Var = ((zd2.f2) business.a(zd2.f2.class)).f443767g;
        if (oj1Var != null && (string = oj1Var.getString(0)) != null) {
            str = string;
        }
        objArr[1] = str;
        String string2 = context2.getString(R.string.ddy, objArr);
        TextView textView = this.C;
        float textSize = textView.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, string2, textSize));
        Context context3 = getRoot().getContext();
        Object[] objArr2 = new Object[1];
        oj1 oj1Var2 = ((zd2.f2) business.a(zd2.f2.class)).f443767g;
        objArr2[0] = Integer.valueOf(oj1Var2 != null ? oj1Var2.getInteger(2) : 0);
        this.E.setText(context3.getString(R.string.de4, objArr2));
        md2.k4 k4Var = md2.k4.f304092a;
        setFollow(k4Var.u1(business));
        boolean follow = getFollow();
        TextView textView2 = this.F;
        if (follow) {
            if (z16) {
                View view = this.D;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansClubDescWidget", "setContent", "(Lcom/tencent/mm/plugin/finder/live/model/context/LiveBuContext;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansClubDescWidget", "setContent", "(Lcom/tencent/mm/plugin/finder/live/model/context/LiveBuContext;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                textView2.setText(getContext().getString(R.string.dem));
            } else {
                View view2 = this.D;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansClubDescWidget", "setContent", "(Lcom/tencent/mm/plugin/finder/live/model/context/LiveBuContext;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansClubDescWidget", "setContent", "(Lcom/tencent/mm/plugin/finder/live/model/context/LiveBuContext;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                textView2.setText(getContext().getString(R.string.lu4));
            }
            ((yc2.p0) bv4.n0.c(yc2.p0.class)).yc(yc2.y3.f434709i, Boolean.valueOf(z16), getFromScene());
        } else {
            if (z16) {
                View view3 = this.D;
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansClubDescWidget", "setContent", "(Lcom/tencent/mm/plugin/finder/live/model/context/LiveBuContext;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansClubDescWidget", "setContent", "(Lcom/tencent/mm/plugin/finder/live/model/context/LiveBuContext;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                View view4 = this.D;
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansClubDescWidget", "setContent", "(Lcom/tencent/mm/plugin/finder/live/model/context/LiveBuContext;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansClubDescWidget", "setContent", "(Lcom/tencent/mm/plugin/finder/live/model/context/LiveBuContext;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            textView2.setText(getContext().getString(R.string.del));
            bv4.m mVarC = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            yc2.p0.Jc((yc2.p0) mVarC, yc2.y3.f434707g, null, getFromScene(), 2, null);
        }
        fm fmVar = new fm(getContext());
        View root = getRoot();
        kotlin.jvm.internal.o.f(root, "<get-root>(...)");
        k4Var.Q2(root);
        fmVar.k(getRoot());
        fmVar.B.setBackgroundResource(R.drawable.b8l);
        fmVar.q();
        setBottomSheet(fmVar);
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.n0
    public View getRoot() {
        return this.f113130z;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        boolean z16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveFansClubDescWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.drg) {
            d();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.dre) {
            di5.a helpClickListener = getHelpClickListener();
            if (helpClickListener != null) {
                helpClickListener.invoke();
            }
        } else if (numValueOf != null && numValueOf.intValue() == R.id.hp5) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - q52.i.f333220a >= 500) {
                z16 = false;
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("FinderFastClickHandler", "[isFastClick] true, currentClickTime:" + jCurrentTimeMillis + ", lastClickTime:" + q52.i.f333220a, null);
                z16 = true;
            }
            q52.i.f333220a = jCurrentTimeMillis;
            if (z16) {
                ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansClubDescWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            } else if (getFollow()) {
                ((yc2.p0) bv4.n0.c(yc2.p0.class)).yc(yc2.y3.f434710m, Boolean.valueOf(getNeedPurcahse()), getFromScene());
                c();
            } else {
                ((yc2.p0) bv4.n0.c(yc2.p0.class)).yc(yc2.y3.f434708h, Boolean.valueOf(getNeedPurcahse()), getFromScene());
                b();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansClubDescWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.ui.FinderExposeUI;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.kr2;

/* loaded from: classes2.dex */
public final class q40 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.extension.reddot.ra f127472d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kr2 f127473e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t40 f127474f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f127475g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f127476h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f127477i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f127478m;

    public q40(com.tencent.mm.plugin.finder.extension.reddot.ra raVar, kr2 kr2Var, t40 t40Var, int i16, int i17, int i18, int i19) {
        this.f127472d = raVar;
        this.f127473e = kr2Var;
        this.f127474f = t40Var;
        this.f127475g = i16;
        this.f127476h = i17;
        this.f127477i = i18;
        this.f127478m = i19;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        kr2 kr2Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$updateFinderMemberMentionRedDot$memberMsgAreaClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t40 t40Var = this.f127474f;
        com.tencent.mm.plugin.finder.extension.reddot.ra raVar = this.f127472d;
        if (raVar != null && (kr2Var = this.f127473e) != null) {
            fk2.q2 q2Var = fk2.q2.f230565a;
            AppCompatActivity context = t40Var.getActivity();
            kotlin.jvm.internal.o.g(context, "context");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
            fk2.q2.i(q2Var, "4", raVar, kr2Var, 2, jzVar != null ? jzVar.J3() : null, 0, null, 0, 0, 480, null);
            ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().o("AuthorProfileMemberNotify", p40.f127349d, false, t40Var.f127839d);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("vipCnt", this.f127476h);
        jSONObject.put("commentCnt", this.f127477i);
        jSONObject.put("likeCnt", this.f127478m);
        int i16 = this.f127475g;
        jSONObject.put("totalCnt", i16);
        fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
        AppCompatActivity activity = t40Var.getActivity();
        long j16 = t40Var.F;
        boolean z16 = t40Var.D;
        boolean z17 = i16 > 0;
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        f3Var.qc(activity, j16, z16, 2L, 12L, z17, i16, wk5.i0.r(string, ",", ";", false), t40Var.f127839d);
        Intent intent = new Intent();
        b32.s1 s1VarB = b32.h.f11556a.b(np2.c.e(t40Var.getContext()));
        kotlin.jvm.internal.o.d(s1VarB);
        if (s1VarB.P0()) {
            intent.setClass(t40Var.getActivity(), FinderExposeUI.class);
            AppCompatActivity activity2 = t40Var.getActivity();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(activity2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$updateFinderMemberMentionRedDot$memberMsgAreaClickListener$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            activity2.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(activity2, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$updateFinderMemberMentionRedDot$memberMsgAreaClickListener$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } else {
            fz.e(jz.f126821y1, t40Var.getActivity(), intent, 0L, null, 0, 0, false, 0, 252, null);
            ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).sd(t40Var.getActivity(), intent);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$updateFinderMemberMentionRedDot$memberMsgAreaClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

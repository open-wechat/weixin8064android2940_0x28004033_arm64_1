package com.tencent.mm.plugin.biz.scheme;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.r3;
import is4.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.x0;
import oh5.g;
import oh5.h;
import oh5.n;
import ph5.n0;
import ph5.p1;
import ph5.z;
import vi1.c;
import vi1.i;
import vi1.j;
import vi1.k;
import vi1.l;
import vi1.m;
import vi1.p;
import vi1.s;
import wi1.b;
import wi1.d;
import wi1.e;
import wi1.f;
import wi1.q;
import wk5.i0;
import wq4.ux;
import wq4.wx;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/biz/scheme/BizComSchIntermediateUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "plugin-biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class BizComSchIntermediateUI extends MMActivity {

    /* renamed from: w */
    public static final /* synthetic */ int f88453w = 0;

    /* renamed from: g */
    public boolean f88456g;

    /* renamed from: h */
    public boolean f88457h;

    /* renamed from: i */
    public r3 f88458i;

    /* renamed from: m */
    public String f88459m;

    /* renamed from: e */
    public final String f88454e = "MicroMsg.BizComSchIntermediateUI";

    /* renamed from: f */
    public final s f88455f = new s();

    /* renamed from: n */
    public final g f88460n = h.a(new vi1.h(this));

    /* renamed from: o */
    public final g f88461o = h.a(new k(this));

    /* renamed from: p */
    public final g f88462p = h.a(new j(this));

    /* renamed from: q */
    public final g f88463q = h.a(new i(this));

    /* renamed from: r */
    public final g f88464r = h.a(new c(this));

    /* renamed from: s */
    public final g f88465s = h.a(new m(this));

    /* renamed from: t */
    public final g f88466t = h.a(new p(this));

    /* renamed from: u */
    public final g f88467u = h.a(new vi1.g(this));

    /* renamed from: v */
    public final g f88468v = h.a(new l(this));

    public static final void K6(BizComSchIntermediateUI bizComSchIntermediateUI, wx wxVar, b bVar) {
        String str = bizComSchIntermediateUI.f88454e;
        m2.j(str, "canPass", null);
        int i16 = wxVar.f413800d;
        q[] qVarArr = q.f392200d;
        wi1.g mVar = i16 == 2 ? new wi1.m() : i16 == 1 ? new wi1.p() : i16 == 3 ? new f() : i16 == 4 ? new wi1.i() : i16 == 5 ? new e() : i16 == 6 ? new wi1.j() : i16 == 7 ? new d() : new wi1.k();
        com.tencent.mm.protobuf.g action_buffer = wxVar.f413801e;
        o.f(action_buffer, "action_buffer");
        boolean zA = mVar.a(bizComSchIntermediateUI, bVar, action_buffer, wxVar.f413802f, wxVar.f413803g);
        if (!zA) {
            bizComSchIntermediateUI.Q6();
        }
        m2.j(str, "handler is " + mVar.getClass().getName() + ", ret = " + zA, null);
    }

    public static final void L6(BizComSchIntermediateUI bizComSchIntermediateUI, wx wxVar, b bVar) {
        String str = bizComSchIntermediateUI.f88454e;
        m2.j(str, "needToBlock", null);
        r3 r3Var = bizComSchIntermediateUI.f88458i;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        if (x8.K0(wxVar.f413804h.f411134f) && x8.K0(wxVar.f413804h.f411135g)) {
            m2.j(str, "title and desc empty", null);
            bizComSchIntermediateUI.Q6();
            return;
        }
        if (x8.L0(wxVar.f413804h.f411136h)) {
            m2.j(str, "antispam_button empty", null);
            bizComSchIntermediateUI.Q6();
            return;
        }
        if (wxVar.f413804h.f411136h.size() > 2) {
            m2.j(str, "antispam_button.size > 2", null);
            bizComSchIntermediateUI.Q6();
            return;
        }
        LinkedList antispam_button = wxVar.f413804h.f411136h;
        o.f(antispam_button, "antispam_button");
        Iterator it = n0.I0(antispam_button, 2).iterator();
        while (it.hasNext()) {
            if (x8.K0(((ux) it.next()).f412051e)) {
                m2.j(str, "btn content is empty!", null);
                bizComSchIntermediateUI.Q6();
                return;
            }
        }
        bizComSchIntermediateUI.O6().setText(wxVar.f413804h.f411134f);
        bizComSchIntermediateUI.N6().setText(wxVar.f413804h.f411135g);
        LinkedList antispam_button2 = wxVar.f413804h.f411136h;
        o.f(antispam_button2, "antispam_button");
        List listI0 = n0.I0(antispam_button2, 2);
        if (listI0.size() <= 1) {
            bizComSchIntermediateUI.U6(bizComSchIntermediateUI.M6(), bizComSchIntermediateUI.O6(), bizComSchIntermediateUI.N6(), bizComSchIntermediateUI.P6());
            Button buttonP6 = bizComSchIntermediateUI.P6();
            Object objV = n0.V(listI0);
            o.f(objV, "first(...)");
            bizComSchIntermediateUI.S6(bVar, buttonP6, (ux) objV, wxVar);
            return;
        }
        Object value = ((n) bizComSchIntermediateUI.f88466t).getValue();
        o.f(value, "getValue(...)");
        g gVar = bizComSchIntermediateUI.f88467u;
        Object value2 = ((n) gVar).getValue();
        o.f(value2, "getValue(...)");
        g gVar2 = bizComSchIntermediateUI.f88468v;
        Object value3 = ((n) gVar2).getValue();
        o.f(value3, "getValue(...)");
        bizComSchIntermediateUI.U6(bizComSchIntermediateUI.M6(), bizComSchIntermediateUI.O6(), bizComSchIntermediateUI.N6(), (View) value, (Button) value2, (Button) value3);
        Object value4 = ((n) gVar).getValue();
        o.f(value4, "getValue(...)");
        Object obj = listI0.get(0);
        o.f(obj, "get(...)");
        bizComSchIntermediateUI.S6(bVar, (Button) value4, (ux) obj, wxVar);
        Object value5 = ((n) gVar2).getValue();
        o.f(value5, "getValue(...)");
        Object obj2 = listI0.get(1);
        o.f(obj2, "get(...)");
        bizComSchIntermediateUI.S6(bVar, (Button) value5, (ux) obj2, wxVar);
    }

    public final View M6() {
        Object value = ((n) this.f88460n).getValue();
        o.f(value, "getValue(...)");
        return (View) value;
    }

    public final TextView N6() {
        Object value = ((n) this.f88463q).getValue();
        o.f(value, "getValue(...)");
        return (TextView) value;
    }

    public final TextView O6() {
        Object value = ((n) this.f88462p).getValue();
        o.f(value, "getValue(...)");
        return (TextView) value;
    }

    public final Button P6() {
        Object value = ((n) this.f88465s).getValue();
        o.f(value, "getValue(...)");
        return (Button) value;
    }

    public final void Q6() {
        m2.j(this.f88454e, "go2UnknownPage", null);
        r3 r3Var = this.f88458i;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        U6(M6(), N6(), P6());
        N6().setText(getContext().getResources().getString(R.string.ajc));
        P6().setText(getContext().getResources().getString(R.string.cd));
        P6().setOnClickListener(new vi1.d(this));
    }

    public final void R6() {
        moveTaskToBack(true);
        r3 r3Var = this.f88458i;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        finish();
    }

    public final void S6(b bVar, Button button, ux uxVar, wx wxVar) {
        m2.j(this.f88454e, "btn text = " + uxVar.f412051e + ", btn type = " + uxVar.f412050d, null);
        button.setText(uxVar.f412051e);
        button.setOnClickListener(new vi1.f(uxVar, this, wxVar, bVar));
    }

    public final void T6(boolean z16) {
        g gVar = this.f88464r;
        g gVar2 = this.f88461o;
        if (z16) {
            Object value = ((n) gVar2).getValue();
            o.f(value, "getValue(...)");
            ViewGroup.LayoutParams layoutParams = ((ImageView) value).getLayoutParams();
            o.e(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams)).topMargin = a.b(getContext(), 20);
            Object value2 = ((n) gVar).getValue();
            o.f(value2, "getValue(...)");
            ViewGroup.LayoutParams layoutParams2 = ((View) value2).getLayoutParams();
            o.e(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams2)).bottomMargin = a.b(getContext(), 20);
            return;
        }
        Object value3 = ((n) gVar2).getValue();
        o.f(value3, "getValue(...)");
        ViewGroup.LayoutParams layoutParams3 = ((ImageView) value3).getLayoutParams();
        o.e(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams3)).topMargin = a.b(getContext(), 80);
        Object value4 = ((n) gVar).getValue();
        o.f(value4, "getValue(...)");
        ViewGroup.LayoutParams layoutParams4 = ((View) value4).getLayoutParams();
        o.e(layoutParams4, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams4)).bottomMargin = a.b(getContext(), 96);
    }

    public final void U6(View... viewArr) {
        Object value = ((n) this.f88466t).getValue();
        o.f(value, "getValue(...)");
        Object value2 = ((n) this.f88467u).getValue();
        o.f(value2, "getValue(...)");
        Object value3 = ((n) this.f88468v).getValue();
        o.f(value3, "getValue(...)");
        Set setC = p1.c(M6(), O6(), N6(), P6(), (View) value, (Button) value2, (Button) value3);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : setC) {
            if (z.E(viewArr, (View) obj)) {
                arrayList.add(obj);
            } else {
                arrayList2.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            View view = (View) it.next();
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/biz/scheme/BizComSchIntermediateUI", "showThem", "([Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/biz/scheme/BizComSchIntermediateUI", "showThem", "([Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        Iterator it5 = arrayList2.iterator();
        while (it5.hasNext()) {
            View view2 = (View) it5.next();
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view2, arrayList4.toArray(), "com/tencent/mm/plugin/biz/scheme/BizComSchIntermediateUI", "showThem", "([Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/biz/scheme/BizComSchIntermediateUI", "showThem", "([Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0040  */
    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void finish() {
        /*
            r4 = this;
            int r0 = r4.getTaskId()
            android.app.ActivityManager$RunningTaskInfo r0 = com.tencent.mm.sdk.platformtools.x8.z(r4, r0)
            r1 = 0
            if (r0 == 0) goto L41
            android.content.ComponentName r2 = r0.topActivity
            android.content.ComponentName r3 = r4.getComponentName()
            boolean r2 = kotlin.jvm.internal.o.b(r2, r3)
            if (r2 != 0) goto L18
            goto L41
        L18:
            android.content.ComponentName r2 = r0.baseActivity
            android.content.ComponentName r3 = r4.getComponentName()
            boolean r2 = kotlin.jvm.internal.o.b(r2, r3)
            if (r2 != 0) goto L40
            boolean r2 = r4.isTaskRoot()
            if (r2 != 0) goto L40
            android.content.ComponentName r0 = r0.baseActivity
            if (r0 == 0) goto L33
            java.lang.String r0 = r0.toShortString()
            goto L34
        L33:
            r0 = 0
        L34:
            if (r0 != 0) goto L38
            java.lang.String r0 = ""
        L38:
            java.lang.String r2 = "WXCustomSchemeEntryActivity"
            boolean r0 = wk5.i0.l(r0, r2, r1)
            if (r0 == 0) goto L41
        L40:
            r1 = 1
        L41:
            if (r1 == 0) goto L47
            super.finishAndRemoveTask()
            return
        L47:
            super.finish()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.biz.scheme.BizComSchIntermediateUI.finish():void");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.kq;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        R6();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        o.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        T6(newConfig.orientation == 2);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle("");
        hideActionbarLine();
        setActionbarColor(getContext().getResources().getColor(R.color.c));
        setBackBtn(new vi1.e(this));
        View viewM6 = M6();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewM6, arrayList.toArray(), "com/tencent/mm/plugin/biz/scheme/BizComSchIntermediateUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        boolean z16 = false;
        viewM6.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewM6, "com/tencent/mm/plugin/biz/scheme/BizComSchIntermediateUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        String stringExtra = getIntent().getStringExtra("biz_common_scheme_url");
        this.f88459m = stringExtra;
        m2.j(this.f88454e, "check url = " + stringExtra, null);
        if (!x8.K0(stringExtra)) {
            o.d(stringExtra);
            if (i0.w(stringExtra, "weixin://biz/", false) && stringExtra.length() > 13) {
                z16 = true;
            }
        }
        if (!z16) {
            Q6();
            return;
        }
        String str = this.f88459m;
        o.d(str);
        x0 x0VarB = us4.m.b(this);
        o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.l.d(x0VarB, b0.f293133a, null, new vi1.o(this, str, null), 2, null);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        m2.j(this.f88454e, "onResume() " + hashCode(), null);
        super.onResume();
        T6(getContext().getResources().getConfiguration().orientation == 2);
        if (!this.f88456g || this.f88457h) {
            return;
        }
        R6();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        m2.j(this.f88454e, "onStart() " + hashCode(), null);
        super.onStart();
        if (!this.f88456g || this.f88457h) {
            return;
        }
        R6();
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void startActivityForResult(Intent intent, int i16, Bundle bundle) throws ClassNotFoundException {
        super.startActivityForResult(intent, i16, bundle);
        this.f88456g = true;
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void startActivityForResult(Intent intent, int i16) throws ClassNotFoundException {
        super.startActivityForResult(intent, i16);
        this.f88456g = true;
    }
}

package te2;

import android.content.res.Resources;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.Window;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.tools.o3;
import com.tencent.mm.ui.tools.z3;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import md2.k4;

/* loaded from: classes6.dex */
public final class a1 extends UIComponent {

    /* renamed from: d */
    public final String f363852d;

    /* renamed from: e */
    public f f363853e;

    /* renamed from: f */
    public g f363854f;

    /* renamed from: g */
    public z3 f363855g;

    /* renamed from: h */
    public boolean f363856h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f363852d = "FinderLiveLotteryCreateUIC";
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.apq;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        Object next;
        String str;
        CheckBox checkBox;
        this.f363853e = new x0(getActivity());
        View rootView = getRootView();
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        o2 o2Var = new o2(rootView, (MMActivity) activity, this.f363853e);
        this.f363854f = o2Var;
        f fVar = this.f363853e;
        if (fVar != null) {
            x0 x0Var = (x0) fVar;
            x0Var.f364109g = o2Var;
            e eVar = x0Var.f364124y;
            Iterator it = ((ArrayList) ((oh5.n) eVar.f363911l).getValue()).iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((b) next).f363867c == eVar.f363913n) {
                        break;
                    }
                }
            }
            b bVar = (b) next;
            if (bVar == null || (str = bVar.f363865a) == null) {
                str = "";
            }
            View view = o2Var.f363995d;
            TextView textView = (TextView) view.findViewById(R.id.ogm);
            o2Var.f363998g = textView;
            f fVar2 = o2Var.f363997f;
            MMActivity mMActivity = o2Var.f363996e;
            if (textView != null) {
                String string = mMActivity.getResources().getString(R.string.dq7);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                Object[] objArr = new Object[1];
                objArr[0] = fVar2 != null ? Integer.valueOf(((x0) fVar2).o()) : null;
                String str2 = String.format(string, Arrays.copyOf(objArr, 1));
                kotlin.jvm.internal.o.f(str2, "format(...)");
                textView.setText(str2);
            }
            o2Var.f364005p = view.findViewById(R.id.bx2);
            View viewFindViewById = view.findViewById(R.id.irj);
            o2Var.f364008q = viewFindViewById;
            MMSwitchBtn mMSwitchBtn = viewFindViewById != null ? (MMSwitchBtn) viewFindViewById.findViewById(R.id.ly7) : null;
            o2Var.f364010r = mMSwitchBtn;
            if (mMSwitchBtn != null) {
                mMSwitchBtn.setSwitchListener(new p1(o2Var));
            }
            o2Var.f364012s = view.findViewById(R.id.bx5);
            o2Var.f364014t = view.findViewById(R.id.bx1);
            TextView textView2 = (TextView) view.findViewById(R.id.bx7);
            o2Var.f364016u = textView2;
            if (textView2 != null) {
                textView2.setText(str);
            }
            View view2 = o2Var.f364014t;
            if (view2 != null) {
                view2.setOnClickListener(new q1(o2Var));
            }
            View viewFindViewById2 = view.findViewById(R.id.cog);
            o2Var.f364018v = viewFindViewById2;
            EditText editText = viewFindViewById2 != null ? (EditText) viewFindViewById2.findViewById(R.id.coh) : null;
            o2Var.f364020w = editText;
            k4 k4Var = k4.f304092a;
            k4Var.Y2(editText, null, 20, 10, (48 & 16) != 0, (48 & 32) != 0 ? o3.MODE_CHINESE_AS_2 : null, new r1(o2Var));
            o2Var.f364021x = view.findViewById(R.id.a6d);
            o2Var.f364023y = (TextView) view.findViewById(R.id.a6g);
            View viewFindViewById3 = view.findViewById(R.id.c6r);
            o2Var.f363999h = viewFindViewById3;
            EditText editText2 = viewFindViewById3 != null ? (EditText) viewFindViewById3.findViewById(R.id.c88) : null;
            o2Var.f364004o = editText2;
            k4Var.Y2(editText2, null, 20, 10, (48 & 16) != 0, (48 & 32) != 0 ? o3.MODE_CHINESE_AS_2 : null, new s1(o2Var));
            o2Var.f364025z = (RelativeLayout) view.findViewById(R.id.d53);
            EditText editText3 = (EditText) view.findViewById(R.id.d57);
            o2Var.A = editText3;
            k4Var.Y2(editText3, null, 8, 4, (48 & 16) != 0, (48 & 32) != 0 ? o3.MODE_CHINESE_AS_2 : null, new t1(o2Var));
            o2Var.B = (RelativeLayout) view.findViewById(R.id.pmw);
            EditText editText4 = (EditText) view.findViewById(R.id.pn0);
            o2Var.C = editText4;
            k4Var.Y2(editText4, null, 8, 4, (48 & 16) != 0, (48 & 32) != 0 ? o3.MODE_CHINESE_AS_2 : null, new u1(o2Var));
            o2Var.D = view.findViewById(R.id.q_4);
            o2Var.E = view.findViewById(R.id.cu2);
            EditText editText5 = (EditText) view.findViewById(R.id.cuw);
            o2Var.F = editText5;
            k4Var.Y2(editText5, null, 20, 10, (48 & 16) != 0, (48 & 32) != 0 ? o3.MODE_CHINESE_AS_2 : null, new v1(o2Var));
            o2Var.H = view.findViewById(R.id.c_1);
            TextView textView3 = (TextView) view.findViewById(R.id.c9z);
            o2Var.G = textView3;
            if (x0Var.f364123x == 1 && textView3 != null) {
                textView3.setText(mMActivity.getContext().getResources().getString(R.string.dr_));
            }
            TextView textView4 = o2Var.G;
            oj.o0(textView4 != null ? textView4.getPaint() : null, 0.8f);
            g.d(o2Var, false, 0, 2, null);
            view.findViewById(R.id.irp).setOnClickListener(new w1(o2Var));
            o2Var.I = (CheckBox) view.findViewById(R.id.iro);
            TextView textView5 = (TextView) view.findViewById(R.id.irq);
            kotlin.jvm.internal.o.d(textView5);
            String string2 = textView5.getContext().getResources().getString(R.string.dqv);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            String string3 = textView5.getContext().getResources().getString(R.string.dqu);
            kotlin.jvm.internal.o.f(string3, "getString(...)");
            String str3 = String.format(string3, Arrays.copyOf(new Object[]{string2}, 1));
            kotlin.jvm.internal.o.f(str3, "format(...)");
            int I = wk5.n0.I(str3, string2, 0, false, 6, null);
            int length = string2.length() + I;
            SpannableString spannableString = new SpannableString(str3);
            spannableString.setSpan(new g3(new WeakReference(mMActivity)), I, length, 33);
            textView5.setHighlightColor(textView5.getContext().getResources().getColor(android.R.color.transparent));
            textView5.setMovementMethod(LinkMovementMethod.getInstance());
            textView5.setText(spannableString);
            CheckBox checkBox2 = o2Var.I;
            if (checkBox2 != null) {
                checkBox2.setOnCheckedChangeListener(new f1(o2Var));
            }
            Object objM = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_LOTTERY_LICENSE_BOOLEAN_SYNC, Boolean.FALSE);
            kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.Boolean");
            if (((Boolean) objM).booleanValue() && (checkBox = o2Var.I) != null) {
                checkBox.setChecked(true);
            }
            o2Var.V = view.findViewById(R.id.q_x);
            o2Var.f363994J = view.findViewById(R.id.l5y);
            View view3 = o2Var.f364021x;
            if (view3 != null) {
                view3.setOnClickListener(new g1(o2Var));
            }
            RelativeLayout relativeLayout = o2Var.f364025z;
            if (relativeLayout != null) {
                relativeLayout.setOnClickListener(new h1(o2Var));
            }
            RelativeLayout relativeLayout2 = o2Var.B;
            if (relativeLayout2 != null) {
                relativeLayout2.setOnClickListener(new i1(o2Var));
            }
            View view4 = o2Var.E;
            if (view4 != null) {
                view4.setOnClickListener(new j1(o2Var));
            }
            View view5 = o2Var.f363999h;
            if (view5 != null) {
                view5.setOnClickListener(new k1(o2Var));
            }
            View view6 = (View) ((oh5.n) o2Var.f364000i).getValue();
            if (view6 != null) {
                view6.setOnClickListener(new l1(o2Var));
            }
            TextView textView6 = o2Var.G;
            if (textView6 != null) {
                textView6.setOnClickListener(new n1(o2Var));
            }
            View view7 = o2Var.V;
            if (view7 != null) {
                view7.setOnClickListener(new o1(o2Var));
            }
            if (fVar2 != null) {
                x0 x0Var2 = (x0) fVar2;
                b bVarA = x0Var2.f364124y.a();
                if (bVarA != null) {
                    o2Var.l(bVarA);
                }
                EditText editText6 = o2Var.A;
                e eVar2 = x0Var2.f364124y;
                if (editText6 != null) {
                    editText6.setHint(String.valueOf(eVar2.c()));
                }
                MMSwitchBtn mMSwitchBtn2 = o2Var.f364010r;
                if (mMSwitchBtn2 != null) {
                    mMSwitchBtn2.setCheck(eVar2.f363916q);
                }
            }
            View view8 = o2Var.f364012s;
            if (view8 != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view8, arrayList.toArray(), "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "checkClaimMethod", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view8.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view8, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "checkClaimMethod", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            o2Var.f(str);
            w wVar = o2Var.W;
            if (wVar == null) {
                wVar = new w(o2Var);
            }
            o2Var.W = wVar;
            o2Var.X = view.findViewById(R.id.q_5);
            o2Var.Y = view.findViewById(R.id.s10);
            View view9 = o2Var.X;
            View viewFindViewById4 = view9 != null ? view9.findViewById(R.id.q6m) : null;
            o2Var.Z = viewFindViewById4;
            if (viewFindViewById4 != null) {
                viewFindViewById4.setOnClickListener(new b1(o2Var));
            }
            View view10 = o2Var.X;
            o2Var.f364006p0 = view10 != null ? (TextView) view10.findViewById(R.id.q6o) : null;
            View view11 = o2Var.X;
            View viewFindViewById5 = view11 != null ? view11.findViewById(R.id.q74) : null;
            o2Var.f364022x0 = viewFindViewById5;
            if (viewFindViewById5 != null) {
                viewFindViewById5.setOnClickListener(new c1(o2Var));
            }
            View view12 = o2Var.X;
            o2Var.f364024y0 = view12 != null ? (RecyclerView) view12.findViewById(R.id.q77) : null;
            View view13 = o2Var.X;
            o2Var.f364001l1 = view13 != null ? view13.findViewById(R.id.q78) : null;
            View view14 = o2Var.X;
            o2Var.f364007p1 = view14 != null ? (TextView) view14.findViewById(R.id.ohp) : null;
            o2Var.f364009q1 = view.findViewById(R.id.q5k);
            o2Var.f364011r1 = (TextView) view.findViewById(R.id.qas);
            o2Var.f364013s1 = (TextView) view.findViewById(R.id.q76);
            o2Var.f364015t1 = view.findViewById(R.id.q4g);
            x0Var.f(x0Var.f364110h, false);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        f fVar = this.f363853e;
        if (fVar != null) {
            ((x0) fVar).onDetach();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        z3 z3Var = this.f363855g;
        if (z3Var != null) {
            z3Var.d();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        View decorView;
        Window window = getActivity().getWindow();
        if (window == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        decorView.post(new z0(this));
    }
}

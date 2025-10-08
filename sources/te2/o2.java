package te2;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.widget.vd;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import com.tencent.mm.ui.widget.dialog.o3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import md2.j4;
import md2.k4;
import pp2.f5;
import pp2.m9;
import qe2.k3;
import tw4.u7;
import wq4.aj1;
import wq4.rv1;
import wq4.yw3;
import wq4.zh1;

/* loaded from: classes6.dex */
public final class o2 implements g {
    public EditText A;
    public RelativeLayout B;
    public EditText C;
    public View D;
    public View E;
    public EditText F;
    public TextView G;
    public View H;
    public CheckBox I;

    /* renamed from: J */
    public View f363994J;
    public o3 K;
    public o3 L;
    public o3 M;
    public vd N;
    public View P;
    public ViewGroup Q;
    public ImageView R;
    public TextView S;
    public TextView T;
    public View U;
    public View V;
    public w W;
    public View X;
    public View Y;
    public View Z;

    /* renamed from: d */
    public final View f363995d;

    /* renamed from: e */
    public final MMActivity f363996e;

    /* renamed from: f */
    public final f f363997f;

    /* renamed from: g */
    public TextView f363998g;

    /* renamed from: h */
    public View f363999h;

    /* renamed from: i */
    public final oh5.g f364000i;

    /* renamed from: l1 */
    public View f364001l1;

    /* renamed from: m */
    public final oh5.g f364002m;

    /* renamed from: n */
    public final oh5.g f364003n;

    /* renamed from: o */
    public EditText f364004o;

    /* renamed from: p */
    public View f364005p;

    /* renamed from: p0 */
    public TextView f364006p0;

    /* renamed from: p1 */
    public TextView f364007p1;

    /* renamed from: q */
    public View f364008q;

    /* renamed from: q1 */
    public View f364009q1;

    /* renamed from: r */
    public MMSwitchBtn f364010r;

    /* renamed from: r1 */
    public TextView f364011r1;

    /* renamed from: s */
    public View f364012s;

    /* renamed from: s1 */
    public TextView f364013s1;

    /* renamed from: t */
    public View f364014t;

    /* renamed from: t1 */
    public View f364015t1;

    /* renamed from: u */
    public TextView f364016u;

    /* renamed from: u1 */
    public ObjectAnimator f364017u1;

    /* renamed from: v */
    public View f364018v;

    /* renamed from: v1 */
    public ObjectAnimator f364019v1;

    /* renamed from: w */
    public EditText f364020w;

    /* renamed from: x */
    public View f364021x;

    /* renamed from: x0 */
    public View f364022x0;

    /* renamed from: y */
    public TextView f364023y;

    /* renamed from: y0 */
    public RecyclerView f364024y0;

    /* renamed from: z */
    public RelativeLayout f364025z;

    public o2(View rootView, MMActivity activity, f fVar) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f363995d = rootView;
        this.f363996e = activity;
        this.f363997f = fVar;
        this.f364000i = oh5.h.a(new x1(this));
        this.f364002m = oh5.h.a(new y1(this));
        this.f364003n = oh5.h.a(new z1(this));
    }

    public static final void a(o2 o2Var) {
        yw3 yw3Var;
        o2Var.getClass();
        tb2.e eVar = tb2.e.f363001m;
        if (eVar == null || (yw3Var = ((qe2.z2) eVar.a(qe2.z2.class)).f336346t) == null) {
            return;
        }
        ((f5) bv4.n0.c(f5.class)).getClass();
        b32.a1 a1Var = b32.a1.f11528a;
        MMActivity mMActivity = o2Var.f363996e;
        FinderJumpInfo finderJumpInfo = new FinderJumpInfo();
        finderJumpInfo.setLite_app_info(yw3Var);
        m9.e(a1Var, mMActivity, finderJumpInfo, new b2(o2Var), null, false, 24, null);
    }

    public static final void e(o2 o2Var, EditText editText) {
        Context context;
        o2Var.getClass();
        if (editText != null) {
            editText.requestFocus();
        }
        InputMethodManager inputMethodManager = (InputMethodManager) ((editText == null || (context = editText.getContext()) == null) ? null : context.getSystemService("input_method"));
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(editText, 0);
        }
    }

    public void destroy() {
        o3 o3Var = this.K;
        if (o3Var != null) {
            o3Var.z();
        }
        o3 o3Var2 = this.L;
        if (o3Var2 != null) {
            o3Var2.z();
        }
        k4.f304092a.v1(this.f363996e);
    }

    public final void f(String str) {
        View view = this.f364012s;
        if ((view != null && view.getVisibility() == 0) && kotlin.jvm.internal.o.b(str, this.f363996e.getContext().getResources().getString(R.string.dpk))) {
            View view2 = this.f364018v;
            if (view2 == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "checkClaimMethodContentVisible", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "checkClaimMethodContentVisible", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view3 = this.f364018v;
        if (view3 == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "checkClaimMethodContentVisible", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "checkClaimMethodContentVisible", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void g(b bVar, int i16) {
        if (bVar != null) {
            f fVar = this.f363997f;
            if (fVar != null) {
                ((x0) fVar).v(bVar);
            }
            TextView textView = this.f364016u;
            if (textView != null) {
                textView.setText(bVar.f363865a);
            }
            f(bVar.f363865a);
        }
        o3 o3Var = this.L;
        if (o3Var != null) {
            o3Var.z();
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveLotteryCreateViewCallback", "chooserPrizeType " + bVar + ", pos:" + i16, null);
    }

    @Override // gj2.c
    public MMFragmentActivity getActivity() {
        return this.f363996e;
    }

    public final TextView j() {
        return (TextView) ((oh5.n) this.f364003n).getValue();
    }

    public final void l(b bVar) {
        TextView textView = this.f364023y;
        if (textView != null) {
            textView.setText(bVar.f363865a);
        }
        if (kotlin.jvm.internal.o.b(bVar.f363865a, com.tencent.mm.sdk.platformtools.a3.f181964e.getString(R.string.dp_))) {
            View view = this.f363999h;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "checkCommentContentGroupVisibility", "(Lcom/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateConfig$LotteryClaimPrizeItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "checkCommentContentGroupVisibility", "(Lcom/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateConfig$LotteryClaimPrizeItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else {
            View view2 = this.f363999h;
            if (view2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "checkCommentContentGroupVisibility", "(Lcom/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateConfig$LotteryClaimPrizeItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "checkCommentContentGroupVisibility", "(Lcom/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateConfig$LotteryClaimPrizeItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        s();
    }

    public void o(int i16, int i17, String str, zh1 zh1Var) throws Resources.NotFoundException {
        aj1 aj1Var;
        StringBuilder sb6 = new StringBuilder("showErrMsg errorPage is empty:");
        sb6.append((zh1Var != null ? (aj1) zh1Var.getCustom(2) : null) == null);
        sb6.append(",type:");
        sb6.append((zh1Var == null || (aj1Var = (aj1) zh1Var.getCustom(2)) == null) ? null : Integer.valueOf(aj1Var.getInteger(0)));
        sb6.append(",errMsg:");
        sb6.append(str);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveLotteryCreateViewCallback", sb6.toString(), null);
        aj1 aj1Var2 = zh1Var != null ? (aj1) zh1Var.getCustom(2) : null;
        View view = this.f363995d;
        if (aj1Var2 == null) {
            if (str == null) {
                str = view.getResources().getString(R.string.dbb);
                kotlin.jvm.internal.o.f(str, "getString(...)");
            }
            u7.m(this.f363996e, str);
            return;
        }
        aj1 aj1Var3 = (aj1) zh1Var.getCustom(2);
        if (aj1Var3 != null) {
            String string = view.getResources().getString(R.string.dbb);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            ah0.v.V(new k3(aj1Var3, string, new f2(this, i17)));
        }
    }

    public final void p() {
        View view = this.f363995d;
        ((TextView) view.findViewById(R.id.l54)).setText(view.getContext().getString(R.string.drn));
        View view2 = this.D;
        if (view2 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchCustomPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchCustomPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ViewGroup viewGroup = this.Q;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        View view3 = this.X;
        if (view3 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchCustomPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchCustomPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewFindViewById = view.findViewById(R.id.bx9);
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(viewFindViewById, arrayList3.toArray(), "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchCustomPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchCustomPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view4 = this.f364014t;
        if (view4 != null) {
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchCustomPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchCustomPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view5 = this.f364014t;
        if (view5 != null) {
            view5.setEnabled(true);
        }
        View view6 = this.V;
        if (view6 != null) {
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(view6, arrayList5.toArray(), "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchCustomPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchCustomPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view7 = this.f363994J;
        if (view7 != null) {
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(0);
            Collections.reverse(arrayList6);
            ie0.a.d(view7, arrayList6.toArray(), "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchCustomPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view7.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view7, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchCustomPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view8 = this.f364009q1;
        if (view8 != null) {
            ArrayList arrayList7 = new ArrayList();
            arrayList7.add(8);
            Collections.reverse(arrayList7);
            ie0.a.d(view8, arrayList7.toArray(), "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchCustomPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view8.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(view8, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchCustomPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        EditText editText = this.C;
        if (editText != null) {
            editText.setText("");
        }
        f fVar = this.f363997f;
        if (fVar != null) {
            x0 x0Var = (x0) fVar;
            x0Var.f364125z = x0Var.f364124y.f363900a;
        }
        g((b) ph5.n0.V(e.f363899u), 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void q(boolean r9, int r10) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: te2.o2.q(boolean, int):void");
    }

    public void r(boolean z16, String text) {
        ObjectAnimator objectAnimator;
        ObjectAnimator objectAnimator2;
        kotlin.jvm.internal.o.g(text, "text");
        TextView textView = this.f363998g;
        if (textView != null) {
            textView.setText(text);
        }
        if (z16) {
            TextView textView2 = this.f363998g;
            if (textView2 == null || textView2.getVisibility() == 0) {
                return;
            }
            textView2.setVisibility(0);
            if (this.f364017u1 == null) {
                this.f364017u1 = ObjectAnimator.ofFloat(textView2, "translationY", -textView2.getLayoutParams().height, 0.0f);
            }
            ObjectAnimator objectAnimator3 = this.f364017u1;
            if ((objectAnimator3 != null && objectAnimator3.isRunning()) || (objectAnimator2 = this.f364017u1) == null) {
                return;
            }
            objectAnimator2.start();
            return;
        }
        TextView textView3 = this.f363998g;
        if (textView3 == null || textView3.getVisibility() == 8) {
            return;
        }
        if (this.f364019v1 == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView3, "translationY", 0.0f, -textView3.getLayoutParams().height);
            this.f364019v1 = objectAnimatorOfFloat;
            if (objectAnimatorOfFloat != null) {
                objectAnimatorOfFloat.addListener(new n2(this));
            }
        }
        ObjectAnimator objectAnimator4 = this.f364019v1;
        if ((objectAnimator4 != null && objectAnimator4.isRunning()) || (objectAnimator = this.f364019v1) == null) {
            return;
        }
        objectAnimator.start();
    }

    public final void s() {
        b bVarA;
        View view = (View) ((oh5.n) this.f364000i).getValue();
        boolean z16 = true;
        if (view != null) {
            f fVar = this.f363997f;
            int i16 = fVar != null && (bVarA = ((x0) fVar).f364124y.a()) != null && bVarA.f363867c == 6 ? 0 : 8;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "updateNoticeGroup", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "updateNoticeGroup", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view2 = (View) ((oh5.n) this.f364000i).getValue();
        if (view2 != null && view2.getVisibility() == 8) {
            return;
        }
        f fVar2 = this.f363997f;
        rv1 rv1Var = fVar2 != null ? ((x0) fVar2).f364116q : null;
        if (rv1Var == null) {
            TextView textView = (TextView) ((oh5.n) this.f364002m).getValue();
            if (textView != null) {
                textView.setText(com.tencent.mm.sdk.platformtools.a3.f181964e.getString(R.string.nk3));
            }
            TextView textViewJ = j();
            if (textViewJ != null) {
                textViewJ.setText((CharSequence) null);
            }
            TextView textViewJ2 = j();
            if (textViewJ2 == null) {
                return;
            }
            textViewJ2.setVisibility(8);
            return;
        }
        String strR = j4.r(j4.f304079a, rv1Var.getInteger(0) * 1000, null, false, false, 14, null);
        String string = rv1Var.getString(3);
        if (string != null && string.length() > 0) {
            TextView textView2 = (TextView) ((oh5.n) this.f364002m).getValue();
            if (textView2 != null) {
                textView2.setText(rv1Var.getString(3));
            }
            TextView textViewJ3 = j();
            if (textViewJ3 != null) {
                textViewJ3.setText(strR);
            }
        } else {
            TextView textView3 = (TextView) ((oh5.n) this.f364002m).getValue();
            if (textView3 != null) {
                textView3.setText(strR);
            }
            TextView textViewJ4 = j();
            if (textViewJ4 != null) {
                LinkedList list = rv1Var.getList(21);
                textViewJ4.setText(list != null ? (String) ph5.n0.X(list) : null);
            }
        }
        TextView textViewJ5 = j();
        if (textViewJ5 == null) {
            return;
        }
        TextView textViewJ6 = j();
        CharSequence text = textViewJ6 != null ? textViewJ6.getText() : null;
        if (text != null && text.length() != 0) {
            z16 = false;
        }
        textViewJ5.setVisibility(z16 ? 8 : 0);
    }
}

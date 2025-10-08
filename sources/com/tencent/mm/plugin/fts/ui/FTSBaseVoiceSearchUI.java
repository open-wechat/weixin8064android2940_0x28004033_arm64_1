package com.tencent.mm.plugin.fts.ui;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.inputmethod.InputMethodManager;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.transvoice.ui.SoundWaveView;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.tools.j7;
import com.tencent.mm.ui.tools.w3;
import com.tencent.mm.ui.tools.z3;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.tavkit.component.TAVPlayer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import nt0.kc;
import tw4.d5;
import wq4.y46;

@tw4.a(19)
/* loaded from: classes9.dex */
public abstract class FTSBaseVoiceSearchUI extends MMSecDataActivity implements j7, t0, a0, w3 {

    /* renamed from: q1 */
    public static final /* synthetic */ int f129599q1 = 0;
    public View A;
    public View B;
    public View C;
    public int D;
    public int E;
    public gw0.d N;
    public h1 R;
    public h1 S;
    public boolean T;
    public com.tencent.mm.plugin.fts.ui.widget.u0 U;
    public ListView V;
    public c0 W;
    public boolean X;
    public boolean Y;
    public final ValueAnimator.AnimatorUpdateListener Z;

    /* renamed from: e */
    public boolean f129601e;

    /* renamed from: g */
    public z3 f129603g;

    /* renamed from: i */
    public View f129605i;

    /* renamed from: l1 */
    public boolean f129606l1;

    /* renamed from: m */
    public d5 f129607m;

    /* renamed from: n */
    public View f129608n;

    /* renamed from: o */
    public SoundWaveView f129609o;

    /* renamed from: p */
    public TextView f129610p;

    /* renamed from: p0 */
    public final e4 f129611p0;

    /* renamed from: p1 */
    public final q3 f129612p1;

    /* renamed from: q */
    public ViewGroup f129613q;

    /* renamed from: r */
    public ViewGroup f129614r;

    /* renamed from: s */
    public View f129615s;

    /* renamed from: t */
    public WeImageView f129616t;

    /* renamed from: u */
    public View f129617u;

    /* renamed from: v */
    public View f129618v;

    /* renamed from: w */
    public WeImageView f129619w;

    /* renamed from: x */
    public View f129620x;

    /* renamed from: x0 */
    public final boolean f129621x0;

    /* renamed from: y */
    public ViewGroup f129622y;

    /* renamed from: y0 */
    public String f129623y0;

    /* renamed from: z */
    public View f129624z;

    /* renamed from: f */
    public ObjectAnimator f129602f = null;

    /* renamed from: h */
    public int f129604h = 0;
    public final int F = lk.a(getContext(), 0);
    public final int G = lk.a(getContext(), 25);
    public boolean H = false;
    public final ValueAnimator I = ValueAnimator.ofInt(250, TAVPlayer.VIDEO_PLAYER_HEIGHT).setDuration(200L);

    /* renamed from: J */
    public final ValueAnimator f129600J = ValueAnimator.ofInt(40, 800).setDuration(200L);
    public final ValueAnimator K = ValueAnimator.ofInt(72, 0).setDuration(200L);
    public final ValueAnimator L = ValueAnimator.ofInt(22, 0).setDuration(200L);
    public final ValueAnimator M = ValueAnimator.ofInt(8, 0).setDuration(200L);
    public final q3 P = new y0(this);
    public String Q = "";

    public FTSBaseVoiceSearchUI() {
        h1 h1Var = h1.MODE_INIT;
        this.R = h1Var;
        this.S = h1Var;
        this.T = false;
        this.X = false;
        this.Y = false;
        this.Z = new d1(this);
        this.f129611p0 = new e4(new w0(this), true);
        this.f129621x0 = true;
        this.f129612p1 = new x0(this);
    }

    public static void L6(FTSBaseVoiceSearchUI fTSBaseVoiceSearchUI) {
        if (fTSBaseVoiceSearchUI.Q.length() > 0) {
            fTSBaseVoiceSearchUI.Q = fTSBaseVoiceSearchUI.Q.replaceAll("\u3002", " ").replaceAll("\\.", " ").replaceAll("\uff0c", " ").replaceAll(",", " ").trim();
        }
    }

    public static void M6(FTSBaseVoiceSearchUI fTSBaseVoiceSearchUI) {
        h1 h1Var = fTSBaseVoiceSearchUI.S;
        if (h1Var != fTSBaseVoiceSearchUI.R) {
            int iOrdinal = h1Var.ordinal();
            if (iOrdinal == 1) {
                fTSBaseVoiceSearchUI.S6();
            } else if (iOrdinal == 2) {
                fTSBaseVoiceSearchUI.U6();
            } else if (iOrdinal == 3) {
                fTSBaseVoiceSearchUI.T6();
            }
            int iOrdinal2 = fTSBaseVoiceSearchUI.R.ordinal();
            if (iOrdinal2 == 1) {
                View view = fTSBaseVoiceSearchUI.f129617u;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fts/ui/FTSBaseVoiceSearchUI", "activeNewVoice2txtCancel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/fts/ui/FTSBaseVoiceSearchUI", "activeNewVoice2txtCancel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                fTSBaseVoiceSearchUI.f129616t.r(fTSBaseVoiceSearchUI.getResources().getColor(R.color.f3), 0.9f);
                fTSBaseVoiceSearchUI.f129615s.setBackgroundDrawable(fTSBaseVoiceSearchUI.getResources().getDrawable(R.drawable.asz));
                fTSBaseVoiceSearchUI.f129615s.animate().scaleX(1.2f).scaleY(1.2f).setDuration(100L).start();
                fTSBaseVoiceSearchUI.f129610p.setVisibility(8);
                return;
            }
            if (iOrdinal2 == 2) {
                fTSBaseVoiceSearchUI.f129624z.animate().translationY(0.0f).alpha(1.0f).setDuration(100L).withEndAction(new u0(fTSBaseVoiceSearchUI)).start();
                fTSBaseVoiceSearchUI.A.animate().translationY(0.0f).alpha(1.0f).setDuration(100L).start();
                fTSBaseVoiceSearchUI.B.animate().translationY(0.0f).setDuration(100L).start();
                fTSBaseVoiceSearchUI.f129609o.setVisibility(0);
                ((RelativeLayout.LayoutParams) fTSBaseVoiceSearchUI.f129609o.getLayoutParams()).bottomMargin = 0;
                fTSBaseVoiceSearchUI.f129609o.requestLayout();
                fTSBaseVoiceSearchUI.f129610p.setVisibility(0);
                return;
            }
            if (iOrdinal2 != 3) {
                return;
            }
            View view2 = fTSBaseVoiceSearchUI.f129620x;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/fts/ui/FTSBaseVoiceSearchUI", "activeNewVoice2txtSearch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/fts/ui/FTSBaseVoiceSearchUI", "activeNewVoice2txtSearch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            fTSBaseVoiceSearchUI.f129619w.r(fTSBaseVoiceSearchUI.getResources().getColor(R.color.f3), 0.9f);
            fTSBaseVoiceSearchUI.f129618v.setBackgroundDrawable(fTSBaseVoiceSearchUI.getResources().getDrawable(R.drawable.asz));
            fTSBaseVoiceSearchUI.f129618v.animate().scaleX(1.2f).scaleY(1.2f).setDuration(150L).start();
            fTSBaseVoiceSearchUI.f129610p.setVisibility(8);
        }
    }

    private void O6(String str, int i16) {
        this.f129623y0 = str;
        if (x8.K0(str)) {
            g7();
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSBaseVoiceSearchUI", "[fts] doSearch: %s", str);
        q3 q3Var = this.f129612p1;
        q3Var.removeMessages(1);
        q3Var.sendEmptyMessageDelayed(1, i16);
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void I0() {
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void J1() {
        q3 q3Var = this.P;
        q3Var.removeMessages(1);
        q3Var.sendEmptyMessageDelayed(1, 0L);
        this.Q = "";
        this.W.m();
    }

    public abstract c0 N6(t0 t0Var);

    @Override // com.tencent.mm.ui.tools.j7
    public void O5() {
    }

    public void P4(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSBaseVoiceSearchUI", "[fts] onSearchChange %s", str);
        if (x8.K0(str)) {
            com.tencent.mm.ui.tools.v2 v2Var = this.U.f197215h;
            if (!(v2Var != null ? v2Var.a() : false)) {
                com.tencent.mm.ui.tools.v2 v2Var2 = this.U.f197215h;
                if (v2Var2 != null) {
                    v2Var2.c();
                }
                showVKB();
            }
            X6();
        }
        String strO = es2.n.o(str);
        if (!x8.K0(this.f129623y0) && this.f129623y0.equals(strO)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSBaseVoiceSearchUI", "Same query %s %s", this.f129623y0, strO);
            return;
        }
        boolean zCa = ((o10.w) ((q10.r) bv4.n0.c(q10.r.class))).Ca();
        boolean z16 = this.W instanceof f2;
        if (zCa && z16) {
            if (x8.K0(strO) && x8.K0(this.f129623y0)) {
                ((LinkedList) n2.f129818d).clear();
                n2.f129817c = null;
            } else if (!x8.K0(strO)) {
                y46 y46Var = new y46();
                y46Var.f414931d = strO;
                y46Var.f414932e = kc.c();
                ((LinkedList) n2.f129818d).add(y46Var);
            }
        }
        O6(strO, 300);
    }

    public void P6(String str, int i16) {
        O6(str, i16);
    }

    public void Q3(int i16, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSBaseVoiceSearchUI", "onEnd resultCount=%d | isFinished=%b", Integer.valueOf(i16), Boolean.valueOf(z16));
        if (z16) {
            Z6();
            if (i16 > 0) {
                Y6();
            } else {
                c7();
            }
        } else if (i16 > 0) {
            Y6();
            a7();
        } else {
            d7();
        }
        if (this.X) {
            this.X = false;
            this.V.setSelection(0);
        }
    }

    public List Q6() {
        return null;
    }

    public String R6() {
        String str = this.f129623y0;
        return str == null ? "" : str;
    }

    public final void S6() {
        View view = this.f129617u;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fts/ui/FTSBaseVoiceSearchUI", "inactiveNewVoice2txtCancel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/fts/ui/FTSBaseVoiceSearchUI", "inactiveNewVoice2txtCancel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f129616t.r(getResources().getColor(R.color.an), 1.0f);
        this.f129615s.setBackgroundDrawable(getResources().getDrawable(R.drawable.cvu));
        this.f129615s.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).withStartAction(new g1(this)).start();
    }

    public final void T6() {
        View view = this.f129620x;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fts/ui/FTSBaseVoiceSearchUI", "inactiveNewVoice2txtSearch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/fts/ui/FTSBaseVoiceSearchUI", "inactiveNewVoice2txtSearch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f129619w.r(getResources().getColor(R.color.an), 1.0f);
        this.f129618v.setBackgroundDrawable(getResources().getDrawable(R.drawable.cvu));
        this.f129618v.animate().scaleX(1.0f).scaleY(1.0f).setDuration(100L).withStartAction(new e1(this)).start();
    }

    public final void U6() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate = this.f129624z.animate();
        int i16 = this.F;
        viewPropertyAnimatorAnimate.translationY(i16).alpha(0.0f).setDuration(100L).withStartAction(new f1(this)).start();
        this.A.animate().translationY(i16).alpha(0.0f).setDuration(100L).start();
        this.B.animate().translationY(i16).setDuration(100L).start();
    }

    public void V6() {
    }

    public void W6() {
        if (this.T) {
            return;
        }
        this.T = true;
        d5 d5Var = this.f129607m;
        if (d5Var == null || !d5Var.isShowing()) {
            return;
        }
        h1 h1Var = h1.MODE_CANCEL;
        h1 h1Var2 = this.R;
        if (h1Var == h1Var2) {
            final i1 i1Var = i1.Cancel;
            ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.fts.ui.FTSBaseVoiceSearchUI$$b
                @Override // java.lang.Runnable
                public final void run() {
                    d5 d5Var2;
                    int i16 = FTSBaseVoiceSearchUI.f129599q1;
                    FTSBaseVoiceSearchUI fTSBaseVoiceSearchUI = this.f129626d;
                    fTSBaseVoiceSearchUI.getClass();
                    int iOrdinal = i1Var.ordinal();
                    if ((iOrdinal == 0 || iOrdinal == 5 || iOrdinal == 2 || iOrdinal == 3) && (d5Var2 = fTSBaseVoiceSearchUI.f129607m) != null && d5Var2 != null && d5Var2.isShowing()) {
                        fTSBaseVoiceSearchUI.f129607m.dismiss();
                    }
                }
            });
            gw0.d dVar = this.N;
            if (dVar != null) {
                dVar.cancel(true);
            }
            this.Q = "";
            com.tencent.mm.ui.tools.v2 v2Var = this.U.f197215h;
            if (v2Var != null) {
                v2Var.f(true);
                return;
            }
            return;
        }
        h1 h1Var3 = h1.MODE_TRANS;
        final i1 i1Var2 = i1.ReadyToSearch;
        if (h1Var3 == h1Var2) {
            ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.fts.ui.FTSBaseVoiceSearchUI$$b
                @Override // java.lang.Runnable
                public final void run() {
                    d5 d5Var2;
                    int i16 = FTSBaseVoiceSearchUI.f129599q1;
                    FTSBaseVoiceSearchUI fTSBaseVoiceSearchUI = this.f129626d;
                    fTSBaseVoiceSearchUI.getClass();
                    int iOrdinal = i1Var2.ordinal();
                    if ((iOrdinal == 0 || iOrdinal == 5 || iOrdinal == 2 || iOrdinal == 3) && (d5Var2 = fTSBaseVoiceSearchUI.f129607m) != null && d5Var2 != null && d5Var2.isShowing()) {
                        fTSBaseVoiceSearchUI.f129607m.dismiss();
                    }
                }
            });
        } else if (h1.MODE_SEARCH == h1Var2) {
            q3 q3Var = this.P;
            q3Var.removeMessages(1);
            q3Var.sendEmptyMessageDelayed(1, 0L);
            ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.fts.ui.FTSBaseVoiceSearchUI$$b
                @Override // java.lang.Runnable
                public final void run() {
                    d5 d5Var2;
                    int i16 = FTSBaseVoiceSearchUI.f129599q1;
                    FTSBaseVoiceSearchUI fTSBaseVoiceSearchUI = this.f129626d;
                    fTSBaseVoiceSearchUI.getClass();
                    int iOrdinal = i1Var2.ordinal();
                    if ((iOrdinal == 0 || iOrdinal == 5 || iOrdinal == 2 || iOrdinal == 3) && (d5Var2 = fTSBaseVoiceSearchUI.f129607m) != null && d5Var2 != null && d5Var2.isShowing()) {
                        fTSBaseVoiceSearchUI.f129607m.dismiss();
                    }
                }
            });
            O6(R6(), 0);
            h7();
        }
    }

    public void X6() {
        this.V.setVisibility(8);
    }

    public void Y6() {
        this.V.setVisibility(0);
    }

    public void Z6() {
    }

    public void a7() {
    }

    public void b7(int i16) {
        View view = this.f129605i;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fts/ui/FTSBaseVoiceSearchUI", "setFtsVoiceBtnsLayoutVisibile", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/fts/ui/FTSBaseVoiceSearchUI", "setFtsVoiceBtnsLayoutVisibile", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public void c7() {
        this.V.setVisibility(8);
    }

    public void d7() {
    }

    public abstract void e7(String str);

    /* JADX WARN: Removed duplicated region for block: B:27:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void f7() {
        /*
            r4 = this;
            r0 = 1
            r4.X = r0
            r4.d7()
            d05.z r1 = d05.z.f207384a
            d05.v r1 = r1.a(r4)
            java.lang.Class<ns2.g> r2 = ns2.g.class
            androidx.lifecycle.c1 r1 = r1.a(r2)
            java.lang.String r2 = "get(...)"
            kotlin.jvm.internal.o.f(r1, r2)
            ns2.g r1 = (ns2.g) r1
            boolean r2 = r1.O3()
            r3 = 0
            if (r2 == 0) goto L2e
            com.tencent.mm.plugin.fts.ui.widget.n r1 = r1.f314031e
            if (r1 == 0) goto L2a
            boolean r1 = r1.D
            if (r1 != r0) goto L2a
            r1 = r0
            goto L2b
        L2a:
            r1 = r3
        L2b:
            if (r1 == 0) goto L2e
            goto L2f
        L2e:
            r0 = r3
        L2f:
            com.tencent.mm.plugin.fts.ui.c0 r1 = r4.W
            java.lang.String r2 = r4.f129623y0
            boolean r3 = r4.Y
            r1.q(r2, r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.fts.ui.FTSBaseVoiceSearchUI.f7():void");
    }

    public void g7() {
        this.f129612p1.removeMessages(1);
        this.X = false;
        this.W.r();
        X6();
    }

    @Override // com.tencent.mm.plugin.fts.ui.t0
    public /* bridge */ /* synthetic */ Context getContext() {
        return super.getContext();
    }

    @Override // com.tencent.mm.plugin.fts.ui.t0
    public ListView getListView() {
        return this.V;
    }

    public boolean h5(String str) {
        hideVKB();
        com.tencent.mm.plugin.fts.ui.widget.u0 u0Var = this.U;
        if (u0Var == null) {
            return false;
        }
        u0Var.a();
        return false;
    }

    public void h7() {
    }

    @Override // com.tencent.mm.ui.tools.w3
    public void n2(int i16, boolean z16) {
        ObjectAnimator objectAnimator = this.f129602f;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            this.f129602f.cancel();
        }
        View view = this.f129605i;
        if (view == null) {
            return;
        }
        this.f129604h = i16;
        if (i16 > 0) {
            if (view.getTranslationY() != 0.0f) {
                view.setTranslationY(0.0f);
            }
            this.f129602f = ObjectAnimator.ofFloat(view, "translationY", 0.0f, -i16);
            if (x8.K0(this.U.g())) {
                b7(0);
            }
        } else {
            this.f129602f = ObjectAnimator.ofFloat(view, "translationY", view.getTranslationY(), 0.0f);
            b7(8);
        }
        this.f129602f.setDuration(200L);
        this.f129602f.setInterpolator(new r4.b());
        this.f129602f.addUpdateListener(new FTSBaseVoiceSearchUI$$c());
        this.f129602f.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0070  */
    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r11) {
        /*
            Method dump skipped, instructions count: 422
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.fts.ui.FTSBaseVoiceSearchUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, androidx.activity.ComponentActivity, android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        this.U.j(this, menu);
        if (!this.f129606l1) {
            this.U.c(true);
            this.f129606l1 = true;
            this.W.o();
        }
        return true;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        gw0.d dVar;
        this.f129612p1.removeMessages(1);
        this.W.g();
        z3 z3Var = this.f129603g;
        if (z3Var != null) {
            z3Var.d();
            this.f129603g.f197543b = null;
        }
        this.P.removeCallbacksAndMessages(null);
        if (this.f129601e && (dVar = this.N) != null) {
            dVar.cancel(true);
            this.N = null;
        }
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        z3 z3Var = this.f129603g;
        if (z3Var != null) {
            z3Var.d();
        }
        super.onPause();
        this.U.a();
        this.W.getClass();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        this.U.m(this, menu);
        return true;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        z3 z3Var = this.f129603g;
        if (z3Var != null) {
            z3Var.e();
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z16) {
        super.onWindowFocusChanged(z16);
        z3 z3Var = this.f129603g;
        if (z3Var == null || !z16) {
            return;
        }
        z3Var.e();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public View provideCustomActivityContentView() {
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(this).a(ns2.g.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        if (((ns2.g) c1VarA).O3()) {
            return LayoutInflater.from(this).inflate(R.layout.e7h, (ViewGroup) null);
        }
        return null;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.plugin.appbrand.widget.input.w4
    public void showVKB() {
        View currentFocus;
        int i16 = qy1.d.g().i("clicfg_oppo_android16_show_vkb_new_impl", 0, true, true);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSBaseVoiceSearchUI", "showVKB exptKey %s exptVal %s", "clicfg_oppo_android16_show_vkb_new_impl", Integer.valueOf(i16));
        if (i16 == 0) {
            super.showVKB();
            return;
        }
        InputMethodManager inputMethodManager = (InputMethodManager) getSystemService("input_method");
        if (inputMethodManager == null || (currentFocus = getCurrentFocus()) == null || currentFocus.getWindowToken() == null) {
            return;
        }
        inputMethodManager.showSoftInput(currentFocus, 2);
    }

    @Override // com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(ns2.g.class);
    }
}

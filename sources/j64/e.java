package j64;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.i2;
import com.tencent.mm.R;
import com.tencent.mm.plugin.textstatus.ui.LongTextView;
import com.tencent.mm.plugin.textstatus.ui.TextStatusCardFeedsActivity;
import com.tencent.mm.plugin.textstatus.ui.TextStatusProfileCardFeedActivity;
import com.tencent.mm.plugin.textstatus.ui.c2;
import com.tencent.mm.plugin.textstatus.ui.card.TextStatusCardFeedUIC;
import com.tencent.mm.plugin.textstatus.ui.e3;
import com.tencent.mm.plugin.textstatus.ui.t1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.CustomViewPager;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.vas.VASCommonFragment;
import d05.z;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;
import oh5.f0;
import ph5.n0;
import s44.l0;
import s44.o0;
import s44.s0;

/* loaded from: classes10.dex */
public final class e extends UIComponent implements s0 {

    /* renamed from: d */
    public final String f277659d;

    /* renamed from: e */
    public WeakReference f277660e;

    /* renamed from: f */
    public WeakReference f277661f;

    /* renamed from: g */
    public WeakReference f277662g;

    /* renamed from: h */
    public WeakReference f277663h;

    /* renamed from: i */
    public WeakReference f277664i;

    /* renamed from: m */
    public boolean f277665m;

    /* renamed from: n */
    public boolean f277666n;

    /* renamed from: o */
    public float f277667o;

    /* renamed from: p */
    public boolean f277668p;

    /* renamed from: q */
    public Boolean f277669q;

    /* renamed from: r */
    public l0 f277670r;

    /* renamed from: s */
    public WeakReference f277671s;

    /* renamed from: t */
    public final d f277672t;

    /* renamed from: u */
    public o0 f277673u;

    /* renamed from: v */
    public e64.o0 f277674v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f277659d = "MicroMsg.TextStatusBackPreviewUIC@" + activity.hashCode();
        this.f277672t = new d(this);
    }

    public final void B3(FragmentManager fragmentManager, ViewGroup viewGroup, String str, String scene, boolean z16) {
        o.g(fragmentManager, "fragmentManager");
        o.g(scene, "scene");
        String str2 = this.f277659d;
        if (viewGroup != null) {
            if (!(str == null || str.length() == 0)) {
                Context context = viewGroup.getContext();
                Activity activity = context instanceof Activity ? (Activity) context : null;
                this.f277663h = new WeakReference(activity != null ? (CustomViewPager) activity.findViewById(R.id.kod) : null);
                int i16 = TextStatusProfileCardFeedActivity.f163745u;
                Context context2 = viewGroup.getContext();
                o.f(context2, "getContext(...)");
                TextStatusCardFeedsActivity.f163540q.clear();
                Intent intent = new Intent(context2, (Class<?>) TextStatusProfileCardFeedActivity.class);
                intent.putExtra("KEY_USER_NAME", str);
                intent.putExtra("KEY_FROM_SCENE", scene);
                VASCommonFragment vASCommonFragmentA = j45.o0.a(TextStatusProfileCardFeedActivity.class, intent, false, false, false, VASCommonFragment.class, 28, null);
                vASCommonFragmentA.setMenuVisibility(false);
                int[] iArrA = s44.e.a(viewGroup.getContext());
                RelativeLayout relativeLayout = new RelativeLayout(viewGroup.getContext());
                relativeLayout.setId(R.id.s1e);
                viewGroup.addView(relativeLayout, 0, new ViewGroup.LayoutParams(iArrA[0], iArrA[1]));
                vASCommonFragmentA.V(new a(this));
                h0 h0Var = new h0();
                h0Var.f292782d = getActivity().findViewById(R.id.s1e);
                StringBuilder sb6 = new StringBuilder("addStatusFeedVASFragmentToRoot: find vasContainer=");
                sb6.append(h0Var.f292782d != null);
                m2.j(str2, sb6.toString(), null);
                Object obj = h0Var.f292782d;
                if (obj == null) {
                    viewGroup.post(new b(h0Var, this, fragmentManager, vASCommonFragmentA));
                } else {
                    G3(fragmentManager, (ViewGroup) obj, vASCommonFragmentA);
                }
                this.f277666n = z16;
                return;
            }
        }
        m2.j(str2, "addStatusFeedVASFragmentToRoot: failed", null);
    }

    public final boolean C3() {
        boolean zB = o.b(this.f277669q, Boolean.TRUE);
        String str = this.f277659d;
        if (zB) {
            m2.j(str, "checkShouldInterceptProfileLifeCycle: reset", null);
            this.f277669q = null;
            return true;
        }
        TextStatusCardFeedUIC textStatusCardFeedUICJ3 = J3();
        boolean z16 = textStatusCardFeedUICJ3 != null ? textStatusCardFeedUICJ3.f163845v : false;
        this.f277669q = Boolean.valueOf(z16);
        m2.j(str, "checkShouldSkipPauseResume: " + this.f277669q, null);
        return z16;
    }

    public final void D3() {
        m2.j(this.f277659d, "doOnPostClose: ", null);
        this.f277665m = false;
        TextStatusCardFeedUIC textStatusCardFeedUICJ3 = J3();
        if (textStatusCardFeedUICJ3 != null) {
            textStatusCardFeedUICJ3.K3(false);
            c2 c2VarI3 = I3();
            if (c2VarI3 != null) {
                c2VarI3.onPostClose();
            }
            textStatusCardFeedUICJ3.f163842s = true;
        }
    }

    public final void E3() {
        LongTextView longTextView;
        m2.j(this.f277659d, "doOnPostOpen: ", null);
        this.f277665m = true;
        l0 l0Var = this.f277670r;
        if (l0Var != null) {
            l0Var.E5(false);
        }
        TextStatusCardFeedUIC textStatusCardFeedUICJ3 = J3();
        if (textStatusCardFeedUICJ3 != null) {
            textStatusCardFeedUICJ3.f163844u = true;
            textStatusCardFeedUICJ3.f163842s = false;
            textStatusCardFeedUICJ3.f163843t = true;
            c2 c2VarI3 = I3();
            if (c2VarI3 != null) {
                c2VarI3.b();
                c2 c2VarI32 = I3();
                if (c2VarI32 != null) {
                    c2VarI32.onPostOpen(false);
                }
                c2VarI3.H();
            }
            if (this.f277668p) {
                this.f277668p = false;
                c2 c2VarI33 = I3();
                if (c2VarI33 == null || (longTextView = c2VarI33.f163931o) == null) {
                    return;
                }
                longTextView.b(true);
            }
        }
    }

    public final void F3() {
        m2.j(this.f277659d, "doOnPreClose: ", null);
        l0 l0Var = this.f277670r;
        if (l0Var != null) {
            l0Var.E5(true);
        }
        TextStatusCardFeedUIC textStatusCardFeedUICJ3 = J3();
        if (textStatusCardFeedUICJ3 != null) {
            textStatusCardFeedUICJ3.f163844u = false;
            textStatusCardFeedUICJ3.f163843t = false;
            Map map = textStatusCardFeedUICJ3.f163835i;
            if (true ^ ((LinkedHashMap) map).values().isEmpty()) {
                Object objU = n0.U(((LinkedHashMap) map).values());
                o.e(objU, "null cannot be cast to non-null type com.tencent.mm.plugin.textstatus.ui.StatusCardView");
                P3(((e3) objU).A);
            }
        }
        c2 c2VarI3 = I3();
        if (c2VarI3 != null) {
            c2VarI3.onPreClose();
        }
    }

    public final void G3(FragmentManager fragmentManager, ViewGroup viewGroup, VASCommonFragment vASCommonFragment) {
        Object objM311constructorimpl;
        String str = this.f277659d;
        if (viewGroup == null) {
            m2.e(str, "doReplaceFragmentTransaction: failed", null);
            return;
        }
        i2 i2VarBeginTransaction = fragmentManager.beginTransaction();
        o.f(i2VarBeginTransaction, "beginTransaction(...)");
        try {
            Result.Companion companion = Result.INSTANCE;
            i2VarBeginTransaction.k(R.id.s1e, vASCommonFragment, null);
            i2VarBeginTransaction.g();
            objM311constructorimpl = Result.m311constructorimpl(f0.f319900a);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        if (Result.m318isSuccessimpl(objM311constructorimpl)) {
            this.f277662g = new WeakReference(viewGroup);
        }
        m2.j(str, "doReplaceFragmentTransaction: err=" + Result.m314exceptionOrNullimpl(objM311constructorimpl) + ", enablePlayMediaOnProfileClosed=" + this.f277666n, null);
    }

    public final c2 I3() {
        TextStatusCardFeedUIC textStatusCardFeedUICJ3 = J3();
        s44.n0 n0VarC3 = textStatusCardFeedUICJ3 != null ? textStatusCardFeedUICJ3.C3() : null;
        if (n0VarC3 instanceof c2) {
            return (c2) n0VarC3;
        }
        return null;
    }

    public final TextStatusCardFeedUIC J3() {
        WeakReference weakReference = this.f277664i;
        Activity activity = weakReference != null ? (Activity) weakReference.get() : null;
        if (activity != null) {
            z zVar = z.f207384a;
            if (activity instanceof AppCompatActivity) {
                return (TextStatusCardFeedUIC) zVar.a((AppCompatActivity) activity).e(TextStatusCardFeedUIC.class);
            }
            throw new IllegalStateException("Check failed.".toString());
        }
        m2.e(this.f277659d, "getBackStatusCardFeedUIC: fail, " + this.f277664i + ", " + activity, null);
        return null;
    }

    public final void K3(int i16) {
        ViewGroup viewGroup;
        WeakReference weakReference = this.f277662g;
        if (weakReference == null || (viewGroup = (ViewGroup) weakReference.get()) == null || i16 <= 0 || this.f277665m) {
            return;
        }
        float f16 = -(i16 / 2.0f);
        viewGroup.setTranslationY(f16);
        this.f277667o = f16;
    }

    public final boolean L3() {
        WeakReference weakReference = this.f277662g;
        return (weakReference != null ? (ViewGroup) weakReference.get() : null) != null;
    }

    public final void M3(float f16, float f17, float f18) {
        WeakReference weakReference = this.f277671s;
        ImageView imageView = weakReference != null ? (ImageView) weakReference.get() : null;
        if (imageView != null) {
            imageView.setAlpha((1 - f16) * 0.3f);
        }
        WeakReference weakReference2 = this.f277662g;
        ViewGroup viewGroup = weakReference2 != null ? (ViewGroup) weakReference2.get() : null;
        if (viewGroup == null) {
            return;
        }
        if (f18 >= f17) {
            viewGroup.setTranslationY((1 - f16) * this.f277667o);
        } else {
            viewGroup.setTranslationY(f17 - f18);
        }
        TextStatusCardFeedUIC textStatusCardFeedUICJ3 = J3();
        s44.n0 n0VarC3 = textStatusCardFeedUICJ3 != null ? textStatusCardFeedUICJ3.C3() : null;
        if (n0VarC3 != null) {
            n0VarC3.i(f16, f17, f18);
        }
    }

    public final void N3() {
        WeakReference weakReference = this.f277662g;
        String str = this.f277659d;
        if (weakReference != null) {
            if ((weakReference != null ? (ViewGroup) weakReference.get() : null) != null) {
                WeakReference weakReference2 = this.f277662g;
                ViewGroup viewGroup = weakReference2 != null ? (ViewGroup) weakReference2.get() : null;
                ViewParent parent = viewGroup != null ? viewGroup.getParent() : null;
                ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                StringBuilder sb6 = new StringBuilder("removeStatusFeedVASFragmentInRoot: parent=");
                sb6.append(viewGroup2 != null);
                m2.j(str, sb6.toString(), null);
                if (viewGroup2 != null) {
                    viewGroup2.removeView(viewGroup);
                }
                this.f277662g = null;
                this.f277664i = null;
                this.f277671s = null;
                return;
            }
        }
        m2.j(str, "removeStatusFeedVASFragmentInRoot: skip", null);
    }

    public final void O3(boolean z16) {
        m2.j(this.f277659d, "setLauncherUIViewPagerCanSlide: " + z16, null);
        WeakReference weakReference = this.f277663h;
        CustomViewPager customViewPager = weakReference != null ? (CustomViewPager) weakReference.get() : null;
        if (customViewPager != null) {
            customViewPager.setCanSlide(z16);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void P3(b64.f r8) {
        /*
            r7 = this;
            if (r8 == 0) goto L8b
            java.lang.ref.WeakReference r0 = r7.f277671s
            if (r0 != 0) goto L16
            r0 = 2131310240(0x7f0936a0, float:1.8238786E38)
            android.view.View r0 = r7.findViewById(r0)
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            java.lang.ref.WeakReference r1 = new java.lang.ref.WeakReference
            r1.<init>(r0)
            r7.f277671s = r1
        L16:
            java.lang.ref.WeakReference r0 = r7.f277671s
            r1 = 0
            if (r0 == 0) goto L22
            java.lang.Object r0 = r0.get()
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            goto L23
        L22:
            r0 = r1
        L23:
            r2 = 0
            r3 = 1
            e64.o0 r4 = ja0.i0.x(r8, r2, r3, r1)
            s44.o0 r5 = r7.f277673u
            if (r5 != 0) goto L2e
            goto L3d
        L2e:
            e64.o0 r5 = r7.f277674v
            if (r5 == 0) goto L3a
            boolean r5 = com.tencent.mm.plugin.textstatus.ui.c.b(r5, r4)
            if (r5 != r3) goto L3a
            r5 = r3
            goto L3b
        L3a:
            r5 = r2
        L3b:
            if (r5 != 0) goto L3f
        L3d:
            r5 = r2
            goto L40
        L3f:
            r5 = r3
        L40:
            if (r5 != 0) goto L66
            s44.o0 r5 = r7.f277673u
            if (r5 == 0) goto L49
            r5.n()
        L49:
            r7.f277673u = r1
            r7.f277674v = r1
            h64.z0 r1 = h64.z0.f259495a
            java.lang.String r5 = f54.k.b(r4)
            s44.o0 r1 = r1.b(r5)
            r7.f277673u = r1
            if (r1 == 0) goto L64
            java.lang.String r5 = r8.field_StatusID
            e64.j0 r6 = f54.k.a(r4)
            r1.m(r5, r6)
        L64:
            r7.f277674v = r4
        L66:
            s44.o0 r1 = r7.f277673u
            java.lang.String r4 = r8.field_UserName
            if (r4 != 0) goto L6e
            java.lang.String r4 = ""
        L6e:
            boolean r1 = com.tencent.mm.plugin.textstatus.ui.c.a(r4, r1, r8)
            r1 = r1 ^ r3
            if (r1 != 0) goto L83
            boolean r8 = r8.J0()
            if (r8 == 0) goto L7c
            goto L83
        L7c:
            if (r0 != 0) goto L7f
            goto L8b
        L7f:
            r0.setVisibility(r2)
            goto L8b
        L83:
            if (r0 != 0) goto L86
            goto L8b
        L86:
            r8 = 8
            r0.setVisibility(r8)
        L8b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: j64.e.P3(b64.f):void");
    }

    @Override // s44.s0
    public void f3(String str) {
    }

    @Override // s44.s0
    public void o2(String str) {
        l0 l0Var;
        List listN = r44.f0.f341985a.H().n(str);
        StringBuilder sb6 = new StringBuilder("db event notify username=");
        sb6.append(str);
        sb6.append(", newDataSize=");
        sb6.append(listN.size());
        sb6.append(", ");
        WeakReference weakReference = this.f277664i;
        sb6.append(weakReference != null ? (Activity) weakReference.get() : null);
        String string = sb6.toString();
        String str2 = this.f277659d;
        m2.j(str2, string, null);
        if (listN.isEmpty()) {
            N3();
            l0 l0Var2 = this.f277670r;
            if (l0Var2 != null) {
                l0Var2.o1();
                return;
            }
            return;
        }
        if (this.f277664i == null && this.f277662g == null) {
            l0 l0Var3 = this.f277670r;
            if (l0Var3 != null) {
                l0Var3.S5();
            }
            l0 l0Var4 = this.f277670r;
            if (l0Var4 != null) {
                l0Var4.G2();
                return;
            }
            return;
        }
        TextStatusCardFeedUIC textStatusCardFeedUICJ3 = J3();
        if (textStatusCardFeedUICJ3 != null) {
            m2.j(str2, "getActivateMultiStatusCardView update data:" + listN, null);
            t1 t1VarB3 = textStatusCardFeedUICJ3.B3();
            if (!(t1VarB3 != null ? t1VarB3.k(listN) : false) || (l0Var = this.f277670r) == null) {
                return;
            }
            l0Var.G2();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        m2.j(this.f277659d, "onDestroy: ", null);
        this.f277664i = null;
        this.f277662g = null;
        this.f277671s = null;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        TextStatusCardFeedUIC textStatusCardFeedUICJ3 = J3();
        if (textStatusCardFeedUICJ3 != null) {
            textStatusCardFeedUICJ3.f163842s = false;
            t1 t1VarB3 = textStatusCardFeedUICJ3.B3();
            if (t1VarB3 != null) {
                t1VarB3.c(new c(textStatusCardFeedUICJ3, this));
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
        super.onStop();
    }
}

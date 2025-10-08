package t65;

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.events.CancelScanTranslationEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.base.MMViewPager;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.dialog.i1;
import dl.s1;
import nt0.s9;
import tw4.t4;

/* loaded from: classes3.dex */
public final class f0 extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public long f361839d;

    /* renamed from: e, reason: collision with root package name */
    public String f361840e;

    /* renamed from: f, reason: collision with root package name */
    public i1 f361841f;

    /* renamed from: g, reason: collision with root package name */
    public t4 f361842g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f361843h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f361844i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f361845m;

    /* renamed from: n, reason: collision with root package name */
    public ValueAnimator f361846n;

    /* renamed from: o, reason: collision with root package name */
    public x0 f361847o;

    /* renamed from: p, reason: collision with root package name */
    public ym3.c f361848p;

    /* renamed from: q, reason: collision with root package name */
    public long f361849q;

    /* renamed from: r, reason: collision with root package name */
    public x0 f361850r;

    /* renamed from: s, reason: collision with root package name */
    public final ym3.e f361851s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f361839d = -1L;
        this.f361840e = "";
        this.f361843h = oh5.h.a(new a0(activity));
        this.f361844i = oh5.h.a(new b0(activity));
        this.f361845m = oh5.h.a(new u(activity));
        x0 x0Var = x0.f361920d;
        this.f361847o = x0Var;
        this.f361850r = x0Var;
        this.f361851s = new v(activity, this);
    }

    public final void B3() {
        yx4.w wVar;
        x0 x0Var = this.f361847o;
        x0 x0Var2 = x0.f361921e;
        if (x0Var == x0Var2) {
            if (yo.p.f438033b != null && (wVar = yx4.b.f440280e) != null) {
                CancelScanTranslationEvent cancelScanTranslationEvent = new CancelScanTranslationEvent();
                s1 s1Var = cancelScanTranslationEvent.f51374g;
                s1Var.f214039a = 1;
                s1Var.f214040b = wVar.f440325a;
                cancelScanTranslationEvent.e();
                wVar.f440325a = 0;
            }
            this.f361847o = x0.f361920d;
            I3();
        }
        ym3.c cVar = this.f361848p;
        if (cVar == null || this.f361850r != x0Var2) {
            return;
        }
        ((qn3.l) cVar).b(this.f361849q);
        I3();
        this.f361849q = 0L;
        this.f361850r = x0.f361920d;
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        l lVar = (l) d05.z.f207384a.a(activity).a(l.class);
        lVar.f361874n = true;
        MMViewPager mMViewPager = lVar.f361868e;
        if (mMViewPager != null) {
            mMViewPager.setEnableGalleryScale(true);
            mMViewPager.setSingleMode(false);
        }
    }

    public final ImageView C3() {
        Object value = ((oh5.n) this.f361845m).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (ImageView) value;
    }

    public final ImageView D3() {
        Object value = ((oh5.n) this.f361843h).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (ImageView) value;
    }

    public final void E3(int i16) {
        Object value = ((oh5.n) this.f361844i).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((ImageView) value).setVisibility(i16);
        D3().setVisibility(i16);
        C3().setVisibility(i16);
    }

    public final void F3(long j16, String str) {
        boolean z16;
        this.f361839d = j16;
        this.f361840e = str;
        if (this.f361841f == null) {
            this.f361841f = new i1((Context) getActivity(), 0, true);
        }
        if (yo.p.f438033b != null) {
            m2.j("MicroMsg.ImageQueryComposeOp", "getShareAndSaveIsToShow: " + j16, null);
            i8 i8VarN = sn0.g0.U0.n(str, j16);
            if (i8VarN == null) {
                m2.e("MicroMsg.ImageQueryComposeOp", "getShareAndSaveIsToShow msgInfo is null", null);
                z16 = false;
            } else {
                boolean z17 = (s9.x(i8VarN) || s9.B(i8VarN)) ? false : true;
                m2.j("MicroMsg.ImageQueryComposeOp", "getShareAndSaveIsToShow: " + z17, null);
                z16 = z17;
            }
        } else {
            z16 = false;
        }
        i1 i1Var = this.f361841f;
        if (i1Var != null) {
            i1Var.f198461i = new c0(z16, this);
        }
        if (i1Var != null) {
            i1Var.f198463m = new d0(z16, this, j16, str);
        }
        t4 t4Var = this.f361842g;
        if (t4Var != null) {
            if (i1Var != null) {
                i1Var.f198469q = t4Var;
            }
            if (i1Var != null) {
                i1Var.f198475t = t4Var;
            }
        }
        if (i1Var != null) {
            i1Var.p(new e0(this));
        }
        i1 i1Var2 = this.f361841f;
        if (i1Var2 != null) {
            i1Var2.u();
        }
    }

    public final void G3() {
        E3(0);
        ValueAnimator valueAnimator = this.f361846n;
        if (valueAnimator != null) {
            valueAnimator.setRepeatMode(1);
        }
        ValueAnimator valueAnimator2 = this.f361846n;
        if (valueAnimator2 != null) {
            valueAnimator2.setRepeatCount(-1);
        }
        ValueAnimator valueAnimator3 = this.f361846n;
        if (valueAnimator3 != null) {
            valueAnimator3.start();
        }
    }

    public final void I3() {
        E3(8);
        ValueAnimator valueAnimator = this.f361846n;
        if (valueAnimator != null) {
            valueAnimator.setRepeatMode(1);
        }
        ValueAnimator valueAnimator2 = this.f361846n;
        if (valueAnimator2 != null) {
            valueAnimator2.setRepeatCount(0);
        }
        ValueAnimator valueAnimator3 = this.f361846n;
        if (valueAnimator3 != null) {
            valueAnimator3.end();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f361846n = valueAnimatorOfFloat;
        if (valueAnimatorOfFloat != null) {
            valueAnimatorOfFloat.setDuration(5000L);
        }
        ValueAnimator valueAnimator = this.f361846n;
        if (valueAnimator != null) {
            valueAnimator.addListener(new w(this));
        }
        int height = getActivity().getWindowManager().getDefaultDisplay().getHeight();
        ValueAnimator valueAnimator2 = this.f361846n;
        if (valueAnimator2 != null) {
            valueAnimator2.addUpdateListener(new x(this, height));
        }
        ViewGroup.LayoutParams layoutParams = C3().getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.bottomMargin += is4.a.b(getActivity(), yo.p.f438033b != null ? yx4.b.f440279d : 0);
        C3().setLayoutParams(layoutParams2);
        C3().setOnClickListener(new y(this));
        this.f361842g = new z(this);
        if (yo.p.f438033b != null) {
            yx4.w wVar = new yx4.w();
            yx4.b.f440280e = wVar;
            wVar.f440330f.alive();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        B3();
        if (yo.p.f438033b != null) {
            yx4.w wVar = yx4.b.f440280e;
            if (wVar != null) {
                wVar.f440330f.dead();
            }
            yx4.b.f440280e = null;
        }
    }
}

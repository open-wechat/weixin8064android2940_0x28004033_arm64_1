package n10;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.os.Bundle;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.d2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.k1;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.tools.w3;
import com.tencent.mm.ui.tools.z3;
import com.tencent.mm.ui.widget.MMEditText;
import e55.c1;
import vr.r1;

/* loaded from: classes3.dex */
public final class i0 extends ob3.a implements w3 {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f308116d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f308117e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f308118f;

    /* renamed from: g, reason: collision with root package name */
    public ChatFooterPanel f308119g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f308120h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f308121i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f308122m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f308123n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f308124o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f308125p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f308126q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f308127r;

    /* renamed from: s, reason: collision with root package name */
    public int f308128s;

    /* renamed from: t, reason: collision with root package name */
    public int f308129t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f308116d = oh5.h.a(q.f308141d);
        this.f308117e = oh5.h.a(new r(this));
        this.f308118f = oh5.h.a(new u(activity, this));
        this.f308122m = oh5.h.a(new i(activity));
        this.f308123n = oh5.h.a(new p(activity));
        this.f308124o = oh5.h.a(new x(activity));
        this.f308125p = oh5.h.a(new g0(this));
        this.f308126q = oh5.h.a(new h0(this));
        this.f308127r = oh5.h.a(new w(this));
    }

    public final void I3(int i16, di5.a aVar) {
        int measuredHeight;
        c1 c1Var = (c1) ((oh5.n) this.f308117e).getValue();
        if (c1Var != null) {
            if (c1Var.f218724f && c1Var.e().getParent() != null) {
                Activity activity = c1Var.f218719a;
                int iC = (((nk.b(activity).y - i16) - nk.c(activity)) - (nk.h(activity) * 2)) + is4.a.f(activity, R.dimen.f36550dv);
                m2.j("MicroMsg.FullScreenEditHelper", "showHeight:" + iC + ", height:" + i16 + ", screenHeight:" + nk.b(activity).y + ", navigation:" + nk.c(activity) + ", status:" + nk.h(activity), null);
                StringBuilder sb6 = new StringBuilder("updateFullScreenEdtLayoutHeight:");
                sb6.append(iC);
                sb6.append(", stack:");
                boolean z16 = x8.f182599a;
                sb6.append(new c4());
                m2.j("MicroMsg.FullScreenEditHelper", sb6.toString(), null);
                ViewGroup.LayoutParams layoutParams = c1Var.d().getLayoutParams();
                layoutParams.height = iC;
                c1Var.d().setLayoutParams(layoutParams);
            }
        }
        if (i16 == 0) {
            measuredHeight = 0;
        } else {
            int measuredHeight2 = i16 - L3().g().getMeasuredHeight();
            hl.b bVarL3 = L3();
            if (bVarL3.f262485h == null) {
                bVarL3.f262485h = (LinearLayout) bVarL3.f262478a.findViewById(R.id.sh8);
            }
            measuredHeight = measuredHeight2 - bVarL3.f262485h.getMeasuredHeight();
        }
        m2.j("MicroMsg.ForwardMsgPreviewKeyboardUIC", "changeBottomLayoutHeight " + i16 + " emptyLayoutHeight:" + measuredHeight, null);
        hl.b bVarL32 = L3();
        if (bVarL32.f262482e == null) {
            bVarL32.f262482e = (LinearLayout) bVarL32.f262478a.findViewById(R.id.dfl);
        }
        ViewGroup.LayoutParams layoutParams2 = bVarL32.f262482e.getLayoutParams();
        if (layoutParams2 != null) {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(layoutParams2.height, measuredHeight);
            valueAnimatorOfInt.addUpdateListener(new j(layoutParams2, this));
            int iG = d2.g(getActivity());
            hl.b bVarL33 = L3();
            if (bVarL33.f262485h == null) {
                bVarL33.f262485h = (LinearLayout) bVarL33.f262478a.findViewById(R.id.sh8);
            }
            valueAnimatorOfInt.setDuration((long) ((((iG - bVarL33.f262485h.getMeasuredHeight()) - L3().g().getMeasuredHeight()) / iG) * 175));
            valueAnimatorOfInt.start();
        }
        ViewGroup.LayoutParams layoutParams3 = L3().d().getLayoutParams();
        LinearLayout.LayoutParams layoutParams4 = layoutParams3 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams3 : null;
        if (layoutParams4 != null) {
            ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(layoutParams4.rightMargin, i16 == 0 ? ((Number) ((oh5.n) this.f308124o).getValue()).intValue() : !K3() ? ((Number) ((oh5.n) this.f308123n).getValue()).intValue() : 0);
            valueAnimatorOfInt2.addUpdateListener(new k(layoutParams4, this));
            valueAnimatorOfInt2.addListener(new l(valueAnimatorOfInt2, aVar));
            valueAnimatorOfInt2.setDuration(150L);
            valueAnimatorOfInt2.start();
        }
        if (K3()) {
            return;
        }
        int iIntValue = i16 != 0 ? ((Number) ((oh5.n) this.f308126q).getValue()).intValue() : 0;
        ViewGroup.LayoutParams layoutParams5 = L3().i().getLayoutParams();
        if (layoutParams5 != null) {
            ValueAnimator valueAnimatorOfInt3 = ValueAnimator.ofInt(layoutParams5.width, iIntValue);
            valueAnimatorOfInt3.addUpdateListener(new m(layoutParams5, this));
            valueAnimatorOfInt3.setDuration(150L);
            valueAnimatorOfInt3.start();
        }
    }

    public final void J3(int i16) {
        m2.j("MicroMsg.ForwardMsgPreviewKeyboardUIC", "changeInputMode from:" + this.f308129t + " to:" + i16, null);
        int i17 = this.f308129t;
        oh5.g gVar = this.f308122m;
        if (i17 != 0) {
            if (i17 != 1) {
                if (i17 == 2) {
                    if (i16 == 0) {
                        L3().e().clearFocus();
                        E3();
                        M3();
                        L3().f().setImageResource(R.raw.icons_outlined_emoji);
                        L3().e().clearFocus();
                        I3(0, null);
                    } else if (i16 == 1) {
                        L3().e().requestFocus();
                        M3();
                        N3();
                        L3().f().setImageResource(R.raw.icons_outlined_emoji);
                    }
                }
            } else if (i16 == 0) {
                L3().e().clearFocus();
                E3();
                M3();
                L3().f().setImageResource(R.raw.icons_outlined_emoji);
                I3(0, null);
            } else if (i16 != 1 && i16 == 2) {
                L3().e().requestFocus();
                E3();
                ChatFooterPanel chatFooterPanel = this.f308119g;
                if (chatFooterPanel != null) {
                    chatFooterPanel.i();
                }
                ChatFooterPanel chatFooterPanel2 = this.f308119g;
                if (chatFooterPanel2 != null) {
                    chatFooterPanel2.setVisibility(0);
                }
                L3().f().setImageResource(R.drawable.f38040o2);
                I3(d2.g(getActivity()) + ((Number) ((oh5.n) gVar).getValue()).intValue(), null);
            }
        } else if (i16 != 0) {
            if (i16 == 1) {
                L3().e().requestFocus();
                M3();
                N3();
                L3().f().setImageResource(R.raw.icons_outlined_emoji);
                int iG = d2.g(getActivity());
                int i18 = this.f308128s;
                if (i18 <= iG * 1.5f) {
                    iG = i18;
                }
                I3(iG + ((Number) ((oh5.n) gVar).getValue()).intValue(), new o(this));
            } else if (i16 == 2) {
                L3().e().requestFocus();
                E3();
                ChatFooterPanel chatFooterPanel3 = this.f308119g;
                if (chatFooterPanel3 != null) {
                    chatFooterPanel3.i();
                }
                ChatFooterPanel chatFooterPanel4 = this.f308119g;
                if (chatFooterPanel4 != null) {
                    chatFooterPanel4.setVisibility(0);
                }
                L3().f().setImageResource(R.drawable.f38040o2);
                I3(d2.g(getActivity()) + ((Number) ((oh5.n) gVar).getValue()).intValue(), new n(this));
            }
        }
        this.f308129t = i16;
    }

    public final boolean K3() {
        return ((Boolean) ((oh5.n) this.f308116d).getValue()).booleanValue();
    }

    public final hl.b L3() {
        return (hl.b) ((oh5.n) this.f308125p).getValue();
    }

    public final void M3() {
        ChatFooterPanel chatFooterPanel = this.f308119g;
        if (chatFooterPanel != null) {
            chatFooterPanel.h();
        }
        ChatFooterPanel chatFooterPanel2 = this.f308119g;
        if (chatFooterPanel2 != null) {
            chatFooterPanel2.postDelayed(new s(this), 250L);
        }
    }

    public void N3() {
        m2.j("MicroMsg.ForwardMsgPreviewKeyboardUIC", "showVKB", null);
        Object systemService = getContext().getSystemService("input_method");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).showSoftInput(L3().e(), 0);
    }

    public final void O3() {
        m2.j("MicroMsg.ForwardMsgPreviewKeyboardUIC", "startObserveKeyboard: keyboardHeightProviderStarted=" + this.f308120h, null);
        ((z3) ((oh5.n) this.f308118f).getValue()).e();
        this.f308120h = true;
    }

    @Override // com.tencent.mm.ui.tools.w3
    public void n2(int i16, boolean z16) {
        int iMax = i16 == 0 ? 0 : Math.max(d2.h(getActivity(), i16, 0), i16);
        this.f308128s = iMax;
        boolean z17 = iMax > 0;
        m2.j("MicroMsg.ForwardMsgPreviewKeyboardUIC", "onKeyboardHeightChanged() called with: height:" + i16 + " keyboardHeight:" + this.f308128s + ", isResized:" + z16 + " isKeyboardShow:" + z17 + " inputMode:" + this.f308129t, null);
        if (z17) {
            J3(1);
        } else if (this.f308129t != 2) {
            J3(0);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public boolean onClickDialogSpaceOnHalfScreenMode() {
        if (this.f308129t == 0) {
            return false;
        }
        J3(0);
        return true;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.r(getActivity(), new f0(this));
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        ((z3) ((oh5.n) this.f308118f).getValue()).f197543b = null;
        ChatFooterPanel chatFooterPanel = this.f308119g;
        if (chatFooterPanel != null) {
            chatFooterPanel.l();
        }
        ChatFooterPanel chatFooterPanel2 = this.f308119g;
        if (chatFooterPanel2 != null) {
            chatFooterPanel2.a();
        }
        ((a15.a) ((r1) bv4.n0.c(r1.class))).getClass();
        k1.b();
        l50.m mVar = (l50.m) ((vr.d2) bv4.n0.c(vr.d2.class));
        iw0.i iVar = mVar.f295824d;
        if (iVar != null) {
            MMEditText mMEditText = iVar.f273155b;
            if (mMEditText != null) {
                mMEditText.removeTextChangedListener(iVar.f273170q);
            }
            iVar.f273154a = null;
            iVar.f273166m = null;
            iVar.f273167n = null;
            iVar.f273155b = null;
            iVar.f273156c = null;
        }
        mVar.f295824d = null;
        jw0.j jVar = jw0.j.f284401a;
        jw0.j.f284402b.clear();
        jw0.j.f284403c.clear();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        m2.j("MicroMsg.ForwardMsgPreviewKeyboardUIC", "stopObserveKeyboard: keyboardHeightProviderStarted=" + this.f308120h, null);
        ((z3) ((oh5.n) this.f308118f).getValue()).d();
        this.f308120h = false;
        ChatFooterPanel chatFooterPanel = this.f308119g;
        if (chatFooterPanel != null) {
            chatFooterPanel.h();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        O3();
        ChatFooterPanel chatFooterPanel = this.f308119g;
        if (chatFooterPanel != null) {
            chatFooterPanel.i();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
        super.onStop();
        J3(0);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onWindowFocusChanged(boolean z16) {
        if (z16) {
            O3();
        }
    }
}

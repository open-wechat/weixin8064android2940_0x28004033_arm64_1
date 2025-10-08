package com.tencent.mm.ui.chatting.component;

import android.view.View;
import android.view.animation.AnimationUtils;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.TalkRoomPopupNav;
import java.util.ArrayList;
import java.util.Collections;

@ym.c(exportInterface = hx4.f1.class)
/* loaded from: classes3.dex */
public class nf extends a implements hx4.f1 {

    /* renamed from: e */
    public View f187844e;

    /* renamed from: f */
    public com.tencent.mm.ui.chatting.view.k0 f187845f;

    /* renamed from: g */
    public long f187846g = 0;

    /* renamed from: h */
    public String f187847h = "";

    /* renamed from: i */
    public long f187848i = 0;

    /* renamed from: m */
    public long f187849m = 0;

    /* renamed from: n */
    public Runnable f187850n;

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void C() {
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void a() {
        View viewC = this.f186947d.c(R.id.bm2);
        this.f187844e = viewC;
        if (viewC == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewC, arrayList.toArray(), "com/tencent/mm/ui/chatting/component/QuoteMsgTongueComponent", "onChattingInit", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewC.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewC, "com/tencent/mm/ui/chatting/component/QuoteMsgTongueComponent", "onChattingInit", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f187846g = 0L;
        this.f187847h = "";
        this.f187849m = 0L;
    }

    @Override // ym.d
    public void f0(View view, int i16, int i17, int i18, int i19) {
        long j16 = this.f187848i;
        if (j16 < i16 || j16 >= i16 + i17) {
            return;
        }
        i0();
    }

    @Override // ym.d
    public void g0(View view, int i16) {
        com.tencent.mm.ui.chatting.view.k0 k0Var;
        if (i16 == 1 && (k0Var = this.f187845f) != null && k0Var.isShowing()) {
            this.f187845f.dismiss();
        }
    }

    public void i0() {
        View view = this.f187844e;
        if (view == null) {
            return;
        }
        if (view.getVisibility() == 0) {
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, this.f187844e.getWidth(), 0.0f, 0.0f);
            translateAnimation.setDuration(300L);
            translateAnimation.setInterpolator(AnimationUtils.loadInterpolator(this.f186947d.g(), android.R.anim.accelerate_interpolator));
            this.f187844e.startAnimation(translateAnimation);
            this.f187849m = 0L;
            this.f187846g = 0L;
            this.f187848i = 0L;
            this.f187847h = "";
        }
        View view2 = this.f187844e;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/ui/chatting/component/QuoteMsgTongueComponent", "dismissMsgTongue", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/ui/chatting/component/QuoteMsgTongueComponent", "dismissMsgTongue", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public void j0(View view, View.OnClickListener onClickListener) {
        com.tencent.mm.ui.chatting.view.k0 k0Var = this.f187845f;
        if (k0Var != null) {
            k0Var.dismiss();
            this.f187845f = null;
        }
        this.f187845f = new com.tencent.mm.ui.chatting.view.k0(view.getContext());
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        try {
            com.tencent.mm.ui.chatting.view.k0 k0Var2 = this.f187845f;
            k0Var2.f190379g = iArr[0];
            k0Var2.f190380h = is4.a.b(view.getContext(), 2);
            this.f187845f.f190381i = is4.a.b(view.getContext(), 100);
            this.f187845f.a(view);
            this.f187845f.f190383k = onClickListener;
        } catch (Throwable unused) {
        }
    }

    public void k0(int i16) {
        TalkRoomPopupNav talkRoomPopupNav;
        View view = this.f187844e;
        if (view == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        if (i16 == -2) {
            if (((wi) ((hx4.x1) this.f186947d.f315255c.a(hx4.x1.class))).o0()) {
                return;
            }
            layoutParams.setMargins(0, 0, 0, this.f186947d.q().getDimensionPixelSize(R.dimen.hf) * 3);
        } else {
            if (i16 == 3) {
                layoutParams.setMargins(0, 0, 0, this.f186947d.q().getDimensionPixelSize(R.dimen.hf) * 3);
                return;
            }
            if (i16 == 0) {
                layoutParams.setMargins(0, 0, 0, this.f186947d.q().getDimensionPixelSize(R.dimen.hf) * 3);
                return;
            }
            if (i16 != 1) {
                return;
            }
            wi wiVar = (wi) ((hx4.x1) this.f186947d.f315255c.a(hx4.x1.class));
            int height = (!wiVar.o0() || (talkRoomPopupNav = wiVar.f188312f) == null) ? 0 : talkRoomPopupNav.getHeight();
            if (height < 0 || height <= 0) {
                height = 0;
            }
            layoutParams.setMargins(0, 0, 0, this.f186947d.q().getDimensionPixelSize(R.dimen.hf) + height);
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void w() {
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void x() {
        com.tencent.mm.ui.chatting.view.k0 k0Var = this.f187845f;
        if (k0Var != null) {
            k0Var.dismiss();
        }
    }
}

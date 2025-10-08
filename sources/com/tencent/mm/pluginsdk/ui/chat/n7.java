package com.tencent.mm.pluginsdk.ui.chat;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.LinearLayout;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.FullScreenSeqAutoCompleteStruct;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.pluginsdk.ui.SpeechInputLayout;
import com.tencent.mm.repairer.config.chatting.RepairerConfigVoiceInputNewGuide;
import com.tencent.mm.ui.chatting.ia;
import com.tencent.mm.ui.widget.SwipeBackLayout;
import com.tencent.mm.ui.widget.imageview.WeImageButton;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;

/* loaded from: classes3.dex */
public class n7 {
    public static int C;
    public String A;
    public final oh5.g B;

    /* renamed from: a */
    public boolean f180119a;

    /* renamed from: b */
    public final ChatFooter f180120b;

    /* renamed from: c */
    public final d55.g f180121c;

    /* renamed from: d */
    public ObjectAnimator f180122d;

    /* renamed from: e */
    public final View.OnLayoutChangeListener f180123e;

    /* renamed from: f */
    public final oh5.g f180124f;

    /* renamed from: g */
    public final d7 f180125g;

    /* renamed from: h */
    public final oh5.g f180126h;

    /* renamed from: i */
    public final oh5.g f180127i;

    /* renamed from: j */
    public final oh5.g f180128j;

    /* renamed from: k */
    public final oh5.g f180129k;

    /* renamed from: l */
    public final oh5.g f180130l;

    /* renamed from: m */
    public final oh5.g f180131m;

    /* renamed from: n */
    public final oh5.g f180132n;

    /* renamed from: o */
    public final oh5.g f180133o;

    /* renamed from: p */
    public int f180134p;

    /* renamed from: q */
    public final oh5.g f180135q;

    /* renamed from: r */
    public final oh5.g f180136r;

    /* renamed from: s */
    public final oh5.g f180137s;

    /* renamed from: t */
    public final oh5.g f180138t;

    /* renamed from: u */
    public final oh5.g f180139u;

    /* renamed from: v */
    public final oh5.g f180140v;

    /* renamed from: w */
    public final oh5.g f180141w;

    /* renamed from: x */
    public final oh5.g f180142x;

    /* renamed from: y */
    public final oh5.g f180143y;

    /* renamed from: z */
    public final oh5.g f180144z;

    static {
        new w5(null);
        C = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).ya(iw1.d0.clicfg_chatting_full_screen_edt_and, v55.y.RepairerConfig_Global_FullScreenEdt_Int, 1);
    }

    public n7(ChatFooter mChatFooter, d55.g mOriEdt) {
        kotlin.jvm.internal.o.g(mChatFooter, "mChatFooter");
        kotlin.jvm.internal.o.g(mOriEdt, "mOriEdt");
        this.f180120b = mChatFooter;
        this.f180121c = mOriEdt;
        z6 z6Var = new z6(this);
        r6 r6Var = new r6(this);
        this.f180123e = r6Var;
        mOriEdt.addOnLayoutChangeListener(r6Var);
        LinkedList linkedList = (LinkedList) mChatFooter.f179766u1;
        if (!linkedList.contains(z6Var)) {
            linkedList.add(z6Var);
        }
        this.f180124f = oh5.h.a(new v6(this));
        this.f180125g = new d7(this);
        this.f180126h = oh5.h.a(new h7(this));
        this.f180127i = oh5.h.a(new e7(this));
        this.f180128j = oh5.h.a(new y6(this));
        this.f180129k = oh5.h.a(new u6(this));
        this.f180130l = oh5.h.a(new l6(this));
        this.f180131m = oh5.h.a(new x5(this));
        this.f180132n = oh5.h.a(new m6(this));
        oh5.h.a(new b7(this));
        this.f180133o = oh5.h.a(new c7(this));
        this.f180135q = oh5.h.a(new o6(this));
        this.f180136r = oh5.h.a(new p6(this));
        this.f180137s = oh5.h.a(new f6(this));
        this.f180138t = oh5.h.a(new i6(this));
        this.f180139u = oh5.h.a(new j6(this));
        this.f180140v = oh5.h.a(new j7(this));
        this.f180141w = oh5.h.a(new m7(this));
        this.f180142x = oh5.h.a(new l7(this));
        this.f180143y = oh5.h.a(new g7(this));
        this.f180144z = oh5.h.a(new q6(this));
        this.A = "";
        this.B = oh5.h.a(new x6(this));
    }

    public final void a() {
        d55.g gVar = this.f180121c;
        gVar.getSelectHelper().a();
        Object value = ((oh5.n) this.f180133o).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        View view = (View) value;
        int i16 = this.f180134p;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/chat/FullScreenEditHelper", "animClose", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/pluginsdk/ui/chat/FullScreenEditHelper", "animClose", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        Object value2 = ((oh5.n) this.f180135q).getValue();
        kotlin.jvm.internal.o.f(value2, "getValue(...)");
        Object tag = ((LinearLayout) value2).getTag(R.id.bkw);
        kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type android.view.View");
        View view2 = (View) tag;
        int[] iArr = new int[2];
        view2.getLocationOnScreen(iArr);
        int measuredWidth = view2.getMeasuredWidth();
        int measuredHeight = view2.getMeasuredHeight();
        ViewGroup.LayoutParams layoutParams = g().getLayoutParams();
        layoutParams.width = measuredWidth;
        g().setLayoutParams(layoutParams);
        int[] iArr2 = new int[2];
        gVar.k().getLocationOnScreen(iArr2);
        float translationY = iArr2[1] - h().getTranslationY();
        ChatFooter chatFooter = this.f180120b;
        chatFooter.k1();
        int left = g().getLeft();
        int top = g().getTop();
        int i17 = top + measuredHeight;
        int i18 = iArr[0] - iArr2[0];
        float f16 = iArr[1] - translationY;
        int iIntValue = ((Number) ((oh5.n) this.f180144z).getValue()).intValue();
        int iH = is4.a.h(f(), R.dimen.c9);
        ViewPropertyAnimator viewPropertyAnimatorTranslationY = h().animate().translationX(i18).translationY(f16);
        viewPropertyAnimatorTranslationY.setInterpolator(lw4.h.f301234a.a());
        viewPropertyAnimatorTranslationY.setDuration(300L);
        viewPropertyAnimatorTranslationY.start();
        viewPropertyAnimatorTranslationY.setUpdateListener(new z5(this, left, top, measuredWidth + left, i17, iH, iIntValue, 0.5f, 0.0f));
        viewPropertyAnimatorTranslationY.setListener(new a6(this, viewPropertyAnimatorTranslationY));
        zp4.a.f446791a.a(3, chatFooter.getChattingContext() != null ? e() : null);
    }

    public void b(boolean z16) {
        SwipeBackLayout swipeBackLayout = e().f315264l.getSwipeBackLayout();
        if (swipeBackLayout != null) {
            swipeBackLayout.setEnableGesture(z16);
        }
    }

    public final WeImageButton c() {
        Object value = ((oh5.n) this.f180138t).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (WeImageButton) value;
    }

    public View d() {
        Object value = ((oh5.n) this.f180130l).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    public nx4.c e() {
        nx4.c cVarA = this.f180120b.getChattingContext().a();
        kotlin.jvm.internal.o.f(cVarA, "getChattingContext(...)");
        return cVarA;
    }

    public Activity f() {
        return e().g();
    }

    public final LinearLayout g() {
        Object value = ((oh5.n) this.f180136r).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (LinearLayout) value;
    }

    public final View h() {
        Object value = ((oh5.n) this.f180129k).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    public View i() {
        Object value = ((oh5.n) this.f180124f).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    public final w9 j() {
        return (w9) ((oh5.n) this.B).getValue();
    }

    public final WeImageButton k() {
        Object value = ((oh5.n) this.f180140v).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (WeImageButton) value;
    }

    public final void l(int i16) {
        int i17;
        ChatFooter chatFooter = this.f180120b;
        if (!(chatFooter.getChattingContext() == null || chatFooter.getChattingContext().a() == null) || chatFooter.getFullScreenEditEnable()) {
            if (o() && n()) {
                return;
            }
            View viewD = d();
            if (o() && i16 > 2 && chatFooter.M1) {
                if (d().getVisibility() != 0) {
                    zp4.a.f446791a.a(1, chatFooter.getChattingContext() != null ? e() : null);
                }
                i17 = 0;
            } else {
                i17 = 8;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i17));
            Collections.reverse(arrayList);
            ie0.a.d(viewD, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/chat/FullScreenEditHelper", "handleLineCountChange", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewD.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewD, "com/tencent/mm/pluginsdk/ui/chat/FullScreenEditHelper", "handleLineCountChange", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public final void m() {
        Object value = ((oh5.n) this.f180142x).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        View view = (View) value;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/chat/FullScreenEditHelper", "hideVoiceInputRecording", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/pluginsdk/ui/chat/FullScreenEditHelper", "hideVoiceInputRecording", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        k().setVisibility(0);
        ObjectAnimator objectAnimator = this.f180122d;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    public final boolean n() {
        return o() && this.f180119a && i().getParent() != null;
    }

    public final boolean o() {
        if (C < 1) {
            return false;
        }
        ChatFooter chatFooter = this.f180120b;
        return (chatFooter.getChattingContext() != null && chatFooter.getChattingContext().a() != null) || chatFooter.getFullScreenEditEnable();
    }

    public final void p() {
        ia iaVarL;
        ChatFooter chatFooter = this.f180120b;
        chatFooter.g0();
        ChatFooterPanel chatFooterPanel = chatFooter.getChatFooterPanel();
        if (chatFooterPanel != null) {
            chatFooterPanel.setVisibleChangeListener(this.f180125g);
        }
        oh5.g gVar = this.f180133o;
        Object value = ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        this.f180134p = ((View) value).getVisibility();
        Object value2 = ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(value2, "getValue(...)");
        View view = (View) value2;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/chat/FullScreenEditHelper", "openFullScreenEdt", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/pluginsdk/ui/chat/FullScreenEditHelper", "openFullScreenEdt", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        Object value3 = ((oh5.n) this.f180143y).getValue();
        kotlin.jvm.internal.o.f(value3, "getValue(...)");
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder((View) value3, PropertyValuesHolder.ofFloat("scaleX", 1.0f, 1.1f, 1.0f), PropertyValuesHolder.ofFloat("scaleY", 1.0f, 1.1f, 1.0f));
        objectAnimatorOfPropertyValuesHolder.setDuration(1000L);
        objectAnimatorOfPropertyValuesHolder.setRepeatCount(-1);
        objectAnimatorOfPropertyValuesHolder.setRepeatMode(2);
        objectAnimatorOfPropertyValuesHolder.setInterpolator(new AccelerateDecelerateInterpolator());
        this.f180122d = objectAnimatorOfPropertyValuesHolder;
        if (chatFooter.getChattingContext() != null) {
            SpeechInputLayout speechInputLayoutM0 = ((com.tencent.mm.ui.chatting.component.y6) ((hx4.c0) e().f315255c.a(hx4.c0.class))).m0();
            if ((speechInputLayoutM0 != null ? speechInputLayoutM0.getCurV2TStatus() : 0) >= 2) {
                s();
            } else {
                m();
            }
            int iC = qy1.d.g().c(new RepairerConfigVoiceInputNewGuide());
            oh5.g gVar2 = this.f180141w;
            if (iC == 1 || qy1.d.g().c(new RepairerConfigVoiceInputNewGuide()) == 4) {
                k().setImageResource(R.raw.voice_input_circle_regular);
                Object value4 = ((oh5.n) gVar2).getValue();
                kotlin.jvm.internal.o.f(value4, "getValue(...)");
                ((WeImageView) value4).setImageResource(R.raw.voice_input_filled);
            } else {
                k().setImageResource(R.raw.mike_circle_regular);
                Object value5 = ((oh5.n) gVar2).getValue();
                kotlin.jvm.internal.o.f(value5, "getValue(...)");
                ((WeImageView) value5).setImageResource(R.raw.mike_on_filled);
            }
        } else {
            k().setVisibility(8);
        }
        j4 chattingContext = chatFooter.getChattingContext();
        nx4.c cVarA = chattingContext != null ? chattingContext.a() : null;
        if (cVarA != null && (iaVarL = cVarA.l()) != null) {
            iaVarL.K3(i());
        }
        ViewParent parent = i().getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null && viewGroup.indexOfChild(i()) != viewGroup.getChildCount() - 1) {
            viewGroup.removeView(i());
            viewGroup.addView(i());
        }
        d55.g gVar3 = this.f180121c;
        View viewK = gVar3.k();
        kotlin.jvm.internal.o.f(viewK, "wrapView(...)");
        int[] iArr = new int[2];
        viewK.getLocationOnScreen(iArr);
        v5 v5Var = new v5(viewK.getMeasuredWidth(), viewK.getMeasuredHeight(), iArr);
        this.f180119a = true;
        View viewI = i();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(4);
        Collections.reverse(arrayList2);
        ie0.a.d(viewI, arrayList2.toArray(), "com/tencent/mm/pluginsdk/ui/chat/FullScreenEditHelper", "openFullScreenEdt", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewI.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewI, "com/tencent/mm/pluginsdk/ui/chat/FullScreenEditHelper", "openFullScreenEdt", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        c().setVisibility(4);
        Object value6 = ((oh5.n) this.f180139u).getValue();
        kotlin.jvm.internal.o.f(value6, "getValue(...)");
        View view2 = (View) value6;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/pluginsdk/ui/chat/FullScreenEditHelper", "openFullScreenEdt", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/pluginsdk/ui/chat/FullScreenEditHelper", "openFullScreenEdt", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ViewGroup.LayoutParams layoutParams = g().getLayoutParams();
        layoutParams.width = -1;
        g().setLayoutParams(layoutParams);
        r(g());
        gVar3.setMaxHeight(Integer.MAX_VALUE);
        u();
        com.tencent.mm.sdk.platformtools.m2.j("ChatFooterKt", "openFullScreenEdt() called: %s", h().getLayoutParams().toString());
        Object value7 = ((oh5.n) this.f180137s).getValue();
        kotlin.jvm.internal.o.f(value7, "getValue(...)");
        v();
        w();
        gVar3.getSizeAnimController().a(false);
        gVar3.k().post(new a7(this, v5Var));
        b(false);
        chatFooter.getSeqAutoCompleteHelper().f180040b = false;
        String strX = com.tencent.mm.sdk.platformtools.x8.X(16);
        kotlin.jvm.internal.o.f(strX, "getRandomString(...)");
        this.A = strX;
        j().e(true);
        FullScreenSeqAutoCompleteStruct fullScreenSeqAutoCompleteStruct = new FullScreenSeqAutoCompleteStruct();
        fullScreenSeqAutoCompleteStruct.f55431d = 1;
        fullScreenSeqAutoCompleteStruct.f55432e = fullScreenSeqAutoCompleteStruct.b("CompleteSeq", "", true);
        fullScreenSeqAutoCompleteStruct.f55433f = 0;
        String strN = fullScreenSeqAutoCompleteStruct.n();
        kotlin.jvm.internal.o.f(strN, "toShowString(...)");
        com.tencent.mm.sdk.platformtools.m2.j("SAInputReporter", "report%s %s", 27027, wk5.i0.r(strN, APLogFileUtil.SEPARATOR_LINE, " ", false));
        fullScreenSeqAutoCompleteStruct.k();
    }

    public final String q(int[] iArr) {
        kotlin.jvm.internal.o.g(iArr, "<this>");
        return "0:" + iArr[0] + " 1:" + iArr[1];
    }

    public final void r(ViewGroup viewGroup) {
        d55.g gVar = this.f180121c;
        int selectionStart = gVar.getSelectionStart();
        ViewParent viewParentG = gVar.g();
        ViewGroup viewGroup2 = viewParentG instanceof ViewGroup ? (ViewGroup) viewParentG : null;
        if (viewGroup2 != null) {
            gVar.getSelectHelper().M = true;
            int iIndexOfChild = viewGroup2.indexOfChild(gVar.k());
            ViewGroup.LayoutParams layoutParams = gVar.k().getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams((LinearLayout.LayoutParams) layoutParams);
            layoutParams2.width = gVar.k().getMeasuredWidth();
            layoutParams2.height = gVar.k().getMeasuredHeight();
            View view = new View(f());
            viewGroup2.addView(view, iIndexOfChild, layoutParams2);
            viewGroup2.setTag(R.id.bkw, view);
            viewGroup2.setTag(R.id.bkx, Integer.valueOf(iIndexOfChild));
            viewGroup2.removeView(gVar.k());
            gVar.getSelectHelper().M = false;
        }
        Object tag = viewGroup.getTag(R.id.bkx);
        Integer num = tag instanceof Integer ? (Integer) tag : null;
        viewGroup.addView(gVar.k(), num != null ? num.intValue() : -1);
        Object tag2 = viewGroup.getTag(R.id.bkw);
        View view2 = tag2 instanceof View ? (View) tag2 : null;
        if (view2 != null) {
            viewGroup.removeView(view2);
        }
        gVar.j();
        gVar.setSelection(selectionStart);
    }

    public final void s() {
        Object value = ((oh5.n) this.f180142x).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        View view = (View) value;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/chat/FullScreenEditHelper", "showVoiceInputRecording", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/pluginsdk/ui/chat/FullScreenEditHelper", "showVoiceInputRecording", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        k().setVisibility(8);
        ObjectAnimator objectAnimator = this.f180122d;
        if (objectAnimator != null) {
            objectAnimator.start();
        }
    }

    public final void t() {
        ChatFooter chatFooter = this.f180120b;
        if (chatFooter.getConfigEnableEnterButtonSend()) {
            chatFooter.f1();
            boolean z16 = chatFooter.f179798z2;
            if (!z16 && chatFooter.I1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "jacks chatting footer disable enter button send", null);
                chatFooter.I1 = false;
                chatFooter.f179719m.setImeOptions(0);
                d55.g gVar = chatFooter.f179719m;
                gVar.setInputType(gVar.getInputType() | 64);
            } else if (z16 && !chatFooter.I1) {
                chatFooter.Z();
            }
            chatFooter.getChatFooterPanel().setShowSend(chatFooter.f179798z2);
            chatFooter.getChatFooterPanel().i();
        }
    }

    public final void u() {
        int[] iArr = new int[2];
        Object value = ((oh5.n) this.f180131m).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((View) value).getLocationOnScreen(iArr);
        int[] iArr2 = new int[2];
        Object value2 = ((oh5.n) this.f180132n).getValue();
        kotlin.jvm.internal.o.f(value2, "getValue(...)");
        ((View) value2).getLocationOnScreen(iArr2);
        int i16 = iArr2[1] - iArr[1];
        q(iArr);
        q(iArr2);
        StringBuilder sb6 = new StringBuilder("updateFullScreenEdtLayoutHeight:");
        sb6.append(i16);
        sb6.append(", stack:");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        sb6.append(new com.tencent.mm.sdk.platformtools.c4());
        com.tencent.mm.sdk.platformtools.m2.j("ChatFooterKt", sb6.toString(), null);
        ViewGroup.LayoutParams layoutParams = h().getLayoutParams();
        layoutParams.height = i16;
        h().setLayoutParams(layoutParams);
    }

    public final void v() {
        if (this.f180120b.getPanelType() == 2) {
            c().setImageResource(R.drawable.o2);
            c().setContentDescription(f().getResources().getString(R.string.aze));
        } else {
            c().setImageResource(R.raw.icons_outlined_emoji);
            c().setContentDescription(f().getResources().getString(R.string.azc));
        }
        c().setIconColor(f().getResources().getColor(R.color.FG_0));
    }

    public final void w() {
        ChatFooter chatFooter = this.f180120b;
        if (chatFooter.getPanelType() == 2) {
            ChatFooterPanel chatFooterPanel = chatFooter.getChatFooterPanel();
            if (chatFooterPanel != null) {
                chatFooterPanel.n();
            }
            ChatFooterPanel chatFooterPanel2 = chatFooter.getChatFooterPanel();
            if (chatFooterPanel2 != null) {
                chatFooterPanel2.f(true);
            }
            chatFooter.j1();
        }
    }
}

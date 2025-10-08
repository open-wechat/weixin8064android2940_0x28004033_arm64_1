package com.tencent.mm.ui.chatting.component;

import android.app.Activity;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.pluginsdk.ui.SpeechInputLayout;
import com.tencent.mm.pluginsdk.ui.chat.ChatFooter;
import com.tencent.mm.repairer.config.chatting.RepairerConfigVoiceInput;
import com.tencent.mm.repairer.config.chatting.RepairerConfigVoiceInputNewGuide;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;
import java.util.Collections;

@ym.c(exportInterface = hx4.c0.class)
/* loaded from: classes3.dex */
public final class y6 extends a implements ym.e, hx4.c0 {

    /* renamed from: i, reason: collision with root package name */
    public iw0.i f188365i;

    /* renamed from: m, reason: collision with root package name */
    public int f188366m;

    /* renamed from: n, reason: collision with root package name */
    public int f188367n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f188368o;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f188361e = oh5.h.a(w6.f188291d);

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f188362f = oh5.h.a(new x6(this));

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f188363g = oh5.h.a(new t6(this));

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f188364h = oh5.h.a(new s6(this));

    /* renamed from: p, reason: collision with root package name */
    public boolean f188369p = true;

    public static final View i0(y6 y6Var) {
        ChatFooter chatFooterJ0 = y6Var.j0();
        if (chatFooterJ0 != null) {
            return chatFooterJ0.getV2TBtnLayout();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0058  */
    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void C() {
        /*
            r4 = this;
            com.tencent.mm.pluginsdk.ui.chat.ChatFooter r0 = r4.j0()
            java.util.Objects.toString(r0)
            iw0.i r0 = r4.f188365i
            if (r0 != 0) goto Le
            r4.o0()
        Le:
            boolean r0 = r4.u0()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L28
            qy1.d r0 = qy1.d.g()
            com.tencent.mm.repairer.config.chatting.RepairerConfigVoiceInputNewGuide r3 = new com.tencent.mm.repairer.config.chatting.RepairerConfigVoiceInputNewGuide
            r3.<init>()
            int r0 = r0.c(r3)
            r3 = 2
            if (r0 < r3) goto L28
            r0 = r1
            goto L29
        L28:
            r0 = r2
        L29:
            if (r0 == 0) goto L5b
            com.tencent.mm.pluginsdk.ui.SpeechInputLayout r0 = r4.m0()
            if (r0 == 0) goto L34
            r0.d(r1)
        L34:
            boolean r0 = r4.p0()
            if (r0 == 0) goto L58
            com.tencent.mm.pluginsdk.ui.chat.ChatFooter r0 = r4.j0()
            if (r0 == 0) goto L45
            java.lang.String r0 = r0.getLastText()
            goto L46
        L45:
            r0 = 0
        L46:
            if (r0 == 0) goto L51
            boolean r0 = wk5.n0.K(r0)
            if (r0 == 0) goto L4f
            goto L51
        L4f:
            r0 = r2
            goto L52
        L51:
            r0 = r1
        L52:
            if (r0 == 0) goto L58
            r4.q0(r1)
            goto L5b
        L58:
            r4.q0(r2)
        L5b:
            com.tencent.mm.pluginsdk.ui.SpeechInputLayout r0 = r4.m0()
            if (r0 == 0) goto L64
            r0.b()
        L64:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.component.y6.C():void");
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void G() {
        SpeechInputLayout speechInputLayoutM0;
        jw0.j.f284401a.c();
        if (!(u0() && qy1.d.g().c(new RepairerConfigVoiceInputNewGuide()) >= 2) && (speechInputLayoutM0 = m0()) != null) {
            speechInputLayoutM0.d(0);
        }
        if (!p0()) {
            q0(false);
        }
        this.f188368o = false;
        iw0.i iVar = this.f188365i;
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
        this.f188365i = null;
    }

    public final ChatFooter j0() {
        return ((n8) ((hx4.k0) this.f186947d.f315255c.a(hx4.k0.class))).f187816e;
    }

    public final TextView k0() {
        return (TextView) ((oh5.n) this.f188363g).getValue();
    }

    public final com.tencent.mm.sdk.platformtools.r4 l0() {
        return (com.tencent.mm.sdk.platformtools.r4) ((oh5.n) this.f188361e).getValue();
    }

    public final SpeechInputLayout m0() {
        return (SpeechInputLayout) ((oh5.n) this.f188362f).getValue();
    }

    public final d55.g n0() {
        d55.g toSendEt;
        ChatFooter chatFooterJ0 = j0();
        if (chatFooterJ0 == null || (toSendEt = chatFooterJ0.getToSendEt()) == null) {
            return null;
        }
        return toSendEt.getRealEditText();
    }

    public final void o0() {
        iw0.i iVar;
        d55.g gVarN0 = n0();
        if ((gVarN0 instanceof MMEditText ? (MMEditText) gVarN0 : null) == null || m0() == null) {
            return;
        }
        if (this.f188365i == null) {
            this.f188365i = new iw0.i();
        }
        iw0.i iVar2 = this.f188365i;
        if (iVar2 != null) {
            Activity activityG = this.f186947d.g();
            kotlin.jvm.internal.o.f(activityG, "getContext(...)");
            d55.g gVarN02 = n0();
            iVar2.c(activityG, 15, gVarN02 instanceof MMEditText ? (MMEditText) gVarN02 : null, m0(), this.f186947d.v());
        }
        iw0.i iVar3 = this.f188365i;
        if (iVar3 != null) {
            iVar3.f273159f = 1;
        }
        SpeechInputLayout speechInputLayoutM0 = m0();
        if (speechInputLayoutM0 != null) {
            speechInputLayoutM0.setOnSpeechInputListener(new u6(this));
        }
        SpeechInputLayout speechInputLayoutM02 = m0();
        if (speechInputLayoutM02 != null) {
            speechInputLayoutM02.setOnSpeechInputShowListener(new v6(this));
        }
        if (!this.f188368o || (iVar = this.f188365i) == null) {
            return;
        }
        iVar.f273169p = true;
        SpeechInputLayout speechInputLayout = iVar.f273156c;
        if (speechInputLayout != null) {
            speechInputLayout.d(1);
        }
    }

    public final boolean p0() {
        if (!u0() || l0().i("show_btn_guide", false)) {
            return false;
        }
        return qy1.d.g().c(new RepairerConfigVoiceInputNewGuide()) == 3 || qy1.d.g().c(new RepairerConfigVoiceInputNewGuide()) == 4;
    }

    public final void q0(boolean z16) {
        oh5.g gVar = this.f188364h;
        if (!z16) {
            TextView textViewK0 = k0();
            if (textViewK0 != null) {
                textViewK0.setVisibility(8);
            }
            View view = (View) ((oh5.n) gVar).getValue();
            if (view == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/component/ChattingVoice2TxtComponent", "updateNewGuide", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/chatting/component/ChattingVoice2TxtComponent", "updateNewGuide", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        TextView textViewK02 = k0();
        if (textViewK02 != null && textViewK02.getVisibility() == 8) {
            TextView textViewK03 = k0();
            if (textViewK03 != null) {
                kw4.a.b(textViewK03, 0.0f, 150L, null, 5, null);
            }
            View view2 = (View) ((oh5.n) gVar).getValue();
            if (view2 != null) {
                kw4.a.b(view2, 0.0f, 150L, null, 5, null);
            }
        } else {
            TextView textViewK04 = k0();
            if (textViewK04 != null) {
                textViewK04.setVisibility(0);
            }
            View view3 = (View) ((oh5.n) gVar).getValue();
            if (view3 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/ui/chatting/component/ChattingVoice2TxtComponent", "updateNewGuide", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/ui/chatting/component/ChattingVoice2TxtComponent", "updateNewGuide", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        this.f188369p = false;
        this.f188367n = l0().n("btn_guide_count", 0) + 1;
        l0().x("btn_guide_count", this.f188367n);
        if (this.f188367n >= 3) {
            l0().C("show_btn_guide", true);
        }
    }

    public void r0(int i16) {
        iw0.i iVar;
        SpeechInputLayout speechInputLayoutM0 = m0();
        if ((speechInputLayoutM0 != null ? speechInputLayoutM0.getCurV2TStatus() : 0) < 2 && (iVar = this.f188365i) != null) {
            iVar.h(i16);
        }
    }

    public void s0(int i16) {
        iw0.i iVar;
        SpeechInputLayout speechInputLayoutM0 = m0();
        if ((speechInputLayoutM0 != null ? speechInputLayoutM0.getCurV2TStatus() : 0) >= 2 && (iVar = this.f188365i) != null) {
            iVar.i(i16);
        }
    }

    public final boolean u0() {
        return qy1.d.g().c(new RepairerConfigVoiceInput()) == 1;
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void w() {
        if (this.f188365i == null) {
            o0();
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void x() {
        iw0.i iVar;
        SpeechInputLayout speechInputLayoutM0 = m0();
        if ((speechInputLayoutM0 != null ? speechInputLayoutM0.getCurV2TStatus() : 0) < 2 || (iVar = this.f188365i) == null) {
            return;
        }
        iVar.i(14);
    }
}

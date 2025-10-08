package n10;

import android.app.Activity;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.pluginsdk.ui.SpeechInputLayout;
import com.tencent.mm.pluginsdk.ui.chat.e5;
import com.tencent.mm.pluginsdk.ui.chat.t5;
import com.tencent.mm.repairer.config.chatting.RepaireConfigVoiceInputForward;
import com.tencent.mm.repairer.config.chatting.RepairerConfigVoiceInput;
import com.tencent.mm.sdk.platformtools.d2;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.k1;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;
import vr.r1;

/* loaded from: classes3.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ i0 f308110d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(i0 i0Var) {
        super(1);
        this.f308110d = i0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        e15.a state = (e15.a) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof f15.d)) {
            i0 i0Var = this.f308110d;
            i0Var.L3().f().setOnClickListener(new y(i0Var));
            if (t5.a() == null) {
                i0Var.f308119g = new e5(i0Var.getActivity());
            } else {
                ChatFooterPanel chatFooterPanelAa = ((gz.b0) t5.a()).aa(i0Var.getActivity());
                i0Var.f308119g = chatFooterPanelAa;
                int i16 = ChatFooterPanel.f179466e;
                chatFooterPanelAa.setEntranceScene(0);
                ChatFooterPanel chatFooterPanel = i0Var.f308119g;
                if (chatFooterPanel != null) {
                    chatFooterPanel.setVisibility(8);
                }
                int iG = d2.g(i0Var.getActivity());
                ChatFooterPanel chatFooterPanel2 = i0Var.f308119g;
                if (chatFooterPanel2 != null) {
                    chatFooterPanel2.setLayoutParams(new LinearLayout.LayoutParams(is4.a.B(i0Var.getActivity()), iG));
                }
                hl.b bVarL3 = i0Var.L3();
                if (bVarL3.f262491n == null) {
                    bVarL3.f262491n = (LinearLayout) bVarL3.f262478a.findViewById(R.id.dcu);
                }
                bVarL3.f262491n.addView(i0Var.f308119g);
                m2.j("MicroMsg.ForwardMsgPreviewKeyboardUIC", "init: height %s, addView, Gone smileyPanel", Integer.valueOf(iG));
                ChatFooterPanel chatFooterPanel3 = i0Var.f308119g;
                if (chatFooterPanel3 != null) {
                    chatFooterPanel3.c();
                }
                ChatFooterPanel chatFooterPanel4 = i0Var.f308119g;
                if (chatFooterPanel4 != null) {
                    chatFooterPanel4.i();
                }
                ChatFooterPanel chatFooterPanel5 = i0Var.f308119g;
                if (chatFooterPanel5 != null) {
                    chatFooterPanel5.setOnTextOperationListener(new t(i0Var));
                }
            }
            hl.b bVarL32 = i0Var.L3();
            if (bVarL32.f262492o == null) {
                bVarL32.f262492o = (LinearLayout) bVarL32.f262478a.findViewById(R.id.t6w);
            }
            bVarL32.f262492o.setOnTouchListener(new z(i0Var));
            ArrayList arrayList = (ArrayList) state.f217733f;
            if (arrayList.size() == 1) {
                String str = (String) arrayList.get(0);
                if (d3.E4(str)) {
                    r1 r1Var = (r1) bv4.n0.c(r1.class);
                    MMEditText mMEditTextE = i0Var.L3().e();
                    Activity context = i0Var.getContext();
                    ((a15.a) r1Var).getClass();
                    k1.c(mMEditTextE, context, str);
                }
            }
            i0Var.L3().i().setTextSize(0, is4.a.f(i0Var.getContext(), R.dimen.r));
            if (i0Var.K3()) {
                i0Var.L3().e().setEnableSendBtn(true);
                i0Var.L3().e().setImeOptions(4);
            } else {
                i0Var.L3().i().setOnClickListener(new a0(i0Var));
            }
            i0Var.L3().e().c(new b0(i0Var));
            i0Var.L3().e().a("", k2.f(i0Var.getContext()), (k55.u) ((oh5.n) i0Var.f308127r).getValue(), null);
            if (qy1.d.g().c(new RepairerConfigVoiceInput()) == 1 && qy1.d.g().c(new RepaireConfigVoiceInputForward()) == 1) {
                vr.d2 d2Var = (vr.d2) bv4.n0.c(vr.d2.class);
                Activity context2 = i0Var.getContext();
                MMEditText mMEditTextE2 = i0Var.L3().e();
                SpeechInputLayout speechInputLayoutJ = i0Var.L3().j();
                l50.m mVar = (l50.m) d2Var;
                mVar.getClass();
                kotlin.jvm.internal.o.g(context2, "context");
                if (mVar.f295824d == null) {
                    mVar.f295824d = new iw0.i();
                }
                iw0.i iVar = mVar.f295824d;
                if (iVar != null) {
                    iVar.c(context2, 17, mMEditTextE2, speechInputLayoutJ, "");
                }
                iw0.i iVar2 = ((l50.m) ((vr.d2) bv4.n0.c(vr.d2.class))).f295824d;
                if (iVar2 != null) {
                    iVar2.f273159f = 4;
                }
                i0Var.L3().j().setOnSpeechInputListener(new c0(i0Var));
                i0Var.L3().j().setOnSpeechInputShowListener(new d0(i0Var));
                i0Var.L3().e().setOnTouchListener(new e0());
            }
        }
        return oh5.f0.f319900a;
    }
}

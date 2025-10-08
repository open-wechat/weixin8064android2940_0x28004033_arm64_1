package com.tencent.mm.ui.mvvm.uic.conversation.recent;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.ui.contact.j3;

/* loaded from: classes.dex */
public final class e extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f196143d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar) {
        super(1);
        this.f196143d = fVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String str;
        y25.b bVar;
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        if (state.E && (bVar = (y25.b) state.a(y25.b.class)) != null) {
            f fVar = this.f196143d;
            co.a.makeText(fVar.getActivity(), fVar.getActivity().getString(R.string.fw6), 0).show();
            if (bVar.f428830g) {
                String str2 = bVar.f428829f;
                if (str2 == null || str2.length() == 0) {
                    Intent intent = new Intent();
                    intent.addFlags(268435456);
                    oq4.l.u(fVar.getContext(), ".ui.transmit.TaskRedirectUI", intent, null);
                } else {
                    Intent intent2 = new Intent();
                    intent2.putExtra("Chat_User", str2);
                    intent2.addFlags(67108864);
                    oq4.l.u(fVar.getContext(), ".ui.chatting.ChattingUI", intent2, null);
                }
            }
        }
        y25.a aVar = (y25.a) state.a(y25.a.class);
        if (aVar != null && (str = aVar.f428824b) != null && !wk5.i0.l(str, "@kefu.openim", false)) {
            j3.a(str);
        }
        return oh5.f0.f319900a;
    }
}

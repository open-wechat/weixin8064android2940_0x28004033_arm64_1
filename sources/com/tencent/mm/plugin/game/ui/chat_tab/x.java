package com.tencent.mm.plugin.game.ui.chat_tab;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes9.dex */
public class x implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f132886d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f132887e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y f132888f;

    public x(y yVar, a0 a0Var, int i16) {
        this.f132888f = yVar;
        this.f132886d = a0Var;
        this.f132887e = i16;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/chat_tab/GameHotMsgView$GameHotMsgAdapter$HotMsgViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        dw2.a0 a0Var = (dw2.a0) bv4.n0.c(dw2.a0.class);
        y yVar = this.f132888f;
        Context context = yVar.f132898m.f132907f.Y1;
        a0 a0Var2 = this.f132886d;
        iw2.i conversation = a0Var2.f132794e;
        ((iw2.q) a0Var).getClass();
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(conversation, "conversation");
        ((mw2.e) ((dw2.b0) bv4.n0.c(dw2.b0.class))).aa();
        Intent intent = new Intent();
        intent.putExtra("Chat_Self", conversation.field_selfUserName);
        intent.putExtra("Chat_User", conversation.field_sessionId);
        intent.putExtra("finish_direct", true);
        com.tencent.mm.game.report.d dVar = com.tencent.mm.game.report.e.f64196a;
        dVar.d(null);
        oq4.l.u(context, ".ui.chatting.ChattingUI", intent, null);
        ((hw2.x) ((dw2.y) bv4.n0.c(dw2.y.class))).aa(conversation.field_talker);
        ((hw2.x) ((dw2.y) bv4.n0.c(dw2.y.class))).aa(conversation.field_selfUserName);
        hw2.m mVarGa = ((hw2.x) ((dw2.y) bv4.n0.c(dw2.y.class))).ga(a0Var2.f132794e.field_selfUserName);
        iw2.i iVar = a0Var2.f132794e;
        hw2.m mVar = iVar.F;
        if (mVar != null && mVarGa != null) {
            int i16 = this.f132887e + 1;
            int i17 = yVar.f132898m.f132905d;
            String str = iVar.field_sessionId;
            long j16 = mVarGa.field_accountType;
            String str2 = iVar.field_selfUserName;
            long j17 = mVar.field_accountType;
            String str3 = iVar.field_talker;
            long jY0 = iVar.y0();
            GameHotMsgView gameHotMsgView = yVar.f132898m.f132907f;
            long j18 = gameHotMsgView.Z1;
            if (j18 <= 0) {
                j18 = gameHotMsgView.f132686a2;
            }
            dVar.f(i16, 2L, i17, str, j16, str2, j17, str3, jY0, (int) j18, null, Integer.valueOf(a0Var2.f132794e.field_unReadCount));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/game/ui/chat_tab/GameHotMsgView$GameHotMsgAdapter$HotMsgViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

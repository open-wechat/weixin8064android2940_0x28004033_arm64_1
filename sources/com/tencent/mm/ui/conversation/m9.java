package com.tencent.mm.ui.conversation;

import com.tencent.mm.ui.conversation.OpenImKefuServiceConversationUI;
import kotlin.Result;
import kotlin.ResultKt;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class m9 implements qw4.h0 {

    /* renamed from: a */
    public final /* synthetic */ OpenImKefuServiceConversationUI.OpenImKefuChattingUIFragment f194968a;

    public m9(OpenImKefuServiceConversationUI.OpenImKefuChattingUIFragment openImKefuChattingUIFragment) {
        this.f194968a = openImKefuChattingUIFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // qw4.h0
    public final void a() {
        JSONObject jSONObjectM311constructorimpl;
        OpenImKefuServiceConversationUI.OpenImKefuChattingUIFragment openImKefuChattingUIFragment = this.f194968a;
        openImKefuChattingUIFragment.hideVKB();
        b9 b9Var = b9.f194586a;
        nx4.c cVar = openImKefuChattingUIFragment.f186525f;
        kotlin.jvm.internal.o.f(cVar, "getChattingContext(...)");
        x8 x8Var = new x8(cVar, openImKefuChattingUIFragment.P, openImKefuChattingUIFragment.Q);
        String str = openImKefuChattingUIFragment.P.f405092x;
        if (str != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                jSONObjectM311constructorimpl = Result.m311constructorimpl(new JSONObject(str));
            } catch (Throwable th6) {
                Result.Companion companion2 = Result.INSTANCE;
                jSONObjectM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
            }
            jSONObject = Result.m317isFailureimpl(jSONObjectM311constructorimpl) ? null : jSONObjectM311constructorimpl;
        }
        b9Var.a(x8Var, jSONObject);
    }
}

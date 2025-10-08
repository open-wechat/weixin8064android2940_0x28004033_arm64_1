package com.tencent.mm.plugin.profile;

import com.tencent.mm.autogen.events.RecoverAccountFriendEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import dl.kq;
import rz0.y1;

/* loaded from: classes7.dex */
public class w implements gr.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d3 f145510d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f145511e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l f145512f;

    public w(l lVar, d3 d3Var, int i16) {
        this.f145512f = lVar;
        this.f145510d = d3Var;
        this.f145511e = i16;
    }

    @Override // gr.e
    public void a(boolean z16, boolean z17, String str, String str2) {
        d3 d3Var = this.f145510d;
        if (z16) {
            l.d(this.f145512f, d3Var, this.f145511e, str);
            return;
        }
        if (!z17) {
            m2.e("MicroMsg.NewContactWidgetNormal", "canAddContact fail, maybe interrupt by IOnNeedSentVerify, username = " + str, null);
            return;
        }
        yv0.w.aa().m1(str, 2);
        y1.c(d3Var.Q0(), 1);
        RecoverAccountFriendEvent recoverAccountFriendEvent = new RecoverAccountFriendEvent();
        String strQ0 = d3Var.Q0();
        kq kqVar = recoverAccountFriendEvent.f52015g;
        kqVar.f213432a = strQ0;
        kqVar.f213433b = 1;
        recoverAccountFriendEvent.e();
    }
}

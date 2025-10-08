package com.tencent.mm.plugin.game;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import r53.i3;

/* loaded from: classes7.dex */
public class y0 implements i40.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f133520a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f133521b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f133522c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p0 f133523d;

    public y0(p0 p0Var, Context context, int i16, String str) {
        this.f133523d = p0Var;
        this.f133520a = context;
        this.f133521b = i16;
        this.f133522c = str;
    }

    @Override // i40.f0
    public void fail() {
        m2.j("MicroMsg.GameExternalService", "createLiteApp fail", null);
        this.f133523d.getClass();
        int i16 = this.f133521b;
        Integer numValueOf = Integer.valueOf(i16);
        String str = this.f133522c;
        m2.j("MicroMsg.GameExternalService", "fallbackActivity! fromScene:%d username:%s", numValueOf, str);
        Intent intent = new Intent();
        intent.putExtra("Chat_User", str);
        intent.putExtra("finish_direct", true);
        if (i16 != 0) {
            intent.putExtra("chat_from_scene", i16);
        }
        oq4.l.u(this.f133520a, ".ui.chatting.ChattingUI", intent, null);
    }

    @Override // i40.f0
    public void success() {
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).ga().d0("gh_25d9ac85a4bc");
        this.f133523d.f132168d.alive();
        m2.j("MicroMsg.GameExternalService", "createLiteApp success", null);
    }
}

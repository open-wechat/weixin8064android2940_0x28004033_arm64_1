package com.tencent.mm.plugin.finder.assist;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import org.json.JSONException;
import wq4.al2;

/* loaded from: classes2.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f97137d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f97138e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f97139f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f97140g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f97141h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f97142i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ al2 f97143m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f97144n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(j0 j0Var, Context context, int i16, int i17, String str, String str2, al2 al2Var, boolean z16) {
        super(0);
        this.f97137d = j0Var;
        this.f97138e = context;
        this.f97139f = i16;
        this.f97140g = i17;
        this.f97141h = str;
        this.f97142i = str2;
        this.f97143m = al2Var;
        this.f97144n = z16;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        int i16 = this.f97139f;
        j0 j0Var = this.f97137d;
        Context context = this.f97138e;
        if (!j0.aa(j0Var, context, i16, this.f97140g, this.f97141h)) {
            String str = this.f97142i;
            if (str.length() > 0) {
                fk2.k.a(fk2.p.f230540g, this.f97143m, 1L, 1L, null, 8, null);
                Intent intent = new Intent();
                intent.putExtra("Chat_Self", np2.c.e(context));
                intent.putExtra("Chat_User", str);
                intent.putExtra("finish_direct", true);
                intent.putExtra("key_finder_disable_sendmsg_need_follow", this.f97144n);
                jz.f126821y1.c(context, intent);
                oq4.l.u(context, ".ui.chatting.ChattingUI", intent, null);
            }
        }
        return oh5.f0.f319900a;
    }
}

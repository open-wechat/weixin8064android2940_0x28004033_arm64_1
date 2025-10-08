package com.tencent.mm.plugin.finder.assist;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import org.json.JSONException;
import wq4.al2;

/* loaded from: classes2.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f96742d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f96743e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f96744f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f96745g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f96746h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f96747i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ al2 f96748m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f96749n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j0 j0Var, Context context, int i16, int i17, String str, String str2, al2 al2Var, boolean z16) {
        super(0);
        this.f96742d = j0Var;
        this.f96743e = context;
        this.f96744f = i16;
        this.f96745g = i17;
        this.f96746h = str;
        this.f96747i = str2;
        this.f96748m = al2Var;
        this.f96749n = z16;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        int i16 = this.f96744f;
        j0 j0Var = this.f96742d;
        Context context = this.f96743e;
        if (!j0.aa(j0Var, context, i16, this.f96745g, this.f96746h)) {
            String str = this.f96747i;
            if (str.length() > 0) {
                fk2.k.a(fk2.p.f230540g, this.f96748m, 2L, 1L, null, 8, null);
                Intent intent = new Intent();
                intent.putExtra("Chat_Self", np2.c.e(context));
                intent.putExtra("Chat_User", str);
                intent.putExtra("finish_direct", true);
                intent.putExtra("key_finder_disable_sendmsg_need_follow", this.f96749n);
                jz.f126821y1.c(context, intent);
                oq4.l.u(context, ".ui.chatting.ChattingUI", intent, null);
            }
        }
        return oh5.f0.f319900a;
    }
}

package com.tencent.mm.plugin.finder.assist;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f96817d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f96818e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f96819f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f96820g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f96821h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f96822i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ di5.a f96823m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f96824n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f96825o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f96826p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(j0 j0Var, Context context, int i16, int i17, String str, String str2, di5.a aVar, String str3, int i18, boolean z16) {
        super(0);
        this.f96817d = j0Var;
        this.f96818e = context;
        this.f96819f = i16;
        this.f96820g = i17;
        this.f96821h = str;
        this.f96822i = str2;
        this.f96823m = aVar;
        this.f96824n = str3;
        this.f96825o = i18;
        this.f96826p = z16;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        int i16 = this.f96819f;
        j0 j0Var = this.f96817d;
        Context context = this.f96818e;
        if (!j0.aa(j0Var, context, i16, this.f96820g, this.f96821h)) {
            String str = this.f96822i;
            if (str.length() > 0) {
                di5.a aVar = this.f96823m;
                if (aVar != null) {
                    aVar.invoke();
                }
                Intent intent = new Intent();
                intent.putExtra("Chat_Self", this.f96824n);
                intent.putExtra("Chat_User", str);
                intent.putExtra("finish_direct", true);
                intent.putExtra("key_finder_enter_scene", this.f96825o);
                intent.putExtra("key_finder_disable_sendmsg_need_follow", this.f96826p);
                jz.f126821y1.c(context, intent);
                oq4.l.u(context, ".ui.chatting.ChattingUI", intent, null);
            }
        }
        return oh5.f0.f319900a;
    }
}

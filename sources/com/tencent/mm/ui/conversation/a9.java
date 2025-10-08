package com.tencent.mm.ui.conversation;

import org.json.JSONObject;
import wq4.mp4;

/* loaded from: classes7.dex */
public final class a9 implements p5 {

    /* renamed from: a, reason: collision with root package name */
    public static final a9 f194538a = new a9();

    @Override // com.tencent.mm.ui.conversation.p5
    public boolean a(x8 context, JSONObject jSONObject) {
        kotlin.jvm.internal.o.g(context, "context");
        if (jSONObject != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenImKefuQuickBubbleDefaultHandler", "handle, can not, customExtraInfo is not null", null);
            return false;
        }
        nx4.c cVar = context.f195297a;
        mp4 mp4Var = context.f195298b;
        byte[] bArr = context.f195299c;
        rn0.q qVar = new rn0.q();
        qVar.f347423f = mp4Var.f405076e;
        qVar.f347435i = 33;
        String str = mp4Var.f405082n;
        if (str == null) {
            str = "";
        }
        qVar.f347430g2 = str;
        qVar.f347426f2 = mp4Var.f405077f;
        String str2 = mp4Var.f405081m;
        if (str2 == null) {
            str2 = "";
        }
        qVar.f347434h2 = str2;
        qVar.f347494w2 = mp4Var.f405085q;
        qVar.f347498x2 = mp4Var.f405086r;
        String str3 = mp4Var.f405087s;
        if (str3 == null) {
            str3 = "";
        }
        qVar.f347442j2 = str3;
        qVar.f347438i2 = 2;
        String str4 = mp4Var.f405090v;
        if (str4 == null) {
            str4 = "";
        }
        qVar.f347439j = str4;
        String str5 = mp4Var.f405084p;
        if (str5 == null) {
            str5 = "";
        }
        qVar.f347502y2 = str5;
        qVar.I1 = "wxapp_" + mp4Var.f405081m + mp4Var.f405089u;
        String str6 = mp4Var.f405082n;
        if (str6 == null) {
            str6 = "";
        }
        qVar.f347487v = str6;
        String str7 = mp4Var.f405083o;
        if (str7 == null) {
            str7 = "";
        }
        qVar.f347491w = str7;
        z8 z8Var = new z8();
        String str8 = mp4Var.f405081m;
        z8Var.f195359e = str8 != null ? str8 : "";
        z8Var.f195358d = qVar;
        z8Var.f195363i = mp4Var.f405076e;
        z8Var.f195361g = mp4Var.f405078g;
        z8Var.f195360f = mp4Var.f405080i;
        z8Var.f195362h = cVar.v();
        z8Var.f195364m = mp4Var.f405079h;
        z8Var.f195365n = bArr;
        ((rd5.t0) rd5.t0.f344539d).g(z8Var);
        return true;
    }
}

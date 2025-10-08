package com.tencent.mm.ui.chatting.viewitems;

import android.os.Bundle;

/* loaded from: classes7.dex */
public class gt extends com.tencent.mm.pluginsdk.ui.chat.w4 {
    public long A;
    public int B;
    public String C;
    public Bundle D;
    public int E;
    public String F;
    public String G;
    public int H;
    public String I;

    /* renamed from: J */
    public Bundle f191143J;
    public String K;
    public String L;
    public String M;
    public int N;
    public int O;
    public String P;
    public String Q;

    /* renamed from: b */
    public String f191144b;

    /* renamed from: c */
    public boolean f191145c;

    /* renamed from: d */
    public com.tencent.mm.ui.chatting.adapter.q f191146d;

    /* renamed from: e */
    public final String f191147e;

    /* renamed from: f */
    public String f191148f;

    /* renamed from: g */
    public String f191149g;

    /* renamed from: h */
    public String f191150h;

    /* renamed from: i */
    public final String f191151i;

    /* renamed from: j */
    public final boolean f191152j;

    /* renamed from: k */
    public final boolean f191153k;

    /* renamed from: l */
    public final int f191154l;

    /* renamed from: m */
    public final String f191155m;

    /* renamed from: n */
    public final String f191156n;

    /* renamed from: o */
    public int f191157o;

    /* renamed from: p */
    public String f191158p;

    /* renamed from: q */
    public String f191159q;

    /* renamed from: r */
    public String f191160r;

    /* renamed from: s */
    public String f191161s;

    /* renamed from: t */
    public int f191162t;

    /* renamed from: u */
    public String f191163u;

    /* renamed from: v */
    public String f191164v;

    /* renamed from: w */
    public rn0.q f191165w;

    /* renamed from: x */
    public String f191166x;

    /* renamed from: y */
    public int f191167y;

    /* renamed from: z */
    public String f191168z;

    public gt() {
        this.f191167y = 0;
        this.E = -1;
    }

    public static gt a(String str) {
        gt gtVar = new gt();
        gtVar.f191164v = str;
        return gtVar;
    }

    public static com.tencent.mm.storage.i8 b(com.tencent.mm.ui.chatting.adapter.q qVar, nx4.c cVar) {
        try {
            return ((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) cVar.f315255c.a(hx4.w.class))).getItem(qVar.getAdapterPosition());
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("ItemDataTag", th6, "getCurrentMsg2 err", new Object[0]);
            return null;
        }
    }

    public int c() {
        com.tencent.mm.ui.chatting.adapter.q qVar = this.f191146d;
        if (qVar != null) {
            return qVar.getAdapterPosition();
        }
        return 0;
    }

    public gt(com.tencent.mm.storage.i8 i8Var, boolean z16, com.tencent.mm.ui.chatting.adapter.q qVar, String str, boolean z17, String str2, String str3, String str4, String str5, int i16, String str6, String str7, String str8) {
        this.f191167y = 0;
        this.E = -1;
        this.f180291a = i8Var;
        this.f191145c = z16;
        this.f191146d = qVar;
        this.f191144b = str;
        this.f191148f = str3;
        this.f191149g = str4;
        this.f191150h = str5;
        this.f191154l = i16;
        this.f191155m = str6;
        this.f191156n = str7;
        this.f191164v = str8;
    }

    public gt(com.tencent.mm.storage.i8 i8Var, boolean z16, com.tencent.mm.ui.chatting.adapter.q qVar, String str, boolean z17, String str2, String str3, String str4, String str5, String str6, String str7, boolean z18, boolean z19) {
        this.f191167y = 0;
        this.E = -1;
        this.f180291a = i8Var;
        this.f191145c = z16;
        this.f191146d = qVar;
        this.f191144b = str;
        this.f191148f = str3;
        this.f191149g = str4;
        this.f191150h = str5;
        this.f191151i = str6;
        this.f191164v = str7;
        this.f191152j = z18;
        this.f191153k = z19;
    }

    public gt(com.tencent.mm.storage.i8 i8Var, boolean z16, com.tencent.mm.ui.chatting.adapter.q qVar, String str, boolean z17, String str2, String str3, String str4, String str5) {
        this(i8Var, z16, qVar, str, z17, str2, str3, str4, str5, (String) null, (String) null, false, false);
    }

    public gt(com.tencent.mm.storage.i8 i8Var, boolean z16, com.tencent.mm.ui.chatting.adapter.q qVar, String str, boolean z17, String str2, String str3, String str4) {
        this(i8Var, z16, qVar, str, z17, str2, str3, str4, null);
    }

    public gt(com.tencent.mm.storage.i8 i8Var, boolean z16, com.tencent.mm.ui.chatting.adapter.q qVar, String str, boolean z17) {
        this(i8Var, z16, qVar, str, z17, null, null, null);
    }

    public gt(com.tencent.mm.storage.i8 i8Var, boolean z16, com.tencent.mm.ui.chatting.adapter.q qVar, String str) {
        this(i8Var, z16, qVar, str, false);
    }

    public gt(com.tencent.mm.storage.i8 i8Var, String str) {
        this(str);
        this.f180291a = i8Var;
    }

    public gt(String str) {
        this.f191167y = 0;
        this.E = -1;
        this.f191144b = str;
    }

    public gt(String str, String str2) {
        this.f191167y = 0;
        this.E = -1;
        this.f191144b = str;
        this.f191147e = str2;
    }

    public gt(com.tencent.mm.storage.i8 i8Var, String str, String str2) {
        this.f191167y = 0;
        this.E = -1;
        this.f191144b = str;
        this.f180291a = i8Var;
        this.C = str2;
    }
}

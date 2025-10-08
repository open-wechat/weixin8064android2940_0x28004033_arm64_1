package com.tencent.mm.plugin.mv.ui.uic;

import android.content.Context;
import wq4.n85;

/* loaded from: classes6.dex */
public final class g8 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f142337a;

    /* renamed from: b, reason: collision with root package name */
    public final long f142338b;

    public g8(Context context, long j16) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f142337a = context;
        this.f142338b = j16;
    }

    public final void a(long j16, int i16, String msgType, int i17, String str) {
        kotlin.jvm.internal.o.g(msgType, "msgType");
        y80.e eVar = (y80.e) ((z80.e) bv4.n0.c(z80.e.class));
        Context context = this.f142337a;
        n85 n85Var = (n85) eVar.da(context, 14, n85.class);
        if (n85Var != null) {
            n85Var.f405508o = (int) (j16 - this.f142338b);
        }
        if (n85Var != null) {
            n85Var.f405500d = i16;
        }
        if (n85Var != null) {
            n85Var.f405506m = msgType;
        }
        if (n85Var != null) {
            n85Var.f405505i = i17;
        }
        if (str != null && n85Var != null) {
            n85Var.f405510q = str;
        }
        rp4.a.f347724a.a(context);
    }
}

package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes.dex */
public final class ib extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ Context f112068d;

    /* renamed from: e */
    public final /* synthetic */ jb f112069e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ib(Context context, jb jbVar) {
        super(0);
        this.f112068d = context;
        this.f112069e = jbVar;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f112068d;
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        com.tencent.mm.plugin.finder.live.viewmodel.z2 z2Var = (com.tencent.mm.plugin.finder.live.viewmodel.z2) zVar.a((AppCompatActivity) context).a(com.tencent.mm.plugin.finder.live.viewmodel.z2.class);
        hb hbVar = new hb(this.f112069e);
        z2Var.getClass();
        z2Var.f111095r = hbVar;
        return z2Var;
    }
}

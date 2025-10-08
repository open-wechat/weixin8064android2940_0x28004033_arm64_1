package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class eb extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f111668d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ jb f111669e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eb(int i16, jb jbVar) {
        super(0);
        this.f111668d = i16;
        this.f111669e = jbVar;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        md2.k4.f304092a.V2(ld2.g2.f297647a.b(), this.f111668d, k12.b.f285577e.u1().getLong(5));
        jb jbVar = this.f111669e;
        oh5.l lVar = jbVar.T;
        if (lVar != null) {
            ((yc2.p0) bv4.n0.c(yc2.p0.class)).Rb(((Number) lVar.f319907d).intValue(), (Integer) lVar.f319908e);
        }
        Context context = jbVar.f111497e;
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        com.tencent.mm.plugin.finder.live.viewmodel.l8 l8Var = (com.tencent.mm.plugin.finder.live.viewmodel.l8) zVar.a((AppCompatActivity) context).e(com.tencent.mm.plugin.finder.live.viewmodel.l8.class);
        if (l8Var != null) {
            l8Var.C3();
            l8Var.B3();
        }
        return oh5.f0.f319900a;
    }
}

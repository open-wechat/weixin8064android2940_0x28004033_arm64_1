package com.tencent.mm.feature.finder.live;

import android.content.Context;
import com.tencent.mm.R;
import tw4.u7;

/* loaded from: classes.dex */
public final class e2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f62811d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f62812e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f62813f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(Context context, di5.l lVar, int i16) {
        super(0);
        this.f62811d = context;
        this.f62812e = lVar;
        this.f62813f = i16;
    }

    @Override // di5.a
    public Object invoke() {
        k12.b bVar = k12.b.f285577e;
        q12.f fVar = new q12.f();
        fVar.set(4, Integer.valueOf(this.f62813f));
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "[saveVisitorRoleInfo] current_alias_role_type:" + fVar.getInteger(4) + ", next_alias_mod_available_time:" + fVar.getLong(5), null);
        bVar.B0(fVar, q12.j.f332233o);
        u7.h(com.tencent.mm.sdk.platformtools.a3.f181960a, this.f62811d.getString(R.string.cqj));
        this.f62812e.invoke(Boolean.TRUE);
        return oh5.f0.f319900a;
    }
}

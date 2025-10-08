package com.tencent.mm.plugin.finder.assist;

import android.content.Context;

/* loaded from: classes9.dex */
public final class n7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f96937d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.view.w2 f96938e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n7(Context context, com.tencent.mm.plugin.finder.view.w2 w2Var) {
        super(0);
        this.f96937d = context;
        this.f96938e = w2Var;
    }

    @Override // di5.a
    public Object invoke() {
        if (com.tencent.mm.sdk.platformtools.x8.U0(this.f96937d)) {
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_HAS_SHOW_SHARE_EDUCATION_BOTTOMSHEET_BOOLEAN_SYNC, Boolean.TRUE);
            this.f96938e.i();
        }
        return oh5.f0.f319900a;
    }
}

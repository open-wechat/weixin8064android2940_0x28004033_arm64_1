package com.tencent.mm.plugin.finder.live.plugin;

import com.tencent.wcdb.core.Database;

/* loaded from: classes3.dex */
public final class cl extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ll f106248d;

    /* renamed from: e */
    public final /* synthetic */ int f106249e;

    /* renamed from: f */
    public final /* synthetic */ String f106250f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cl(ll llVar, int i16, String str) {
        super(0);
        this.f106248d = llVar;
        this.f106249e = i16;
        this.f106250f = str;
    }

    @Override // di5.a
    public Object invoke() {
        int i16;
        y62.k5 k5Var;
        ll llVar = this.f106248d;
        llVar.getClass();
        if ((th0.q.Q1 != null) && (i16 = this.f106249e) != 0) {
            String str = this.f106250f;
            if ((str.length() > 0) && (k5Var = (y62.k5) llVar.T0(y62.k5.class)) != null) {
                k5Var.R3(i16, str, Database.DictDefaultMatchValue);
            }
        }
        return oh5.f0.f319900a;
    }
}

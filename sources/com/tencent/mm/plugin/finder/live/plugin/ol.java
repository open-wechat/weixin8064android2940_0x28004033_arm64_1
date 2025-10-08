package com.tencent.mm.plugin.finder.live.plugin;

import com.tencent.wcdb.core.Database;

/* loaded from: classes3.dex */
public final class ol extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ul f107739d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f107740e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f107741f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ol(ul ulVar, int i16, String str) {
        super(0);
        this.f107739d = ulVar;
        this.f107740e = i16;
        this.f107741f = str;
    }

    @Override // di5.a
    public Object invoke() {
        int i16;
        y62.k5 k5Var;
        ul ulVar = this.f107739d;
        ulVar.getClass();
        if ((th0.q.Q1 != null) && (i16 = this.f107740e) != 0) {
            String str = this.f107741f;
            if ((str.length() > 0) && (k5Var = (y62.k5) ulVar.T0(y62.k5.class)) != null) {
                k5Var.R3(i16, str, Database.DictDefaultMatchValue);
            }
        }
        return oh5.f0.f319900a;
    }
}

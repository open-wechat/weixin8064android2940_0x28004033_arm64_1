package com.tencent.mm.vfs;

import java.util.Map;

/* loaded from: classes10.dex */
public final class c3 implements w5 {

    /* renamed from: a, reason: collision with root package name */
    public final String f199554a;

    /* renamed from: b, reason: collision with root package name */
    public final v5 f199555b;

    public c3(String str, v5 v5Var) {
        this.f199554a = str;
        this.f199555b = v5Var;
    }

    @Override // com.tencent.mm.vfs.w5
    public void a(q2 q2Var, int i16, Map map) {
        this.f199555b.a(this.f199554a, q2Var.x(), i16, map);
    }
}

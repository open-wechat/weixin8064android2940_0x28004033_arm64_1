package com.tencent.mm.vfs;

import java.util.Map;

/* loaded from: classes10.dex */
public final class d3 implements x5 {

    /* renamed from: a, reason: collision with root package name */
    public final f1 f199580a;

    /* renamed from: b, reason: collision with root package name */
    public final v5 f199581b;

    public d3(String str, v5 v5Var) {
        this.f199580a = new f1(str);
        this.f199581b = v5Var;
    }

    @Override // com.tencent.mm.vfs.x5
    public w5 b(Map map) {
        String strA = this.f199580a.a(map);
        if (strA == null) {
            return null;
        }
        return new c3(strA, this.f199581b);
    }
}

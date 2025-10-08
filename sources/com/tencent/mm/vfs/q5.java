package com.tencent.mm.vfs;

/* loaded from: classes10.dex */
public final class q5 extends l5 implements Comparable {

    /* renamed from: f, reason: collision with root package name */
    public final int f199824f;

    /* renamed from: g, reason: collision with root package name */
    public q2 f199825g;

    public q5(String str, String str2, int i16, q2 q2Var) {
        super(str, str2);
        this.f199824f = i16;
        this.f199825g = q2Var;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        return this.f199753d.compareTo((String) obj);
    }
}

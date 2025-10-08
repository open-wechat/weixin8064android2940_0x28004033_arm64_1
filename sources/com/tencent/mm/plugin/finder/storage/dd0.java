package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes2.dex */
public final class dd0 extends xc0 {

    /* renamed from: d */
    public final boolean f119534d;

    /* renamed from: e */
    public final int f119535e;

    /* renamed from: f */
    public int f119536f;

    public dd0(boolean z16) {
        super(0, null, 3, null);
        this.f119534d = z16;
        this.f119535e = z16 ? 3 : 2;
    }

    @Override // com.tencent.mm.plugin.finder.storage.xc0, com.tencent.mm.plugin.finder.storage.jd0
    public androidx.recyclerview.widget.m2 c() {
        return new cd0(this);
    }

    @Override // com.tencent.mm.plugin.finder.storage.xc0
    public int g() {
        return this.f119535e;
    }
}

package com.google.protobuf;

/* loaded from: classes14.dex */
public class q extends r {

    /* renamed from: d, reason: collision with root package name */
    public int f27033d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final int f27034e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y f27035f;

    public q(y yVar) {
        this.f27035f = yVar;
        this.f27034e = yVar.size();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f27033d < this.f27034e;
    }
}

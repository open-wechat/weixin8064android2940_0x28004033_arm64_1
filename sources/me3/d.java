package me3;

import com.tencent.matrix.lifecycle.g;

/* loaded from: classes11.dex */
public class d extends g {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f304467b;

    public d(c cVar) {
        this.f304467b = cVar;
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void a() {
        this.f304467b.f304459h = System.currentTimeMillis();
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void b() {
        this.f304467b.f304459h = 0L;
    }
}

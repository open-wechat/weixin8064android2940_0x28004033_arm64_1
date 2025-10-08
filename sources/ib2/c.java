package ib2;

import ah0.v;
import android.graphics.Bitmap;
import mj0.n;

/* loaded from: classes3.dex */
public final class c implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f269162a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f269163b;

    public c(e eVar, boolean z16) {
        this.f269162a = eVar;
        this.f269163b = z16;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, n nVar, Object obj) {
        v.V(new b((Bitmap) obj, this.f269162a, this.f269163b));
    }
}

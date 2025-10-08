package qb4;

import android.graphics.Bitmap;
import wq4.c40;

/* loaded from: classes10.dex */
public final class s0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gk3.c f335361d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.q f335362e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c40 f335363f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(gk3.c cVar, di5.q qVar, c40 c40Var) {
        super(1);
        this.f335361d = cVar;
        this.f335362e = qVar;
        this.f335363f = c40Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ((gk3.f) this.f335361d).a();
        ah0.v.V(new r0(this.f335362e, this.f335363f, (Bitmap) obj));
        return oh5.f0.f319900a;
    }
}

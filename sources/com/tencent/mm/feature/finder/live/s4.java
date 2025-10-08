package com.tencent.mm.feature.finder.live;

import android.content.Context;
import wq4.cz1;

/* loaded from: classes3.dex */
public final class s4 implements g32.u1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.q f63032a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f63033b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f63034c;

    public s4(di5.q qVar, Context context, boolean z16) {
        this.f63032a = qVar;
        this.f63033b = context;
        this.f63034c = z16;
    }

    @Override // g32.u1
    public void a(int i16, int i17, String str, cz1 resp) {
        kotlin.jvm.internal.o.g(resp, "resp");
        ah0.v.V(new r4(i16, i17, this.f63032a, resp, this.f63033b, this.f63034c));
    }
}

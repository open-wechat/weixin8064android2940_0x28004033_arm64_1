package com.tencent.mm.plugin.finder.megavideo.multitask;

import android.content.Context;
import b93.v;

/* loaded from: classes9.dex */
public final class n extends v {
    public static final m A = new m(null);
    public static final l B = new l();

    /* renamed from: x */
    public final Context f113948x;

    /* renamed from: y */
    public di5.a f113949y;

    /* renamed from: z */
    public di5.a f113950z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(Context context, s83.c cVar) {
        super(cVar);
        kotlin.jvm.internal.o.g(context, "context");
        this.f113948x = context;
    }

    @Override // b93.b
    public void B(boolean z16) {
        super.B(z16);
    }

    @Override // b93.v
    public boolean U(int i16, boolean z16) {
        return super.U(i16, z16);
    }

    @Override // b93.v
    public void V(boolean z16, int i16, b93.c animType) {
        kotlin.jvm.internal.o.g(animType, "animType");
        super.V(z16, i16, animType);
    }

    @Override // b93.v
    public boolean Z() {
        di5.a aVar = this.f113950z;
        return !(aVar != null && !((Boolean) aVar.invoke()).booleanValue());
    }

    @Override // b93.b, b93.e
    public void j() {
        di5.a aVar = this.f113949y;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // b93.b
    public boolean x() {
        return true;
    }
}

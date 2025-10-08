package qo3;

import android.content.Intent;

/* loaded from: classes4.dex */
public class i implements o {

    /* renamed from: a, reason: collision with root package name */
    public final Class f338444a;

    /* renamed from: b, reason: collision with root package name */
    public final int f338445b;

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f338446c;

    public i(Class clazz, int i16) {
        kotlin.jvm.internal.o.g(clazz, "clazz");
        this.f338444a = clazz;
        this.f338445b = i16;
        this.f338446c = oh5.h.a(new h(this));
    }

    @Override // qo3.o
    public boolean b(Intent intent) {
        return false;
    }

    @Override // qo3.o
    public com.tencent.mm.protobuf.f c() {
        com.tencent.mm.protobuf.f fVar = (com.tencent.mm.protobuf.f) ((oh5.n) this.f338446c).getValue();
        kotlin.jvm.internal.o.f(fVar, "<get-data>(...)");
        return fVar;
    }

    @Override // qo3.o
    public int getType() {
        return this.f338445b;
    }
}

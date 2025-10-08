package qo3;

import android.content.Intent;

/* loaded from: classes7.dex */
public class e implements o {

    /* renamed from: a, reason: collision with root package name */
    public final Class f338437a;

    /* renamed from: b, reason: collision with root package name */
    public final int f338438b;

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f338439c;

    public e(Class clazz, int i16, boolean z16) {
        kotlin.jvm.internal.o.g(clazz, "clazz");
        this.f338437a = clazz;
        this.f338438b = i16;
        this.f338439c = oh5.h.a(new d(this));
    }

    @Override // qo3.o
    public boolean b(Intent intent) {
        return true;
    }

    @Override // qo3.o
    public com.tencent.mm.protobuf.f c() {
        com.tencent.mm.protobuf.f fVar = (com.tencent.mm.protobuf.f) ((oh5.n) this.f338439c).getValue();
        kotlin.jvm.internal.o.f(fVar, "<get-data>(...)");
        return fVar;
    }

    @Override // qo3.o
    public int getType() {
        return this.f338438b;
    }
}

package vz4;

import com.tencent.mm.storage.i8;

/* loaded from: classes7.dex */
public final class k2 extends py4.c {

    /* renamed from: m, reason: collision with root package name */
    public final Class f387695m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(nx4.c ui6, i8 msg, Class itemClazz) {
        super(ui6, msg);
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        kotlin.jvm.internal.o.g(itemClazz, "itemClazz");
        this.f387695m = itemClazz;
    }

    @Override // py4.c, pb3.a
    public Object clone() {
        return super.clone();
    }

    @Override // py4.a
    public boolean i() {
        return true;
    }

    @Override // py4.c
    public tz4.a k() {
        return (tz4.a) this.f387695m.newInstance();
    }
}

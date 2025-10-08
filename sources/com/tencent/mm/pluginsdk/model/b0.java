package com.tencent.mm.pluginsdk.model;

/* loaded from: classes14.dex */
public final class b0 {

    /* renamed from: a, reason: collision with root package name */
    public int f178953a;

    public b0(String id6, int i16) {
        kotlin.jvm.internal.o.g(id6, "id");
        this.f178953a = 0;
    }

    public final void a(long j16) {
        int i16 = this.f178953a;
        if (i16 == 3 || i16 == 1) {
            this.f178953a = 2;
            if (j16 >= 0) {
                return;
            }
            System.currentTimeMillis();
        }
    }
}

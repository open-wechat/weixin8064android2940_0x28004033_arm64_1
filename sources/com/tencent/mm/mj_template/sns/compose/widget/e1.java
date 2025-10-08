package com.tencent.mm.mj_template.sns.compose.widget;

/* loaded from: classes5.dex */
public final class e1 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f65831a;

    /* renamed from: b, reason: collision with root package name */
    public final long f65832b;

    public e1(Object obj, long j16) {
        this.f65831a = obj;
        this.f65832b = j16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e1)) {
            return false;
        }
        e1 e1Var = (e1) obj;
        return kotlin.jvm.internal.o.b(this.f65831a, e1Var.f65831a) && this.f65832b == e1Var.f65832b;
    }

    public int hashCode() {
        Object obj = this.f65831a;
        return ((obj == null ? 0 : obj.hashCode()) * 31) + Long.hashCode(this.f65832b);
    }

    public String toString() {
        return "MusicSearchDataWrapper(data=" + this.f65831a + ", recId=" + this.f65832b + ')';
    }
}

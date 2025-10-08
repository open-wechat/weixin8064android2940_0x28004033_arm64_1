package com.tencent.maas.export;

import java.util.Objects;

/* loaded from: classes4.dex */
public class c {

    /* renamed from: b, reason: collision with root package name */
    public static final c f29511b = new c("");

    /* renamed from: a, reason: collision with root package name */
    public final String f29512a;

    public c(String str) {
        this.f29512a = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        return this.f29512a.equals(((c) obj).f29512a);
    }

    public int hashCode() {
        return Objects.hash(this.f29512a);
    }

    public String toString() {
        return "TaskID{value=" + this.f29512a + '}';
    }
}

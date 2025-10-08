package c75;

import android.view.View;

/* loaded from: classes2.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final c f20381a;

    /* renamed from: b, reason: collision with root package name */
    public long f20382b;

    /* renamed from: c, reason: collision with root package name */
    public long f20383c;

    /* renamed from: d, reason: collision with root package name */
    public long f20384d;

    /* renamed from: e, reason: collision with root package name */
    public int f20385e;

    /* renamed from: f, reason: collision with root package name */
    public View f20386f;

    public j(c associatedObject) {
        kotlin.jvm.internal.o.g(associatedObject, "associatedObject");
        this.f20381a = associatedObject;
        this.f20382b = -1L;
        this.f20383c = -1L;
        this.f20384d = -1L;
        this.f20385e = -1;
    }

    public boolean equals(Object obj) {
        if (obj instanceof j) {
            return this == obj || this.f20381a.getItemId() == ((j) obj).f20381a.getItemId();
        }
        return false;
    }

    public int hashCode() {
        return (int) this.f20381a.getItemId();
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("\n");
        sb6.append("adapterPosition = " + this.f20385e);
        sb6.append("\n");
        sb6.append("exposeTime = " + this.f20384d);
        sb6.append("\n");
        sb6.append("startTime = " + this.f20382b);
        sb6.append("\n");
        sb6.append("endTime = " + this.f20383c);
        sb6.append("\n");
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }
}

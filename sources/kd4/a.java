package kd4;

import kotlin.jvm.internal.o;

/* loaded from: classes5.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f288530a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f288531b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f288532c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f288533d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f288534e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f288535f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f288536g;

    public a(boolean z16, boolean z17, boolean z18, boolean z19, boolean z26, boolean z27, boolean z28) {
        this.f288530a = z16;
        this.f288531b = z17;
        this.f288532c = z18;
        this.f288533d = z19;
        this.f288534e = z26;
        this.f288535f = z27;
        this.f288536g = z28;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f288531b ? 1 : 2);
        sb6.append('#');
        sb6.append(this.f288532c ? 3 : 4);
        sb6.append('#');
        if (this.f288530a) {
            sb6.append(this.f288533d ? 5 : 6);
            sb6.append('#');
            sb6.append(this.f288534e ? 7 : 8);
            sb6.append('#');
            sb6.append(this.f288535f ? 9 : 10);
            sb6.append('#');
        }
        sb6.append(this.f288536g ? 14 : 13);
        String string = sb6.toString();
        o.f(string, "toString(...)");
        return string;
    }
}

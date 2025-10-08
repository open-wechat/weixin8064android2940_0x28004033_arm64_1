package gg5;

/* loaded from: classes6.dex */
public class s0 {

    /* renamed from: a, reason: collision with root package name */
    public final StringBuilder f247068a = new StringBuilder();

    /* renamed from: b, reason: collision with root package name */
    public final int f247069b;

    public s0(int i16) {
        this.f247069b = 0;
        this.f247069b = i16;
    }

    public s0 a(int i16, Object obj) {
        StringBuilder sb6 = this.f247068a;
        if (sb6.length() > 0) {
            sb6.append(",");
        }
        sb6.append(obj.toString());
        return this;
    }
}

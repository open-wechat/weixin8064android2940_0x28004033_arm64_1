package is2;

import fs2.q;
import fs2.w;
import java.util.List;

/* loaded from: classes9.dex */
public class i {

    /* renamed from: i, reason: collision with root package name */
    public w f272337i;

    /* renamed from: a, reason: collision with root package name */
    public int f272329a = Integer.MAX_VALUE;

    /* renamed from: b, reason: collision with root package name */
    public boolean f272330b = true;

    /* renamed from: c, reason: collision with root package name */
    public int f272331c = Integer.MAX_VALUE;

    /* renamed from: d, reason: collision with root package name */
    public boolean f272332d = false;

    /* renamed from: e, reason: collision with root package name */
    public int f272333e = 0;

    /* renamed from: f, reason: collision with root package name */
    public List f272334f = null;

    /* renamed from: g, reason: collision with root package name */
    public q f272335g = null;

    /* renamed from: h, reason: collision with root package name */
    public boolean f272336h = true;

    /* renamed from: j, reason: collision with root package name */
    public int f272338j = 0;

    public String toString() {
        Object[] objArr = new Object[7];
        objArr[0] = Integer.valueOf(this.f272329a);
        objArr[1] = Boolean.valueOf(this.f272330b);
        objArr[2] = Integer.valueOf(this.f272331c);
        objArr[3] = Boolean.valueOf(this.f272332d);
        objArr[4] = Integer.valueOf(this.f272333e);
        List list = this.f272334f;
        objArr[5] = Integer.valueOf(list != null ? list.size() : 0);
        objArr[6] = Integer.valueOf(this.f272338j);
        return String.format("{%d, %b, %d, %b, %d, %d, %d}", objArr);
    }
}

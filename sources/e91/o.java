package e91;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public class o {

    /* renamed from: a, reason: collision with root package name */
    public String f219871a;

    /* renamed from: b, reason: collision with root package name */
    public int f219872b;

    /* renamed from: c, reason: collision with root package name */
    public int f219873c;

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return !x8.K0(this.f219871a) && !x8.K0(oVar.f219871a) && this.f219871a.equals(oVar.f219871a) && this.f219872b == oVar.f219872b && this.f219873c == oVar.f219873c;
    }

    public int hashCode() {
        return this.f219871a.hashCode() + this.f219872b + this.f219873c;
    }
}

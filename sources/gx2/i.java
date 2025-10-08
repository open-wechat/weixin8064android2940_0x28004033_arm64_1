package gx2;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    public final String f256784a;

    /* renamed from: b, reason: collision with root package name */
    public int f256785b;

    public i(j jVar, String str, int i16) {
        this.f256784a = "";
        this.f256784a = str;
        this.f256785b = i16;
    }

    public boolean equals(Object obj) {
        return x8.D0(this.f256784a, ((i) obj).f256784a);
    }

    public int hashCode() {
        return this.f256784a.hashCode();
    }
}

package gs2;

import java.util.List;

/* loaded from: classes9.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f255587a;

    /* renamed from: b, reason: collision with root package name */
    public final int f255588b;

    /* renamed from: c, reason: collision with root package name */
    public final a f255589c;

    /* renamed from: d, reason: collision with root package name */
    public List f255590d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f255591e;

    public a(int i16, int i17, a aVar) {
        this.f255587a = i16;
        this.f255588b = i17;
        this.f255589c = aVar;
    }

    public String toString() {
        int i16 = this.f255588b;
        int i17 = this.f255587a;
        a aVar = this.f255589c;
        return aVar == null ? String.format("[%d,%d]", Integer.valueOf(i17), Integer.valueOf(i16)) : String.format("%s [%d,%d]", aVar, Integer.valueOf(i17), Integer.valueOf(i16));
    }
}

package y25;

import kotlin.jvm.internal.i;

/* loaded from: classes7.dex */
public final class b extends ft4.b {

    /* renamed from: b, reason: collision with root package name */
    public final Integer f428825b;

    /* renamed from: c, reason: collision with root package name */
    public final Integer f428826c;

    /* renamed from: d, reason: collision with root package name */
    public final Integer f428827d;

    /* renamed from: e, reason: collision with root package name */
    public final Boolean f428828e;

    /* renamed from: f, reason: collision with root package name */
    public final String f428829f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f428830g;

    public b(Integer num, Integer num2, Integer num3, Boolean bool, String str, boolean z16, int i16, i iVar) {
        num = (i16 & 1) != 0 ? null : num;
        num2 = (i16 & 2) != 0 ? null : num2;
        num3 = (i16 & 4) != 0 ? null : num3;
        bool = (i16 & 8) != 0 ? null : bool;
        str = (i16 & 16) != 0 ? null : str;
        z16 = (i16 & 32) != 0 ? false : z16;
        this.f428825b = num;
        this.f428826c = num2;
        this.f428827d = num3;
        this.f428828e = bool;
        this.f428829f = str;
        this.f428830g = z16;
    }
}

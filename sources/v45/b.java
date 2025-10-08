package v45;

import kotlin.jvm.internal.i;
import oh5.u;

/* loaded from: classes12.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final int f378342a;

    /* renamed from: b, reason: collision with root package name */
    public final int f378343b;

    /* renamed from: c, reason: collision with root package name */
    public final int f378344c;

    /* renamed from: d, reason: collision with root package name */
    public final int f378345d;

    /* renamed from: e, reason: collision with root package name */
    public final Integer f378346e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f378347f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f378348g;

    /* renamed from: h, reason: collision with root package name */
    public final Integer f378349h;

    /* renamed from: i, reason: collision with root package name */
    public final a f378350i;

    /* renamed from: j, reason: collision with root package name */
    public final String f378351j;

    public b(int i16, int i17, int i18, int i19, Integer num, boolean z16, boolean z17, Integer num2, a aVar, String str) {
        this.f378342a = i16;
        this.f378343b = i17;
        this.f378344c = i18;
        this.f378345d = i19;
        this.f378346e = num;
        this.f378347f = z16;
        this.f378348g = z17;
        this.f378349h = num2;
        this.f378350i = aVar;
        this.f378351j = str;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("WSI(systemUIVisibility=");
        sb6.append((Object) u.a(this.f378342a));
        sb6.append(", windowFlags=");
        sb6.append((Object) u.a(this.f378343b));
        sb6.append(", statusBarColor=");
        sb6.append((Object) u.a(this.f378344c));
        sb6.append(", navigationBarColor=");
        sb6.append((Object) u.a(this.f378345d));
        sb6.append(", systemBarsAppearance=");
        Integer num = this.f378346e;
        sb6.append(num != null ? new u(num.intValue()) : null);
        sb6.append(" isAppearanceLightStatusBars:");
        sb6.append(this.f378347f);
        sb6.append(" isAppearanceLightNavigationBars:");
        sb6.append(this.f378348g);
        sb6.append(" colorMode:");
        sb6.append(this.f378349h);
        sb6.append(" viewRootImplWindowInfo:");
        sb6.append(this.f378350i);
        sb6.append(" viewRootImplWAInfoStr:");
        sb6.append(this.f378351j);
        sb6.append(')');
        return sb6.toString();
    }

    public /* synthetic */ b(int i16, int i17, int i18, int i19, Integer num, boolean z16, boolean z17, Integer num2, a aVar, String str, int i26, i iVar) {
        this((i26 & 1) != 0 ? 0 : i16, (i26 & 2) != 0 ? 0 : i17, (i26 & 4) != 0 ? 0 : i18, (i26 & 8) != 0 ? 0 : i19, (i26 & 16) != 0 ? null : num, (i26 & 32) != 0 ? false : z16, (i26 & 64) == 0 ? z17 : false, (i26 & 128) != 0 ? null : num2, (i26 & 256) != 0 ? null : aVar, (i26 & 512) == 0 ? str : null);
    }
}

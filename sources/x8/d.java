package x8;

import java.util.Collections;
import java.util.List;

/* loaded from: classes15.dex */
public final class d extends e {

    /* renamed from: c, reason: collision with root package name */
    public final int f421376c;

    /* renamed from: d, reason: collision with root package name */
    public final long f421377d;

    /* renamed from: e, reason: collision with root package name */
    public final long f421378e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f421379f;

    /* renamed from: g, reason: collision with root package name */
    public final int f421380g;

    /* renamed from: h, reason: collision with root package name */
    public final int f421381h;

    /* renamed from: i, reason: collision with root package name */
    public final int f421382i;

    /* renamed from: j, reason: collision with root package name */
    public final long f421383j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f421384k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f421385l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f421386m;

    /* renamed from: n, reason: collision with root package name */
    public final c f421387n;

    /* renamed from: o, reason: collision with root package name */
    public final List f421388o;

    /* renamed from: p, reason: collision with root package name */
    public final long f421389p;

    public d(int i16, String str, List list, long j16, long j17, boolean z16, int i17, int i18, int i19, long j18, boolean z17, boolean z18, boolean z19, c cVar, List list2) {
        super(str, list);
        this.f421376c = i16;
        this.f421378e = j17;
        this.f421379f = z16;
        this.f421380g = i17;
        this.f421381h = i18;
        this.f421382i = i19;
        this.f421383j = j18;
        this.f421384k = z17;
        this.f421385l = z18;
        this.f421386m = z19;
        this.f421387n = cVar;
        this.f421388o = Collections.unmodifiableList(list2);
        if (list2.isEmpty()) {
            this.f421389p = 0L;
        } else {
            c cVar2 = (c) list2.get(list2.size() - 1);
            this.f421389p = cVar2.f421370g + cVar2.f421368e;
        }
        this.f421377d = j16 == -9223372036854775807L ? -9223372036854775807L : j16 >= 0 ? j16 : this.f421389p + j16;
    }
}

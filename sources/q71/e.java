package q71;

import g9.l;
import g9.m;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import t8.p0;

/* loaded from: classes15.dex */
public final class e implements l {

    /* renamed from: a, reason: collision with root package name */
    public final h9.e f333557a;

    /* renamed from: b, reason: collision with root package name */
    public final int f333558b;

    /* renamed from: c, reason: collision with root package name */
    public final int f333559c;

    /* renamed from: d, reason: collision with root package name */
    public final int f333560d;

    /* renamed from: e, reason: collision with root package name */
    public final int f333561e;

    /* renamed from: f, reason: collision with root package name */
    public final float f333562f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f333563g;

    /* renamed from: h, reason: collision with root package name */
    public volatile double f333564h;

    public e(h9.e bandwidthMeter, int i16, int i17, int i18, int i19, float f16) {
        o.g(bandwidthMeter, "bandwidthMeter");
        this.f333557a = bandwidthMeter;
        this.f333558b = i16;
        this.f333559c = i17;
        this.f333560d = i18;
        this.f333561e = i19;
        this.f333562f = f16;
        this.f333563g = new ArrayList();
        this.f333564h = -1.0d;
    }

    @Override // g9.l
    public m a(p0 group, int[] tracks) {
        o.g(group, "group");
        o.g(tracks, "tracks");
        f fVar = new f(group, tracks, this.f333557a, this.f333558b, this.f333559c, this.f333560d, this.f333561e, this.f333562f);
        fVar.f333572n = this.f333564h;
        this.f333563g.add(fVar);
        return fVar;
    }
}

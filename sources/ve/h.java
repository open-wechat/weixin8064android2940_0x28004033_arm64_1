package ve;

import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final List f381188a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f381189b;

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f381190c;

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f381191d;

    public h(List vmaInfoList, Map name2VmaInfoList) {
        kotlin.jvm.internal.o.g(vmaInfoList, "vmaInfoList");
        kotlin.jvm.internal.o.g(name2VmaInfoList, "name2VmaInfoList");
        this.f381188a = vmaInfoList;
        this.f381189b = name2VmaInfoList;
        oh5.h.a(new e(this));
        this.f381190c = oh5.h.a(new g(this));
        this.f381191d = oh5.h.a(new d(this));
    }
}

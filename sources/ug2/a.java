package ug2;

import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import sf2.j5;
import wq4.p22;
import wq4.vo0;

/* loaded from: classes.dex */
public final class a implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final vo0 f372826d;

    /* renamed from: e, reason: collision with root package name */
    public final String f372827e;

    /* renamed from: f, reason: collision with root package name */
    public final int f372828f;

    /* renamed from: g, reason: collision with root package name */
    public final int f372829g;

    public a(vo0 adInfo, String url, p22 container, int i16, int i17) {
        kotlin.jvm.internal.o.g(adInfo, "adInfo");
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(container, "container");
        this.f372826d = adInfo;
        this.f372827e = url;
        this.f372828f = i16;
        this.f372829g = i17;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        return -1;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return 8;
    }
}

package xd2;

import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.live.api.LiveConfig;
import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import md2.j4;
import sf2.j5;
import wq4.rv1;
import wq4.x61;
import zd2.v0;

/* loaded from: classes3.dex */
public final class m implements j5 {

    /* renamed from: r */
    public static final l f422689r = new l(null);

    /* renamed from: d */
    public LiveConfig f422690d;

    /* renamed from: e */
    public tb2.e f422691e;

    /* renamed from: f */
    public LiveRoomControllerStore f422692f;

    /* renamed from: g */
    public rv1 f422693g;

    /* renamed from: h */
    public x61 f422694h;

    /* renamed from: i */
    public boolean f422695i;

    /* renamed from: m */
    public boolean f422696m;

    /* renamed from: n */
    public boolean f422697n;

    /* renamed from: o */
    public boolean f422698o;

    /* renamed from: p */
    public FeedUpdateEvent f422699p;

    /* renamed from: q */
    public boolean f422700q;

    public m(LiveConfig liveConfig) {
        kotlin.jvm.internal.o.g(liveConfig, "liveConfig");
        tb2.e eVar = new tb2.e("from LiveData");
        this.f422691e = eVar;
        this.f422692f = new LiveRoomControllerStore(eVar);
        this.f422690d = liveConfig;
    }

    public final LiveRoomControllerStore a() {
        return this.f422692f;
    }

    public final String b() {
        return hashCode() + "_config(haveExposed:" + this.f422695i + "): " + this.f422690d.b() + " LiveBuContext: " + ((v0) this.f422691e.a(v0.class)).z4();
    }

    public final String c() {
        return "nickName:" + this.f422690d.K + ",havePlay:" + this.f422695i + ",liveId:" + this.f422690d.f64540e + ",objectId:" + this.f422690d.f64551s + "!\n";
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        if (!(obj instanceof m)) {
            return -1;
        }
        LiveConfig liveConfig = ((m) obj).f422690d;
        long j16 = liveConfig.f64540e;
        LiveConfig liveConfig2 = this.f422690d;
        if (j16 != liveConfig2.f64540e && liveConfig.f64551s != liveConfig2.f64551s) {
            return -1;
        }
        if (!j4.f304079a.E()) {
            return 0;
        }
        m2.j("Finder.Loader", "compare feed obj:" + obj + " is same with this:" + this, null);
        return 0;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f422690d.f64551s;
    }

    @Override // c75.c
    public int h() {
        return 9;
    }

    public String toString() {
        try {
            return b();
        } catch (Exception e16) {
            return e16.toString();
        }
    }

    public m(FinderObject finderObject) {
        kotlin.jvm.internal.o.g(finderObject, "finderObject");
        tb2.e eVar = new tb2.e("from LiveData");
        this.f422691e = eVar;
        this.f422692f = new LiveRoomControllerStore(eVar);
        this.f422690d = md2.g.b(md2.g.f304041a, finderObject, 0, false, 6, null);
    }
}

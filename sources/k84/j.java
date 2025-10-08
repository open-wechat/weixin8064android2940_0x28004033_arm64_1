package k84;

import ah0.v;
import b94.g1;
import com.tencent.unit_rc.BaseObject;
import com.tencent.unit_rc.WeakPtr;
import gf5.gc0;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class j extends BaseObject implements g1 {

    /* renamed from: d, reason: collision with root package name */
    public final g84.c f287715d;

    /* renamed from: e, reason: collision with root package name */
    public final WeakPtr f287716e;

    /* renamed from: f, reason: collision with root package name */
    public f f287717f;

    /* renamed from: g, reason: collision with root package name */
    public q74.b f287718g;

    /* renamed from: h, reason: collision with root package name */
    public Boolean f287719h;

    public j(g84.c playAppConfig, WeakPtr playAppRef) {
        o.g(playAppConfig, "playAppConfig");
        o.g(playAppRef, "playAppRef");
        this.f287715d = playAppConfig;
        this.f287716e = playAppRef;
    }

    @Override // b94.g1
    public void n(gc0 playingInfo) {
        o.g(playingInfo, "playingInfo");
        v.V(new i(this, playingInfo));
    }

    @Override // b94.g1
    public void n1() {
        v.V(new g(this));
    }

    @Override // b94.g1
    public void p() {
        v.V(new h(this));
    }
}

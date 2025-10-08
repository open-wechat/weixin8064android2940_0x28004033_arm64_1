package l84;

import b94.l1;
import com.tencent.mm.plugin.ting.playapp.basic.now_playing.TingPlayAppMediaBrowserService;
import com.tencent.unit_rc.BaseObject;
import com.tencent.unit_rc.WeakPtr;
import gf5.gc0;
import java.util.Iterator;
import rd5.t0;

/* loaded from: classes9.dex */
public final class v extends BaseObject implements l1 {

    /* renamed from: d, reason: collision with root package name */
    public final g84.c f296733d;

    /* renamed from: e, reason: collision with root package name */
    public final WeakPtr f296734e;

    /* renamed from: f, reason: collision with root package name */
    public int f296735f;

    public v(g84.c playAppConfig, WeakPtr playAppRef) {
        kotlin.jvm.internal.o.g(playAppConfig, "playAppConfig");
        kotlin.jvm.internal.o.g(playAppRef, "playAppRef");
        this.f296733d = playAppConfig;
        this.f296734e = playAppRef;
        this.f296735f = -1;
    }

    @Override // b94.l1
    public void n(gc0 playingInfo) {
        kotlin.jvm.internal.o.g(playingInfo, "playingInfo");
        b0.f296686a.a();
        g84.c playAppConfig = this.f296733d;
        WeakPtr playAppRef = this.f296734e;
        kotlin.jvm.internal.o.g(playAppConfig, "playAppConfig");
        kotlin.jvm.internal.o.g(playAppRef, "playAppRef");
        b0.f296691f = new w(playAppConfig, playAppRef, playingInfo);
        Iterator it = b0.f296690e.iterator();
        while (it.hasNext()) {
            ((TingPlayAppMediaBrowserService) ((x) it.next())).r0(playAppConfig, playAppRef, playingInfo);
        }
        ((t0) t0.f344539d).B(new u(playingInfo, this));
    }
}

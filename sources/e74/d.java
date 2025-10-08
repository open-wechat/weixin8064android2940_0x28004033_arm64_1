package e74;

import com.tencent.mm.plugin.thumbplayer.view.recycler.MMRecyclerVideoLayout;
import com.tencent.mm.sdk.platformtools.m2;
import d74.w;
import java.util.concurrent.ConcurrentHashMap;
import y64.v;

/* loaded from: classes4.dex */
public final class d implements w {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f219563a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a f219564b;

    public d(f fVar, a aVar) {
        this.f219563a = fVar;
        this.f219564b = aVar;
    }

    public void a() {
        f fVar = this.f219563a;
        ConcurrentHashMap concurrentHashMap = fVar.f219572f;
        a aVar = this.f219564b;
        concurrentHashMap.remove(aVar);
        fVar.f219571e.add(aVar);
        v player = ((MMRecyclerVideoLayout) aVar).getPlayer();
        if (player != null) {
            player.f432467j = null;
        }
        m2.j(fVar.f219570d, "recycle videoView " + aVar.hashCode() + " idleViews:" + fVar.f219571e.size() + " busyVideoViewMap:" + fVar.f219572f.size(), null);
    }
}

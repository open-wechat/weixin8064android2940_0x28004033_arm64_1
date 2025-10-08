package dd1;

import android.content.Context;
import android.os.Handler;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import m71.d0;

/* loaded from: classes8.dex */
public final class b implements v {

    /* renamed from: a */
    public final /* synthetic */ v f210201a;

    /* renamed from: b */
    public final /* synthetic */ Handler f210202b;

    public b(v vVar, Handler handler) {
        this.f210201a = vVar;
        this.f210202b = handler;
    }

    @Override // dd1.v
    public final m71.r a(b0 dataSource) {
        m71.r kVar;
        kotlin.jvm.internal.o.g(dataSource, "dataSource");
        if (!(dataSource instanceof z)) {
            return null;
        }
        v vVar = this.f210201a;
        if (vVar != null) {
            kVar = vVar.a(dataSource);
        } else {
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            kVar = new com.tencent.mm.plugin.appbrand.video.player.thumb.k(context, this.f210202b.getLooper(), false, false, false, 28, null);
        }
        if (kVar != null) {
            return kVar;
        }
        m2.j("MicroMsg.AppBrandExoThumbCompositeMediaPlayerProvider", "provide, SystemMediaPlayer", null);
        return new d0();
    }
}

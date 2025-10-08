package hk;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;
import wq4.bm0;
import wq4.hl0;
import wq4.tl0;

/* loaded from: classes7.dex */
public final class i implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ k f262322d;

    /* renamed from: e */
    public final /* synthetic */ g f262323e;

    public i(k kVar, g gVar) {
        this.f262322d = kVar;
        this.f262323e = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k kVar = this.f262322d;
        kVar.getClass();
        StringBuilder sb6 = new StringBuilder("[handleAddFavorite] title = ");
        g gVar = this.f262323e;
        sb6.append(gVar.f262304b);
        sb6.append(", desc = ");
        sb6.append(gVar.f262305c);
        sb6.append(", appId = ");
        sb6.append(gVar.f262303a);
        sb6.append(", identifier = ");
        sb6.append(gVar.f262306d);
        sb6.append(", jumpType = ");
        sb6.append(gVar.f262311i);
        sb6.append(", page = ");
        sb6.append(gVar.f262312j);
        sb6.append(", query = ");
        sb6.append(gVar.f262313k);
        sb6.append(", bizId(subType) = ");
        sb6.append(gVar.f262307e);
        sb6.append(", mediaType = ");
        sb6.append(gVar.f262308f);
        sb6.append(", url = ");
        sb6.append(gVar.f262309g);
        sb6.append(", nickName = ");
        sb6.append(gVar.f262310h);
        sb6.append(", thumbUrl = ");
        sb6.append(gVar.f262314l);
        sb6.append(", transferCtx = ");
        sb6.append(gVar.f262315m);
        sb6.append(", excerptListSize = ");
        sb6.append(gVar.f262318p.size());
        m2.j("MicroMsg.LiteAppJsApiFavoriteAction", sb6.toString(), null);
        Context contextC = kVar.c();
        Activity activity = contextC instanceof Activity ? (Activity) contextC : null;
        DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
        kVar.z(gVar, activity, doFavoriteEvent, new tl0(), new bm0(), new hl0());
        j1.d().a(401, kVar);
        doFavoriteEvent.e();
    }
}

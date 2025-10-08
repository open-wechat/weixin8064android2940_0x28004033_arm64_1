package hk;

import bv4.n0;
import com.tencent.mm.plugin.fav.o;
import com.tencent.mm.sdk.platformtools.m2;
import g02.k0;
import vz1.g4;

/* loaded from: classes7.dex */
public final class j implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ k f262324d;

    /* renamed from: e */
    public final /* synthetic */ g f262325e;

    public j(k kVar, g gVar) {
        this.f262324d = kVar;
        this.f262325e = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g gVar = this.f262325e;
        String str = gVar.f262306d;
        String str2 = gVar.f262315m;
        k kVar = this.f262324d;
        kVar.getClass();
        m2.j("MicroMsg.LiteAppJsApiFavoriteAction", "[handleDeleteFavorite]", null);
        ((k0) ((o) ((g4) n0.c(g4.class))).Ra()).I3(str, str2, new h(str, kVar));
    }
}

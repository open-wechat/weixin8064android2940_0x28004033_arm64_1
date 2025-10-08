package gv0;

import com.tencent.mm.booter.x1;
import com.tencent.mm.sdk.platformtools.m2;
import dv0.v;
import rg0.j1;

/* loaded from: classes11.dex */
public class a implements v {

    /* renamed from: a */
    public final /* synthetic */ int f256364a;

    /* renamed from: b */
    public final /* synthetic */ b f256365b;

    public a(b bVar, int i16) {
        this.f256365b = bVar;
        this.f256364a = i16;
    }

    public boolean a(int i16) {
        int i17 = this.f256364a;
        Integer numValueOf = Integer.valueOf(i17);
        b bVar = this.f256365b;
        m2.j("MicroMsg.SyncService", "%s onFinishCmd index:%s ", bVar, numValueOf);
        x1.b(i17, j1.b().h());
        bVar.f256366d.d(bVar);
        return true;
    }
}

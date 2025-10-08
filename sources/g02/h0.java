package g02;

import com.tencent.mm.sdk.platformtools.m2;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.LinkedList;
import vz1.d2;
import vz1.g4;
import vz1.o1;
import wq4.o80;
import wq4.sd;

/* loaded from: classes3.dex */
public final class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d2 f234600d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.f f234601e;

    public h0(d2 d2Var, com.tencent.mm.modelbase.f fVar) {
        this.f234600d = d2Var;
        this.f234601e = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws NoSuchAlgorithmException {
        d2 d2Var = this.f234600d;
        o1.j(d2Var);
        ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).cb().H1(d2Var.field_localId);
        ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().c1(d2Var);
        ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma().H8(d2Var.field_localId);
        ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).sb().f(d2Var);
        ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Pa().c(new ArrayList(), "deleteBySourceId", 34, 3);
        o1.p(d2Var);
        ArrayList arrayList = new ArrayList();
        LinkedList linkedList = ((sd) this.f234601e.f66523d).f409806e;
        int size = linkedList.size();
        for (int i16 = 0; i16 < size; i16++) {
            o80 o80Var = (o80) linkedList.get(i16);
            if (o80Var.f406369d < 0) {
                m2.s("MicroMsg.Fav.FavDeleteService", "[deleteBySourceId] favId:%d, delete failed", Integer.valueOf(o80Var.f406370e));
            } else {
                arrayList.add(Integer.valueOf(o80Var.f406370e));
                m2.j("MicroMsg.Fav.FavDeleteService", "[deleteBySourceId] favId:%d deleted", Integer.valueOf(o80Var.f406370e));
            }
        }
        o1.v0(arrayList);
    }
}

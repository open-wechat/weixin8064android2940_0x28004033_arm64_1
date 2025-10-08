package vz1;

import java.security.NoSuchAlgorithmException;

/* loaded from: classes13.dex */
public class m1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gl.j3 f387384d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f387385e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f387386f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f387387g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Runnable f387388h;

    public m1(gl.j3 j3Var, boolean z16, String str, int i16, Runnable runnable) {
        this.f387384d = j3Var;
        this.f387385e = z16;
        this.f387386f = str;
        this.f387387g = i16;
        this.f387388h = runnable;
    }

    @Override // java.lang.Runnable
    public void run() throws NoSuchAlgorithmException {
        gl.j3 j3Var = this.f387384d;
        Integer numValueOf = Integer.valueOf(j3Var.field_id);
        Long lValueOf = Long.valueOf(j3Var.field_localId);
        boolean z16 = this.f387385e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavApiLogic", "delete favItem id %d, localId %d, needBatchDel %B, do on worker thread", numValueOf, lValueOf, Boolean.valueOf(z16));
        o1.n(j3Var, z16, this.f387386f, this.f387387g);
        com.tencent.mm.sdk.platformtools.x3.h(this.f387388h);
        o1.p(j3Var);
    }
}

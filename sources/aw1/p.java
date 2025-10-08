package aw1;

import com.tencent.mm.sdk.platformtools.m2;
import yv1.s0;

/* loaded from: classes10.dex */
public class p extends s0 {

    /* renamed from: e, reason: collision with root package name */
    public final mv1.d f10078e;

    public p(mv1.d dVar) {
        this.f10078e = null;
        nh5.a.d(null, dVar);
        this.f10078e = dVar;
    }

    @Override // yv1.t0
    public byte[] B8() {
        return this.f10078e.c();
    }

    @Override // yv1.t0
    public int de() {
        return this.f10078e.b();
    }

    @Override // yv1.t0
    public long getDeviceId() {
        StringBuilder sb6 = new StringBuilder("getDeviceId : ");
        mv1.d dVar = this.f10078e;
        sb6.append(dVar.f307296a);
        m2.j("MicroMsg.exdevice.RemoteExDeviceTaskRequest", sb6.toString(), null);
        return dVar.f307296a;
    }

    @Override // yv1.t0
    public int s4() {
        return this.f10078e.f307297b;
    }

    @Override // yv1.t0
    public int s5() {
        return this.f10078e.a();
    }
}

package aw1;

import com.tencent.mm.plugin.exdevice.model.o3;
import com.tencent.mm.sdk.platformtools.m2;
import yv1.n0;

/* loaded from: classes10.dex */
public class h extends o3 {

    /* renamed from: d, reason: collision with root package name */
    public final mv1.g f10059d;

    public h(mv1.g gVar) {
        this.f10059d = gVar;
    }

    @Override // com.tencent.mm.plugin.exdevice.model.o3
    public boolean a(n0 n0Var, d dVar) {
        boolean zB = new a(this.f10059d, dVar).b(n0Var);
        m2.j("MicroMsg.exdevice.MMSendDataToDeviceExcuter", "send data to devide : %b", Boolean.valueOf(zB));
        return zB;
    }
}

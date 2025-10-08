package ry4;

import com.tencent.mm.R;
import com.tencent.mm.modelsimple.d1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.k8;
import nt0.n8;

/* loaded from: classes7.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ b f350827d;

    public a(b bVar) {
        this.f350827d = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        b bVar = this.f350827d;
        bVar.f294189b.setType(10002);
        d1.L(a3.f181960a.getString(R.string.b5s), "", bVar.f294189b, "");
        ((k8) n8.b().v()).sb(bVar.f294189b.getMsgId(), bVar.f294189b);
        m2.j("MicroMsg.InvokeMessageNewXmlMsg", "checkExpired:%s", Long.valueOf(bVar.f294189b.getMsgId()));
    }
}

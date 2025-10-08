package ef1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class i extends de5.n {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f220829d;

    public i(o oVar) {
        this.f220829d = oVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        pf1.d dVar = pf1.d.f326874a;
        o oVar = this.f220829d;
        oVar.f220840f = Boolean.valueOf(dVar.a(oVar.f220841g));
        m2.j(oVar.f220835a, "isHeadsetPlugged = " + oVar.f220840f, null);
    }
}

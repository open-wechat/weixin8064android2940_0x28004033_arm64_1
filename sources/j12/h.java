package j12;

import com.tencent.mm.sdk.platformtools.m2;
import nt0.n9;

/* loaded from: classes9.dex */
public final class h implements n9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f276001d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t32.t f276002e;

    public h(String str, t32.t tVar) {
        this.f276001d = str;
        this.f276002e = tVar;
    }

    @Override // nt0.n9
    public boolean a() {
        return false;
    }

    @Override // nt0.n9
    public void c() {
        StringBuilder sb6 = new StringBuilder("[deleteMyLocalAccountData] finderUsername=");
        sb6.append(this.f276001d);
        sb6.append(" delete msg end... ");
        t32.t tVar = this.f276002e;
        sb6.append(tVar.f360518y1);
        sb6.append(' ');
        sb6.append(tVar.field_sessionId);
        m2.j("Finder.AccountLogicHandler", sb6.toString(), null);
    }
}

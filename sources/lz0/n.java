package lz0;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.x;

/* loaded from: classes4.dex */
public class n implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e65.b f301451a;

    public n(p pVar, e65.b bVar) {
        this.f301451a = bVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        m2.j("MicroMsg.PaylistAAInteractor", "errType: %s, errCode: %s, retCode: %s, retMsg: %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b), Integer.valueOf(((x) fVar.f66523d).f413876d), ((x) fVar.f66523d).f413877e);
        this.f301451a.resume();
        return null;
    }
}

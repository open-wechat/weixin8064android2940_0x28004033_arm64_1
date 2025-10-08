package j72;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.ws1;
import y62.wk;

/* loaded from: classes3.dex */
public final class m implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f278256a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q01.b f278257b;

    public m(q qVar, q01.b bVar) {
        this.f278256a = qVar;
        this.f278257b = bVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        if (z16) {
            q qVar = this.f278256a;
            wk wkVar = qVar.f278306e;
            ws1 ws1Var = wkVar.f432085v;
            if (ws1Var == null || ld2.u.d(wkVar, kotlinx.coroutines.p1.f293216c, null, new l(qVar, this.f278257b, ws1Var, null), 2, null) == null) {
                m2.e(qVar.f278307f, "post addr but lotteryInfo is empty!", null);
            }
        }
    }
}

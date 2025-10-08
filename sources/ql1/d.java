package ql1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import nl.w;
import r53.j4;
import wq4.b4;

/* loaded from: classes9.dex */
public final class d implements j4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f337989a;

    public d(e eVar) {
        this.f337989a = eVar;
    }

    @Override // r53.j4
    public void a(i8 i8Var, b4 b4Var) {
        m2.j(this.f337989a.x(), "[notifyNewMsg] msg=" + i8Var + " addMsg=" + b4Var, null);
        w.e("newMsgByp");
    }

    @Override // r53.j4
    public void b() {
        m2.j(this.f337989a.x(), "flushNotifyAllMsg", null);
    }
}

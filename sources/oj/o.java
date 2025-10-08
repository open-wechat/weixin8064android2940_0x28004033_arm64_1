package oj;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import nl.w;
import r53.j4;
import wq4.b4;

/* loaded from: classes9.dex */
public final class o implements j4 {

    /* renamed from: a */
    public final /* synthetic */ p f320212a;

    public o(p pVar) {
        this.f320212a = pVar;
    }

    @Override // r53.j4
    public void a(i8 i8Var, b4 b4Var) {
        m2.j(this.f320212a.f320213h, "[notifyNewMsg] msg=" + i8Var + " addMsg=" + b4Var, null);
        w.e("newMsgMagic");
    }

    @Override // r53.j4
    public void b() {
        m2.j(this.f320212a.f320213h, "flushNotifyAllMsg", null);
    }
}

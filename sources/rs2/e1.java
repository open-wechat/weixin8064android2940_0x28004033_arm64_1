package rs2;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.service.z4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import h21.b5;
import h21.m3;
import java.util.List;
import r53.i3;

/* loaded from: classes9.dex */
public class e1 extends js2.g {

    /* renamed from: q */
    public fs2.w f349024q;

    /* renamed from: r */
    public long f349025r;

    /* renamed from: s */
    public String f349026s;

    /* renamed from: t */
    public CharSequence f349027t;

    /* renamed from: u */
    public CharSequence f349028u;

    /* renamed from: v */
    public CharSequence f349029v;

    /* renamed from: w */
    public List f349030w;

    /* renamed from: x */
    public final c1 f349031x;

    /* renamed from: y */
    public final d1 f349032y;

    public e1(int i16) {
        super(16, i16);
        this.f349031x = new c1(this, this.f283910h);
        this.f349032y = new d1(this);
    }

    @Override // js2.g
    public void a(Context context, js2.e eVar, Object... objArr) {
        String strL2;
        d1 d1Var = (d1) eVar;
        fs2.w wVar = this.f349024q;
        i8 i8VarCh = sn0.g0.ch(wVar.f233145e, wVar.f233144d);
        if (i8VarCh == null) {
            m2.s("MicroMsg.FTSServiceNotifyMsgContentDataItem", "msg info is null", null);
            return;
        }
        vn0.c cVarA = vn0.c.a(i8VarCh.j());
        this.f349025r = i8VarCh.getMsgId();
        this.f349026s = cVarA.f384993b;
        if (((com.tencent.mm.plugin.biz.a) ((ui1.l) bv4.n0.c(ui1.l.class))).fa(this.f349026s)) {
            b5 b5VarDa = ((m3) ((z4) bv4.n0.c(z4.class))).da(this.f349026s);
            strL2 = b5VarDa == null ? this.f349026s : b5VarDa.field_nickname;
        } else {
            d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().n(this.f349026s, true);
            strL2 = d3VarN == null ? this.f349026s : d3VarN.l2();
        }
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        float textSize = d1Var.f349013c.getTextSize();
        ((w90.e) xVar).getClass();
        this.f349027t = com.tencent.mm.pluginsdk.ui.span.a0.n(context, strL2, textSize);
        this.f349028u = cVarA.f384994c;
        this.f349029v = qp4.m1.f(context, this.f349024q.f233146f, true);
        this.f349030w = cVarA.f385000i;
    }

    @Override // js2.g
    public int h() {
        return this.f349024q.f233158r;
    }

    @Override // js2.g
    public js2.f i() {
        return this.f349031x;
    }
}

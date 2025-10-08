package oh3;

import com.tencent.mm.storage.i8;
import java.io.IOException;
import java.util.List;
import org.xml.sax.SAXException;
import r53.i3;
import wq4.tl0;

/* loaded from: classes7.dex */
public class f2 implements ow.f {

    /* renamed from: a */
    public final /* synthetic */ int f319681a;

    /* renamed from: b */
    public final /* synthetic */ long f319682b;

    /* renamed from: c */
    public final /* synthetic */ rn0.q f319683c;

    /* renamed from: d */
    public final /* synthetic */ String f319684d;

    /* renamed from: e */
    public final /* synthetic */ tl0 f319685e;

    /* renamed from: f */
    public final /* synthetic */ i8 f319686f;

    public f2(int i16, long j16, rn0.q qVar, String str, tl0 tl0Var, i8 i8Var) {
        this.f319681a = i16;
        this.f319682b = j16;
        this.f319683c = qVar;
        this.f319684d = str;
        this.f319685e = tl0Var;
        this.f319686f = i8Var;
    }

    @Override // ow.f
    public void a(int i16, String str, List list) throws SAXException, IOException {
        String str2;
        tl0 tl0Var;
        if (i16 == 0) {
            int i17 = this.f319681a;
            long j16 = this.f319682b;
            rn0.q qVar = this.f319683c;
            g2.d(i17, j16, qVar.m(), qVar.k(), this.f319684d, this.f319685e);
            return;
        }
        String str3 = this.f319684d;
        long j17 = this.f319682b;
        i8 i8Var = this.f319686f;
        if (-3200 != i16) {
            i8Var.C1(5);
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().vb(j17, i8Var, true);
            g2.b(str3, str);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RecordMsgLogic", "errcode equals %s, errMsg:%s, msgId:%s, toUser:%s", Integer.valueOf(i16), str, Long.valueOf(j17), str3);
        g2.a(j17, i8Var);
        int i18 = this.f319681a;
        long j18 = this.f319682b;
        String str4 = this.f319684d;
        rn0.q qVarU = rn0.q.u(i8Var.j());
        b0 b0VarX = g2.x(qVarU);
        if (b0VarX != null) {
            String str5 = b0VarX.f319627a;
            tl0Var = b0VarX.f319629c;
            str2 = str5;
        } else {
            str2 = "";
            tl0Var = null;
        }
        g2.d(i18, j18, qVarU.m(), str2, str4, tl0Var);
        ((u1) ((a80.i) bv4.n0.c(a80.i.class))).f319851d.put(Long.valueOf(j17), str3);
    }
}

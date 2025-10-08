package oh3;

import com.tencent.mm.storage.i8;
import java.io.IOException;
import java.util.List;
import java.util.Random;
import org.xml.sax.SAXException;
import r53.i3;
import wq4.s95;
import wq4.tl0;

/* loaded from: classes7.dex */
public class e2 implements ow.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f319668a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i8 f319669b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f319670c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rn0.q f319671d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s95 f319672e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ tl0 f319673f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f319674g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ i8 f319675h;

    public e2(long j16, i8 i8Var, String str, rn0.q qVar, s95 s95Var, tl0 tl0Var, boolean z16, i8 i8Var2) {
        this.f319668a = j16;
        this.f319669b = i8Var;
        this.f319670c = str;
        this.f319671d = qVar;
        this.f319672e = s95Var;
        this.f319673f = tl0Var;
        this.f319674g = z16;
        this.f319675h = i8Var2;
    }

    @Override // ow.f
    public void a(int i16, String str, List list) throws SAXException, IOException {
        String str2;
        tl0 tl0Var;
        String str3;
        i8 i8Var = this.f319669b;
        if (i16 == 0) {
            g2.e(this.f319668a, i8Var.V0(), i8Var.getMsgId(), this.f319670c, this.f319671d, this.f319672e, this.f319673f, this.f319674g);
            return;
        }
        String str4 = this.f319670c;
        i8 i8Var2 = this.f319675h;
        long j16 = this.f319668a;
        if (-3200 != i16) {
            i8Var2.C1(5);
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().vb(j16, i8Var2, true);
            g2.b(str4, str);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RecordMsgLogic", "errcode equals %s, errMsg:%s, msgId:%s, toUser:%s", Integer.valueOf(i16), str, Long.valueOf(j16), str4);
        g2.a(j16, i8Var2);
        String strV0 = i8Var.V0();
        long msgId = i8Var.getMsgId();
        rn0.q qVarU = rn0.q.u(i8Var2.j());
        b0 b0VarX = g2.x(qVarU);
        if (b0VarX != null) {
            str2 = b0VarX.f319627a;
            str3 = b0VarX.f319628b;
            tl0Var = b0VarX.f319629c;
        } else {
            str2 = "";
            tl0Var = null;
            str3 = "";
        }
        mh3.b0 b0Var = new mh3.b0();
        b0Var.field_msgId = j16;
        b0Var.field_oriMsgId = msgId;
        b0Var.field_oriMsgTalker = strV0;
        b0Var.field_toUser = str4;
        b0Var.field_title = qVarU.f347423f;
        b0Var.field_desc = str2;
        b0Var.field_dataProto = tl0Var;
        b0Var.field_type = 0;
        b0Var.field_favFrom = str3;
        b0Var.field_localId = new Random().nextInt(2147483645) + 1;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgLogic", "summerrecord Normal RecordMsgStorage insert ret:%b, id:%d, oriMsgId:%d localid:%d", Boolean.valueOf(((c2) ((lh3.i) ((mh3.q) bv4.n0.c(mh3.q.class))).Ma()).insert(b0Var)), Long.valueOf(j16), Long.valueOf(msgId), Integer.valueOf(b0Var.field_localId));
        ((lh3.i) ((mh3.q) bv4.n0.c(mh3.q.class))).Ka().f(b0Var, this.f319674g);
        ((u1) ((a80.i) bv4.n0.c(a80.i.class))).f319851d.put(Long.valueOf(j16), str4);
    }
}

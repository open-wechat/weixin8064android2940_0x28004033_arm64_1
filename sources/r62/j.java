package r62;

import android.app.Activity;
import android.content.Context;
import android.os.ResultReceiver;
import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.finder.live.plugin.s3;
import com.tencent.mm.plugin.finder.live.view.k0;
import com.tencent.mm.plugin.finder.live.widget.m5;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import md2.k4;
import oh5.f0;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.f5;
import pp2.qa;
import qb2.dd;
import qb2.e4;
import qb2.fd;
import qb2.nc;
import qb2.w4;
import rb2.f2;
import wq4.a72;
import wq4.bk1;
import wq4.hz1;
import wq4.jd1;
import y42.l0;
import y42.t2;
import yc2.h0;
import yc2.i4;
import zd2.e6;
import zd2.t4;
import zd2.v0;
import zd2.x0;

/* loaded from: classes3.dex */
public final class j implements a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ tb2.e f342836a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f342837b;

    public j(tb2.e eVar, l lVar) {
        this.f342836a = eVar;
        this.f342837b = lVar;
    }

    @Override // r62.a
    public void a(fd msg, int i16) {
        kotlin.jvm.internal.o.g(msg, "msg");
        w4 w4VarA3 = this.f342837b.A3();
        w4VarA3.getClass();
        if (msg.l() < w4VarA3.f335057d) {
            return;
        }
        if (msg.l() == w4VarA3.f335057d) {
            m2.j("Finder.FinderLiveCommentStickyHelper", "onDescShow only update pos new:" + i16 + " old:" + w4VarA3.f335056c, null);
            w4VarA3.f335056c = i16;
            return;
        }
        if (w4VarA3.f335058e) {
            m2.j("Finder.FinderLiveCommentStickyHelper", "cancel current sticky desc when new comes", null);
            w4VarA3.f335058e = false;
            di5.p pVar = w4VarA3.f335061h;
            if (pVar != null) {
                pVar.invoke(Integer.valueOf(w4VarA3.f335056c), Boolean.FALSE);
            }
        }
        w4VarA3.f335056c = i16;
        boolean z16 = x8.f182599a;
        w4VarA3.f335055b = System.currentTimeMillis();
        w4VarA3.f335057d = msg.l();
        w4VarA3.f335059f = true;
        w4VarA3.f335060g = false;
        m2.j("Finder.FinderLiveCommentStickyHelper", "onDescShow may sticky desc: targetStickyCommentMsgIndex:" + w4VarA3.f335056c + " targetStickyCommentMsgStartShowTime:" + w4VarA3.f335055b + " targetStickyCommentMsgSeq:" + w4VarA3.f335057d, null);
    }

    @Override // r62.a
    public List b() {
        return ((v0) this.f342836a.a(v0.class)).W3;
    }

    @Override // r62.a
    public void c(String str) {
        ((e6) this.f342836a.a(e6.class)).f443753h.postValue(str);
    }

    @Override // r62.a
    public void d(View view, jd1 msgJumpInfo) throws JSONException {
        s3 s3Var;
        m5 m5Var;
        s3 s3Var2;
        m5 m5Var2;
        String report_info;
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(msgJumpInfo, "msgJumpInfo");
        l lVar = this.f342837b;
        m2.j(lVar.f342839f, "onCustomClick msgJumpInfo:" + msgJumpInfo.toJSON(), null);
        int integer = msgJumpInfo.getInteger(0);
        f0 f0Var = f0.f319900a;
        if (integer == 1) {
            bk1 bk1Var = (bk1) msgJumpInfo.getCustom(1);
            if (bk1Var != null) {
                nc ncVar = nc.f334681a;
                k0 k0Var = nc.f334687d;
                if (k0Var == null || (s3Var2 = (s3) k0Var.getPlugin(s3.class)) == null || (m5Var2 = s3Var2.D) == null) {
                    f0Var = null;
                } else {
                    m5Var2.k(bk1Var);
                }
                if (f0Var != null) {
                    return;
                }
            }
            m2.j(lVar.f342839f, "onCustomClick wording_info null", null);
            nc ncVar2 = nc.f334681a;
            k0 k0Var2 = nc.f334687d;
            if (k0Var2 == null || (s3Var = (s3) k0Var2.getPlugin(s3.class)) == null || (m5Var = s3Var.D) == null) {
                return;
            }
            m5Var.k(null);
            return;
        }
        if (integer != 2) {
            m2.j(lVar.f342839f, "onCustomClick jump_type invalid:" + msgJumpInfo.getInteger(0), null);
            return;
        }
        FinderJumpInfo finderJumpInfo = (FinderJumpInfo) msgJumpInfo.getCustom(2);
        if (finderJumpInfo != null) {
            ((f5) n0.c(f5.class)).getClass();
            Context context = view.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            t2 t2Var = t2.f429717a;
            l0 l0Var = new l0(finderJumpInfo);
            l0Var.f429624n = 0;
            t2.g(t2Var, context, l0Var, 0, null, 8, null);
            FinderJumpInfo finderJumpInfo2 = (FinderJumpInfo) msgJumpInfo.getCustom(2);
            if ((finderJumpInfo2 != null ? finderJumpInfo2.getReport_info() : null) != null) {
                FinderJumpInfo finderJumpInfo3 = (FinderJumpInfo) msgJumpInfo.getCustom(2);
                if (finderJumpInfo3 == null || (report_info = finderJumpInfo3.getReport_info()) == null) {
                    report_info = "";
                }
                boolean z16 = new lf0.g(report_info).optInt("platform_reminder_notification_biz_type", 0) == 2;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("type", 2);
                jSONObject.put("card_type", z16 ? 2 : 1);
                String str = lVar.f342839f;
                StringBuilder sb6 = new StringBuilder("report anchor platform notice comment type = 2, cardType = ");
                sb6.append(z16 ? 2 : 1);
                sb6.append(", report str = ");
                sb6.append(jSONObject);
                m2.j(str, sb6.toString(), null);
                bv4.m mVarC = n0.c(h0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                qa.L6((qa) mVarC, i4.f434000d2, jSONObject.toString(), null, 4, null);
            }
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.j(lVar.f342839f, "onCustomClick jump_info null", null);
        }
    }

    @Override // r62.a
    public void e(Activity context, hz1 luckyMoneySendInfo, ResultReceiver resultReceiver, di5.l lVar) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(luckyMoneySendInfo, "luckyMoneySendInfo");
        dd ddVarK = nc.f334681a.k(this.f342836a);
        if (ddVarK != null) {
            ((e4) ddVarK).S(context, luckyMoneySendInfo, resultReceiver, lVar);
        }
    }

    @Override // r62.a
    public void f(boolean z16) {
        ((t4) this.f342836a.a(t4.class)).f444096t = z16;
    }

    @Override // r62.a
    public int g() {
        return this.f342837b.f342842i;
    }

    @Override // r62.a
    public boolean h(int i16) {
        Boolean bool = (Boolean) ((LinkedHashMap) ((t4) this.f342836a.a(t4.class)).f444098v).get(Integer.valueOf(i16));
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    @Override // r62.a
    public a72 i() {
        return ((v0) this.f342836a.a(v0.class)).R3;
    }

    @Override // r62.a
    public void j(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        k4.f304092a.n1(context, this.f342836a);
    }

    @Override // r62.a
    public boolean k(int i16) {
        w4 w4VarA3 = this.f342837b.A3();
        return w4VarA3.f335058e && w4VarA3.f335056c == i16;
    }

    @Override // r62.a
    public Set l() {
        return ((t4) this.f342836a.a(t4.class)).f444097u;
    }

    @Override // r62.a
    public void m(boolean z16, int i16) {
        t4 t4Var = (t4) this.f342836a.a(t4.class);
        t4Var.f444098v.put(Integer.valueOf(i16), Boolean.valueOf(z16));
    }

    @Override // r62.a
    public k0 n() {
        nc ncVar = nc.f334681a;
        return nc.f334687d;
    }

    @Override // r62.a
    public boolean o() {
        return ((v0) this.f342836a.a(v0.class)).E3();
    }

    @Override // r62.a
    public boolean p() {
        nc ncVar = nc.f334681a;
        return nc.f334689e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // r62.a
    public void q(Context context, String str) {
        kotlin.jvm.internal.o.g(context, "context");
        tb2.e eVar = this.f342836a;
        ma5.g gVarJ = new f2(((x0) eVar.a(x0.class)).f444317q.getLong(0), ((x0) eVar.a(x0.class)).f444313m, ((x0) eVar.a(x0.class)).f444321u, ((x0) eVar.a(x0.class)).f444314n, str).j();
        if (context instanceof MMActivity) {
            gVarJ.m((c65.b) context);
        }
    }

    @Override // r62.a
    public boolean r(LinkedList linkedList) {
        return k4.f304092a.e2(this.f342836a, linkedList);
    }

    @Override // r62.a
    public String s() {
        return ((v0) this.f342836a.a(v0.class)).f444185n;
    }
}

package s62;

import b32.s1;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlinx.coroutines.flow.g3;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;
import qb2.fd;
import qb2.u8;
import qb2.vc;
import wq4.id1;
import wq4.jd1;
import wq4.ku1;
import wq4.vb1;
import wq4.xa1;
import yc2.i4;
import zd2.t4;

/* loaded from: classes3.dex */
public final class o extends r62.s {

    /* renamed from: c, reason: collision with root package name */
    public final String f352221c;

    /* renamed from: d, reason: collision with root package name */
    public String f352222d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f352221c = "LiveCommonSysMsgInterceptor";
    }

    @Override // r62.s
    public void d(LinkedList msgList) throws JSONException {
        FinderJumpInfo finderJumpInfo;
        FinderJumpInfo finderJumpInfo2;
        kotlin.jvm.internal.o.g(msgList, "msgList");
        xa1 xa1Var = (xa1) ph5.n0.i0(msgList);
        if (xa1Var == null) {
            return;
        }
        int integer = xa1Var.getInteger(1);
        Object obj = null;
        if (integer == 20072) {
            if (kotlin.jvm.internal.o.b(this.f352222d, xa1Var.getString(2))) {
                return;
            }
            this.f352222d = xa1Var.getString(2);
            vb1 vb1Var = new vb1();
            com.tencent.mm.protobuf.g byteString = xa1Var.getByteString(4);
            if (byteString != null) {
                vb1Var.parseFrom(byteString.g());
            }
            m2.j(this.f352221c, "from msg commonSysMsg content: " + vb1Var.getString(0), null);
            String string = vb1Var.getString(0);
            if (string != null && string.length() != 0) {
                i = 0;
            }
            if (i == 0) {
                u8 u8Var = u8.f334992a;
                tb2.e eVar = this.f342852a;
                String string2 = vb1Var.getString(0);
                if (eVar != null) {
                    List list = ((t4) eVar.a(t4.class)).f444085f;
                    kotlin.jvm.internal.o.f(list, "<get-msgList>(...)");
                    synchronized (list) {
                        Iterator it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            if (wk5.i0.o(((fd) next).j(), string2, false, 2, null)) {
                                obj = next;
                                break;
                            }
                        }
                    }
                    if (((fd) obj) == null || kc.c() - qb2.t4.f334942d >= 30000) {
                        ku1 ku1Var = new ku1();
                        ku1Var.set(3, 10001);
                        ku1Var.set(2, string2);
                        ((t4) eVar.a(t4.class)).f444085f.add(new vc(ku1Var));
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (integer != 20108) {
            return;
        }
        id1 id1Var = new id1();
        com.tencent.mm.protobuf.g byteString2 = xa1Var.getByteString(4);
        if (byteString2 != null) {
            id1Var.parseFrom(byteString2.g());
        }
        long j16 = xa1Var.getLong(12);
        m2.j(this.f352221c, "from msg commonSysMsg notification content: " + id1Var.getString(1) + ", color:" + id1Var.getString(2) + ", seq:" + j16 + ", badge=" + id1Var.getString(5) + ", source:" + id1Var.getInteger(3), null);
        String string3 = id1Var.getString(1);
        if (string3 == null || string3.length() == 0) {
            return;
        }
        vc vcVarA = vc.f335029j.a(id1Var, Long.valueOf(j16));
        if (vcVarA.s()) {
            s1 s1VarB = b32.h.f11556a.b(((zd2.v0) this.f342852a.a(zd2.v0.class)).f444185n);
            vcVarA.D(s1VarB != null ? b32.d.i(s1VarB) : null, 3);
        }
        if (id1Var.getInteger(4) == 1) {
            m2.j(this.f352221c, "from msg commonSysMsg notification content, FloatTop", null);
            ((g3) ((zd2.v0) this.f342852a.a(zd2.v0.class)).P1).i(vcVarA);
        }
        ((t4) this.f342852a.a(t4.class)).f444085f.add(vcVarA);
        jd1 jd1Var = (jd1) id1Var.getCustom(6);
        if (((jd1Var == null || (finderJumpInfo2 = (FinderJumpInfo) jd1Var.getCustom(2)) == null) ? null : finderJumpInfo2.getReport_info()) != null) {
            jd1 jd1Var2 = (jd1) id1Var.getCustom(6);
            boolean z16 = new lf0.g((jd1Var2 == null || (finderJumpInfo = (FinderJumpInfo) jd1Var2.getCustom(2)) == null) ? null : finderJumpInfo.getReport_info()).optInt("platform_reminder_notification_biz_type", 0) == 2;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", 1);
            jSONObject.put("card_type", z16 ? 2 : 1);
            String str = this.f352221c;
            StringBuilder sb6 = new StringBuilder("report anchor platform notice comment type = 1, cardType = ");
            sb6.append(z16 ? 2 : 1);
            sb6.append(", report str = ");
            sb6.append(jSONObject);
            m2.j(str, sb6.toString(), null);
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa.L6((qa) mVarC, i4.f434000d2, jSONObject.toString(), null, 4, null);
        }
    }

    @Override // r62.s
    public int[] g() {
        return new int[]{20072, 20108};
    }
}

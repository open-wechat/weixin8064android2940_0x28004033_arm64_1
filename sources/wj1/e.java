package wj1;

import com.tencent.mm.autogen.events.BizFansNeedCheckFansNotifyEvent;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import nt0.kc;
import ol1.x;
import ph5.d0;
import rj1.z0;
import uj1.t;
import wk5.n0;
import wq4.o3;
import wq4.yo;
import xj1.s;

/* loaded from: classes9.dex */
public final class e extends ql1.e implements x {

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f392493m = oh5.h.a(d.f392492d);

    @Override // ql1.e
    public boolean A(Object obj, o3 rawBypMsg) {
        boolean z16;
        xj1.l localSessionInfo = (xj1.l) obj;
        kotlin.jvm.internal.o.g(localSessionInfo, "localSessionInfo");
        kotlin.jvm.internal.o.g(rawBypMsg, "rawBypMsg");
        try {
        } catch (IOException e16) {
            m2.e("BizFans.BizFansUtil", "pb parse error: " + e16, null);
        }
        if (rawBypMsg.f406214g != null) {
            yo yoVar = new yo();
            yoVar.parseFrom(rawBypMsg.f406214g.g());
            z16 = yoVar.f415371e;
        } else {
            z16 = false;
        }
        if (z16) {
            rawBypMsg.f406215h = false;
        }
        String str = rawBypMsg.f406212e;
        String strV = v(rawBypMsg);
        String strW = w(rawBypMsg);
        localSessionInfo.field_sessionId = str;
        localSessionInfo.field_talker = strW;
        localSessionInfo.field_senderUserName = strV;
        return true;
    }

    @Override // ql1.e, ol1.c
    public boolean b(o3 rawBypMsg) {
        kotlin.jvm.internal.o.g(rawBypMsg, "rawBypMsg");
        if (rawBypMsg.f406215h) {
            BizFansNeedCheckFansNotifyEvent bizFansNeedCheckFansNotifyEvent = new BizFansNeedCheckFansNotifyEvent();
            bizFansNeedCheckFansNotifyEvent.f51350g.f214193a = w(rawBypMsg);
            bizFansNeedCheckFansNotifyEvent.e();
        }
        return super.b(rawBypMsg);
    }

    @Override // ol1.c
    public int n() {
        return 16;
    }

    @Override // ol1.c
    public int o() {
        return 13;
    }

    @Override // ol1.c
    public void q(List list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(w((o3) it.next()));
        }
        uj1.k kVar = uj1.k.f373408a;
        String strW = n0.W(v((o3) list.get(0)), "@bizfansmsg");
        t tVar = (t) ((oh5.n) uj1.k.f373409b).getValue();
        tVar.getClass();
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            tVar.a((String) it5.next(), Boolean.FALSE);
        }
        tVar.b(strW);
    }

    @Override // ql1.e
    public Object u(String sessionId) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        return z0.ga().x0(sessionId);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ce  */
    @Override // ql1.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean y(wq4.o3 r9) throws java.lang.IllegalAccessException, java.io.IOException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            r8 = this;
            java.lang.String r0 = "rawBypMsg"
            kotlin.jvm.internal.o.g(r9, r0)
            wq4.b4 r0 = r9.f406211d
            wq4.oh5 r0 = r0.f395285f
            java.lang.String r0 = yy0.j1.g(r0)
            java.lang.String r1 = "@bizfansmsg"
            boolean r0 = kotlin.jvm.internal.o.b(r0, r1)
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L22
            xj1.h r0 = rj1.z0.fa()
            r0.x0()
        L1f:
            r0 = r2
            goto Lcc
        L22:
            wq4.b4 r0 = r9.f406211d
            int r3 = r0.f395286g
            r4 = 10002(0x2712, float:1.4016E-41)
            if (r3 != r4) goto Lcb
            wq4.oh5 r0 = r0.f395287h
            java.lang.String r0 = yy0.j1.g(r0)
            if (r0 == 0) goto L3b
            int r3 = r0.length()
            if (r3 != 0) goto L39
            goto L3b
        L39:
            r3 = r1
            goto L3c
        L3b:
            r3 = r2
        L3c:
            java.lang.String r4 = r8.f337990h
            r5 = 0
            if (r3 == 0) goto L48
            java.lang.String r0 = "msg content is null"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r0, r5)
            goto L1f
        L48:
            java.lang.String r3 = "sysmsg"
            java.util.Map r0 = com.tencent.mm.sdk.platformtools.da.c(r0, r3, r5)
            if (r0 == 0) goto L5a
            boolean r3 = r0.isEmpty()
            if (r3 == 0) goto L58
            goto L5a
        L58:
            r3 = r1
            goto L5b
        L5a:
            r3 = r2
        L5b:
            if (r3 == 0) goto L64
            java.lang.String r0 = "values content is null"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r0, r5)
            goto L1f
        L64:
            java.lang.String r3 = ".sysmsg.$type"
            java.lang.Object r6 = r0.get(r3)
            java.lang.String r7 = "bizfansmsg_markread"
            boolean r6 = kotlin.jvm.internal.o.b(r6, r7)
            if (r6 == 0) goto Lb1
            java.lang.String r6 = ".sysmsg.markread.msgid"
            java.lang.Object r6 = r0.get(r6)
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            if (r6 == 0) goto L85
            int r6 = r6.length()
            if (r6 != 0) goto L83
            goto L85
        L83:
            r6 = r1
            goto L86
        L85:
            r6 = r2
        L86:
            if (r6 != 0) goto Lb1
            xj1.h r0 = rj1.z0.fa()
            java.lang.String r3 = r9.f406212e
            java.lang.String r6 = "msg_session_id"
            kotlin.jvm.internal.o.f(r3, r6)
            r0.G0(r3)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "clean session "
            r0.<init>(r3)
            java.lang.String r3 = r9.f406212e
            r0.append(r3)
            java.lang.String r3 = " read dot."
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r4, r0, r5)
            goto L1f
        Lb1:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "unknown type: "
            r6.<init>(r7)
            java.lang.Object r0 = r0.get(r3)
            java.lang.String r0 = (java.lang.String) r0
            r6.append(r0)
            java.lang.String r0 = r6.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r4, r0, r5)
            goto L1f
        Lcb:
            r0 = r1
        Lcc:
            if (r0 != 0) goto Ld4
            boolean r9 = super.y(r9)
            if (r9 == 0) goto Ld5
        Ld4:
            r1 = r2
        Ld5:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: wj1.e.y(wq4.o3):boolean");
    }

    @Override // ql1.e
    public void z(Object obj, String sessionId) {
        xj1.l session = (xj1.l) obj;
        kotlin.jvm.internal.o.g(session, "session");
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        Object value = ((oh5.n) this.f392493m).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        xj1.n nVar = (xj1.n) value;
        String field_talker = session.field_talker;
        kotlin.jvm.internal.o.f(field_talker, "field_talker");
        s sVar = s.f424087d;
        String field_senderUserName = session.field_senderUserName;
        kotlin.jvm.internal.o.f(field_senderUserName, "field_senderUserName");
        xj1.l lVar = new xj1.l();
        lVar.field_sessionId = sessionId;
        lVar.field_talker = field_talker;
        lVar.field_updateTime = kc.c();
        lVar.field_senderUserName = field_senderUserName;
        boolean zReplace = nVar.replace(lVar, false);
        if (zReplace) {
            nVar.f424082e.remove(lVar.field_talker + '_' + lVar.field_senderUserName);
            nVar.f424083f.remove(sessionId);
            nVar.doNotify(lVar.field_sessionId);
        }
        m2.j("BizFans.SessionStorage", "[replaceSessionInfo] source=" + sVar + ", ret=" + zReplace + ", sessionId=" + sessionId + ", talker=" + field_talker + " type=0", null);
    }
}

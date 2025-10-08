package nz3;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.n2;
import com.tencent.mm.plugin.sns.ui.ws;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import gl.m6;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import ph5.n0;
import r53.i3;
import rg0.j1;
import wq4.i24;
import wq4.mv5;
import wq4.q84;
import wq4.r84;
import wq4.sy5;

/* loaded from: classes4.dex */
public class p extends m6 {
    public static final /* synthetic */ int P1 = 0;
    public Boolean A1;
    public String B1;
    public Boolean C1;
    public Boolean D1;
    public Boolean E1;
    public CharSequence F1;
    public Boolean G1;
    public Boolean H1;
    public long L1;

    /* renamed from: v1 */
    public Boolean f315621v1;

    /* renamed from: w1 */
    public String f315622w1;

    /* renamed from: x1 */
    public Boolean f315623x1;

    /* renamed from: y1 */
    public String f315625y1;

    /* renamed from: z1 */
    public String f315626z1;

    /* renamed from: y0 */
    public final oh5.g f315624y0 = oh5.h.a(new j(this));

    /* renamed from: l1 */
    public final oh5.g f315614l1 = oh5.h.a(new k(this));

    /* renamed from: p1 */
    public final oh5.g f315615p1 = oh5.h.a(new m(this));

    /* renamed from: q1 */
    public final oh5.g f315616q1 = oh5.h.a(new g(this));

    /* renamed from: r1 */
    public final oh5.g f315617r1 = oh5.h.a(new h(this));

    /* renamed from: s1 */
    public final oh5.g f315618s1 = oh5.h.a(new e(this));

    /* renamed from: t1 */
    public final oh5.g f315619t1 = oh5.h.a(new f(this));

    /* renamed from: u1 */
    public final oh5.g f315620u1 = oh5.h.a(new l(this));
    public final oh5.g I1 = oh5.h.a(new i(this));
    public final oh5.g J1 = oh5.h.a(new n(this));
    public final oh5.g K1 = oh5.h.a(new o(this));
    public final oh5.g M1 = oh5.h.a(new b(this));
    public final oh5.g N1 = oh5.h.a(new d(this));
    public final oh5.g O1 = oh5.h.a(new c(this));

    public p() {
        J0(0);
        L0(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x00fd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void A1() {
        /*
            Method dump skipped, instructions count: 274
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nz3.p.A1():void");
    }

    public final void C1() {
        SnsMethodCalculate.markStartTimeMs("setupWithUserInfo", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        SnsObject snsObjectH1 = h1();
        if (snsObjectH1.WithUserList.size() > 0) {
            if (!kotlin.jvm.internal.o.b(fz3.d.f234378a.k(), snsObjectH1.Username)) {
                Iterator<mv5> it = snsObjectH1.WithUserList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (kotlin.jvm.internal.o.b(fz3.d.f234378a.k(), it.next().f405204d)) {
                        Boolean bool = Boolean.TRUE;
                        this.A1 = bool;
                        this.C1 = bool;
                        break;
                    }
                }
            } else {
                this.A1 = Boolean.TRUE;
                StringBuffer stringBuffer = new StringBuffer();
                Iterator<mv5> it5 = snsObjectH1.WithUserList.iterator();
                boolean z16 = false;
                while (it5.hasNext()) {
                    mv5 next = it5.next();
                    if (z16) {
                        stringBuffer.append(",  ");
                    } else {
                        stringBuffer.append("  ");
                        z16 = true;
                    }
                    String str = next.f405205e;
                    if (str != null) {
                        stringBuffer.append(str);
                    } else {
                        d3 d3VarF0 = ((u1) ((i3) j1.s(i3.class))).fa().f0(next.f405204d);
                        stringBuffer.append(d3VarF0 == null ? next.f405204d : d3VarF0.l2());
                    }
                }
                this.B1 = stringBuffer.toString();
            }
        } else {
            this.A1 = Boolean.FALSE;
        }
        SnsMethodCalculate.markEndTimeMs("setupWithUserInfo", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
    }

    public final int O0() {
        SnsMethodCalculate.markStartTimeMs("emoticonCmtCnt", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        Iterator it = getCommentList().iterator();
        int i16 = 0;
        while (it.hasNext()) {
            if (n2.f161365d.m((mv5) it.next())) {
                i16++;
            }
        }
        SnsMethodCalculate.markEndTimeMs("emoticonCmtCnt", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        return i16;
    }

    public final String P0() {
        SnsMethodCalculate.markStartTimeMs("getAddressText", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        if (this.f315622w1 == null) {
            v1();
        }
        String str = this.f315622w1;
        SnsMethodCalculate.markEndTimeMs("getAddressText", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        return str;
    }

    public final CharSequence Q0() {
        SnsMethodCalculate.markStartTimeMs("getAppNameText", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        if (this.F1 == null) {
            y1();
        }
        CharSequence charSequence = this.F1;
        SnsMethodCalculate.markEndTimeMs("getAppNameText", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        return charSequence;
    }

    public final d3 R0() {
        SnsMethodCalculate.markStartTimeMs("getContact", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        d3 d3VarF0 = ((u1) ((i3) j1.s(i3.class))).fa().f0(getUserName());
        SnsMethodCalculate.markEndTimeMs("getContact", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        return d3VarF0;
    }

    public final String S0() {
        SnsMethodCalculate.markStartTimeMs("getContentByteMd5", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        if (this.f315626z1 == null) {
            this.f315626z1 = rj.k.g(E0()) + rj.k.g(D0());
        }
        String str = this.f315626z1;
        SnsMethodCalculate.markEndTimeMs("getContentByteMd5", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        return str;
    }

    public final String V0() {
        String userName;
        SnsMethodCalculate.markStartTimeMs("getDisplayName", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        d3 d3VarR0 = R0();
        if (d3VarR0 == null || (userName = d3VarR0.l2()) == null) {
            userName = getUserName();
        }
        SnsMethodCalculate.markEndTimeMs("getDisplayName", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        return userName;
    }

    public final q84 W0() {
        SnsMethodCalculate.markStartTimeMs("getFirstMedia", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        List listA = dx3.f.a(m1());
        if (listA.isEmpty()) {
            m2.e("MicroMsg.Improve.SnsInfo", "checkAndLoadThumb error,empty list", null);
            SnsMethodCalculate.markEndTimeMs("getFirstMedia", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
            return null;
        }
        q84 q84Var = (q84) n0.V(listA);
        SnsMethodCalculate.markEndTimeMs("getFirstMedia", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        return q84Var;
    }

    public final b65.c Y0() {
        SnsMethodCalculate.markStartTimeMs("getLikeUserList", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        Object value = ((oh5.n) this.N1).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        b65.c cVar = (b65.c) value;
        SnsMethodCalculate.markEndTimeMs("getLikeUserList", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        return cVar;
    }

    public final long Z0() {
        SnsMethodCalculate.markStartTimeMs("getLocalIDNumber", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        long jLongValue = ((Number) ((oh5.n) this.f315618s1).getValue()).longValue();
        SnsMethodCalculate.markEndTimeMs("getLocalIDNumber", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        return jLongValue;
    }

    public final String c1() {
        SnsMethodCalculate.markStartTimeMs("getLocalIDString", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        Object value = ((oh5.n) this.f315619t1).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        String str = (String) value;
        SnsMethodCalculate.markEndTimeMs("getLocalIDString", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        return str;
    }

    public final String d1() {
        SnsMethodCalculate.markStartTimeMs("getMainContent", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        String str = (String) ((oh5.n) this.f315616q1).getValue();
        SnsMethodCalculate.markEndTimeMs("getMainContent", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        return str;
    }

    public final Boolean e1() {
        SnsMethodCalculate.markStartTimeMs("getShowGroupEnable", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        if (this.G1 == null) {
            this.G1 = Boolean.FALSE;
            SnsObject snsObjectH1 = h1();
            if (getUserName() != null && kotlin.jvm.internal.o.b(getUserName(), fz3.d.f234378a.k())) {
                boolean z16 = true;
                boolean z17 = (getLocalPrivate() & 1) != 0;
                int i16 = snsObjectH1.ExtFlag;
                SnsMethodCalculate.markStartTimeMs("checkEnableShowGroupByExtFlag", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
                if ((i16 & 3) != 3 && (i16 & 5) != 5 && (i16 & 1025) != 1025 && (i16 & 513) != 513) {
                    z16 = false;
                }
                SnsMethodCalculate.markEndTimeMs("checkEnableShowGroupByExtFlag", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
                if (z16 && !z17) {
                    this.G1 = Boolean.TRUE;
                }
            }
        }
        Boolean bool = this.G1;
        SnsMethodCalculate.markEndTimeMs("getShowGroupEnable", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        return bool;
    }

    public final String f1() {
        SnsMethodCalculate.markStartTimeMs("getSnsIDString", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        Object value = ((oh5.n) this.f315624y0).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        String str = (String) value;
        SnsMethodCalculate.markEndTimeMs("getSnsIDString", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        return str;
    }

    public final SnsInfo g1() {
        SnsMethodCalculate.markStartTimeMs("getSnsInfo", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        SnsInfo snsInfo = (SnsInfo) ((oh5.n) this.f315614l1).getValue();
        SnsMethodCalculate.markEndTimeMs("getSnsInfo", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        return snsInfo;
    }

    public final LinkedList getCommentList() {
        SnsMethodCalculate.markStartTimeMs("getCommentList", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        Object value = ((oh5.n) this.M1).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        LinkedList linkedList = (LinkedList) value;
        SnsMethodCalculate.markEndTimeMs("getCommentList", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        return linkedList;
    }

    public final r84 getPostInfo() {
        SnsMethodCalculate.markStartTimeMs("getPostInfo", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        r84 r84Var = (r84) ((oh5.n) this.I1).getValue();
        SnsMethodCalculate.markEndTimeMs("getPostInfo", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        return r84Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0039 A[Catch: Exception -> 0x005c, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x005c, blocks: (B:21:0x0010, B:23:0x001f, B:25:0x002e, B:27:0x0039), top: B:34:0x0010 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.mm.protocal.protobuf.SnsObject h1() {
        /*
            r8 = this;
            java.lang.String r0 = "getSnsObject"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            int r2 = com.tencent.mm.plugin.sns.model.s5.f154916d
            java.lang.String r2 = "getMergeSnsObject"
            java.lang.String r3 = "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r3)
            java.util.Map r4 = com.tencent.mm.plugin.sns.model.s5.f154918f     // Catch: java.lang.Exception -> L5c
            java.lang.String r5 = r8.S0()     // Catch: java.lang.Exception -> L5c
            r6 = r4
            java.util.concurrent.ConcurrentHashMap r6 = (java.util.concurrent.ConcurrentHashMap) r6     // Catch: java.lang.Exception -> L5c
            boolean r5 = r6.containsKey(r5)     // Catch: java.lang.Exception -> L5c
            if (r5 == 0) goto L39
            java.lang.String r5 = r8.S0()     // Catch: java.lang.Exception -> L5c
            r6 = r4
            java.util.concurrent.ConcurrentHashMap r6 = (java.util.concurrent.ConcurrentHashMap) r6     // Catch: java.lang.Exception -> L5c
            java.lang.Object r5 = r6.get(r5)     // Catch: java.lang.Exception -> L5c
            com.tencent.mm.protocal.protobuf.SnsObject r5 = (com.tencent.mm.protocal.protobuf.SnsObject) r5     // Catch: java.lang.Exception -> L5c
            if (r5 == 0) goto L39
            com.tencent.mm.plugin.sns.model.i4 r4 = com.tencent.mm.plugin.sns.model.l4.Hb()     // Catch: java.lang.Exception -> L5c
            r4.t(r5)     // Catch: java.lang.Exception -> L5c
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
            goto L75
        L39:
            com.tencent.mm.protocal.protobuf.SnsObject r5 = new com.tencent.mm.protocal.protobuf.SnsObject     // Catch: java.lang.Exception -> L5c
            r5.<init>()     // Catch: java.lang.Exception -> L5c
            byte[] r6 = r8.D0()     // Catch: java.lang.Exception -> L5c
            com.tencent.mm.protobuf.f r5 = r5.parseFrom(r6)     // Catch: java.lang.Exception -> L5c
            com.tencent.mm.protocal.protobuf.SnsObject r5 = (com.tencent.mm.protocal.protobuf.SnsObject) r5     // Catch: java.lang.Exception -> L5c
            java.lang.String r6 = r8.S0()     // Catch: java.lang.Exception -> L5c
            java.util.concurrent.ConcurrentHashMap r4 = (java.util.concurrent.ConcurrentHashMap) r4     // Catch: java.lang.Exception -> L5c
            r4.put(r6, r5)     // Catch: java.lang.Exception -> L5c
            com.tencent.mm.plugin.sns.model.i4 r4 = com.tencent.mm.plugin.sns.model.l4.Hb()     // Catch: java.lang.Exception -> L5c
            r4.t(r5)     // Catch: java.lang.Exception -> L5c
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
            goto L75
        L5c:
            r4 = move-exception
            java.lang.String r5 = "SnsObject parseFrom error"
            java.lang.String r6 = "MicroMsg.SnsInfoStorageLogic"
            r7 = 0
            com.tencent.mm.sdk.platformtools.m2.e(r6, r5, r7)
            r5 = 0
            java.lang.Object[] r5 = new java.lang.Object[r5]
            java.lang.String r7 = ""
            com.tencent.mm.sdk.platformtools.m2.n(r6, r4, r7, r5)
            com.tencent.mm.protocal.protobuf.SnsObject r5 = new com.tencent.mm.protocal.protobuf.SnsObject
            r5.<init>()
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
        L75:
            java.lang.String r2 = "getMergeSnsObject(...)"
            kotlin.jvm.internal.o.f(r5, r2)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: nz3.p.h1():com.tencent.mm.protocal.protobuf.SnsObject");
    }

    public final String i1() {
        SnsMethodCalculate.markStartTimeMs("getSnsTableId", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        Object value = ((oh5.n) this.f315620u1).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        String str = (String) value;
        SnsMethodCalculate.markEndTimeMs("getSnsTableId", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        return str;
    }

    public final boolean isAd() {
        SnsMethodCalculate.markStartTimeMs("isAd", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        SnsMethodCalculate.markStartTimeMs("isSourceExist", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        boolean z16 = (getSourceType() & 32) > 0;
        SnsMethodCalculate.markEndTimeMs("isSourceExist", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        SnsMethodCalculate.markEndTimeMs("isAd", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        return z16;
    }

    public final boolean isDieItem() {
        SnsMethodCalculate.markStartTimeMs("isDieItem", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        boolean z16 = (getLocalFlag() & 32) > 0 && G0() == 0;
        SnsMethodCalculate.markEndTimeMs("isDieItem", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        return z16;
    }

    public final boolean isInValid() {
        SnsMethodCalculate.markStartTimeMs("isInValid", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        boolean z16 = G0() == 0;
        SnsMethodCalculate.markEndTimeMs("isInValid", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        return z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean isSecurityNeedVerifyDieItem() {
        /*
            r4 = this;
            java.lang.String r0 = "isSecurityNeedVerifyDieItem"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            boolean r2 = r4.isDieItem()
            if (r2 == 0) goto L20
            wq4.r84 r2 = r4.getPostInfo()
            int r2 = r2.R
            r3 = 1
            if (r2 != r3) goto L20
            wq4.r84 r2 = r4.getPostInfo()
            boolean r2 = r2.S
            if (r2 != 0) goto L20
            goto L21
        L20:
            r3 = 0
        L21:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: nz3.p.isSecurityNeedVerifyDieItem():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean isSecurityPassDieItem() {
        /*
            r4 = this;
            java.lang.String r0 = "isSecurityPassDieItem"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            boolean r2 = r4.isDieItem()
            if (r2 == 0) goto L20
            wq4.r84 r2 = r4.getPostInfo()
            int r2 = r2.R
            r3 = 1
            if (r2 != r3) goto L20
            wq4.r84 r2 = r4.getPostInfo()
            boolean r2 = r2.S
            if (r2 == 0) goto L20
            goto L21
        L20:
            r3 = 0
        L21:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: nz3.p.isSecurityPassDieItem():boolean");
    }

    public final boolean isWsFold() {
        SnsMethodCalculate.markStartTimeMs("isWsFold", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        boolean z16 = (getLocalFlag() & 1024) > 0;
        SnsMethodCalculate.markEndTimeMs("isWsFold", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        return z16;
    }

    public final String l1() {
        SnsMethodCalculate.markStartTimeMs("getTimeString", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        String strA = ws.a(a3.f181960a, getCreateTime() * 1000);
        kotlin.jvm.internal.o.f(strA, "formatSnsTimeInTimeLine(...)");
        SnsMethodCalculate.markEndTimeMs("getTimeString", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        return strA;
    }

    public final TimeLineObject m1() {
        SnsMethodCalculate.markStartTimeMs("getTimelineObject", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        TimeLineObject timeLineObject = (TimeLineObject) ((oh5.n) this.f315615p1).getValue();
        SnsMethodCalculate.markEndTimeMs("getTimelineObject", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        return timeLineObject;
    }

    public final com.tencent.mm.plugin.sns.storage.n2 p1() {
        SnsMethodCalculate.markStartTimeMs("getWsFoldDetail", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        com.tencent.mm.plugin.sns.storage.n2 n2Var = (com.tencent.mm.plugin.sns.storage.n2) ((oh5.n) this.J1).getValue();
        SnsMethodCalculate.markEndTimeMs("getWsFoldDetail", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        return n2Var;
    }

    public final sy5 r1() {
        SnsMethodCalculate.markStartTimeMs("getWsGroupStruct", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        sy5 sy5Var = (sy5) ((oh5.n) this.K1).getValue();
        SnsMethodCalculate.markEndTimeMs("getWsGroupStruct", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        return sy5Var;
    }

    @Override // gl.m6
    public void setCreateTime(int i16) {
        SnsMethodCalculate.markStartTimeMs("setCreateTime", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        if (i16 - getCreateTime() >= 180 || i16 - getCreateTime() < 0) {
            super.setCreateTime(i16);
            setHead(SnsInfo.formatUnixTime(i16));
            SnsMethodCalculate.markEndTimeMs("setCreateTime", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        } else {
            if (getHead() == 0) {
                setHead(SnsInfo.formatUnixTime(getCreateTime()));
            }
            SnsMethodCalculate.markEndTimeMs("setCreateTime", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        }
    }

    public final int t1() {
        SnsMethodCalculate.markStartTimeMs("imageCmtCnt", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        Iterator it = getCommentList().iterator();
        int i16 = 0;
        while (it.hasNext()) {
            if (n2.f161365d.n((mv5) it.next())) {
                i16++;
            }
        }
        SnsMethodCalculate.markEndTimeMs("imageCmtCnt", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        return i16;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        String str = "ImproveInfo(name=" + V0() + ", snsID='" + f1() + "', ad:" + isAd() + ", time:" + l1() + " rowid=" + Z0() + ", createTime=" + getCreateTime() + " localFlag=" + getLocalFlag() + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        return str;
    }

    public final boolean u1() {
        SnsMethodCalculate.markStartTimeMs("isMe", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        if (getUserName() == null || !kotlin.jvm.internal.o.b(getUserName(), fz3.d.f234378a.k())) {
            SnsMethodCalculate.markEndTimeMs("isMe", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
            return false;
        }
        SnsMethodCalculate.markEndTimeMs("isMe", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        return true;
    }

    public final void v1() {
        SnsMethodCalculate.markStartTimeMs("setupAddressInfo", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        TimeLineObject timeLineObjectM1 = m1();
        if (timeLineObjectM1 == null) {
            SnsMethodCalculate.markEndTimeMs("setupAddressInfo", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
            return;
        }
        i24 i24Var = timeLineObjectM1.Location;
        String str = i24Var != null ? i24Var.f401272f : null;
        String str2 = i24Var != null ? i24Var.f401273g : null;
        if (x8.K0(str2)) {
            this.f315622w1 = str;
            this.f315621v1 = Boolean.FALSE;
        } else {
            if (G0() == 0 && !x8.K0(str)) {
                str2 = str + '\u00b7' + str2;
            }
            this.f315622w1 = str2;
            this.f315621v1 = Boolean.TRUE;
        }
        SnsMethodCalculate.markEndTimeMs("setupAddressInfo", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x01b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void y1() {
        /*
            Method dump skipped, instructions count: 473
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nz3.p.y1():void");
    }
}

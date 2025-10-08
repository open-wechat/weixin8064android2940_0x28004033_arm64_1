package hy3;

import android.content.Context;
import android.database.Cursor;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.plugin.sns.model.b7;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.storage.a2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.pp;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.h7;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import nr3.b0;
import pw3.x0;
import tv0.w;

/* loaded from: classes4.dex */
public abstract class a extends b {
    public final byte[] A;
    public final HashMap B;
    public final HashMap C;
    public final List D;

    /* renamed from: o */
    public pp f265694o;

    /* renamed from: p */
    public Context f265695p;

    /* renamed from: q */
    public int f265696q;

    /* renamed from: r */
    public String f265697r;

    /* renamed from: s */
    public h7 f265698s;

    /* renamed from: t */
    public volatile String f265699t;

    /* renamed from: u */
    public volatile String f265700u;

    /* renamed from: v */
    public volatile String f265701v;

    /* renamed from: w */
    public volatile String f265702w;

    /* renamed from: x */
    public volatile String f265703x;

    /* renamed from: y */
    public boolean f265704y;

    /* renamed from: z */
    public volatile boolean f265705z;

    public a(SnsInfo snsInfo) {
        super(snsInfo);
        this.f265696q = (int) (System.currentTimeMillis() / 1000);
        this.f265699t = "";
        this.f265700u = "";
        this.f265701v = "";
        this.f265702w = "";
        this.f265703x = "";
        this.f265704y = false;
        this.f265705z = false;
        this.A = new byte[0];
        this.B = new HashMap();
        this.C = new HashMap();
        this.D = new ArrayList();
        k(true);
    }

    @Override // hy3.b
    public void A(String str) {
        SnsMethodCalculate.markStartTimeMs("setUpLimitSeq", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
        synchronized (this.A) {
            try {
                this.f265703x = str;
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("setUpLimitSeq", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("setUpLimitSeq", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
    }

    public void D() {
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
        if (!this.f265704y) {
            SnsMethodCalculate.markStartTimeMs("initData", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
            synchronized (this.A) {
                try {
                    m2.j("MicroMsg.SnsTimeLineVendingSide", "updateDownLimitSeq by initData", null);
                    if (x8.K0(r())) {
                        this.f265702w = B(0L, this.f265702w);
                    }
                } catch (Throwable th6) {
                    SnsMethodCalculate.markEndTimeMs("initData", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
                    throw th6;
                }
            }
            SnsMethodCalculate.markEndTimeMs("initData", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
            this.f265704y = true;
        }
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
    }

    @Override // com.tencent.mm.vending.base.Vending
    public void applyChangeSynchronized(Object obj) {
        SnsMethodCalculate.markStartTimeMs("applyChangeSynchronized", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
        SnsMethodCalculate.markStartTimeMs("applyChangeSynchronized", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
        c();
        this.f420908i = (Cursor) obj;
        SnsMethodCalculate.markEndTimeMs("applyChangeSynchronized", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
        SnsMethodCalculate.markEndTimeMs("applyChangeSynchronized", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
    }

    @Override // x55.c
    public Object d(Object obj, Cursor cursor) {
        SnsMethodCalculate.markStartTimeMs("convertFrom", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
        SnsInfo snsInfo = (SnsInfo) obj;
        SnsMethodCalculate.markStartTimeMs("convertFrom", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
        if (snsInfo == null) {
            snsInfo = new SnsInfo();
        }
        snsInfo.convertFrom(cursor);
        SnsMethodCalculate.markEndTimeMs("convertFrom", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
        SnsMethodCalculate.markEndTimeMs("convertFrom", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
        return snsInfo;
    }

    @Override // com.tencent.mm.vending.base.Vending
    public void destroyAsynchronous() {
        SnsMethodCalculate.markStartTimeMs("destroyAsynchronous", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
        c();
        xg0.c.f423322b.a();
        this.B.clear();
        this.f265695p = null;
        this.f265694o = null;
        this.f265698s = null;
        this.f420906g = null;
        SnsMethodCalculate.markEndTimeMs("destroyAsynchronous", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
    }

    @Override // x55.c
    public Cursor j() {
        int iN2;
        int i16;
        String str;
        int i17;
        int i18;
        SnsMethodCalculate.markStartTimeMs("prepareCursorAsynchronous", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
        long jCurrentTimeMillis = System.currentTimeMillis();
        D();
        if (x8.K0(r())) {
            iN2 = l4.ic().N2(q());
            i16 = 0;
        } else {
            a2 a2VarIc = l4.ic();
            String strQ = q();
            String strR = r();
            a2VarIc.getClass();
            SnsMethodCalculate.markStartTimeMs("getLastAndFirstTime", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
            int[] iArr = new int[2];
            boolean zY4 = a2VarIc.y4(strR);
            a2VarIc.C3();
            if (a2VarIc.y4(strQ)) {
                str = "select *,rowid from SnsInfo  where  (sourceType & 2 != 0 )  AND " + a2VarIc.X1(strQ);
            } else {
                str = "select *,rowid from SnsInfo  where  (sourceType & 2 != 0 ) ";
            }
            if (zY4) {
                str = str + " AND " + a2VarIc.i2(strR);
            }
            String str2 = (str + " AND  (snsId != 0 ) ") + a2.f156201p;
            Cursor cursorA = a2VarIc.f156212d.a(str2, null, 2);
            if (cursorA.moveToFirst()) {
                SnsInfo snsInfo = new SnsInfo();
                snsInfo.convertFrom(cursorA);
                i17 = snsInfo.field_createTime;
            } else {
                i17 = 0;
            }
            if (zY4 && cursorA.moveToLast()) {
                SnsInfo snsInfo2 = new SnsInfo();
                snsInfo2.convertFrom(cursorA);
                i18 = snsInfo2.field_createTime;
            } else {
                i18 = 0;
            }
            cursorA.close();
            m2.j("MicroMsg.SnsInfoStorage", "getLastAndFirstTime " + str2 + " downCreatetime " + i17 + " upCreatetime " + i18, null);
            iArr[0] = i17;
            iArr[1] = i18;
            SnsMethodCalculate.markEndTimeMs("getLastAndFirstTime", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
            int i19 = iArr[0];
            i16 = iArr[1];
            iN2 = i19;
        }
        m2.j("MicroMsg.SnsTimeLineVendingSide", "create time sql %s to %s getLimitSeq() %s", Integer.valueOf(this.f265696q), Integer.valueOf(iN2), q());
        try {
            b0.a(this.f265696q, iN2, this.f265697r);
        } catch (Throwable th6) {
            m2.e("MicroMsg.SnsTimeLineVendingSide", "checkDeleteExpireAdByPage exp=" + th6.toString(), null);
        }
        this.f265696q = iN2;
        m2.j("MicroMsg.SnsTimeLineVendingSide", "up:%s, down:%s, upCreateTime:%s, downCreateTime:%s", Long.valueOf(x0.E0(r())), Long.valueOf(x0.E0(q())), Integer.valueOf(i16), Integer.valueOf(iN2));
        Cursor cursorR1 = l4.ic().r1(q(), r(), iN2, i16);
        m2.j("MicroMsg.SnsTimeLineVendingSide", "prepareCursorAsynchronous %s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        SnsMethodCalculate.markStartTimeMs("onCursorResetFinish", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
        w.d(500);
        SnsMethodCalculate.markEndTimeMs("onCursorResetFinish", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
        b7 b7VarNc = l4.Nc();
        b7VarNc.getClass();
        SnsMethodCalculate.markStartTimeMs("resetCursorSnsIdCache", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
        if (b7VarNc.f154294b) {
            ((HashMap) b7VarNc.f154304l).clear();
        }
        SnsMethodCalculate.markEndTimeMs("resetCursorSnsIdCache", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
        SnsMethodCalculate.markEndTimeMs("prepareCursorAsynchronous", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
        return cursorR1;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00a6  */
    @Override // hy3.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void p() {
        /*
            Method dump skipped, instructions count: 317
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: hy3.a.p():void");
    }

    @Override // hy3.b
    public String q() {
        SnsMethodCalculate.markStartTimeMs("getLimitSeq", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
        String str = this.f265702w;
        SnsMethodCalculate.markEndTimeMs("getLimitSeq", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
        return str;
    }

    @Override // hy3.b
    public String r() {
        SnsMethodCalculate.markStartTimeMs("getUpLimitSeq", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
        String str = this.f265703x;
        SnsMethodCalculate.markEndTimeMs("getUpLimitSeq", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
        return str;
    }

    @Override // hy3.b
    public void v() {
        SnsMethodCalculate.markStartTimeMs("resetSize", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
        looperCheckForVending();
        m2.j("MicroMsg.SnsTimeLineVendingSide", "resetSize %s", Boolean.valueOf(this.f265705z));
        if (this.f265705z) {
            SnsMethodCalculate.markEndTimeMs("resetSize", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
            return;
        }
        synchronized (this.A) {
            try {
                m2.j("MicroMsg.SnsTimeLineVendingSide", "updateDownLimitSeq by resetSize", null);
                this.f265702w = B(0L, this.f265702w);
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("resetSize", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("resetSize", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
    }

    @Override // hy3.b
    public void w(String str) {
        SnsMethodCalculate.markStartTimeMs("setLimitSeq", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
        synchronized (this.A) {
            try {
                this.f265702w = str;
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("setLimitSeq", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("setLimitSeq", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
    }

    @Override // hy3.b
    public void x(String str) {
        SnsMethodCalculate.markStartTimeMs("setRespMinSeq", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
        this.f265699t = str;
        SnsMethodCalculate.markEndTimeMs("setRespMinSeq", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
    }

    @Override // hy3.b
    public void y(String str) {
        SnsMethodCalculate.markStartTimeMs("setUnreadBottomSeq", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
        m2.j("MicroMsg.SnsTimeLineVendingSide", "setUnreadBottomSeq:[%s, %s]", str, Long.valueOf(x0.E0(str)));
        this.f265700u = str;
        SnsMethodCalculate.markEndTimeMs("setUnreadBottomSeq", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
    }

    @Override // hy3.b
    public void z(String str) {
        SnsMethodCalculate.markStartTimeMs("setUnreadTopSeq", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
        m2.j("MicroMsg.SnsTimeLineVendingSide", "setUnreadTopSeq:[%s, %s]", str, Long.valueOf(x0.E0(str)));
        this.f265701v = str;
        SnsMethodCalculate.markEndTimeMs("setUnreadTopSeq", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
    }
}

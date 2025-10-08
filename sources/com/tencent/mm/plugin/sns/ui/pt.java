package com.tencent.mm.plugin.sns.ui;

import android.database.Cursor;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes4.dex */
public class pt implements eh {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsUIAction f160295a;

    public pt(SnsUIAction snsUIAction) {
        this.f160295a = snsUIAction;
    }

    public boolean a(long j16, boolean z16) throws NoSuchAlgorithmException {
        boolean z17;
        SnsInfo snsInfo;
        SnsMethodCalculate.markStartTimeMs("onLike", "com.tencent.mm.plugin.sns.ui.SnsUIAction$2");
        SnsUIAction snsUIAction = this.f160295a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsActivity", "friend like %s, %s, %s", SnsUIAction.e(snsUIAction), Long.valueOf(j16), Boolean.valueOf(z16));
        if (!com.tencent.mm.storage.d3.d4(SnsUIAction.e(snsUIAction))) {
            if (z16) {
                SnsInfo snsInfo2 = new SnsInfo();
                snsInfo2.field_snsId = j16;
                snsInfo2.field_userName = SnsUIAction.e(snsUIAction);
                TimeLineObject timeLineObjectH = tv0.y.h();
                timeLineObjectH.UserName = SnsUIAction.e(snsUIAction);
                snsInfo2.setTimeLine(timeLineObjectH);
                String strE = SnsUIAction.e(snsUIAction);
                int i16 = com.tencent.mm.plugin.sns.model.s5.f154916d;
                SnsMethodCalculate.markStartTimeMs("getInfoByName", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
                com.tencent.mm.plugin.sns.storage.a2 a2VarIc = com.tencent.mm.plugin.sns.model.l4.ic();
                a2VarIc.getClass();
                SnsMethodCalculate.markStartTimeMs("getCursorByUserName", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
                Cursor cursorV2 = a2VarIc.v2(true, strE, 1, false, "", 0, 0);
                SnsMethodCalculate.markEndTimeMs("getCursorByUserName", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
                if (cursorV2.getCount() == 0) {
                    cursorV2.close();
                    SnsMethodCalculate.markEndTimeMs("getInfoByName", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
                    snsInfo = null;
                } else {
                    cursorV2.moveToFirst();
                    snsInfo = new SnsInfo();
                    snsInfo.convertFrom(cursorV2);
                    if (!cursorV2.isClosed()) {
                        cursorV2.close();
                    }
                    SnsMethodCalculate.markEndTimeMs("getInfoByName", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
                }
                if (snsInfo == null || snsInfo.isExtFlag()) {
                    com.tencent.mm.plugin.sns.model.d6.n(snsInfo2, 1, null, 0);
                } else {
                    com.tencent.mm.plugin.sns.model.d6.n(snsInfo2, 5, null, 0);
                }
                SnsUIAction.f(snsUIAction);
            }
            com.tencent.mm.plugin.sns.storage.s1 s1VarS0 = com.tencent.mm.plugin.sns.model.l4.Rb().S0(SnsUIAction.e(snsUIAction));
            if (s1VarS0.field_snsBgId == j16) {
                s1VarS0.field_isLike = z16;
                z17 = false;
                com.tencent.mm.plugin.sns.model.l4.Rb().e1(s1VarS0, false);
            }
            com.tencent.mm.plugin.sns.statistics.l0.f155111l0.B().f57858l = 1L;
            SnsMethodCalculate.markEndTimeMs("onLike", "com.tencent.mm.plugin.sns.ui.SnsUIAction$2");
            return z17;
        }
        if (z16) {
            com.tencent.mm.plugin.sns.storage.y1 y1VarR0 = com.tencent.mm.plugin.sns.model.l4.hc().R0(SnsUIAction.e(snsUIAction));
            rg0.j1.i();
            rg0.j1.n().f345592b.g(new com.tencent.mm.plugin.sns.model.o3(SnsUIAction.e(snsUIAction), y1VarR0));
            SnsMethodCalculate.markStartTimeMs("setLike", "com.tencent.mm.plugin.sns.storage.SnsExt");
            y1VarR0.field_local_flag |= 2;
            SnsMethodCalculate.markEndTimeMs("setLike", "com.tencent.mm.plugin.sns.storage.SnsExt");
            com.tencent.mm.plugin.sns.model.l4.hc().c2(y1VarR0);
            SnsUIAction.f(snsUIAction);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsActivity", "openIM friend like %s", SnsUIAction.e(snsUIAction));
        z17 = false;
        com.tencent.mm.plugin.sns.statistics.l0.f155111l0.B().f57858l = 1L;
        SnsMethodCalculate.markEndTimeMs("onLike", "com.tencent.mm.plugin.sns.ui.SnsUIAction$2");
        return z17;
    }
}

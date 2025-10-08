package com.tencent.mm.accessibility.feature;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import iw1.e0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import nt0.kc;
import oy1.e;
import rg0.j1;
import vn4.a;
import wk5.i0;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u000e\u0010\u000fJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002J\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\b8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\b8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\b\r\u0010\n\u00a8\u0006\u0010"}, d2 = {"Lcom/tencent/mm/accessibility/feature/AccConfigManager;", "", "Lvn4/a;", "msg", "", "onReceiveStrikeMsg", "getConfigData", "tryGetExptConfig", "", "TAG", "Ljava/lang/String;", AccConfigManager.MMKVName_AccConfig, AccConfigManager.MMKVKey_ConfigXml, AccConfigManager.MMKVKey_ReceiveTime, "<init>", "()V", "feature-autoaccessibility_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class AccConfigManager {
    public static final AccConfigManager INSTANCE = new AccConfigManager();
    private static final String MMKVKey_ConfigXml = "MMKVKey_ConfigXml";
    private static final String MMKVKey_ReceiveTime = "MMKVKey_ReceiveTime";
    private static final String MMKVName_AccConfig = "MMKVName_AccConfig";
    private static final String TAG = "MicroMsg.AccConfigManager";

    private AccConfigManager() {
    }

    public final a getConfigData() {
        if (!r4.H(MMKVName_AccConfig).f(MMKVKey_ConfigXml)) {
            m2.e(TAG, "getConfigData err: no sec data", null);
            return tryGetExptConfig();
        }
        long jC = kc.c();
        String string = r4.H(MMKVName_AccConfig).getString(MMKVKey_ConfigXml, "");
        long j16 = r4.H(MMKVName_AccConfig).getLong(MMKVKey_ReceiveTime, 0L);
        if ((string == null || string.length() == 0) || j16 <= 0) {
            m2.e(TAG, "getConfigData err: data illegal.. configXml:" + string + " receiveTimeMs:" + j16 + ' ', null);
            return null;
        }
        a aVar = new a();
        aVar.fromXml(string);
        if (jC - j16 <= aVar.r()) {
            m2.j(TAG, "getConfigData suc: " + string + " => " + aVar.toXml(), null);
            return aVar;
        }
        m2.j(TAG, "getConfigData err: data has expired.. accStrikeMsg.expiredDuration:" + aVar.r() + " receiveTimeMs:" + j16 + " curServiceTimeMs:" + jC, null);
        r4.H(MMKVName_AccConfig).d();
        return null;
    }

    public final boolean onReceiveStrikeMsg(a msg) {
        o.g(msg, "msg");
        if (!j1.a()) {
            m2.j(TAG, "onReceiveStrikeMsg err: account not ready", null);
            return false;
        }
        long jC = kc.c();
        String xml = msg.toXml();
        r4.H(MMKVName_AccConfig).putString(MMKVKey_ConfigXml, xml);
        r4.H(MMKVName_AccConfig).putLong(MMKVKey_ReceiveTime, jC);
        m2.j(TAG, "onReceiveStrikeMsg suc: time=" + jC + " xml=" + xml, null);
        return true;
    }

    public final a tryGetExptConfig() {
        String strIa = ((e) ((e0) n0.c(e0.class))).Ia("clicfg_acc_strike_xml", "");
        o.d(strIa);
        if (wk5.n0.K(strIa) || !i0.w(strIa, "<", false)) {
            m2.e(TAG, "tryGetExptConfig err: no expt data: ".concat(strIa), null);
            return null;
        }
        a aVar = new a();
        aVar.fromXml(strIa);
        m2.j(TAG, "tryGetExptConfig suc:" + strIa + " => " + aVar.toXml(), null);
        return aVar;
    }
}

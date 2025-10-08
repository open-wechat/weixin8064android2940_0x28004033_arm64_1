package com.tencent.mm.plugin.finder.live.view;

import android.database.Cursor;
import java.util.Map;
import java.util.Set;
import wq4.bs1;

/* loaded from: classes3.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final h0 f109982d = new h0();

    public h0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        z52.j jVar;
        boolean z16;
        dd2.i iVar = (dd2.i) ((oh5.n) ((com.tencent.mm.feature.finder.live.v4) bv4.n0.c(com.tencent.mm.feature.finder.live.v4.class)).f63102t).getValue();
        for (Map.Entry entry : iVar.f210254f.entrySet()) {
            long jLongValue = ((Number) entry.getKey()).longValue();
            Set set = (Set) entry.getValue();
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveLuckyMoneyStorage", "saveCacheInternal: liveId:" + jLongValue, null);
            String strConcat = "SELECT * FROM FinderLiveLuckyMoneyInfo where FinderLiveLuckyMoneyInfo.liveId=".concat(ah0.v.t(jLongValue));
            ht4.i0 i0Var = iVar.f210253e;
            Cursor cursorA = i0Var.a(strConcat, null, 2);
            boolean zReplace = false;
            if (cursorA.moveToNext()) {
                jVar = new z52.j();
                jVar.convertFrom(cursorA);
                z16 = false;
            } else {
                z52.j jVar2 = new z52.j();
                jVar2.field_liveId = ah0.v.t(jLongValue);
                jVar2.field_luckyMoneyData = new bs1().toByteArray();
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveLuckyMoneyStorage", "create new luckyMoneyInfo:" + jVar2, null);
                jVar = jVar2;
                z16 = true;
            }
            bs1 bs1Var = new bs1();
            byte[] bArr = jVar.field_luckyMoneyData;
            if (bArr != null) {
                try {
                    bs1Var.parseFrom(bArr);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                }
            }
            bs1Var.getList(1).addAll(set);
            jVar.field_luckyMoneyData = bs1Var.toByteArray();
            cursorA.close();
            if (!z16) {
                zReplace = iVar.replace(jVar);
            } else if (i0Var.c("FinderLiveLuckyMoneyInfo", "liveId", jVar.convertTo()) > 0) {
                zReplace = true;
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveLuckyMoneyStorage", "saveCache result:" + zReplace, null);
        }
        return oh5.f0.f319900a;
    }
}

package p62;

import android.database.Cursor;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Set;
import wq4.bs1;

/* loaded from: classes3.dex */
public final class v3 {
    public v3(kotlin.jvm.internal.i iVar) {
    }

    public final void a(long j16) {
        z52.j jVar;
        dd2.i iVar = (dd2.i) ((oh5.n) ((com.tencent.mm.feature.finder.live.v4) bv4.n0.c(com.tencent.mm.feature.finder.live.v4.class)).f63102t).getValue();
        iVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveLuckyMoneyStorage", "initCache: liveId:" + j16, null);
        Cursor cursorA = iVar.f210253e.a("SELECT * FROM FinderLiveLuckyMoneyInfo where FinderLiveLuckyMoneyInfo.liveId=".concat(ah0.v.t(j16)), null, 2);
        if (cursorA.moveToNext()) {
            jVar = new z52.j();
            jVar.convertFrom(cursorA);
        } else {
            jVar = null;
        }
        bs1 bs1Var = new bs1();
        byte[] bArr = jVar != null ? jVar.field_luckyMoneyData : null;
        if (bArr != null) {
            try {
                bs1Var.parseFrom(bArr);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            }
        }
        Set setSynchronizedSet = Collections.synchronizedSet(new HashSet());
        LinkedList list = bs1Var.getList(1);
        kotlin.jvm.internal.o.f(list, "getOpenedIdList(...)");
        setSynchronizedSet.addAll(list);
        iVar.f210254f.put(Long.valueOf(j16), setSynchronizedSet);
        cursorA.close();
    }
}

package tw3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import ht4.o0;
import ht4.u0;

/* loaded from: classes8.dex */
public final class h implements o0 {

    /* renamed from: d, reason: collision with root package name */
    public static final h f367548d = new h();

    @Override // ht4.o0
    public final void onNotifyChange(String str, u0 u0Var) {
        SnsMethodCalculate.markStartTimeMs("onNotifyChange", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher$onStorageChange$1");
        m2.j("MicroMsg.SnsKeywordMatcher", "receive SnsKeyWordsStorage change, reload data.", null);
        m.c();
        SnsMethodCalculate.markEndTimeMs("onNotifyChange", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher$onStorageChange$1");
    }
}

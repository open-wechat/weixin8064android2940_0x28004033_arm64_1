package tw3;

import android.os.SystemClock;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.u2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Objects;
import kotlin.jvm.internal.q;
import oh5.f0;
import wk5.i0;
import wk5.p;
import wk5.t;

/* loaded from: classes8.dex */
public final class i extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f367549d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(String str) {
        super(0);
        this.f367549d = str;
    }

    @Override // di5.a
    public Object invoke() {
        u2 u2Var;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher$putMatchContent$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher$putMatchContent$1");
        String str = this.f367549d;
        if (str != null) {
            m mVar = m.f367553a;
            SnsMethodCalculate.markStartTimeMs("access$matchContent", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher");
            SnsMethodCalculate.markStartTimeMs("matchContent", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher");
            boolean z16 = x8.f182599a;
            SystemClock.elapsedRealtime();
            c cVar = new c(str, new ArrayList());
            vk5.j jVar = new vk5.j((vk5.k) t.b(m.f367560h, str, 0, 2, null));
            while (jVar.hasNext()) {
                wk5.q qVar = (wk5.q) ((wk5.m) jVar.next());
                Collection collection = qVar.f393306c;
                if (collection != null && ((ph5.b) collection).d() > 1) {
                    wk5.k kVarE = ((p) qVar.f393306c).e(1);
                    if (i0.o(kVarE != null ? kVarE.f393295a : null, qVar.c(), false, 2, null)) {
                        Objects.toString(qVar.b());
                        qVar.c();
                    }
                }
                SnsMethodCalculate.markStartTimeMs("getContentMatchList", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher$SnsInfoMatchResult");
                SnsMethodCalculate.markEndTimeMs("getContentMatchList", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher$SnsInfoMatchResult");
                cVar.f367532b.add(new a(qVar.b().f280342d, qVar.b().f280343e, qVar.c()));
                Objects.toString(qVar.b());
                qVar.c();
            }
            synchronized (m.f367555c) {
                try {
                    u2Var = m.f367554b;
                } catch (Throwable th6) {
                    SnsMethodCalculate.markEndTimeMs("matchContent", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher");
                    throw th6;
                }
            }
            SystemClock.elapsedRealtime();
            u2Var.size();
            SnsMethodCalculate.markEndTimeMs("matchContent", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher");
            SnsMethodCalculate.markEndTimeMs("access$matchContent", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher");
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher$putMatchContent$1");
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher$putMatchContent$1");
        return f0Var;
    }
}

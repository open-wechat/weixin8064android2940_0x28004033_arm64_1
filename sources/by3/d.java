package by3;

import com.tencent.mm.modelbase.f;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.ResultKt;
import kotlinx.coroutines.q;
import kotlinx.coroutines.r;
import oh5.f0;

/* loaded from: classes4.dex */
public final class d implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f18657a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f18658b;

    public d(e eVar, q qVar) {
        this.f18657a = eVar;
        this.f18658b = qVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        SnsMethodCalculate.markStartTimeMs("call", "com.tencent.mm.plugin.sns.storage.cover.cgi.SnsCgi$await$2$cgi$1");
        f fVar = (f) obj;
        SnsMethodCalculate.markStartTimeMs("call", "com.tencent.mm.plugin.sns.storage.cover.cgi.SnsCgi$await$2$cgi$1");
        SnsMethodCalculate.markStartTimeMs("access$getTAG$p", "com.tencent.mm.plugin.sns.storage.cover.cgi.SnsCgi");
        e eVar = this.f18657a;
        String str = eVar.f18659m;
        SnsMethodCalculate.markEndTimeMs("access$getTAG$p", "com.tencent.mm.plugin.sns.storage.cover.cgi.SnsCgi");
        m2.j(str, "scene:" + eVar.f66557f.f66622c + " errType:" + fVar.f66520a + " errCode:" + fVar.f66521b, null);
        int i16 = fVar.f66520a;
        q qVar = this.f18658b;
        if (i16 == 0 && fVar.f66521b == 0 && fVar.f66523d != null) {
            fVar.f66525f.dead();
            Result.Companion companion = Result.INSTANCE;
            ((r) qVar).resumeWith(Result.m311constructorimpl(fVar.f66523d));
            SnsMethodCalculate.markEndTimeMs("call", "com.tencent.mm.plugin.sns.storage.cover.cgi.SnsCgi$await$2$cgi$1");
        } else {
            Result.Companion companion2 = Result.INSTANCE;
            ((r) qVar).resumeWith(Result.m311constructorimpl(ResultKt.createFailure(new b(fVar.f66520a, fVar.f66521b, fVar.f66522c))));
            fVar.f66525f.dead();
            SnsMethodCalculate.markEndTimeMs("call", "com.tencent.mm.plugin.sns.storage.cover.cgi.SnsCgi$await$2$cgi$1");
        }
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("call", "com.tencent.mm.plugin.sns.storage.cover.cgi.SnsCgi$await$2$cgi$1");
        return f0Var;
    }
}

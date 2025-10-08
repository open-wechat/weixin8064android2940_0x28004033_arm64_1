package bv3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import kotlin.Result;
import mx3.r1;

/* loaded from: classes.dex */
public final class l0 implements r1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f18310a;

    public l0(kotlinx.coroutines.q qVar) {
        this.f18310a = qVar;
    }

    @Override // mx3.r1
    public final int a(boolean z16, String str, Map map) {
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ad.utils.OpenAdCanvasHelper$requestAdCanvasXmlByNet$2$1$1");
        StringBuilder sb6 = new StringBuilder("callback with: isSucc = ");
        sb6.append(z16);
        sb6.append(", canvasXml.len = ");
        sb6.append(str != null ? Integer.valueOf(str.length()) : null);
        m2.j("OpenAdCanvasHelper", sb6.toString(), null);
        Result.Companion companion = Result.INSTANCE;
        ((kotlinx.coroutines.r) this.f18310a).resumeWith(Result.m311constructorimpl(new oh5.l(Boolean.valueOf(z16), str)));
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ad.utils.OpenAdCanvasHelper$requestAdCanvasXmlByNet$2$1$1");
        return 0;
    }
}

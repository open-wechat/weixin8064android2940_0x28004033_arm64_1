package dx3;

import com.tencent.mm.plugin.sns.model.h0;
import com.tencent.mm.plugin.sns.model.m0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.q;
import wq4.q84;

/* loaded from: classes4.dex */
public final class d implements h0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q84 f216958d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f216959e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m0 f216960f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q f216961g;

    public d(q84 q84Var, String str, m0 m0Var, q qVar) {
        this.f216958d = q84Var;
        this.f216959e = str;
        this.f216960f = m0Var;
        this.f216961g = qVar;
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onImageFinish(String str, int i16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onImageFinish", "com.tencent.mm.plugin.sns.model.withta.SnsImageLoader$Companion$getImagePathFromMedia$2$1$listener$1");
        if (o.b(str, this.f216958d.f408099d)) {
            this.f216960f.w(this);
            Result.Companion companion = Result.INSTANCE;
            this.f216961g.resumeWith(Result.m311constructorimpl(this.f216959e));
        }
        SnsMethodCalculate.markEndTimeMs("onImageFinish", "com.tencent.mm.plugin.sns.model.withta.SnsImageLoader$Companion$getImagePathFromMedia$2$1$listener$1");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onSetbg() {
        SnsMethodCalculate.markStartTimeMs("onSetbg", "com.tencent.mm.plugin.sns.model.withta.SnsImageLoader$Companion$getImagePathFromMedia$2$1$listener$1");
        SnsMethodCalculate.markEndTimeMs("onSetbg", "com.tencent.mm.plugin.sns.model.withta.SnsImageLoader$Companion$getImagePathFromMedia$2$1$listener$1");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onSightFinish(String str, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onSightFinish", "com.tencent.mm.plugin.sns.model.withta.SnsImageLoader$Companion$getImagePathFromMedia$2$1$listener$1");
        m2.j("MicroMsg.SnsImageLoader", "onSightFinish: " + str, null);
        SnsMethodCalculate.markEndTimeMs("onSightFinish", "com.tencent.mm.plugin.sns.model.withta.SnsImageLoader$Companion$getImagePathFromMedia$2$1$listener$1");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onThumbFinish(String mediaId) {
        SnsMethodCalculate.markStartTimeMs("onThumbFinish", "com.tencent.mm.plugin.sns.model.withta.SnsImageLoader$Companion$getImagePathFromMedia$2$1$listener$1");
        o.g(mediaId, "mediaId");
        if (o.b(mediaId, this.f216958d.f408099d)) {
            StringBuilder sb6 = new StringBuilder("onThumbFinish: ");
            String str = this.f216959e;
            sb6.append(str);
            m2.j("MicroMsg.SnsImageLoader", sb6.toString(), null);
            this.f216960f.w(this);
            Result.Companion companion = Result.INSTANCE;
            this.f216961g.resumeWith(Result.m311constructorimpl(str));
        }
        SnsMethodCalculate.markEndTimeMs("onThumbFinish", "com.tencent.mm.plugin.sns.model.withta.SnsImageLoader$Companion$getImagePathFromMedia$2$1$listener$1");
    }
}

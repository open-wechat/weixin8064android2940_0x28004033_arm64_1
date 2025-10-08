package id0;

import com.tencent.mm.plugin.sns.model.h0;
import com.tencent.mm.plugin.sns.model.m0;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.q;
import wq4.q84;

/* loaded from: classes4.dex */
public final class d implements h0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q84 f269281d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f269282e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m0 f269283f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q f269284g;

    public d(q84 q84Var, String str, m0 m0Var, q qVar) {
        this.f269281d = q84Var;
        this.f269282e = str;
        this.f269283f = m0Var;
        this.f269284g = qVar;
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onImageFinish(String str, int i16, boolean z16) {
        m2.j("MicroMsg.SnsDataSource", "onImageFinish: mediaId=" + str + ", isOk=" + z16, null);
        if (o.b(str, this.f269281d.f408099d)) {
            this.f269283f.w(this);
            Result.Companion companion = Result.INSTANCE;
            this.f269284g.resumeWith(Result.m311constructorimpl(this.f269282e));
        }
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onSetbg() {
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onSightFinish(String str, boolean z16) {
        m2.j("MicroMsg.SnsDataSource", "onSightFinish: " + str, null);
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onThumbFinish(String mediaId) {
        o.g(mediaId, "mediaId");
        m2.j("MicroMsg.SnsDataSource", "onThumbFinish:".concat(mediaId), null);
        if (o.b(mediaId, this.f269281d.f408099d)) {
            StringBuilder sb6 = new StringBuilder("onThumbFinish: ");
            String str = this.f269282e;
            sb6.append(str);
            m2.j("MicroMsg.SnsDataSource", sb6.toString(), null);
            this.f269283f.w(this);
            Result.Companion companion = Result.INSTANCE;
            this.f269284g.resumeWith(Result.m311constructorimpl(str));
        }
    }
}

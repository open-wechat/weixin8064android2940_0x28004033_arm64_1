package wk;

import com.tencent.mm.modelbase.e1;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class l0 implements e1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p0 f392586a;

    public l0(p0 p0Var) {
        this.f392586a = p0Var;
    }

    @Override // com.tencent.mm.modelbase.e1
    public void a() {
        p0 p0Var = this.f392586a;
        p0Var.l();
        m2.e("MicroMsg.SceneVoice.Recorder", "Record Failed file:" + p0Var.f392599e, null);
        dw0.x0.b(p0Var.f392599e);
        e1 e1Var = p0Var.f392611q;
        if (e1Var != null) {
            e1Var.a();
        }
    }
}

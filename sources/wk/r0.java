package wk;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public class r0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ s0 f392633d;

    public r0(s0 s0Var) {
        this.f392633d = s0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.SceneVoiceService", "onSceneEnd fin and try run", null);
        this.f392633d.f392643g.e();
    }
}

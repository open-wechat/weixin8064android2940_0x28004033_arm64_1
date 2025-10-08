package wk;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class j0 implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p0 f392582d;

    public j0(p0 p0Var) {
        this.f392582d = p0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        p0 p0Var = this.f392582d;
        if (zBooleanValue) {
            p0Var.m();
        } else if (p0Var.f392606l) {
            m2.e("MicroMsg.SceneVoice.Recorder", "mHasBeginRec is true", null);
        } else {
            m2.j("MicroMsg.SceneVoice.Recorder", "after start bluetooth, timeout to directly start record", null);
            p0Var.m();
        }
        return null;
    }
}

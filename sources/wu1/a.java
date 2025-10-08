package wu1;

import android.opengl.GLES20;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import kotlin.jvm.internal.o;
import ou4.j;
import wm4.k4;

/* loaded from: classes13.dex */
public final class a {

    /* renamed from: a */
    public int f417332a;

    /* renamed from: b */
    public int f417333b;

    /* renamed from: c */
    public int f417334c;

    /* renamed from: d */
    public int f417335d;

    /* renamed from: e */
    public k4 f417336e;

    /* renamed from: f */
    public int f417337f;

    /* renamed from: g */
    public final boolean f417338g = r4.H("xlab_effect_config").getBoolean("effect", true);

    /* renamed from: h */
    public String f417339h;

    public final void a(j jVar) {
        StringBuilder sb6 = new StringBuilder("changeSticker: ");
        sb6.append(this.f417339h);
        sb6.append(", ");
        sb6.append(jVar != null ? jVar.f322568a : null);
        m2.j("MicroMsg.EmojiFilterProcess", sb6.toString(), null);
        if (o.b(this.f417339h, jVar != null ? jVar.f322568a : null)) {
            return;
        }
        this.f417339h = jVar != null ? jVar.f322568a : null;
        k4 k4Var = this.f417336e;
        if (k4Var != null) {
            k4Var.i(jVar);
        }
    }

    public final void b() {
        m2.j("MicroMsg.EmojiFilterProcess", "clear %s %d", this, Long.valueOf(Thread.currentThread().getId()));
        try {
            GLES20.glDeleteFramebuffers(1, new int[]{this.f417337f}, 0);
            k4 k4Var = this.f417336e;
            if (k4Var != null) {
                k4Var.o();
            }
            this.f417336e = null;
        } catch (Exception e16) {
            m2.n("MicroMsg.EmojiFilterProcess", e16, "clear error: %s", e16.getMessage());
            m2.j("MicroMsg.EmojiCaptureDetailIDKeyStat", "markSdkReleaseFailed", null);
            g0.INSTANCE.B(1012L, 15L, 1L);
        }
    }
}

package wk4;

import android.content.Context;
import aw0.m2;
import com.tencent.thumbplayer.api.TPOptionalID;
import gb0.g1;
import nt0.n8;
import rg0.j1;

@cv4.b
/* loaded from: classes7.dex */
public class s0 extends bv4.w {

    /* renamed from: d, reason: collision with root package name */
    public g0 f393248d;

    public g0 aa() {
        j1.b().c();
        if (this.f393248d == null) {
            this.f393248d = new g0();
        }
        return this.f393248d;
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        ((com.tencent.mm.booter.notification.x) n8.f()).f(38);
        g0 g0Var = this.f393248d;
        if (g0Var != null) {
            ((g1) ((hb0.o0) bv4.n0.c(hb0.o0.class))).getClass();
            m2.ya().y(g0Var);
            j1.d().s(TPOptionalID.OPTION_ID_BEFORE_BOOL_VIDEO_ENABLE_MEDIA_CODEC_RELEASE_OUTPUT_BUFFER_WITH_TIMESTAMP, g0Var);
        }
    }
}

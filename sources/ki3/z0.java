package ki3;

import android.view.View;
import q90.t4;

/* loaded from: classes4.dex */
public final class z0 {
    public z0(kotlin.jvm.internal.i iVar) {
    }

    public final void a(View view, int i16, boolean z16) {
        if (view == null) {
            return;
        }
        int i17 = i16 != 1 ? i16 != 2 ? 4 : 1 : 2;
        lq1.a.h(view, "video_edit_basic_miaojian_jump");
        lq1.a.k(view, 40, 32337);
        lq1.a.i(view, "post_session_id", ((t4) ((r90.p4) bv4.n0.c(r90.p4.class))).fa());
        lq1.a.i(view, "video_edit_scene", Integer.valueOf(i17));
        lq1.a.i(view, "video_edit_path", Integer.valueOf(z16 ? 2 : 1));
    }
}

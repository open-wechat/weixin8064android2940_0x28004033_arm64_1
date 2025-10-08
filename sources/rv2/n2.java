package rv2;

import android.content.Intent;
import android.view.View;
import java.io.IOException;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public class n2 implements me1.p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w2 f349911a;

    public n2(w2 w2Var) {
        this.f349911a = w2Var;
    }

    @Override // me1.p
    public void a(View view, int i16, long j16) {
        yt2.l lVar;
        w2 w2Var = this.f349911a;
        k0 k0Var = w2Var.f350007g.X1;
        if (i16 >= 0) {
            LinkedList linkedList = k0Var.f349868i;
            if (i16 < linkedList.size()) {
                lVar = (yt2.l) linkedList.get(i16);
            }
            if (!lVar.f439441e || lVar.f439442f) {
            }
            if (w2Var.f350012o) {
                if (lVar.f439440d) {
                    ((x3) ((vt2.v1) bv4.n0.c(vt2.v1.class))).da(w2Var.getContext(), 6, lVar.f439452s, lVar.f439445i, null, null, w2Var.f350010m, null, w2Var.f350013p);
                    return;
                } else {
                    ((x3) ((vt2.v1) bv4.n0.c(vt2.v1.class))).da(w2Var.getContext(), 6, lVar.f439452s, null, lVar.f439445i, lVar.f439444h, w2Var.f350010m, null, w2Var.f350013p);
                    return;
                }
            }
            Intent intent = new Intent();
            yt2.m mVar = new yt2.m();
            LinkedList linkedList2 = w2Var.f350004d.f349955e;
            mVar.f439460d = linkedList2;
            int iIndexOf = linkedList2.indexOf(lVar);
            try {
                intent.putExtra("game_video_list", mVar.toByteArray());
                intent.putExtra("game_video_list_current_index", iIndexOf);
                yt2.q qVar = w2Var.f350004d.f349953c;
                intent.putExtra("game_video_has_next", qVar != null && qVar.f439472g);
                intent.putExtra("game_video_preview_source", g4.FROM_TAB_GALLERY);
                intent.putExtra("game_haowan_source_scene_id", w2Var.f350013p);
                oq4.l.n(w2Var.getContext(), "game", ".media.preview.GameVideoPreviewUI", intent, w2Var.f350010m);
                return;
            } catch (IOException unused) {
                return;
            }
        }
        k0Var.getClass();
        lVar = null;
        if (lVar.f439441e) {
        }
    }
}

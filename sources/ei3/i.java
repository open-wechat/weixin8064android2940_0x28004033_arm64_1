package ei3;

import bv4.n0;
import iw1.d0;
import iw1.e0;
import kk3.o0;

/* loaded from: classes6.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public static final i f221635a = new i();

    public final boolean a(o0 o0Var) {
        oy1.e eVar = (oy1.e) ((e0) n0.c(e0.class));
        boolean zNa = eVar.Na(d0.clicfg_chatting_video_editor_second_cut_promotion_enabled, false);
        boolean zNa2 = eVar.Na(d0.clicfg_sns_video_editor_second_cut_promotion_enabled, false);
        boolean zNa3 = eVar.Na(d0.clicfg_capture_video_editor_second_cut_promotion_enabled, false);
        int i16 = o0Var == null ? -1 : h.f221634a[o0Var.ordinal()];
        if (i16 == 1) {
            return zNa;
        }
        if (i16 != 2) {
            if (i16 == 3) {
                return zNa2;
            }
            if (i16 != 4 || !zNa2 || !zNa3) {
                return false;
            }
        } else if (!zNa || !zNa3) {
            return false;
        }
        return true;
    }

    public final boolean b(o0 o0Var, int i16) {
        if (!a(o0Var)) {
            return false;
        }
        e0 e0Var = (e0) n0.c(e0.class);
        if (i16 == 1) {
            return ((oy1.e) e0Var).Na(d0.clicfg_video_editor_emotion_second_cut_promotion_enabled, false);
        }
        if (i16 == 2) {
            return ((oy1.e) e0Var).Na(d0.clicfg_video_editor_music_second_cut_promotion_enabled, false);
        }
        if (i16 == 3) {
            return ((oy1.e) e0Var).Na(d0.clicfg_video_editor_crop_second_cut_promotion_enabled, false);
        }
        if (i16 != 4) {
            return false;
        }
        return ((oy1.e) e0Var).Na(d0.clicfg_video_editor_text_second_cut_promotion_enabled, false);
    }
}

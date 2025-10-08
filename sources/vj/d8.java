package vj;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.View;
import gf5.fz;
import gf5.vc0;

/* loaded from: classes2.dex */
public interface d8 extends bv4.m {
    static /* synthetic */ void F7(d8 d8Var, Activity activity, vc0 vc0Var, fz fzVar, c8 c8Var, int i16, int i17, View view, Rect rect, Bitmap bitmap, int i18, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addToPlayList");
        }
        ((pa0.q1) d8Var).aa(activity, vc0Var, fzVar, c8Var, (i18 & 16) != 0 ? 0 : i16, (i18 & 32) != 0 ? 0 : i17, (i18 & 64) != 0 ? null : view, (i18 & 128) != 0 ? null : rect, (i18 & 256) != 0 ? null : bitmap);
    }
}

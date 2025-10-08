package pa0;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.View;
import androidx.fragment.app.Fragment;
import f74.k8;
import f74.u7;
import gf5.fz;
import gf5.kb0;
import gf5.vc0;
import java.lang.reflect.InvocationTargetException;
import vj.c8;
import vj.d8;
import vj.i9;
import vj.k9;

@cv4.b
/* loaded from: classes9.dex */
public final class q1 extends bv4.w implements d8 {

    /* renamed from: d, reason: collision with root package name */
    public final b93.d f326052d = new j1();

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f326053e = oh5.h.a(l1.f326013d);

    public void aa(Activity context, vc0 scene, fz listenItem, c8 c8Var, int i16, int i17, View view, Rect rect, Bitmap bitmap) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(scene, "scene");
        kotlin.jvm.internal.o.g(listenItem, "listenItem");
        da(context, null, scene, listenItem, c8Var, i16, i17, view, rect, bitmap);
    }

    public final void da(Activity activity, Fragment fragment, vc0 vc0Var, fz fzVar, c8 c8Var, int i16, int i17, View view, Rect rect, Bitmap bitmap) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Rect rect2;
        Bitmap bitmap2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingAddToPlayListFeatureService", "addToPlayList type: " + fzVar.f240146e + ", title: " + fzVar.getTitle() + ", currentTimeMs:" + i16 + ", durationMs:" + i17, null);
        k9 k9Var = (k9) bv4.n0.c(k9.class);
        kb0 kb0Var = new kb0();
        kb0Var.j(fzVar);
        String listenId = fzVar.getListenId();
        if (listenId == null) {
            listenId = "";
        }
        kb0Var.g(listenId);
        ((m4) k9Var).getClass();
        ah0.v.V(new h4(kb0Var));
        if (ga() && vc0Var != vc0.TingScene_MpArticleSharePanelRead) {
            if (view != null) {
                Bitmap bitmapW = com.tencent.mm.sdk.platformtools.x.W(view);
                Rect rect3 = new Rect();
                view.getGlobalVisibleRect(rect3);
                rect3.left = is4.a.c(activity, rect3.left);
                rect3.top = is4.a.c(activity, rect3.top);
                rect3.right = is4.a.c(activity, rect3.right);
                rect3.bottom = is4.a.c(activity, rect3.bottom);
                bitmap2 = bitmapW;
                rect2 = rect3;
            } else {
                rect2 = rect;
                bitmap2 = bitmap;
            }
            StringBuilder sb6 = new StringBuilder("ting add to star ! screenshot : ");
            sb6.append(bitmap2 != null ? Integer.valueOf(bitmap2.getByteCount()) : null);
            sb6.append(", ");
            sb6.append(rect2 != null ? Integer.valueOf(rect2.centerX()) : null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingAddToPlayListFeatureService", sb6.toString(), null);
            r74.l.c0(new r74.l(new r74.m(activity)), fzVar, false, x74.l.l(fzVar.f240146e), rect2, bitmap2, false, 32, null);
        }
        k74.b bVar = new k74.b(fzVar, vc0Var);
        bVar.j().i(new k1(fzVar, this, activity, fragment, bVar, i16, i17, c8Var));
    }

    public void fa(Context context, vc0 enterScene) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(enterScene, "enterScene");
        ((u7) ((k8) ((i9) bv4.n0.c(i9.class))).Ka()).B(enterScene, true, null, null);
    }

    public final boolean ga() {
        return ((Boolean) ((oh5.n) this.f326053e).getValue()).booleanValue();
    }
}

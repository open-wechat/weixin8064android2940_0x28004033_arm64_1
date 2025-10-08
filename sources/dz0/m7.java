package dz0;

import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.oj;
import pp2.eb;
import wq4.jp1;
import x52.nl;

@cv4.b
/* loaded from: classes3.dex */
public final class m7 extends bv4.w implements pp2.d7 {

    /* renamed from: d, reason: collision with root package name */
    public final String f217278d = "FinderFluentSwitchServi";

    public up2.c aa(up2.a fluentScene, long j16, ViewGroup parentView, View imageView, String liveUrl, boolean z16, jp1 jp1Var, String str) {
        kotlin.jvm.internal.o.g(fluentScene, "fluentScene");
        kotlin.jvm.internal.o.g(parentView, "parentView");
        kotlin.jvm.internal.o.g(imageView, "imageView");
        kotlin.jvm.internal.o.g(liveUrl, "liveUrl");
        String strD = vi0.g0.f381988a.d(liveUrl);
        if (strD == null) {
            strD = "";
        }
        return new pq2.a(fluentScene, j16, parentView, imageView, liveUrl, z16, jp1Var, new xh0.g0(strD, str == null ? "NULL" : str, jp1Var != null ? jp1Var.getLong(0) : 0L, j16, SystemClock.elapsedRealtime(), jp1Var));
    }

    public void da(eb feedData, long j16, View v16, up2.a scene, di5.p onAnimationEndCallback) {
        kotlin.jvm.internal.o.g(feedData, "feedData");
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(scene, "scene");
        kotlin.jvm.internal.o.g(onAnimationEndCallback, "onAnimationEndCallback");
        int i16 = ta.f217403a;
        boolean zQ9 = ((f82.j0) bv4.n0.c(f82.j0.class)).q9();
        com.tencent.mm.sdk.platformtools.m2.j("ILiveEnterAnimStrategy", "createLiveEnterAnimImpl isSupport=" + zQ9, null);
        ta l7Var = zQ9 ? new l7() : i7.f217222b;
        Context context = v16.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        l7Var.a(v16, (AppCompatActivity) context, feedData, scene, onAnimationEndCallback);
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0212  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void fa(wq4.s12 r35, long r36, android.view.View r38, android.widget.ImageView r39, up2.a r40, di5.p r41) {
        /*
            Method dump skipped, instructions count: 560
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: dz0.m7.fa(wq4.s12, long, android.view.View, android.widget.ImageView, up2.a, di5.p):void");
    }

    public boolean ga() {
        nl nlVar = nl.f420402a;
        return ((Number) ((o32.g) ((oh5.n) nl.E).getValue()).p()).intValue() == 1;
    }

    public boolean ma() {
        x52.c2 c2Var = x52.c2.f420104a;
        if (((Number) ((o32.g) ((oh5.n) x52.c2.f420122s).getValue()).p()).intValue() != 1) {
            return false;
        }
        x52.c2 c2Var2 = x52.c2.f420104a;
        return ((Number) ((o32.g) ((oh5.n) x52.c2.B).getValue()).p()).intValue() == 1 && !oj.Q() && !oj.a0();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public up2.b sa(android.content.Context r21, up2.c r22) {
        /*
            Method dump skipped, instructions count: 358
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: dz0.m7.sa(android.content.Context, up2.c):up2.b");
    }
}

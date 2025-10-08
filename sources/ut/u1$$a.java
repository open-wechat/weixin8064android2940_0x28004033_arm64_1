package ut;

import android.content.Context;
import com.tencent.mm.ui.LauncherUI;
import gf5.du;
import java.util.function.Consumer;

/* loaded from: classes9.dex */
public final /* synthetic */ class u1$$a implements Consumer {
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        hg1.j jVar = (hg1.j) obj;
        final du duVar = (du) jVar.f261369a;
        if (jVar.f261370b == 0 && jVar.f261371c == 0 && duVar != null) {
            ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: ut.u1$$b
                @Override // java.lang.Runnable
                public final void run() throws IllegalAccessException {
                    Context launcherUI = LauncherUI.getInstance();
                    if (launcherUI == null) {
                        launcherUI = com.tencent.mm.sdk.platformtools.a3.f181960a;
                    }
                    ((sg1.s1) ((tt.v) bv4.n0.c(tt.v.class))).ga(launcherUI, duVar);
                }
            });
        }
    }
}

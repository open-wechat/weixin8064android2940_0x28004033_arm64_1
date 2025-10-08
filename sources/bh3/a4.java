package bh3;

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.qqmail.ui.ReadMailUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class a4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bundle f15940d;

    /* renamed from: e */
    public final /* synthetic */ b4 f15941e;

    public a4(b4 b4Var, Bundle bundle) {
        this.f15941e = b4Var;
        this.f15940d = bundle;
    }

    @Override // java.lang.Runnable
    public void run() {
        b4 b4Var = this.f15941e;
        ReadMailUI readMailUI = b4Var.f15951d;
        Bundle bundle = this.f15940d;
        readMailUI.G = bundle.getInt("download_status");
        float f16 = bundle.getFloat("download_progress");
        ReadMailUI readMailUI2 = b4Var.f15951d;
        View view = readMailUI2.f145727x;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        int i16 = 0;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/qqmail/ui/ReadMailUI$18$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/qqmail/ui/ReadMailUI$18$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (f16 == 1.0f) {
            readMailUI2.N.d();
            readMailUI2.M6();
            return;
        }
        readMailUI2.N6();
        int i17 = readMailUI2.I;
        if (i17 == 0) {
            readMailUI2.I = readMailUI2.f145727x.getWidth();
        } else {
            i16 = (int) (f16 * i17);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) readMailUI2.f145728y.getLayoutParams();
        layoutParams.width = i16;
        readMailUI2.f145728y.setLayoutParams(layoutParams);
        readMailUI2.N.c(500L, 500L);
    }
}

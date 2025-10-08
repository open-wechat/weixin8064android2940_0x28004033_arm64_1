package oq2;

import android.view.View;
import android.view.animation.Animation;
import com.tencent.mm.plugin.flash.view.FaceNumberLayout;
import com.tencent.mm.plugin.flash.view.FaceNumberView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import rd5.t0;

/* loaded from: classes13.dex */
public class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FaceNumberLayout f321417d;

    public b(FaceNumberLayout faceNumberLayout) {
        this.f321417d = faceNumberLayout;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.FaceFlashManagerNumberView", "showNumberRunnable current index:%s", Integer.valueOf(this.f321417d.f129072d));
        FaceNumberLayout faceNumberLayout = this.f321417d;
        if (faceNumberLayout.getChildAt(faceNumberLayout.f129072d) != null) {
            FaceNumberLayout faceNumberLayout2 = this.f321417d;
            FaceNumberView faceNumberView = (FaceNumberView) faceNumberLayout2.getChildAt(faceNumberLayout2.f129072d);
            faceNumberView.getClass();
            m2.j("MicroMsg.FaceFlashManagerNumberView", "show", null);
            View view = faceNumberView.f129076d;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/flash/view/FaceNumberView", "show", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/flash/view/FaceNumberView", "show", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            faceNumberView.f129077e.clearAnimation();
            Animation animation = faceNumberView.f129078f;
            animation.setFillAfter(true);
            animation.setDuration(500L);
            faceNumberView.f129077e.startAnimation(animation);
            faceNumberView.f129077e.setVisibility(0);
            FaceNumberLayout faceNumberLayout3 = this.f321417d;
            int i16 = faceNumberLayout3.f129072d + 1;
            faceNumberLayout3.f129072d = i16;
            if (i16 <= faceNumberLayout3.f129073e) {
                faceNumberLayout3.f129074f = ((t0) t0.f344539d).E(this.f321417d.f129075g, FaceNumberLayout.f129071h);
            }
        }
    }
}

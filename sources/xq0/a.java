package xq0;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public abstract class a implements ki3.r2 {

    /* renamed from: d */
    public final View f426200d;

    /* renamed from: e */
    public volatile float f426201e;

    /* renamed from: f */
    public boolean f426202f;

    public a(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        this.f426200d = view;
        this.f426202f = true;
    }

    public void a(float f16) {
        if (this.f426202f) {
            if ((this.f426201e == f16) || !com.tencent.mm.app.x.INSTANCE.f51246n) {
                return;
            }
            this.f426201e = f16;
            this.f426200d.animate().cancel();
            this.f426200d.animate().rotation(f16).setDuration(100L).start();
        }
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        if (this.f426202f) {
            View view = this.f426200d;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/BaseVisiblePlugin", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/mj_publisher/finder/shoot_composing/BaseVisiblePlugin", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}

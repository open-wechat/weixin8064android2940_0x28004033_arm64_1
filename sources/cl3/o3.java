package cl3;

import android.view.View;
import com.tencent.kinda.framework.module.impl.KindaCacheServiceImpl;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class o3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public static final o3 f24911d = new o3();

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/RepairerPayDebugUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((cc.s) ((dc.o) bv4.n0.c(dc.o.class))).getClass();
        KindaCacheServiceImpl kindaCacheServiceImpl = new KindaCacheServiceImpl();
        byte[] bytes = "0".getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        kindaCacheServiceImpl.set("TOUCH_ID_OPEN_TIPS_SHOW_TIMES_KEY", bytes, 0L);
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/RepairerPayDebugUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

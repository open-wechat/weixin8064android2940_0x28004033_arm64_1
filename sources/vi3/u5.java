package vi3;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class u5 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c6 f382734d;

    public u5(c6 c6Var) {
        this.f382734d = c6Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        li3.c cVar = (li3.c) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordTopOutsideMenuPlugin", "MENU_LIGHT >> " + cVar.f298294b, null);
        boolean z16 = cVar.f298294b;
        c6 c6Var = this.f382734d;
        if (z16) {
            c6Var.a().setVisibility(0);
            return;
        }
        c6Var.a().setVisibility(8);
        Object value = ((oh5.n) c6Var.f382495h).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        View view = (View) value;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/professional/RecordTopOutsideMenuPlugin$initLogic$1$1", "onChanged", "(Lcom/tencent/mm/plugin/recordvideo/plugin/context/MenuInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/recordvideo/plugin/professional/RecordTopOutsideMenuPlugin$initLogic$1$1", "onChanged", "(Lcom/tencent/mm/plugin/recordvideo/plugin/context/MenuInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}

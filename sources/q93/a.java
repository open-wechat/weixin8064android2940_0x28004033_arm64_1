package q93;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes.dex */
public final class a extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h93.h f333975d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(h93.h hVar) {
        super(0);
        this.f333975d = hVar;
    }

    @Override // di5.a
    public Object invoke() {
        h93.h hVar = this.f333975d;
        View rootView = hVar != null ? hVar.getRootView() : null;
        if (rootView != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(rootView, arrayList.toArray(), "com/tencent/mm/plugin/multitask/ui/panel/BaseMultiTaskPanel$hideUIComponent$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            rootView.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(rootView, "com/tencent/mm/plugin/multitask/ui/panel/BaseMultiTaskPanel$hideUIComponent$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return f0.f319900a;
    }
}

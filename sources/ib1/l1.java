package ib1;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes8.dex */
public final class l1 extends wd1.o {
    public final kb1.y D;
    public final f1 E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(Context context, nb1.g windowAndroid, kb1.y listener, f1 scopeProvider) {
        super(context, windowAndroid, listener);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(windowAndroid, "windowAndroid");
        kotlin.jvm.internal.o.g(listener, "listener");
        kotlin.jvm.internal.o.g(scopeProvider, "scopeProvider");
        this.D = listener;
        this.E = scopeProvider;
        ViewGroup viewGroup = (ViewGroup) this.f390699e.findViewById(R.id.o6r);
        Button button = (Button) this.f390699e.findViewById(R.id.bw);
        Button button2 = (Button) this.f390699e.findViewById(R.id.sl);
        Button button3 = (Button) this.f390699e.findViewById(R.id.lsr);
        String str = ((kb1.u) scopeProvider).f288092a;
        if (str == null || str.length() == 0) {
            View view = this.f390711t;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/permission/ThreeStateAuthorizePromptPresenterView", "<init>", "(Landroid/content/Context;Lcom/tencent/mm/plugin/appbrand/platform/window/WindowAndroid;Lcom/tencent/mm/plugin/appbrand/permission/jsauth/IJsAuthorizePromptPresenterView$Listener;Lcom/tencent/mm/plugin/appbrand/permission/ScopeProvider;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/appbrand/permission/ThreeStateAuthorizePromptPresenterView", "<init>", "(Landroid/content/Context;Lcom/tencent/mm/plugin/appbrand/platform/window/WindowAndroid;Lcom/tencent/mm/plugin/appbrand/permission/jsauth/IJsAuthorizePromptPresenterView$Listener;Lcom/tencent/mm/plugin/appbrand/permission/ScopeProvider;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            this.f390702h.setOnClickListener(new g1(this));
            this.f390703i.setOnClickListener(new h1(this));
            return;
        }
        View view2 = this.f390711t;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/appbrand/permission/ThreeStateAuthorizePromptPresenterView", "<init>", "(Landroid/content/Context;Lcom/tencent/mm/plugin/appbrand/platform/window/WindowAndroid;Lcom/tencent/mm/plugin/appbrand/permission/jsauth/IJsAuthorizePromptPresenterView$Listener;Lcom/tencent/mm/plugin/appbrand/permission/ScopeProvider;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/appbrand/permission/ThreeStateAuthorizePromptPresenterView", "<init>", "(Landroid/content/Context;Lcom/tencent/mm/plugin/appbrand/platform/window/WindowAndroid;Lcom/tencent/mm/plugin/appbrand/permission/jsauth/IJsAuthorizePromptPresenterView$Listener;Lcom/tencent/mm/plugin/appbrand/permission/ScopeProvider;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        if (button != null) {
            button.setOnClickListener(new i1(this));
        }
        if (button2 != null) {
            button2.setOnClickListener(new j1(this));
        }
        if (button3 != null) {
            button3.setOnClickListener(new k1(this));
        }
    }

    @Override // wd1.o, kb1.z
    public void setSelectListItem(List list) {
    }
}

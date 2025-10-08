package j83;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.newtips.model.q;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.jvm.internal.o;
import wq4.f96;

/* loaded from: classes7.dex */
public final class a implements com.tencent.mm.plugin.newtips.model.a {

    /* renamed from: d, reason: collision with root package name */
    public final Context f278535d;

    /* renamed from: e, reason: collision with root package name */
    public final View f278536e;

    /* renamed from: f, reason: collision with root package name */
    public final String f278537f;

    /* renamed from: g, reason: collision with root package name */
    public final View f278538g;

    public a(Context context, View mRootView, String mPath, View redDot) {
        o.g(context, "context");
        o.g(mRootView, "mRootView");
        o.g(mPath, "mPath");
        o.g(redDot, "redDot");
        this.f278535d = context;
        this.f278536e = mRootView;
        this.f278537f = mPath;
        this.f278538g = redDot;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public String getPath() {
        return this.f278537f;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public View h() {
        return this.f278536e;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean i(boolean z16) {
        if (z16) {
            View view = this.f278538g;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/multitalk/ui/tips/MultitalkScreenProjectNewTips", "showRedPoint", "(Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/multitalk/ui/tips/MultitalkScreenProjectNewTips", "showRedPoint", "(Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return true;
        }
        View view2 = this.f278538g;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/multitalk/ui/tips/MultitalkScreenProjectNewTips", "showRedPoint", "(Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/multitalk/ui/tips/MultitalkScreenProjectNewTips", "showRedPoint", "(Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        return true;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean j(boolean z16) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean k(boolean z16, f96 f96Var) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public void l(boolean z16, q qVar) {
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean m(boolean z16, f96 f96Var) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean n(boolean z16, f96 f96Var) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean o(boolean z16) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public void p(q qVar, boolean z16) {
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean q(boolean z16, f96 f96Var) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean r() {
        return false;
    }
}

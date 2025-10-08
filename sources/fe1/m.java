package fe1;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class m implements o {

    /* renamed from: d, reason: collision with root package name */
    public final View f228007d;

    /* renamed from: e, reason: collision with root package name */
    public int f228008e;

    public m(Context context) {
        this.f228007d = new l(this, context);
    }

    @Override // fe1.o
    public View getPanelView() {
        return this.f228007d;
    }

    @Override // fe1.o
    public boolean l() {
        return false;
    }

    @Override // fe1.o
    public boolean n(int i16) {
        if (i16 <= 0 || this.f228008e == i16) {
            return false;
        }
        this.f228008e = i16;
        return true;
    }

    @Override // fe1.o
    public void o() {
        View view = this.f228007d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/widget/input/panel/IKeyboardPanel$DefaultPanelImpl", "showContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/appbrand/widget/input/panel/IKeyboardPanel$DefaultPanelImpl", "showContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // fe1.o
    public void onDestroy() {
    }

    @Override // fe1.o
    public void onPause() {
    }

    @Override // fe1.o
    public void onResume() {
    }

    @Override // fe1.o
    public void p(boolean z16) {
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.t4
    public boolean q() {
        return true;
    }

    @Override // fe1.o
    public void r(boolean z16) {
    }

    @Override // fe1.o
    public void s(boolean z16) {
        View view = this.f228007d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/widget/input/panel/IKeyboardPanel$DefaultPanelImpl", "hideContentView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/appbrand/widget/input/panel/IKeyboardPanel$DefaultPanelImpl", "hideContentView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // fe1.o
    public void setOnEmoticonOperationListener(t tVar) {
    }

    @Override // fe1.o
    public void setOnTextOperationListener(u uVar) {
    }

    @Override // fe1.o
    public boolean t() {
        return this.f228007d.isInLayout();
    }
}

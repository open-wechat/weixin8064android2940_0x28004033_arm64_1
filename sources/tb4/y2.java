package tb4;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class y2 extends ki3.a {

    /* renamed from: f, reason: collision with root package name */
    public final View f363369f;

    /* renamed from: g, reason: collision with root package name */
    public final View f363370g;

    /* renamed from: h, reason: collision with root package name */
    public View f363371h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y2(ViewGroup parent, ui3.z status) {
        super(status, null);
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(status, "status");
        this.f363369f = parent.findViewById(R.id.kdc);
        View viewFindViewById = parent.findViewById(R.id.p4d);
        this.f363370g = viewFindViewById;
        this.f363371h = viewFindViewById;
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        View view = this.f363371h;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/vlog/ui/plugin/NormalModeContainerPlugin", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/vlog/ui/plugin/NormalModeContainerPlugin", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void z() {
        View view = this.f363369f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/vlog/ui/plugin/NormalModeContainerPlugin", "setupVideo", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/vlog/ui/plugin/NormalModeContainerPlugin", "setupVideo", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f363371h = this.f363370g;
    }
}

package ki3;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class e extends a {

    /* renamed from: f, reason: collision with root package name */
    public View f290010f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(ui3.z status, String str) {
        super(status, str);
        kotlin.jvm.internal.o.g(status, "status");
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        View view = this.f290010f;
        if (view == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/ClickRegisterPlugin", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/recordvideo/plugin/ClickRegisterPlugin", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void z(int i16, ui3.y event) {
        kotlin.jvm.internal.o.g(event, "event");
        View viewY = y(i16);
        this.f290010f = viewY;
        viewY.setOnClickListener(new d(this, event));
    }
}

package cy0;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import oh5.f0;

/* loaded from: classes.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f206766d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f206767e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(m mVar, View view) {
        super(0);
        this.f206766d = mVar;
        this.f206767e = view;
    }

    @Override // di5.a
    public Object invoke() {
        if (this.f206766d.f206798f) {
            View view = this.f206767e;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/pagloader/PagLoader$load$1$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/pagloader/PagLoader$load$1$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return f0.f319900a;
    }
}

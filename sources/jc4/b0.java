package jc4;

import android.view.View;
import com.tencent.mm.ui.widget.loading.MMProgressLoading;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f279150d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f279151e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f279152f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(String str, f0 f0Var, int i16) {
        super(0);
        this.f279150d = str;
        this.f279151e = f0Var;
        this.f279152f = i16;
    }

    @Override // di5.a
    public Object invoke() {
        f0 f0Var = this.f279151e;
        if (kotlin.jvm.internal.o.b(this.f279150d, f0Var.f279175o)) {
            if (!f0Var.B) {
                ui3.z zVar = f0Var.f279168e;
                if (zVar != null) {
                    ui3.z.p(zVar, ui3.y.B2, null, 2, null);
                }
                MMProgressLoading mMProgressLoading = f0Var.f279184x;
                if (mMProgressLoading != null) {
                    mMProgressLoading.setProgress(0);
                }
                View view = f0Var.f279183w;
                if (view != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/vlog/ui/video/VideoCompositionRemuxPlugin$initProgress$3$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/vlog/ui/video/VideoCompositionRemuxPlugin$initProgress$3$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                f0Var.B = true;
            }
            MMProgressLoading mMProgressLoading2 = f0Var.f279184x;
            if (mMProgressLoading2 != null) {
                mMProgressLoading2.setProgress(this.f279152f);
            }
        }
        return oh5.f0.f319900a;
    }
}

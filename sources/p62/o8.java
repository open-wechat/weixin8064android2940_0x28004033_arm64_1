package p62;

import android.content.res.Resources;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class o8 extends l8 {
    public boolean B1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o8(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // p62.l8
    public String e4() {
        String string = getContext().getString(R.string.e0e);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    public final void m4() throws Resources.NotFoundException {
        if (this.f324944w1 == 1) {
            this.f324944w1 = 3;
            l8.g4(this, false, 1, null);
            return;
        }
        View viewFindViewById = findViewById(R.id.tkh);
        if (viewFindViewById == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeWithPreviewUIC", "hide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeWithPreviewUIC", "hide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}

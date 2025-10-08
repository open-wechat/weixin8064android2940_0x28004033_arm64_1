package uz3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.item.b1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f377115d;

    public b0(b1 b1Var, View view) {
        this.f377115d = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.item.VideoTimeLineItem$1");
        View view = this.f377115d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/item/VideoTimeLineItem$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(view, "com/tencent/mm/plugin/sns/ui/item/VideoTimeLineItem$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.item.VideoTimeLineItem$1");
    }
}

package f04;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public abstract class d {
    public static final void a(ViewStub viewStub, View view, ViewGroup.LayoutParams param) {
        SnsMethodCalculate.markStartTimeMs("replaceView", "com.tencent.mm.plugin.sns.ui.item.improve.view.ViewStubExtensionKt");
        o.g(viewStub, "<this>");
        o.g(view, "view");
        o.g(param, "param");
        ViewGroup viewGroup = (ViewGroup) viewStub.getParent();
        if (viewGroup == null) {
            SnsMethodCalculate.markEndTimeMs("replaceView", "com.tencent.mm.plugin.sns.ui.item.improve.view.ViewStubExtensionKt");
            return;
        }
        int iIndexOfChild = viewGroup.indexOfChild(viewStub);
        viewGroup.removeViewAt(iIndexOfChild);
        viewGroup.addView(view, iIndexOfChild, param);
        SnsMethodCalculate.markEndTimeMs("replaceView", "com.tencent.mm.plugin.sns.ui.item.improve.view.ViewStubExtensionKt");
    }
}

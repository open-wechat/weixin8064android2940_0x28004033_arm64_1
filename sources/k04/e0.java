package k04;

import android.util.Pair;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;
import java.util.Stack;

/* loaded from: classes12.dex */
public class e0 {

    /* renamed from: a, reason: collision with root package name */
    public final List f285448a = new Stack();

    public void a(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("addTransition", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView$DynamicGridModification");
        this.f285448a.add(new Pair(Integer.valueOf(i16), Integer.valueOf(i17)));
        SnsMethodCalculate.markEndTimeMs("addTransition", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView$DynamicGridModification");
    }
}

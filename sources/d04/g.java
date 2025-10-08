package d04;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public static final g f207349a = new g();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f207350b = new HashMap();

    public final View a(Class clazz, Context context) {
        SnsMethodCalculate.markStartTimeMs("obtainView", "com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineItemViewPool");
        o.g(clazz, "clazz");
        o.g(context, "context");
        HashMap map = f207350b;
        ArrayList arrayList = (ArrayList) map.get(clazz.getName());
        if (!(arrayList != null && (arrayList.isEmpty() ^ true))) {
            Object objNewInstance = clazz.getConstructor(Context.class).newInstance(context);
            o.f(objNewInstance, "newInstance(...)");
            View view = (View) objNewInstance;
            SnsMethodCalculate.markEndTimeMs("obtainView", "com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineItemViewPool");
            return view;
        }
        Object obj = map.get(clazz.getName());
        o.d(obj);
        Object objRemove = ((ArrayList) obj).remove(0);
        o.e(objRemove, "null cannot be cast to non-null type T of com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineItemViewPool.obtainView");
        View view2 = (View) objRemove;
        SnsMethodCalculate.markEndTimeMs("obtainView", "com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineItemViewPool");
        return view2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(View view) {
        SnsMethodCalculate.markStartTimeMs("recycleView", "com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineItemViewPool");
        if (view == 0) {
            SnsMethodCalculate.markEndTimeMs("recycleView", "com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineItemViewPool");
            return;
        }
        if (view.getParent() != null) {
            ViewParent parent = view.getParent();
            o.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent).removeView(view);
        }
        if (view instanceof f) {
            ((f) view).reset();
        }
        String name = view.getClass().getName();
        HashMap map = f207350b;
        if (!map.containsKey(name)) {
            map.put(name, new ArrayList());
        }
        ArrayList arrayList = (ArrayList) map.get(name);
        if (arrayList != null) {
            arrayList.add(view);
        }
        SnsMethodCalculate.markEndTimeMs("recycleView", "com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineItemViewPool");
    }
}

package ti0;

import android.graphics.Rect;
import android.view.View;
import com.tencent.mm.live.core.trtc.TRTCVideoRatioLayout;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class c extends b75.c {

    /* renamed from: b */
    public final b f364673b;

    /* renamed from: c */
    public final ArrayList f364674c;

    public c(b adapter) {
        o.g(adapter, "adapter");
        this.f364673b = adapter;
        this.f364674c = new ArrayList();
        new Rect();
    }

    @Override // b75.c
    public int a() {
        return this.f364674c.size();
    }

    @Override // b75.c
    public Object b(int i16) {
        Object obj = this.f364674c.get(i16);
        o.f(obj, "get(...)");
        return (ui0.a) obj;
    }

    @Override // b75.c
    public View c(int i16, Object obj) {
        ui0.a data = (ui0.a) obj;
        o.g(data, "data");
        String sdkUserId = ((ui0.a) this.f364674c.get(i16)).f373069a;
        TRTCVideoRatioLayout tRTCVideoRatioLayout = (TRTCVideoRatioLayout) this.f364673b;
        tRTCVideoRatioLayout.getClass();
        o.g(sdkUserId, "sdkUserId");
        a aVar = tRTCVideoRatioLayout.f64579n;
        View viewA = (o.b(aVar != null ? aVar.S() : null, sdkUserId) || o.b(sdkUserId, "DEFAULT_ANCHOR_USER_ID")) ? tRTCVideoRatioLayout.f64578m : tRTCVideoRatioLayout.a(sdkUserId, 0);
        if (data.f373071c) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList);
            View view = viewA;
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/live/core/trtc/TRTCRatioVideoAdapter", "getItemView", "(ILcom/tencent/mm/live/core/trtc/ratio/TRTCLayoutData;)Landroid/view/View;", "android/view/View_EXEC_", "setAlpha", "(F)V");
            viewA.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/live/core/trtc/TRTCRatioVideoAdapter", "getItemView", "(ILcom/tencent/mm/live/core/trtc/ratio/TRTCLayoutData;)Landroid/view/View;", "android/view/View_EXEC_", "setAlpha", "(F)V");
        } else {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList2);
            View view2 = viewA;
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/live/core/trtc/TRTCRatioVideoAdapter", "getItemView", "(ILcom/tencent/mm/live/core/trtc/ratio/TRTCLayoutData;)Landroid/view/View;", "android/view/View_EXEC_", "setAlpha", "(F)V");
            viewA.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(view2, "com/tencent/mm/live/core/trtc/TRTCRatioVideoAdapter", "getItemView", "(ILcom/tencent/mm/live/core/trtc/ratio/TRTCLayoutData;)Landroid/view/View;", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        return viewA;
    }

    @Override // b75.c
    public b75.b e(int i16) {
        return ((ui0.a) this.f364674c.get(i16)).f373070b;
    }
}

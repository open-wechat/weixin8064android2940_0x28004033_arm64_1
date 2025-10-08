package ea2;

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import oh5.f0;

/* loaded from: classes.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f219999d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f220000e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f220001f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f220002g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(View view, TextView textView, View view2, View view3) {
        super(0);
        this.f219999d = view;
        this.f220000e = textView;
        this.f220001f = view2;
        this.f220002g = view3;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f219999d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/convert/AnchorPayMicAudienceConvert$onBindViewHolder$1$loadingBlock$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/pk/convert/AnchorPayMicAudienceConvert$onBindViewHolder$1$loadingBlock$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f220000e.setVisibility(4);
        View view2 = this.f220001f;
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(4);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/convert/AnchorPayMicAudienceConvert$onBindViewHolder$1$loadingBlock$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/mic/pk/convert/AnchorPayMicAudienceConvert$onBindViewHolder$1$loadingBlock$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view3 = this.f220002g;
        if (view3 != null) {
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(4);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/convert/AnchorPayMicAudienceConvert$onBindViewHolder$1$loadingBlock$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/mic/pk/convert/AnchorPayMicAudienceConvert$onBindViewHolder$1$loadingBlock$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return f0.f319900a;
    }
}

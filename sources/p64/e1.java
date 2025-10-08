package p64;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class e1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f325327d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f325328e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View.OnClickListener f325329f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.a f325330g;

    public e1(View view, long j16, View.OnClickListener onClickListener, di5.a aVar) {
        this.f325327d = view;
        this.f325328e = j16;
        this.f325329f = onClickListener;
        this.f325330g = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/util/TextStatusUtilsKt$setThrottleOnClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View view2 = this.f325327d;
        view2.setClickable(false);
        view2.postDelayed(new d1(view2), this.f325328e);
        View.OnClickListener onClickListener = this.f325329f;
        if (onClickListener != null) {
            onClickListener.onClick(view2);
        }
        di5.a aVar = this.f325330g;
        if (aVar != null) {
            aVar.invoke();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/util/TextStatusUtilsKt$setThrottleOnClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

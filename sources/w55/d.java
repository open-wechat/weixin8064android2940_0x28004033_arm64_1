package w55;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f389069d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f389070e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View.OnClickListener f389071f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.a f389072g;

    public d(View view, long j16, View.OnClickListener onClickListener, di5.a aVar) {
        this.f389069d = view;
        this.f389070e = j16;
        this.f389071f = onClickListener;
        this.f389072g = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/utils/CommonKt$setThrottleOnClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View view2 = this.f389069d;
        view2.setClickable(false);
        view2.postDelayed(new c(view2), this.f389070e);
        View.OnClickListener onClickListener = this.f389071f;
        if (onClickListener != null) {
            onClickListener.onClick(view2);
        }
        di5.a aVar = this.f389072g;
        if (aVar != null) {
            aVar.invoke();
        }
        ie0.a.h(this, "com/tencent/mm/utils/CommonKt$setThrottleOnClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

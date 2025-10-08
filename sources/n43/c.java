package n43;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f308670d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f308671e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View.OnClickListener f308672f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f308673g;

    public c(d dVar, String str, View.OnClickListener onClickListener, View view) {
        this.f308670d = dVar;
        this.f308671e = str;
        this.f308672f = onClickListener;
        this.f308673g = view;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/media/common/BaseOperationLayer$clickable$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f308670d.K("click: " + this.f308671e, new Object[0]);
        this.f308672f.onClick(this.f308673g);
        ie0.a.h(this, "com/tencent/mm/plugin/media/common/BaseOperationLayer$clickable$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

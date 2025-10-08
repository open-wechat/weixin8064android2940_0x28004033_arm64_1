package bg3;

import android.view.View;
import com.tencent.mm.ui.base.MMGridLayout;
import di5.p;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class l implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f15704d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMGridLayout f15705e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f15706f;

    public l(c cVar, MMGridLayout mMGridLayout, int i16) {
        this.f15704d = cVar;
        this.f15705e = mMGridLayout;
        this.f15706f = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/profile/ui/more_info/InfoItemConvert$onBindViewHolder$1$grid$1$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        p pVar = this.f15704d.f15690s;
        if (pVar != null) {
            pVar.invoke(this.f15705e.getData(), Integer.valueOf(this.f15706f));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/profile/ui/more_info/InfoItemConvert$onBindViewHolder$1$grid$1$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

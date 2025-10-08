package uc4;

import android.view.View;
import com.tencent.mm.plugin.vlog.ui.widget.PagInputView;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PagInputView f372121d;

    public d(PagInputView pagInputView) {
        this.f372121d = pagInputView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/vlog/ui/widget/PagInputView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        PagInputView pagInputView = this.f372121d;
        pagInputView.f166067o.requestFocus();
        pagInputView.setImeVisibility(true);
        ie0.a.h(this, "com/tencent/mm/plugin/vlog/ui/widget/PagInputView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

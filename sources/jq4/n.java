package jq4;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class n implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f282339d;

    public n(o oVar) {
        this.f282339d = oVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/tools/fs/album/uic/FileSelectorPreviewActionBarUIC$onCreateAfter$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f282339d.getActivity().finish();
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/tools/fs/album/uic/FileSelectorPreviewActionBarUIC$onCreateAfter$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

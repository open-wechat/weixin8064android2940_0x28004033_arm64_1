package md2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class h2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.v1 f304053d;

    public h2(com.tencent.mm.ui.widget.dialog.v1 v1Var) {
        this.f304053d = v1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/utils/FinderLiveUtil$handleLiveErrPage$2$1$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "eligibilityJumpInfo click cancel", null);
        this.f304053d.o();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/utils/FinderLiveUtil$handleLiveErrPage$2$1$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

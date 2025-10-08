package hf1;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class i implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f261071d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f261072e;

    public i(di5.l lVar, int i16) {
        this.f261071d = lVar;
        this.f261072e = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/audio/comment/view/BizCommentFooter$initSelectItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f261071d.invoke(Integer.valueOf(this.f261072e));
        ie0.a.h(this, "com/tencent/mm/plugin/audio/comment/view/BizCommentFooter$initSelectItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

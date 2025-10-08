package n74;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class i implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f309306d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f309307e;

    public i(di5.l lVar, int i16) {
        this.f309306d = lVar;
        this.f309307e = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ting/comment/view/TingCommentFooter$initSelectItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f309306d.invoke(Integer.valueOf(this.f309307e));
        ie0.a.h(this, "com/tencent/mm/plugin/ting/comment/view/TingCommentFooter$initSelectItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

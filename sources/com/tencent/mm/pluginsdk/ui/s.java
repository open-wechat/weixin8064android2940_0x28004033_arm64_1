package com.tencent.mm.pluginsdk.ui;

import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageView;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class s implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f180646d;

    public s(ImageView imageView) {
        this.f180646d = imageView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/AvatarDrawable$Factory$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View view2 = (View) view.getParent();
        while (true) {
            if (view2 == null) {
                break;
            }
            if (!view2.isClickable()) {
                view2 = view2.getParent() instanceof View ? (View) view2.getParent() : null;
            } else if (view2 instanceof AdapterView) {
                Object tag = this.f180646d.getTag();
                if (tag instanceof Integer) {
                    ((AdapterView) view2).performItemClick(null, ((Integer) tag).intValue(), -1L);
                }
            } else {
                view2.performClick();
            }
        }
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/AvatarDrawable$Factory$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

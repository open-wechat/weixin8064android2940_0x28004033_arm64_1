package com.tencent.mm.pluginsdk.ui.tools;

import android.content.res.Resources;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ListView;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class c1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ DropdownListView f181097d;

    public c1(DropdownListView dropdownListView) {
        this.f181097d = dropdownListView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        boolean z16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/tools/DropdownListView$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        DropdownListView dropdownListView = this.f181097d;
        boolean z17 = dropdownListView.f180923g;
        if (!z17 || (z16 = dropdownListView.f180924h)) {
            ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/tools/DropdownListView$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (z17 != (!z17) && !z16) {
            if (z17) {
                dropdownListView.f180924h = true;
                Animation animationLoadAnimation = AnimationUtils.loadAnimation(dropdownListView.getContext(), R.anim.dg);
                animationLoadAnimation.setAnimationListener(new e1(dropdownListView));
                ListView listView = dropdownListView.f180921e;
                kotlin.jvm.internal.o.d(listView);
                listView.startAnimation(animationLoadAnimation);
            } else {
                dropdownListView.f180924h = true;
                FrameLayout frameLayout = dropdownListView.f180920d;
                kotlin.jvm.internal.o.d(frameLayout);
                frameLayout.setVisibility(0);
                Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(dropdownListView.getContext(), R.anim.dc);
                animationLoadAnimation2.setAnimationListener(new d1(dropdownListView));
                ListView listView2 = dropdownListView.f180921e;
                kotlin.jvm.internal.o.d(listView2);
                listView2.startAnimation(animationLoadAnimation2);
            }
        }
        dropdownListView.getMOnFolderAlbumDialogDismiss();
        kotlin.jvm.internal.o.d(null);
        throw null;
    }
}

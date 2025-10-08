package com.tencent.mm.pluginsdk.ui.tools;

import android.content.res.Resources;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class h1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FileSelectorFolderView f181216d;

    public h1(FileSelectorFolderView fileSelectorFolderView) {
        this.f181216d = fileSelectorFolderView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/tools/FileSelectorFolderView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FileSelectorFolderView fileSelectorFolderView = this.f181216d;
        boolean z16 = fileSelectorFolderView.f180928g;
        if (z16 && !fileSelectorFolderView.f180929h) {
            if (z16) {
                fileSelectorFolderView.f180929h = true;
                Animation animationLoadAnimation = AnimationUtils.loadAnimation(fileSelectorFolderView.getContext(), R.anim.dd);
                animationLoadAnimation.setAnimationListener(new f1(fileSelectorFolderView));
                fileSelectorFolderView.f180927f.startAnimation(animationLoadAnimation);
                fileSelectorFolderView.f180926e.startAnimation(AnimationUtils.loadAnimation(fileSelectorFolderView.getContext(), R.anim.bd));
            } else {
                fileSelectorFolderView.f180929h = true;
                fileSelectorFolderView.f180925d.setVisibility(0);
                fileSelectorFolderView.f180926e.startAnimation(AnimationUtils.loadAnimation(fileSelectorFolderView.getContext(), R.anim.bc));
                Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(fileSelectorFolderView.getContext(), R.anim.df);
                animationLoadAnimation2.setAnimationListener(new g1(fileSelectorFolderView));
                fileSelectorFolderView.f180927f.startAnimation(animationLoadAnimation2);
            }
        }
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/tools/FileSelectorFolderView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

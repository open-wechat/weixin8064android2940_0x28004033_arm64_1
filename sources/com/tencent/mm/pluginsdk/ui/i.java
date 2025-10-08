package com.tencent.mm.pluginsdk.ui;

import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class i implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractVideoView f180416d;

    public i(AbstractVideoView abstractVideoView) {
        this.f180416d = abstractVideoView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/AbstractVideoView$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AbstractVideoView abstractVideoView = this.f180416d;
        com.tencent.mm.sdk.platformtools.m2.j(abstractVideoView.f179440e, "%s seek bar play button on click ", abstractVideoView.N());
        if (abstractVideoView.f179449q != null) {
            if (abstractVideoView.isPlaying()) {
                abstractVideoView.pause();
            } else if (x8.K0(abstractVideoView.f179449q.getF164603m())) {
                abstractVideoView.start();
            } else {
                abstractVideoView.play();
            }
        }
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/AbstractVideoView$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

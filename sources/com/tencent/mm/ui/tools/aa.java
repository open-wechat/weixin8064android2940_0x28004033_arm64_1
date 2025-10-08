package com.tencent.mm.ui.tools;

import android.view.View;
import com.tencent.mm.plugin.fav.ui.widget.FavVideoView;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class aa implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShowVideoUI f197034d;

    public aa(ShowVideoUI showVideoUI) {
        this.f197034d = showVideoUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/tools/ShowVideoUI$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ShowVideoUI showVideoUI = this.f197034d;
        FavVideoView favVideoView = showVideoUI.f196978o;
        if (favVideoView != null && !showVideoUI.f196981r) {
            favVideoView.a();
        }
        ie0.a.h(this, "com/tencent/mm/ui/tools/ShowVideoUI$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

package com.tencent.mm.ui;

import android.content.res.Resources;
import android.view.View;
import android.view.animation.AnimationUtils;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class k5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f195859d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FindMoreFriendsUI f195860e;

    public k5(FindMoreFriendsUI findMoreFriendsUI, View view) {
        this.f195860e = findMoreFriendsUI;
        this.f195859d = view;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        View view = this.f195859d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/FindMoreFriendsUI$38", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/FindMoreFriendsUI$38", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f195859d.startAnimation(AnimationUtils.loadAnimation(this.f195860e.getContext(), R.anim.f34631bd));
    }
}

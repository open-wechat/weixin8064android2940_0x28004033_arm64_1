package com.tencent.mm.plugin.flash;

import android.view.View;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.ArrayList;
import tw4.u7;

/* loaded from: classes4.dex */
public class k implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ FaceFlashProcessLayout f129027d;

    public k(FaceFlashProcessLayout faceFlashProcessLayout) {
        this.f129027d = faceFlashProcessLayout;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/flash/FaceFlashProcessLayout$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        r4.H("face-flash").y("show-dialog", 0L);
        u7.makeText(this.f129027d.getContext(), "ok", 1).show();
        ie0.a.i(true, this, "com/tencent/mm/plugin/flash/FaceFlashProcessLayout$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}

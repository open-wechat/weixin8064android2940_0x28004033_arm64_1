package com.tencent.mm.ui.tools;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class g1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CropImageNewUI f197132d;

    public g1(CropImageNewUI cropImageNewUI) {
        this.f197132d = cropImageNewUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/tools/CropImageNewUI$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        CropImageView cropImageView = this.f197132d.f196780i;
        if (cropImageView.f196790e == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CropImageView", "rotate not done! cause: btmp is null!", null);
        } else {
            float[] fArr = {r0.getWidth() / 2, cropImageView.f196790e.getHeight() / 2};
            cropImageView.getImageMatrix().mapPoints(fArr);
            cropImageView.getImageMatrix().postRotate(90.0f, fArr[0], fArr[1]);
            cropImageView.setImageBitmap(cropImageView.f196790e);
            cropImageView.invalidate();
            cropImageView.f196808z++;
        }
        ie0.a.h(this, "com/tencent/mm/ui/tools/CropImageNewUI$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

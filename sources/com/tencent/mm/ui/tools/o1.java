package com.tencent.mm.ui.tools;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public class o1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CropImageNewUI f197308d;

    public o1(CropImageNewUI cropImageNewUI) {
        this.f197308d = cropImageNewUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        CropImageNewUI cropImageNewUI = this.f197308d;
        if (CropImageNewUI.K6(cropImageNewUI)) {
            if (cropImageNewUI.f196785q || cropImageNewUI.f196786r || !cropImageNewUI.getIntent().getBooleanExtra("CropImage_DirectlyIntoFilter", false)) {
                if (1 == cropImageNewUI.f196776e) {
                    cropImageNewUI.f196778g.b(cropImageNewUI.f196784p, cropImageNewUI.f196783o);
                    cropImageNewUI.f196779h.setVisibility(8);
                    cropImageNewUI.f196778g.setVisibility(0);
                    ImageView imageView = cropImageNewUI.f196781m;
                    imageView.setTag(Integer.valueOf(imageView.getVisibility()));
                    cropImageNewUI.f196781m.setVisibility(8);
                    cropImageNewUI.f196780i.setVisibility(8);
                    View viewFindViewById = cropImageNewUI.f196778g.findViewById(R.id.f40619cn3);
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(4);
                    Collections.reverse(arrayList);
                    ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/ui/tools/CropImageNewUI", "switchToCropFilterMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/ui/tools/CropImageNewUI", "switchToCropFilterMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    return;
                }
                return;
            }
            if (cropImageNewUI.f196778g.getFilterBmp() == null) {
                cropImageNewUI.f196778g.b(cropImageNewUI.f196784p, cropImageNewUI.f196783o);
            }
            cropImageNewUI.f196779h.setVisibility(8);
            cropImageNewUI.f196778g.setVisibility(0);
            ImageView imageView2 = cropImageNewUI.f196781m;
            imageView2.setTag(Integer.valueOf(imageView2.getVisibility()));
            cropImageNewUI.f196781m.setVisibility(8);
            cropImageNewUI.f196780i.setVisibility(8);
            if (cropImageNewUI.getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e(), 0).getBoolean("CropImage_Filter_Show", true)) {
                return;
            }
            View viewFindViewById2 = cropImageNewUI.f196778g.findViewById(R.id.f40619cn3);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(4);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/ui/tools/CropImageNewUI$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/ui/tools/CropImageNewUI$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}

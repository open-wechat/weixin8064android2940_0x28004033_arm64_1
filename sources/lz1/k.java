package lz1;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class k implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ l f301493d;

    public k(l lVar) {
        this.f301493d = lVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/facedetect/motion/NormalFaceMotion$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f301493d.f301495b = true;
        ie0.a.h(this, "com/tencent/mm/plugin/facedetect/motion/NormalFaceMotion$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

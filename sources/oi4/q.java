package oi4;

import android.view.View;
import com.tencent.mm.plugin.websearch.ui.MMFTSImageRecognitionUI;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class q implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMFTSImageRecognitionUI f320046d;

    public q(MMFTSImageRecognitionUI mMFTSImageRecognitionUI) {
        this.f320046d = mMFTSImageRecognitionUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/websearch/ui/MMFTSImageRecognitionUI$onCreate$1$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = MMFTSImageRecognitionUI.G;
        this.f320046d.O6();
        ie0.a.h(this, "com/tencent/mm/plugin/websearch/ui/MMFTSImageRecognitionUI$onCreate$1$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

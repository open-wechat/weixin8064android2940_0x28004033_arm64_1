package oi4;

import android.view.View;
import com.tencent.mm.plugin.websearch.ui.MMFTSImageRecognitionUI;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class r implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMFTSImageRecognitionUI f320048d;

    public r(MMFTSImageRecognitionUI mMFTSImageRecognitionUI) {
        this.f320048d = mMFTSImageRecognitionUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/websearch/ui/MMFTSImageRecognitionUI$onCreate$1$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        MMFTSImageRecognitionUI mMFTSImageRecognitionUI = this.f320048d;
        if (mMFTSImageRecognitionUI.f171624f) {
            mMFTSImageRecognitionUI.O6();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/websearch/ui/MMFTSImageRecognitionUI$onCreate$1$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

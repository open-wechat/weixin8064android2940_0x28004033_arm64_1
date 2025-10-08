package ev1;

import android.view.View;
import com.tencent.mm.plugin.emojicapture.ui.capture.MoreStickerView;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class q0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ MoreStickerView f224191d;

    public q0(MoreStickerView moreStickerView) {
        this.f224191d = moreStickerView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emojicapture/ui/capture/MoreStickerView$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.a closeCallback = this.f224191d.getCloseCallback();
        if (closeCallback != null) {
            closeCallback.invoke();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/emojicapture/ui/capture/MoreStickerView$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

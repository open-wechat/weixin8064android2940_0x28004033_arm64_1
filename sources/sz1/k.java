package sz1;

import android.view.ViewGroup;
import com.tencent.mm.plugin.facedetectaction.ui.FaceActionUI;

/* loaded from: classes7.dex */
public class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FaceActionUI f359808d;

    public k(FaceActionUI faceActionUI) {
        this.f359808d = faceActionUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        FaceActionUI faceActionUI = this.f359808d;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) faceActionUI.f94648r.getLayoutParams();
        marginLayoutParams.topMargin = (int) (faceActionUI.f94643m.getHeight() * 0.4d);
        faceActionUI.f94648r.setLayoutParams(marginLayoutParams);
        faceActionUI.f94648r.setVisibility(0);
    }
}

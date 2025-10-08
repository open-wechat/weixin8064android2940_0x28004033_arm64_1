package sz1;

import android.view.ViewGroup;
import com.tencent.mm.plugin.facedetectaction.ui.FaceActionUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.lk;

/* loaded from: classes7.dex */
public class l implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FaceActionUI f359809d;

    public l(FaceActionUI faceActionUI) {
        this.f359809d = faceActionUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        FaceActionUI faceActionUI = this.f359809d;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) faceActionUI.f94646p.getLayoutParams();
        int height = ((int) (faceActionUI.f94643m.getHeight() * 0.4d)) + ((int) (faceActionUI.f94643m.getWidth() * 0.35d)) + lk.a(faceActionUI, 30);
        marginLayoutParams.topMargin = height;
        m2.j("MicroMsg.FaceActionUI", "topMargin\uff1a%d", Integer.valueOf(height));
        faceActionUI.f94646p.setLayoutParams(marginLayoutParams);
        faceActionUI.f94646p.setVisibility(0);
    }
}

package sz1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.facedetectaction.ui.FaceActionUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FaceActionUI f359789d;

    public b(FaceActionUI faceActionUI) {
        this.f359789d = faceActionUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.FaceActionUI", "openCameraPreviewFailedAnimation", null);
        FaceActionUI faceActionUI = this.f359789d;
        faceActionUI.f94653w.setText(R.string.c7i);
        faceActionUI.f94651u.setText(R.string.c7t);
        faceActionUI.f94651u.setOnClickListener(new a(this));
        faceActionUI.f94638e.setVisibility(8);
        faceActionUI.f94641h.setVisibility(0);
        faceActionUI.f94649s.clearAnimation();
        faceActionUI.f94645o.setVisibility(0);
        faceActionUI.f94639f.setVisibility(8);
    }
}

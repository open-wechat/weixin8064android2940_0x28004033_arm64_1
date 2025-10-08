package pz1;

import com.tencent.mm.plugin.facedetect.views.FaceNumberItemView;

/* loaded from: classes3.dex */
public class t implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FaceNumberItemView f331914d;

    public t(FaceNumberItemView faceNumberItemView) {
        this.f331914d = faceNumberItemView;
    }

    @Override // java.lang.Runnable
    public void run() {
        FaceNumberItemView faceNumberItemView = this.f331914d;
        int i16 = faceNumberItemView.f94604i;
        if (i16 > 30) {
            faceNumberItemView.f94599d.e();
        } else {
            faceNumberItemView.f94604i = i16 + 1;
            faceNumberItemView.invalidate();
        }
    }
}

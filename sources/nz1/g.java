package nz1;

import android.view.MenuItem;
import com.tencent.mm.plugin.facedetect.ui.FaceDetectConfirmUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public class g implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FaceDetectConfirmUI f315559d;

    public g(FaceDetectConfirmUI faceDetectConfirmUI) {
        this.f315559d = faceDetectConfirmUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        m2.j("MicroMsg.FaceDetectConfirmUI", "cancel with back button", null);
        int i16 = FaceDetectConfirmUI.T;
        this.f315559d.M6();
        return false;
    }
}

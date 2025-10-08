package c25;

import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.scanner.ImageQBarDataBean;
import com.tencent.mm.ui.chatting.gallery.ImageGalleryUI;
import com.tencent.mm.ui.widget.dialog.i1;
import java.io.IOException;
import k43.k;
import kotlin.jvm.internal.o;
import tw4.g4;
import z43.c;
import z43.d;
import z43.h;

/* loaded from: classes3.dex */
public final class b extends k implements z43.a {

    /* renamed from: d, reason: collision with root package name */
    public c f19267d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
    }

    @Override // z43.a
    public void F1(c cVar) {
        this.f19267d = cVar;
    }

    @Override // z43.a
    public void X1(l43.k mediaInfo, Bitmap bitmap, h hVar) {
        o.g(mediaInfo, "mediaInfo");
        o.g(bitmap, "bitmap");
    }

    @Override // z43.a
    public void cancel() {
    }

    @Override // z43.a
    public void e3(d scanResult, ImageQBarDataBean selectInfo, boolean z16) {
        o.g(scanResult, "scanResult");
        o.g(selectInfo, "selectInfo");
    }

    @Override // z43.a
    public c k2() {
        return this.f19267d;
    }

    @Override // z43.a
    public void q1(l43.k info, i1 i1Var, g4 g4Var) {
        o.g(info, "info");
    }

    @Override // z43.a
    public void w2(String imgPath) throws Resources.NotFoundException, PackageManager.NameNotFoundException, IOException {
        o.g(imgPath, "imgPath");
        AppCompatActivity activity = getActivity();
        ImageGalleryUI imageGalleryUI = activity instanceof ImageGalleryUI ? (ImageGalleryUI) activity : null;
        if (imageGalleryUI != null) {
            imageGalleryUI.o9(imgPath);
        }
    }
}

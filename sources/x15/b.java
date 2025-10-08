package x15;

import android.app.Activity;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.events.NotifyDealQBarStrResultEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.media.base.image.BaseQRCodeScanComponent;
import com.tencent.mm.ui.vas.VASActivity;
import dl.kl;
import kotlin.jvm.internal.o;
import zx4.v;

/* loaded from: classes3.dex */
public final class b implements v {

    /* renamed from: a */
    public final /* synthetic */ AppCompatActivity f419433a;

    /* renamed from: b */
    public final /* synthetic */ BaseQRCodeScanComponent f419434b;

    public b(AppCompatActivity appCompatActivity, BaseQRCodeScanComponent baseQRCodeScanComponent) {
        this.f419433a = appCompatActivity;
        this.f419434b = baseQRCodeScanComponent;
    }

    @Override // zx4.v
    public void a(NotifyDealQBarStrResultEvent event) {
        o.g(event, "event");
        StringBuilder sb6 = new StringBuilder("handleCode callback notifyEvent: ");
        kl klVar = event.f51885g;
        sb6.append(klVar.f213423c);
        m2.j("MediaGallery.DefaultQRCodeScanComponent", sb6.toString(), null);
        Activity activity = klVar.f213422b;
        AppCompatActivity appCompatActivity = this.f419433a;
        if (activity == appCompatActivity) {
            String str = klVar.f213421a;
            BaseQRCodeScanComponent baseQRCodeScanComponent = this.f419434b;
            if (o.b(str, baseQRCodeScanComponent.f195982m)) {
                if (klVar.f213423c != 3) {
                    return;
                }
                Bundle bundle = klVar.f213424d;
                if (bundle != null) {
                    bundle.getBoolean("key_scan_qr_code_result", true);
                }
                baseQRCodeScanComponent.f195982m = "";
                VASActivity vASActivity = appCompatActivity instanceof VASActivity ? (VASActivity) appCompatActivity : null;
                if (vASActivity != null) {
                    vASActivity.finishAfterNewActivityStarted();
                    return;
                }
                return;
            }
        }
        m2.e("MediaGallery.DefaultQRCodeScanComponent", "handleCode callback not the same", null);
    }
}

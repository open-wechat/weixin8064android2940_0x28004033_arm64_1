package x15;

import android.view.View;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileFailedEvent;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileResultEvent;
import com.tencent.mm.ui.media.base.image.BaseQRCodeScanComponent;
import dl.fq;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.o;
import zx4.u;

/* loaded from: classes3.dex */
public final class c implements u {

    /* renamed from: a */
    public final /* synthetic */ View f419435a;

    /* renamed from: b */
    public final /* synthetic */ BaseQRCodeScanComponent f419436b;

    public c(View view, BaseQRCodeScanComponent baseQRCodeScanComponent, String str) {
        this.f419435a = view;
        this.f419436b = baseQRCodeScanComponent;
    }

    @Override // zx4.u
    public void a(RecogQBarOfImageFileResultEvent event) {
        BaseQRCodeScanComponent baseQRCodeScanComponent;
        z43.d dVarK3;
        o.g(event, "event");
        String str = event.f52010g.f212846a;
        if (this.f419435a == null || (dVarK3 = BaseQRCodeScanComponent.K3((baseQRCodeScanComponent = this.f419436b), event)) == null) {
            return;
        }
        Map map = baseQRCodeScanComponent.f195979g;
        o.d(str);
        ((HashMap) map).put(str, dVarK3);
        fq fqVar = dVarK3.f441920a.f52010g;
        Objects.toString(fqVar != null ? fqVar.f212848c : null);
    }

    @Override // zx4.u
    public void b(RecogQBarOfImageFileFailedEvent event) {
        o.g(event, "event");
    }

    @Override // zx4.u
    public void c(String imagePath) {
        o.g(imagePath, "imagePath");
    }
}

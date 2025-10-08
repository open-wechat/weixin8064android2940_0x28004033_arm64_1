package x15;

import android.graphics.PointF;
import android.view.View;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileFailedEvent;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileResultEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.media.base.image.BaseQRCodeScanComponent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.o;
import zx4.u;

/* loaded from: classes3.dex */
public final class d implements u {

    /* renamed from: a */
    public final /* synthetic */ View f419437a;

    /* renamed from: b */
    public final /* synthetic */ BaseQRCodeScanComponent f419438b;

    /* renamed from: c */
    public final /* synthetic */ q43.f f419439c;

    /* renamed from: d */
    public final /* synthetic */ String f419440d;

    /* renamed from: e */
    public final /* synthetic */ l43.k f419441e;

    /* renamed from: f */
    public final /* synthetic */ z43.h f419442f;

    public d(View view, BaseQRCodeScanComponent baseQRCodeScanComponent, q43.f fVar, String str, l43.k kVar, z43.h hVar) {
        this.f419437a = view;
        this.f419438b = baseQRCodeScanComponent;
        this.f419439c = fVar;
        this.f419440d = str;
        this.f419441e = kVar;
        this.f419442f = hVar;
    }

    @Override // zx4.u
    public void a(RecogQBarOfImageFileResultEvent event) {
        o.g(event, "event");
        String str = event.f52010g.f212846a;
        if (this.f419437a != null) {
            BaseQRCodeScanComponent baseQRCodeScanComponent = this.f419438b;
            z43.d dVarK3 = BaseQRCodeScanComponent.K3(baseQRCodeScanComponent, event);
            q43.f fVar = this.f419439c;
            if (dVarK3 == null) {
                m2.e("MediaGallery.DefaultQRCodeScanComponent", "scan failed, mediaId: " + fVar.f333064b + " imgPath: " + this.f419440d, null);
                return;
            }
            dVarK3.f441925f = this.f419441e;
            Map map = baseQRCodeScanComponent.f195979g;
            o.d(str);
            ((HashMap) map).put(str, dVarK3);
            String str2 = fVar.f333064b;
            z43.h hVar = this.f419442f;
            if (hVar != null) {
                z43.g gVar = (z43.g) hVar;
                ArrayList arrayList = new ArrayList();
                for (PointF pointF : dVarK3.f441923d) {
                    float[] fArr = {pointF.x, pointF.y};
                    dVarK3.f441924e.mapPoints(fArr);
                    arrayList.add(new PointF(fArr[0], fArr[1]));
                }
                gVar.K3().a().setVisibility(0);
                gVar.K3().a().setOnMultiCodeMaskViewListener(new z43.e(gVar, dVarK3));
                gVar.K3().a().c(0, new ArrayList(dVarK3.f441921b), new ArrayList(arrayList), new ArrayList(dVarK3.f441922c), gVar.K3().f262502a.getHeight());
            }
        }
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

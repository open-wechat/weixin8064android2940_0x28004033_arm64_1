package k03;

import com.tencent.mm.plugin.mmsight.api.MMSightRecordView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes13.dex */
public class g implements t63.e {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.lite.api.g f285403a;

    /* renamed from: b */
    public final /* synthetic */ b f285404b;

    public g(b bVar, com.tencent.mm.plugin.lite.api.g gVar) {
        this.f285404b = bVar;
        this.f285403a = gVar;
    }

    @Override // t63.e
    public void a() {
        float[] supportZoomMultiple = null;
        m2.j("MicroMsg.LiteAppCameraManager", "LiteAppCamera InitDoneCallback", null);
        b bVar = this.f285404b;
        bVar.f285375o = true;
        HashMap map = new HashMap();
        MMSightRecordView mMSightRecordView = bVar.f285370j;
        if (mMSightRecordView != null) {
            supportZoomMultiple = mMSightRecordView.getSupportZoomMultiple();
            bVar.h();
        }
        if (supportZoomMultiple != null && supportZoomMultiple.length > 0) {
            bVar.f285376p = supportZoomMultiple[supportZoomMultiple.length - 1];
        }
        map.put("maxZoom", Float.valueOf(bVar.f285376p));
        this.f285403a.f(map);
        if (bVar.f285386z) {
            bVar.j(bVar.A, bVar.B);
        }
    }
}

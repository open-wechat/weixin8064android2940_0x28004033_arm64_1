package ki3;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.Future;
import org.json.JSONException;

/* loaded from: classes13.dex */
public final class m3 implements com.tencent.mm.plugin.mmsight.ui.h0 {

    /* renamed from: a */
    public final /* synthetic */ r3 f290136a;

    public m3(r3 r3Var) {
        this.f290136a = r3Var;
    }

    @Override // com.tencent.mm.plugin.mmsight.ui.h0
    public void a() throws Resources.NotFoundException {
        r3 r3Var = this.f290136a;
        r3Var.f290236t = true;
        r3Var.getClass();
        r3Var.t();
    }

    @Override // com.tencent.mm.plugin.mmsight.ui.h0
    public void b() throws JSONException {
        r3 r3Var = this.f290136a;
        Future future = r3Var.f290240x;
        if (future != null) {
            future.cancel(false);
        }
        View view = r3Var.f290227h;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/RecordButtonPlugin$setEnableType$2", "onPressDown", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/recordvideo/plugin/RecordButtonPlugin$setEnableType$2", "onPressDown", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        int[] iArr = new int[2];
        r3Var.f290225f.getLocationOnScreen(iArr);
        Bundle bundle = new Bundle();
        bundle.putInt("PARAM_PREPARE_CAMERA_ZOOM_LOCATION_INT", iArr[1]);
        r3Var.f290224e.l(ui3.y.f373209d, bundle);
        r3Var.f290226g.animate().alpha(0.0f).withEndAction(new l3(r3Var)).start();
        yi3.h hVar = yi3.h.f437076a;
        hVar.d(2);
        hVar.b(2);
        yi3.h.f437082g.f58028i = 1L;
    }

    @Override // com.tencent.mm.plugin.mmsight.ui.h0
    public void c() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordButtonPlugin", "onLongPressFinish", null);
        r3 r3Var = this.f290136a;
        if (r3Var.f290236t) {
            r3Var.f290236t = false;
            ui3.z.p(r3Var.f290224e, ui3.y.f373264z, null, 2, null);
        } else {
            r3Var.l(false);
        }
        lp1.g.f299044a.j("SnsPublishProcess", "endSessionShot", 1, jp1.u.f281697e);
    }
}

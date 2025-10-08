package sh;

import android.content.Context;
import android.content.Intent;
import com.tencent.matrix.openglleak.detector.OpenglIndexDetectorService;
import com.tencent.matrix.openglleak.hook.OpenGLHook;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import vi.j;

/* loaded from: classes11.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f356087d;

    public a(d dVar) {
        this.f356087d = dVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zBindService;
        d dVar = this.f356087d;
        dVar.getClass();
        OpenGLHook.getInstance().init();
        OpenGLHook.hookEgl();
        Context context = dVar.f356092h;
        try {
            zBindService = context.bindService(new Intent(context, (Class<?>) OpenglIndexDetectorService.class), new c(dVar), 1);
        } catch (Exception e16) {
            j.a("matrix.OpenglLeakPlugin", "bindService error = " + e16.getCause(), new Object[0]);
            zBindService = false;
        }
        j.a("matrix.OpenglLeakPlugin", "bindService result = " + zBindService, new Object[0]);
        if (zBindService) {
            if (d.f356091m != null) {
                g0.INSTANCE.B(1403L, 36L, 1L);
                m2.e("OpenglLeakPlugin.TAG", "onExpProcessSuccess call & report", null);
                return;
            }
            return;
        }
        if (d.f356091m != null) {
            g0.INSTANCE.B(1403L, 37L, 1L);
            m2.e("OpenglLeakPlugin.TAG", "onExpProcessFail call & report", null);
        }
    }
}

package ev1;

import android.os.SystemClock;
import android.view.View;
import com.tencent.mm.plugin.emojicapture.api.EmojiCaptureReporter;
import com.tencent.mm.plugin.emojicapture.ui.capture.CaptureContainer;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public final class e implements com.tencent.mm.plugin.mmsight.ui.h0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CaptureContainer f224164a;

    public e(CaptureContainer captureContainer) {
        this.f224164a = captureContainer;
    }

    @Override // com.tencent.mm.plugin.mmsight.ui.h0
    public void a() {
        CaptureContainer captureContainer = this.f224164a;
        captureContainer.f93103h.i(0, 100, xu1.o.f427659c * 1000, cv1.n.c(captureContainer), new b(captureContainer));
        captureContainer.f93106n.setShow(false);
        vu1.a aVar = captureContainer.presenter;
        if (aVar != null) {
            av1.g gVar = (av1.g) aVar;
            m2.j("MicroMsg.CapturePresenter", "start record " + gVar.f9545e, null);
            yu1.b bVar = gVar.f9550j;
            bVar.getClass();
            bVar.f439722c = "";
            bVar.f439723d = "";
            vu1.b bVar2 = gVar.f9542b;
            gVar.f9549i = bVar2.getF93108p().getText();
            bVar2.getF93108p().getClass();
            String str = gVar.f9549i;
            gVar.f9547g = str == null || str.length() == 0;
            m2.j("MicroMsg.CapturePresenter", "startRecord: useVoiceInput " + gVar.f9547g, null);
            if (gVar.f9547g && (!kotlin.jvm.internal.o.b("NON_NETWORK", w4.l(a3.f181960a)))) {
                bv1.f fVar = gVar.f9552l;
                if (fVar != null) {
                    gw0.v vVar = new gw0.v(1, 9, new bv1.e(fVar));
                    bv1.f.f18235b = vVar;
                    vVar.start();
                }
                gVar.f9553m.c(50L, 50L);
            }
            gVar.f9548h = false;
            gVar.f9545e = av1.b.f9534f;
            boolean z16 = x8.f182599a;
            gVar.f9546f = SystemClock.elapsedRealtime();
            long jCurrentTimeMillis = System.currentTimeMillis();
            EmojiCaptureReporter emojiCaptureReporter = gVar.f9544d;
            emojiCaptureReporter.f93042e = jCurrentTimeMillis;
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15982, 3, Long.valueOf(emojiCaptureReporter.f93041d), 0, 0, 0, 0, 0, 0, 0, Integer.valueOf(emojiCaptureReporter.G), emojiCaptureReporter.A, Integer.valueOf(emojiCaptureReporter.B), 0, Integer.valueOf(emojiCaptureReporter.C), emojiCaptureReporter.D, Integer.valueOf(emojiCaptureReporter.E), Integer.valueOf(emojiCaptureReporter.F));
        }
        if (!captureContainer.f93117y.j(false, 0)) {
            EmojiCaptureReporter.c(33, 1);
        }
        captureContainer.f93104i.setEnabled(false);
        captureContainer.f93104i.animate().alpha(0.0f).start();
        captureContainer.f(false, 0);
        View view = captureContainer.f93105m;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/emojicapture/ui/capture/CaptureContainer$1", w71.m.NAME, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/emojicapture/ui/capture/CaptureContainer$1", w71.m.NAME, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.mmsight.ui.h0
    public void b() {
        CaptureContainer captureContainer = this.f224164a;
        m2.j(captureContainer.f93099d, "onPressDown", null);
        int[] iArr = new int[2];
        captureContainer.f93103h.getLocationOnScreen(iArr);
        int i16 = iArr[1];
        dn0.j jVar = captureContainer.f93117y;
        if (jVar.f215053l == 0) {
            jVar.f215043b.u(i16, 10);
        }
    }

    @Override // com.tencent.mm.plugin.mmsight.ui.h0
    public void c() {
        CaptureContainer captureContainer = this.f224164a;
        m2.j(captureContainer.f93099d, "onLongPressFinish", null);
        c cVar = new c(captureContainer);
        captureContainer.f93101f.t(new t(captureContainer));
        CaptureContainer.b(captureContainer, captureContainer.f93117y.l(cVar));
    }
}

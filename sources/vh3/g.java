package vh3;

import android.content.Context;
import android.os.SystemClock;
import com.tencent.mm.plugin.recordvideo.activity.MMRecordUI;
import com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import yi3.j;

/* loaded from: classes13.dex */
public final class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f381795d;

    /* renamed from: e */
    public final /* synthetic */ h f381796e;

    /* renamed from: f */
    public final /* synthetic */ fn0.b f381797f;

    /* renamed from: g */
    public final /* synthetic */ int f381798g;

    public g(int i16, h hVar, fn0.b bVar, int i17) {
        this.f381795d = i16;
        this.f381796e = hVar;
        this.f381797f = bVar;
        this.f381798g = i17;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        h hVar = this.f381796e;
        int i16 = this.f381795d;
        if (i16 == 0 && !hVar.f381807h) {
            hVar.f381810k = false;
            Context context = hVar.f381800a;
            o.e(context, "null cannot be cast to non-null type com.tencent.mm.plugin.recordvideo.activity.MMRecordUI");
            ((MMRecordUI) context).finish();
            return;
        }
        if (hVar.f381805f.get(Integer.valueOf(i16)) == null) {
            if (hVar.f381804e.get(i16) == null) {
                m2.e("MicroMsg.RecordUIRouter", "No corresponding " + i16, null);
                hVar.f381810k = false;
                return;
            }
            Object obj = hVar.f381804e.get(i16);
            o.e(obj, "null cannot be cast to non-null type java.lang.Class<*>");
            Class cls = (Class) obj;
            m2.j("MicroMsg.RecordUIRouter", "create BasePluginLayout :".concat(cls.getSimpleName()), null);
            hVar.c(i16, cls, false);
        }
        BasePluginLayout basePluginLayout = hVar.f381806g;
        hVar.f381806g = (BasePluginLayout) hVar.f381805f.get(Integer.valueOf(i16));
        BasePluginLayout basePluginLayout2 = hVar.f381806g;
        if (basePluginLayout2 != null) {
            basePluginLayout2.q(this.f381797f);
        }
        BasePluginLayout basePluginLayout3 = hVar.f381806g;
        if (basePluginLayout3 != null) {
            basePluginLayout3.bringToFront();
        }
        if (basePluginLayout != null) {
            basePluginLayout.onPause();
        }
        if (basePluginLayout != null) {
            basePluginLayout.onDetach();
        }
        if (i16 == 1 || i16 == 2) {
            yi3.h.f437076a.n("KEY_EXIT_TIME_MS_LONG", Long.valueOf(System.currentTimeMillis()));
        } else if (i16 == 3) {
            yi3.h hVar2 = yi3.h.f437076a;
            hVar2.d(19);
            hVar2.n("KEY_EXIT_TIME_MS_LONG", Long.valueOf(System.currentTimeMillis()));
        }
        j jVar = j.f437087a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String simpleName = ((Class) hVar.f381804e.get(this.f381798g)).getSimpleName();
        m2.j("MicroMsg.VideoWidgetReporter", "setRouterLog >> time: " + jElapsedRealtime + ", clazzName: " + simpleName, null);
        lf0.g gVar = new lf0.g();
        gVar.p("time", jElapsedRealtime - j.f437089c);
        gVar.h("clazz", simpleName);
        j.f437090d.add(gVar.toString());
        hVar.f381810k = false;
    }
}

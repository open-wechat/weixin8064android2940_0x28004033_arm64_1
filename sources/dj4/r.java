package dj4;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.webview.fts.ui.FtsWebVideoView;
import com.tencent.mm.pluginsdk.ui.h1;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.thumbplayer.api.ITPPlayer;
import com.tencent.wcdb.core.Database;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class r implements h1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FtsWebVideoView f212013d;

    public r(FtsWebVideoView ftsWebVideoView) {
        this.f212013d = ftsWebVideoView;
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void F(String str, String str2) {
        m2.j("MicroMsg.FtsWebVideoView", "onVideoEnded", null);
        FtsWebVideoView ftsWebVideoView = this.f212013d;
        ej4.j jVar = ftsWebVideoView.H;
        if (jVar != null) {
            e4 e4Var = jVar.f221819b;
            if (e4Var != null) {
                e4Var.d();
            }
            try {
                jVar.j(jVar.g(3, null));
            } catch (JSONException e16) {
                m2.n("MicroMsg.JsApiVideoCallback", e16, null, new Object[0]);
            }
        }
        if (ftsWebVideoView.E) {
            ftsWebVideoView.j(0, true);
            return;
        }
        ftsWebVideoView.j(0, false);
        ftsWebVideoView.i();
        View view = ftsWebVideoView.f172035h;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webview/fts/ui/FtsWebVideoView", "showReplayCover", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/webview/fts/ui/FtsWebVideoView", "showReplayCover", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = ftsWebVideoView.f172036i;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/webview/fts/ui/FtsWebVideoView", "showReplayCover", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/webview/fts/ui/FtsWebVideoView", "showReplayCover", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = ftsWebVideoView.f172043s;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/webview/fts/ui/FtsWebVideoView", "showReplayCover", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/webview/fts/ui/FtsWebVideoView", "showReplayCover", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ftsWebVideoView.l();
        ftsWebVideoView.f172042r.setImageResource(R.drawable.c6e);
        ftsWebVideoView.f172034g.setVisibility(8);
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void H5(String str, String str2, Boolean bool) {
        m2.j("MicroMsg.FtsWebVideoView", "onVideoWaiting", null);
        FtsWebVideoView ftsWebVideoView = this.f212013d;
        ftsWebVideoView.f172034g.f152724i.setVisibility(8);
        ftsWebVideoView.M = true;
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void J(String str, String str2, int i16, int i17) {
        m2.j("MicroMsg.FtsWebVideoView", "onGetVideoSize width=%d height=%d", Integer.valueOf(i16), Integer.valueOf(i17));
        FtsWebVideoView ftsWebVideoView = this.f212013d;
        if (ftsWebVideoView.f172031d == u.AUTO) {
            u uVar = i16 < i17 ? u.PORTRAIT : u.LANDSCAPE;
            ftsWebVideoView.f172031d = uVar;
            m2.j("MicroMsg.FtsWebVideoView", "onGetVideoSize adjust direction from AUTO to %s", uVar);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void M(String str, String str2, String str3, int i16, int i17) throws JSONException {
        m2.j("MicroMsg.FtsWebVideoView", "onError errorMsg=%s what=%d extra=%d", str3, Integer.valueOf(i16), Integer.valueOf(i17));
        g0 g0Var = g0.INSTANCE;
        Integer numValueOf = Integer.valueOf(i16);
        Integer numValueOf2 = Integer.valueOf(i17);
        FtsWebVideoView ftsWebVideoView = this.f212013d;
        g0Var.c(14911, numValueOf, numValueOf2, ftsWebVideoView.P, w4.c(ftsWebVideoView.getContext()));
        ej4.j jVar = ftsWebVideoView.H;
        if (jVar != null) {
            jVar.getClass();
            m2.e("MicroMsg.JsApiVideoCallback", "onError what %d, extra %d", Integer.valueOf(i16), Integer.valueOf(i17));
            jVar.f();
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("errCode", i16);
                jSONObject.put("errMsg", i17 + "");
                jVar.j(jVar.g(7, jSONObject));
            } catch (JSONException e16) {
                m2.n("MicroMsg.JsApiVideoCallback", e16, null, new Object[0]);
            }
        }
        ftsWebVideoView.i();
        ftsWebVideoView.o(ftsWebVideoView.getContext().getString(R.string.f49180k73, i16 + ":" + i17), ftsWebVideoView.getContext().getString(R.string.f49184k80), null);
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void g2(String str, String str2, boolean z16) {
        m2.j("MicroMsg.FtsWebVideoView", "onVideoWaitingEnd", null);
        FtsWebVideoView ftsWebVideoView = this.f212013d;
        ftsWebVideoView.M = false;
        ftsWebVideoView.f172034g.f152724i.setVisibility(0);
        ftsWebVideoView.f172034g.A();
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void h(String str, String str2) {
        m2.j("MicroMsg.FtsWebVideoView", "onVideoPause", null);
        ej4.j jVar = this.f212013d.H;
        if (jVar != null) {
            e4 e4Var = jVar.f221819b;
            if (e4Var != null) {
                e4Var.d();
            }
            try {
                jVar.j(jVar.g(2, null));
            } catch (JSONException e16) {
                m2.n("MicroMsg.JsApiVideoCallback", e16, null, new Object[0]);
            }
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void i2(String str, String str2) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void k(String str, String str2) {
        int i16 = FtsWebVideoView.V;
        FtsWebVideoView ftsWebVideoView = this.f212013d;
        m2.j("MicroMsg.FtsWebVideoView", "onVideoPlay, isLive:%b", Boolean.valueOf(ftsWebVideoView.e()));
        ej4.j jVar = ftsWebVideoView.H;
        if (jVar != null) {
            jVar.f221820c = 0;
            if (jVar.f221819b == null) {
                jVar.f221819b = new e4(new ej4.i(jVar), true);
            }
            jVar.f221819b.c(250L, 250L);
            try {
                jVar.j(jVar.g(1, null));
            } catch (JSONException e16) {
                m2.n("MicroMsg.JsApiVideoCallback", e16, null, new Object[0]);
            }
        }
        long j16 = ftsWebVideoView.Q;
        if (j16 <= 0 || j16 == Database.DictDefaultMatchValue) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - ftsWebVideoView.Q;
        g0.INSTANCE.c(14909, Long.valueOf(jCurrentTimeMillis), Long.valueOf(System.currentTimeMillis()), Long.valueOf(jCurrentTimeMillis), w4.c(ftsWebVideoView.getContext()), ftsWebVideoView.P);
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void n(String str, String str2) {
        m2.j("MicroMsg.FtsWebVideoView", "onPrepared", null);
        FtsWebVideoView ftsWebVideoView = this.f212013d;
        e eVar = ftsWebVideoView.B;
        eVar.f211997i = -1;
        eVar.f211998j = 0;
        eVar.f211996h = 0.0f;
        ftsWebVideoView.f172034g.C(ftsWebVideoView.M);
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void onSeekComplete(ITPPlayer iTPPlayer) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void r3(String str, String str2, int i16, int i17, int i18) {
    }
}

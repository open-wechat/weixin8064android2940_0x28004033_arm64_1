package ej4;

import android.view.View;
import com.tencent.mm.plugin.websearch.widget.WebSearchWebVideoViewControlBar;
import com.tencent.mm.plugin.webview.fts.ui.FtsWebVideoView;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import dj4.b0;
import dj4.c0;
import java.lang.ref.WeakReference;
import org.json.JSONException;

/* loaded from: classes13.dex */
public class d implements e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FtsWebVideoView f221810a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f221811b;

    public d(g gVar, FtsWebVideoView ftsWebVideoView) {
        this.f221811b = gVar;
        this.f221810a = ftsWebVideoView;
    }

    @Override // ej4.e
    public void a() throws JSONException {
        WeakReference weakReference;
        View view;
        b0 b0VarE;
        WeakReference weakReference2;
        View view2;
        c0 c0Var = this.f221811b.f221814c;
        b0 b0VarE2 = c0Var.e(c0Var.f211984e);
        float[] fArr = c0Var.f211985f;
        if (b0VarE2 == null || (weakReference = b0VarE2.f211971a) == null || fArr == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        int i16 = c0Var.f211984e;
        int i17 = c0Var.f211983d;
        if (i16 != i17 && (b0VarE = c0Var.e(i17)) != null && (weakReference2 = b0VarE.f211971a) != null && (view2 = (View) weakReference2.get()) != null) {
            c0Var.f(c0Var.f211983d, fArr, view2.getVisibility());
        }
        int i18 = c0Var.f211984e;
        c0Var.f211983d = -1;
        c0Var.f211984e = -1;
        a aVar = c0Var.f211987h;
        if (aVar != null) {
            FtsWebVideoView ftsWebVideoView = ((b) aVar).f221806a;
            ftsWebVideoView.getClass();
            m2.j("MicroMsg.FtsWebVideoView", "onExitFullScreen", null);
            WebSearchWebVideoViewControlBar webSearchWebVideoViewControlBar = ftsWebVideoView.f172034g;
            if (webSearchWebVideoViewControlBar.N) {
                webSearchWebVideoViewControlBar.N = false;
                webSearchWebVideoViewControlBar.z();
            }
            ftsWebVideoView.a(false);
            c0Var.f211987h = null;
        }
        c0Var.f(i18, fArr, view.getVisibility());
    }

    @Override // ej4.e
    public void b() throws IllegalStateException {
        FtsWebVideoView ftsWebVideoView = this.f221810a;
        ftsWebVideoView.getClass();
        m2.j("MicroMsg.FtsWebVideoView", "onUIResume", null);
        ftsWebVideoView.f172032e.g();
    }

    @Override // ej4.e
    public void c() {
        FtsWebVideoView ftsWebVideoView = this.f221810a;
        ftsWebVideoView.getClass();
        m2.j("MicroMsg.FtsWebVideoView", "onUIPause", null);
        ftsWebVideoView.f172032e.e();
    }

    @Override // ej4.e
    public void d() {
        this.f221810a.g();
    }

    @Override // ej4.e
    public void e() {
        this.f221810a.f();
    }

    @Override // ej4.e
    public boolean onBackPressed() throws JSONException {
        FtsWebVideoView ftsWebVideoView = this.f221810a;
        if (!ftsWebVideoView.d()) {
            return false;
        }
        ftsWebVideoView.h(false);
        return true;
    }

    @Override // ej4.e
    public void onDestroy() {
        FtsWebVideoView ftsWebVideoView = this.f221810a;
        ftsWebVideoView.getClass();
        m2.j("MicroMsg.FtsWebVideoView", "onUIDestroy", null);
        m2.j("MicroMsg.FtsWebVideoView", "clean", null);
        ftsWebVideoView.q();
        ftsWebVideoView.f172032e.c();
        WebSearchWebVideoViewControlBar webSearchWebVideoViewControlBar = ftsWebVideoView.f172034g;
        e4 e4Var = webSearchWebVideoViewControlBar.M;
        if (e4Var != null) {
            e4Var.d();
        }
        e4 e4Var2 = webSearchWebVideoViewControlBar.L;
        if (e4Var2 != null) {
            e4Var2.d();
        }
        try {
            ftsWebVideoView.getContext().unregisterReceiver(ftsWebVideoView.U);
        } catch (Exception unused) {
        }
    }
}

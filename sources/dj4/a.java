package dj4;

import com.tencent.mm.plugin.webview.fts.ui.FtsWebVideoView;

/* loaded from: classes13.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f211967d;

    public a(e eVar) {
        this.f211967d = eVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        q qVar = (q) this.f211967d.f211993e;
        qVar.getClass();
        int i16 = FtsWebVideoView.V;
        FtsWebVideoView ftsWebVideoView = qVar.f212012a;
        boolean z16 = false;
        if (ftsWebVideoView.f172050z) {
            if (!(ftsWebVideoView.f172035h.getVisibility() == 0)) {
                z16 = true;
            }
        }
        if (z16) {
            ftsWebVideoView.f172034g.C(ftsWebVideoView.M);
        }
    }
}

package n75;

import com.tencent.mm.view.refreshLayout.WxRefreshLayout;
import kotlin.jvm.internal.o;

/* loaded from: classes14.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final WxRefreshLayout f309329a;

    /* renamed from: b, reason: collision with root package name */
    public m75.b f309330b;

    /* renamed from: c, reason: collision with root package name */
    public m75.b f309331c;

    /* renamed from: d, reason: collision with root package name */
    public g75.b f309332d;

    public a(WxRefreshLayout layout) {
        o.g(layout, "layout");
        this.f309329a = layout;
        m75.b bVar = m75.b.f303037p;
        this.f309330b = bVar;
        this.f309331c = bVar;
    }

    public final boolean a() {
        return this.f309330b == m75.b.f303036o;
    }

    public final boolean b() {
        return this.f309330b == m75.b.f303044w;
    }

    public final void c(m75.b state) {
        o.g(state, "state");
        m75.b bVar = this.f309330b;
        if (bVar == state) {
            if (this.f309331c != bVar) {
                this.f309331c = bVar;
                return;
            }
            return;
        }
        this.f309330b = state;
        this.f309331c = state;
        WxRefreshLayout wxRefreshLayout = this.f309329a;
        wxRefreshLayout.getClass();
        i75.g gVar = wxRefreshLayout.headerPlugin;
        a aVar = wxRefreshLayout.f200380h;
        if (gVar != null) {
            gVar.b(wxRefreshLayout, aVar.f309330b, state);
        }
        i75.g gVar2 = wxRefreshLayout.footerPlugin;
        if (gVar2 != null) {
            gVar2.b(wxRefreshLayout, aVar.f309330b, state);
        }
        if (state == m75.b.f303034m) {
            wxRefreshLayout.getCValues().f236621f = false;
        }
    }

    public final void d(m75.b state) {
        o.g(state, "state");
        m75.b bVar = this.f309330b;
        if (bVar.f303050f && bVar.f303048d != state.f303048d) {
            c(m75.b.f303037p);
        }
        if (this.f309331c != state) {
            this.f309331c = state;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0063, code lost:
    
        if (r6.f236638w == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00cf, code lost:
    
        if (r6.f236638w == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0110, code lost:
    
        if (r6.f236638w == false) goto L81;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(m75.b r6) {
        /*
            Method dump skipped, instructions count: 464
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: n75.a.e(m75.b):void");
    }
}

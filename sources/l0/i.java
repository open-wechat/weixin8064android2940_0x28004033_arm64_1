package l0;

import android.view.MenuItem;

/* loaded from: classes12.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f294883d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MenuItem f294884e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r f294885f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ j f294886g;

    public i(j jVar, k kVar, MenuItem menuItem, r rVar) {
        this.f294886g = jVar;
        this.f294883d = kVar;
        this.f294884e = menuItem;
        this.f294885f = rVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        k kVar = this.f294883d;
        if (kVar != null) {
            j jVar = this.f294886g;
            jVar.f294887d.G = true;
            kVar.f294889b.c(false);
            jVar.f294887d.G = false;
        }
        MenuItem menuItem = this.f294884e;
        if (menuItem.isEnabled() && menuItem.hasSubMenu()) {
            this.f294885f.q(menuItem, null, 4);
        }
    }
}

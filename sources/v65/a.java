package v65;

import qq4.n;

/* loaded from: classes13.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f379520d;

    public a(f fVar) {
        this.f379520d = fVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        f fVar = this.f379520d;
        if (((n) fVar.getPresenter()).f339129a.f352475w) {
            ((n) fVar.getPresenter()).f339129a.setFooterVisible(false);
            ((n) fVar.getPresenter()).f339129a.setActionBarVisible(false);
        } else {
            ((n) fVar.getPresenter()).f339129a.setFooterVisible(true);
            ((n) fVar.getPresenter()).f339129a.setActionBarVisible(true);
        }
    }
}

package androidx.appcompat.widget;

/* loaded from: classes12.dex */
public class s2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Toolbar f5559d;

    public s2(Toolbar toolbar) {
        this.f5559d = toolbar;
    }

    @Override // java.lang.Runnable
    public void run() {
        q qVar;
        ActionMenuView actionMenuView = this.f5559d.f5337d;
        if (actionMenuView == null || (qVar = actionMenuView.f5193z) == null) {
            return;
        }
        qVar.o();
    }
}

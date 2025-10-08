package g25;

import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f235309d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f235310e;

    public b(Runnable runnable, f fVar) {
        this.f235309d = runnable;
        this.f235310e = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f235309d.run();
        f fVar = this.f235310e;
        com.tencent.mm.ui.widget.snackbar.j.b(fVar.getString(R.string.c9u), null, fVar.getActivity(), null, null);
    }
}

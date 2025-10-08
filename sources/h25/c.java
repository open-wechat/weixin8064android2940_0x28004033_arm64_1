package h25;

import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f258567d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f258568e;

    public c(Runnable runnable, g gVar) {
        this.f258567d = runnable;
        this.f258568e = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f258567d.run();
        g gVar = this.f258568e;
        com.tencent.mm.ui.widget.snackbar.j.b(gVar.getString(R.string.c9u), null, gVar.getActivity(), null, null);
    }
}

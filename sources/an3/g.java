package an3;

import com.tencent.mm.plugin.scanner.box.BaseBoxDialogView;

/* loaded from: classes6.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseBoxDialogView f4658d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f4659e;

    public g(BaseBoxDialogView baseBoxDialogView, int i16) {
        this.f4658d = baseBoxDialogView;
        this.f4659e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        t tVar = this.f4658d.f149349i;
        if (tVar != null) {
            ((j0) tVar).dismissDialog(this.f4659e);
        }
    }
}

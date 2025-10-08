package ep2;

import com.tencent.mm.plugin.finder.webview.ad.CenterScrollFrameLayout;

/* loaded from: classes6.dex */
public final class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CenterScrollFrameLayout f222936d;

    public a(CenterScrollFrameLayout centerScrollFrameLayout) {
        this.f222936d = centerScrollFrameLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m dialog = this.f222936d.getDialog();
        if (dialog != null) {
            dialog.dismiss();
        }
    }
}

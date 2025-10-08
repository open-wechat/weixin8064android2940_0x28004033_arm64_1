package ep2;

import com.tencent.mm.plugin.finder.webview.ad.ExpandableScrollFrameLayout;

/* loaded from: classes6.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExpandableScrollFrameLayout f222953d;

    public d(ExpandableScrollFrameLayout expandableScrollFrameLayout) {
        this.f222953d = expandableScrollFrameLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m dialog = this.f222953d.getDialog();
        if (dialog != null) {
            dialog.dismiss();
        }
    }
}

package ep2;

import com.tencent.mm.plugin.finder.webview.ad.ExpandableScrollFrameLayout;

/* loaded from: classes6.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExpandableScrollFrameLayout f222954d;

    public e(ExpandableScrollFrameLayout expandableScrollFrameLayout) {
        this.f222954d = expandableScrollFrameLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m dialog = this.f222954d.getDialog();
        if (dialog != null) {
            dialog.dismiss();
        }
    }
}

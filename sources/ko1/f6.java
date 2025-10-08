package ko1;

import com.tencent.mm.plugin.clean.ui.fileindexui.CleanOtherAccountUI;

/* loaded from: classes.dex */
public final class f6 implements com.tencent.mm.ui.widget.dialog.y0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CleanOtherAccountUI f292010d;

    public f6(CleanOtherAccountUI cleanOtherAccountUI) {
        this.f292010d = cleanOtherAccountUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public final void onDismiss() {
        this.f292010d.f90399g = null;
    }
}

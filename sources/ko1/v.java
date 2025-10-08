package ko1;

import com.tencent.mm.plugin.clean.ui.fileindexui.CleanAllMessagesUI;

/* loaded from: classes.dex */
public final class v implements com.tencent.mm.ui.widget.dialog.y0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CleanAllMessagesUI f292486d;

    public v(CleanAllMessagesUI cleanAllMessagesUI) {
        this.f292486d = cleanAllMessagesUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public final void onDismiss() {
        this.f292486d.f90266f = null;
    }
}

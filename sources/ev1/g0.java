package ev1;

import android.content.DialogInterface;
import com.tencent.mm.plugin.emojicapture.api.EmojiCaptureReporter;
import com.tencent.mm.plugin.emojicapture.ui.capture.EditorStickerView;
import wq4.dw3;

/* loaded from: classes10.dex */
public final class g0 implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorStickerView f224169d;

    public g0(EditorStickerView editorStickerView) {
        this.f224169d = editorStickerView;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        EditorStickerView editorStickerView = this.f224169d;
        dw3 dw3Var = editorStickerView.f93138u;
        if (dw3Var != null) {
            editorStickerView.f93131n.a(dw3Var);
            String str = dw3Var.f397704d;
            yu1.t tVar = editorStickerView.f93132o;
            tVar.f439778e = str;
            tVar.f439780g = true;
        }
        EmojiCaptureReporter reporter = editorStickerView.getReporter();
        if (reporter != null) {
            reporter.e(26);
        }
    }
}

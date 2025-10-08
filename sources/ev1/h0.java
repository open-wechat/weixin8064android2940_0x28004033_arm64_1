package ev1;

import com.tencent.mm.plugin.emojicapture.api.EmojiCaptureReporter;
import com.tencent.mm.plugin.emojicapture.ui.capture.EditorStickerView;
import org.json.JSONException;
import wq4.dw3;

/* loaded from: classes10.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorStickerView f224171d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(EditorStickerView editorStickerView) {
        super(1);
        this.f224171d = editorStickerView;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        ou4.d dVar = (ou4.d) obj;
        dw3 dw3Var = dVar != null ? dVar.f322550a : null;
        EditorStickerView editorStickerView = this.f224171d;
        editorStickerView.f93138u = dw3Var;
        if (dVar != null) {
            EmojiCaptureReporter reporter = editorStickerView.getReporter();
            dw3 dw3Var2 = dVar.f322550a;
            if (reporter != null) {
                String str = dw3Var2.f397704d;
                String str2 = dw3Var2.f397706f;
                reporter.A = str;
                reporter.D = str2;
                reporter.B = dVar.f322551b;
                reporter.C = dVar.f322552c;
                reporter.e(23);
            }
            editorStickerView.f93136s = dw3Var2;
            editorStickerView.f93137t = dw3Var2.f397704d;
            pj0.u uVarC = pu4.i.f330806a.c(dw3Var2);
            if (uVarC == pj0.u.f327774f) {
                editorStickerView.c(uVarC);
            }
        }
        return oh5.f0.f319900a;
    }
}

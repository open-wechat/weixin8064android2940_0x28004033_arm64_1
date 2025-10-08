package ev1;

import com.tencent.mm.plugin.emojicapture.ui.capture.EditorStickerView;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;

/* loaded from: classes10.dex */
public final class c0 implements pj0.p {

    /* renamed from: a */
    public final /* synthetic */ EditorStickerView f224160a;

    public c0(EditorStickerView editorStickerView) {
        this.f224160a = editorStickerView;
    }

    @Override // pj0.p
    public void a(pj0.d dVar, pj0.u status) throws JSONException {
        pu4.o task = (pu4.o) dVar;
        kotlin.jvm.internal.o.g(task, "task");
        kotlin.jvm.internal.o.g(status, "status");
        String str = task.f330818f.f183206e;
        EditorStickerView editorStickerView = this.f224160a;
        if (kotlin.jvm.internal.o.b(str, editorStickerView.f93137t)) {
            m2.j(editorStickerView.f93124d, "onLoaderFin: " + status, null);
            editorStickerView.c(status);
        }
    }
}

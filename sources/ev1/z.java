package ev1;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.emojicapture.ui.capture.EditorStickerView;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorStickerView f224203d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f224204e;

    public z(EditorStickerView editorStickerView, int i16) {
        this.f224203d = editorStickerView;
        this.f224204e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        EditorStickerView editorStickerView = this.f224203d;
        RecyclerView recyclerView = editorStickerView.f93126f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        int i16 = this.f224204e;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/emojicapture/ui/capture/EditorStickerView$3$updateSelection$1", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
        recyclerView.Z0(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(recyclerView, "com/tencent/mm/plugin/emojicapture/ui/capture/EditorStickerView$3$updateSelection$1", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
        EditorStickerView.b(editorStickerView, i16);
        editorStickerView.f93126f.post(new y(editorStickerView));
    }
}

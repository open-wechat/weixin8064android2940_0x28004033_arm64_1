package tv2;

import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.game.media.preview.GameVideoPreviewUI;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes13.dex */
public class j implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f367251d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ GameVideoPreviewUI f367252e;

    public j(GameVideoPreviewUI gameVideoPreviewUI, List list) {
        this.f367252e = gameVideoPreviewUI;
        this.f367251d = list;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        GameVideoPreviewUI gameVideoPreviewUI = this.f367252e;
        gameVideoPreviewUI.f131686f.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        c0 c0Var = new c0(gameVideoPreviewUI);
        gameVideoPreviewUI.f131687g = c0Var;
        gameVideoPreviewUI.f131686f.setAdapter(c0Var);
        c0 c0Var2 = gameVideoPreviewUI.f131687g;
        c0Var2.getClass();
        List list = this.f367251d;
        if (!x8.L0(list)) {
            c0Var2.f367232d.addAll(list);
            x3.i(new t(c0Var2), 1000L);
        }
        GameVideoPreviewUI.K6(gameVideoPreviewUI, ((c0) gameVideoPreviewUI.f131686f.getAdapter()).v(gameVideoPreviewUI.f131695r));
        RecyclerView recyclerView = gameVideoPreviewUI.f131686f;
        int i16 = gameVideoPreviewUI.f131695r;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/game/media/preview/GameVideoPreviewUI$1", "onGlobalLayout", "()V", "Undefined", "scrollToPosition", "(I)V");
        recyclerView.Z0(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(recyclerView, "com/tencent/mm/plugin/game/media/preview/GameVideoPreviewUI$1", "onGlobalLayout", "()V", "Undefined", "scrollToPosition", "(I)V");
        GameVideoPreviewUI.L6(gameVideoPreviewUI, gameVideoPreviewUI.f131695r);
    }
}

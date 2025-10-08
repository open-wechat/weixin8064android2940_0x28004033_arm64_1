package am4;

import android.view.View;
import com.tencent.mm.plugin.wenote.ui.nativenote.NoteEditorUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class l implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f4501d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t f4502e;

    public l(t tVar, j jVar) {
        this.f4502e = tVar;
        this.f4501d = jVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wenote/ui/nativenote/toolview/WNToolViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t tVar = this.f4502e;
        View view2 = tVar.f4518a;
        char c16 = (view2 == null || view2.getVisibility() == 8) ? (char) 0 : tVar.f4519b.getVisibility() == 0 ? (char) 3 : (char) 1;
        boolean z16 = (c16 == 3 || c16 == 0) ? false : true;
        NoteEditorUI noteEditorUI = (NoteEditorUI) this.f4501d;
        noteEditorUI.n7(!z16, 0L);
        View view3 = noteEditorUI.T;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/wenote/ui/nativenote/NoteEditorUI", "onClickExtendBtn", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/wenote/ui/nativenote/NoteEditorUI", "onClickExtendBtn", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        noteEditorUI.m7(z16 ? 3 : 2, 100L);
        ie0.a.h(this, "com/tencent/mm/plugin/wenote/ui/nativenote/toolview/WNToolViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

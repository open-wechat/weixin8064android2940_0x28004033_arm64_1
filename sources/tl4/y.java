package tl4;

import android.view.View;
import com.tencent.mm.plugin.appbrand.utils.s4;
import com.tencent.mm.plugin.wenote.ui.nativenote.NoteEditorUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public class y implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f365724d;

    public y(a0 a0Var) {
        this.f365724d = a0Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wenote/model/nativenote/manager/WNNoteEditorOperateWindow$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        a0 a0Var = this.f365724d;
        a0Var.f365588a.dismiss();
        View view2 = a0Var.f365589b;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/wenote/model/nativenote/manager/WNNoteEditorOperateWindow$4", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        boolean z16 = false;
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/wenote/model/nativenote/manager/WNNoteEditorOperateWindow$4", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        z zVar = a0Var.f365590c;
        if (zVar != null) {
            NoteEditorUI noteEditorUI = (NoteEditorUI) zVar;
            m2.j("MicroMsg.Note.NoteEditorUI", "onOperateWindowPaste %s", Long.valueOf(noteEditorUI.B));
            int iC = u.c(noteEditorUI.getContext());
            d dVar = noteEditorUI.C1;
            if (iC == 2) {
                if (u.d(noteEditorUI)) {
                    noteEditorUI.j7();
                } else {
                    dVar.getClass();
                    s4.b(new d$$j(dVar, z16));
                    u.a();
                    pl4.i iVar = new pl4.i();
                    iVar.f328407s = "";
                    iVar.f328356b = false;
                    iVar.f328362h = false;
                    iVar.f328357c = 0;
                    iVar.f328364j = true;
                    dVar.b(iVar, false);
                    noteEditorUI.h7();
                }
            } else if (iC == 3) {
                ArrayList arrayListB = u.b();
                if (dVar.g(arrayListB)) {
                    noteEditorUI.j7();
                } else {
                    s4.b(new d$$j(dVar, z16));
                    noteEditorUI.C1.u(arrayListB, null, false, true, false, false, false);
                    noteEditorUI.e7();
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wenote/model/nativenote/manager/WNNoteEditorOperateWindow$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

package am4;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.wenote.ui.nativenote.NoteEditorUI;
import com.tencent.mm.plugin.wenote.ui.nativenote.h1;
import com.tencent.mm.pluginsdk.ui.tools.FileSelectorUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collections;
import tw4.u7;
import yt4.e1;
import yt4.h0;
import yt4.n0;

/* loaded from: classes10.dex */
public class q implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f4507d;

    public q(t tVar) {
        this.f4507d = tVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wenote/ui/nativenote/toolview/WNToolViewHolder$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t tVar = this.f4507d;
        if (tVar.f4522e.get() != null) {
            NoteEditorUI noteEditorUI = (NoteEditorUI) ((j) tVar.f4522e.get());
            noteEditorUI.getClass();
            m2.j("MicroMsg.Note.NoteEditorUI", "onClickFileBtn", null);
            noteEditorUI.C1.B(-1, false, true);
            if (eo.i.b()) {
                Intent intent = new Intent(noteEditorUI, (Class<?>) FileSelectorUI.class);
                intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 1);
                intent.putExtra("INTENT_MAX_SELECT_COUNT", 1);
                if (!((e1) ((n0) bv4.n0.c(n0.class))).ma(h0.STORAGE, new h1(noteEditorUI, noteEditorUI, intent))) {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList2.add(4100);
                    arrayList2.add(intent);
                    Collections.reverse(arrayList2);
                    ie0.a.k(noteEditorUI, arrayList2.toArray(), "com/tencent/mm/plugin/wenote/ui/nativenote/NoteEditorUI", "onClickFileBtn", "()V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
                }
            } else {
                u7.k(noteEditorUI, null);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wenote/ui/nativenote/toolview/WNToolViewHolder$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

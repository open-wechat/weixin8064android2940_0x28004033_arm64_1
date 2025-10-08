package am4;

import android.view.View;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.autogen.mmdata.rpt.FavoriteNoteClickReportStruct;
import com.tencent.mm.plugin.wenote.ui.nativenote.NoteEditorUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import tl4.n0;
import vl4.w;
import wk5.i0;

/* loaded from: classes13.dex */
public class f implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f4490d;

    public f(h hVar) {
        this.f4490d = hVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wenote/ui/nativenote/toolview/WNToolBarAdapter$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        h hVar = this.f4490d;
        if (hVar.f4494f.get() != null) {
            NoteEditorUI noteEditorUI = (NoteEditorUI) ((j) hVar.f4494f.get());
            noteEditorUI.getClass();
            ol4.h hVar2 = ((ol4.f) ol4.f.aa()).f320551d;
            if (hVar2 != null) {
                String strH = hVar2.h();
                ol4.i iVar = hVar2.f320562i;
                String strA = iVar.a(strH);
                boolean zG = hVar2.g();
                FavoriteNoteClickReportStruct favoriteNoteClickReportStruct = new FavoriteNoteClickReportStruct();
                favoriteNoteClickReportStruct.f53505d = 11;
                favoriteNoteClickReportStruct.f53507f = favoriteNoteClickReportStruct.b("noteid", strA, true);
                favoriteNoteClickReportStruct.f53508g = zG ? 1 : 0;
                favoriteNoteClickReportStruct.f53506e = favoriteNoteClickReportStruct.b("sessionID", iVar.f320569a, true);
                favoriteNoteClickReportStruct.k();
                if (m2.g() <= 1) {
                    String strN = favoriteNoteClickReportStruct.n();
                    kotlin.jvm.internal.o.f(strN, "toShowString(...)");
                    m2.j("MicroMsg.WNNoteReporter", "report%s %s", 14547, i0.r(strN, APLogFileUtil.SEPARATOR_LINE, " ", false));
                }
            }
            boolean z16 = !noteEditorUI.Z6(vl4.k.class);
            vl4.k kVar = w.f384409c;
            Boolean boolValueOf = Boolean.valueOf(z16);
            n0 n0Var = noteEditorUI.f177945n;
            if (n0Var != null) {
                n0Var.g(kVar, boolValueOf);
            }
            noteEditorUI.s7();
            noteEditorUI.n7(true, 50L);
            noteEditorUI.m7(1, 0L);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wenote/ui/nativenote/toolview/WNToolBarAdapter$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

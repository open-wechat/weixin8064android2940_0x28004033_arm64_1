package ul4;

import android.view.View;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.autogen.mmdata.rpt.FavoriteNoteClickReportStruct;
import com.tencent.mm.plugin.appbrand.utils.s4;
import com.tencent.mm.plugin.wenote.ui.nativenote.NoteEditorUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import tl4.d$$c;
import tl4.d$$g;
import tl4.d$$l;
import wk5.i0;

/* loaded from: classes13.dex */
public class j implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f374090d;

    public j(u uVar) {
        this.f374090d = uVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager$14", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        u uVar = this.f374090d;
        e eVar = uVar.f374126w;
        ol4.h hVar = ((ol4.f) ol4.f.aa()).f320551d;
        if (hVar != null) {
            String strH = hVar.h();
            ol4.i iVar = hVar.f320562i;
            String strA = iVar.a(strH);
            boolean zG = hVar.g();
            FavoriteNoteClickReportStruct favoriteNoteClickReportStruct = new FavoriteNoteClickReportStruct();
            favoriteNoteClickReportStruct.f53505d = 15;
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
        sl4.a aVar = uVar.f374125v;
        if (aVar != null) {
            ((NoteEditorUI) aVar).b7();
        }
        sl4.a aVar2 = uVar.f374125v;
        tl4.d dVar = aVar2 != null ? ((NoteEditorUI) aVar2).C1 : null;
        if (dVar != null) {
            if (dVar.f365606j) {
                s4.b(new d$$c(dVar));
            } else {
                s4.b(new d$$l(dVar));
            }
            s4.b(new d$$g(dVar));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager$14", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

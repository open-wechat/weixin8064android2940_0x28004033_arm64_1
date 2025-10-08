package am4;

import android.view.View;
import android.view.ViewGroup;
import bv4.n0;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.FavoriteNoteClickReportStruct;
import com.tencent.mm.plugin.wenote.model.nativenote.manager.WXRTEditText;
import com.tencent.mm.plugin.wenote.ui.nativenote.NoteEditorUI;
import com.tencent.mm.plugin.wenote.ui.nativenote.f1;
import com.tencent.mm.plugin.wenote.ui.nativenote.g1;
import com.tencent.mm.pluginsdk.ui.chat.t9;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import pp4.u;
import wk5.i0;

/* loaded from: classes13.dex */
public class p implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f4506d;

    public p(t tVar) {
        this.f4506d = tVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wenote/ui/nativenote/toolview/WNToolViewHolder$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t tVar = this.f4506d;
        if (tVar.f4522e.get() != null) {
            NoteEditorUI noteEditorUI = (NoteEditorUI) ((j) tVar.f4522e.get());
            noteEditorUI.getClass();
            ((g70.f) ((h70.j) n0.c(h70.j.class))).getClass();
            boolean zA = u.a(noteEditorUI, "android.permission.RECORD_AUDIO", 80, null, null);
            Boolean boolValueOf = Boolean.valueOf(zA);
            boolean z16 = x8.f182599a;
            m2.j("MicroMsg.Note.NoteEditorUI", "summerper checkPermission checkMicrophone[%b],stack[%s]", boolValueOf, new c4());
            if (zA) {
                WXRTEditText wXRTEditTextB = noteEditorUI.f177945n.b();
                int height = noteEditorUI.f177950q.getHeight() - noteEditorUI.getResources().getDimensionPixelSize(R.dimen.f36710ic);
                if (noteEditorUI.H1 == null) {
                    t9 t9Var = new t9(noteEditorUI.getContext(), false, null);
                    noteEditorUI.H1 = t9Var;
                    t9Var.setIsFromWeNote(true);
                    noteEditorUI.f177950q.addView(noteEditorUI.H1, new ViewGroup.LayoutParams(-1, height));
                    noteEditorUI.H1.setCallback(new f1(noteEditorUI, height, wXRTEditTextB));
                }
                ViewGroup.LayoutParams layoutParams = noteEditorUI.H1.getLayoutParams();
                if (layoutParams != null && (layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = noteEditorUI.getResources().getDimensionPixelSize(R.dimen.f36710ic);
                    layoutParams.height = height;
                    noteEditorUI.H1.setLayoutParams(layoutParams);
                }
                noteEditorUI.H1.k(true);
                noteEditorUI.H1.h();
                noteEditorUI.H1.setVisibility(0);
                noteEditorUI.H1.setTranslationY(height);
                noteEditorUI.H1.animate().cancel();
                noteEditorUI.H1.animate().translationY(0.0f).withEndAction(new g1(noteEditorUI)).start();
                ol4.h hVar = ((ol4.f) ol4.f.aa()).f320551d;
                if (hVar != null) {
                    String strH = hVar.h();
                    ol4.i iVar = hVar.f320562i;
                    String strA = iVar.a(strH);
                    boolean zG = hVar.g();
                    FavoriteNoteClickReportStruct favoriteNoteClickReportStruct = new FavoriteNoteClickReportStruct();
                    favoriteNoteClickReportStruct.f53505d = 17;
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
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wenote/ui/nativenote/toolview/WNToolViewHolder$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

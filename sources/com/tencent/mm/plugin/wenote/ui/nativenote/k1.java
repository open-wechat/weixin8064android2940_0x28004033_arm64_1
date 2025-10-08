package com.tencent.mm.plugin.wenote.ui.nativenote;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.FavoriteNoteClickReportStruct;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class k1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NoteEditorUI f178020d;

    public k1(NoteEditorUI noteEditorUI) {
        this.f178020d = noteEditorUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        ol4.h hVar = ((ol4.f) ol4.f.aa()).f320551d;
        boolean z16 = true;
        if (hVar != null) {
            String strH = hVar.h();
            ol4.i iVar = hVar.f320562i;
            String strA = iVar.a(strH);
            boolean zG = hVar.g();
            FavoriteNoteClickReportStruct favoriteNoteClickReportStruct = new FavoriteNoteClickReportStruct();
            favoriteNoteClickReportStruct.f53505d = 16;
            favoriteNoteClickReportStruct.f53507f = favoriteNoteClickReportStruct.b("noteid", strA, true);
            favoriteNoteClickReportStruct.f53508g = zG ? 1 : 0;
            favoriteNoteClickReportStruct.f53506e = favoriteNoteClickReportStruct.b("sessionID", iVar.f320569a, true);
            favoriteNoteClickReportStruct.k();
            if (m2.g() <= 1) {
                String strN = favoriteNoteClickReportStruct.n();
                kotlin.jvm.internal.o.f(strN, "toShowString(...)");
                m2.j("MicroMsg.WNNoteReporter", "report%s %s", 14547, wk5.i0.r(strN, APLogFileUtil.SEPARATOR_LINE, " ", false));
            }
        }
        NoteEditorUI noteEditorUI = this.f178020d;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) noteEditorUI.getContext(), 1, false);
        i1Var.f198483x = new k1$$a();
        i1Var.f198461i = new l1(this);
        i1Var.f198469q = new m1(this);
        if (noteEditorUI.f177968y0 == 2) {
            tl4.d dVar = noteEditorUI.C1;
            if (dVar.f365602f < 1 && dVar.f365601e < 1) {
                z16 = false;
            }
            if (!z16) {
                View viewFindViewById = noteEditorUI.findViewById(R.id.f39223fq);
                if (viewFindViewById != null) {
                    viewFindViewById.setTag(R.id.nwn, "1");
                }
                return false;
            }
        }
        View viewFindViewById2 = noteEditorUI.findViewById(R.id.f39223fq);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setTag(R.id.nwn, "0");
        }
        if (noteEditorUI.f177968y0 == 2) {
            noteEditorUI.e7();
            tl4.a0 a0Var = noteEditorUI.f177956t;
            if (a0Var != null) {
                a0Var.f365588a.dismiss();
            }
            noteEditorUI.f177954s.setVisibility(8);
            if (noteEditorUI.f177961v1) {
                ul4.u.h().c();
            }
        }
        noteEditorUI.K.postDelayed(new r1(this, i1Var), 100L);
        return false;
    }
}

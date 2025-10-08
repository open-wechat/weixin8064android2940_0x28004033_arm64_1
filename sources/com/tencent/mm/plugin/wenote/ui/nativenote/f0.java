package com.tencent.mm.plugin.wenote.ui.nativenote;

import android.app.ProgressDialog;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wenote.model.nativenote.manager.WXRTEditText;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import vz1.g4;

/* loaded from: classes10.dex */
public class f0 implements tl4.q {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ NoteEditorUI f177993a;

    public f0(NoteEditorUI noteEditorUI) {
        this.f177993a = noteEditorUI;
    }

    public void a(String str, pl4.k kVar) {
        int i16;
        com.tencent.mm.vfs.x1 x1VarM;
        m2.j("MicroMsg.Note.NoteEditorUI", "compressNoteVideo onExportFinish", null);
        NoteEditorUI noteEditorUI = this.f177993a;
        ProgressDialog progressDialog = noteEditorUI.N;
        if (progressDialog != null) {
            progressDialog.dismiss();
            noteEditorUI.N = null;
        }
        if (x8.K0(str) || !w6.k(str) || kVar == null || kVar.f328372v) {
            m2.j("MicroMsg.Note.NoteEditorUI", "file not exist or user canceled", null);
        } else {
            z7 z7VarA = z7.a(str);
            int posInDataList = 0;
            String str2 = z7VarA.f199965f;
            if (str2 != null) {
                String strK = e8.k(str2, false, false);
                if (!str2.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).getClass();
            long jG = ho.c.g();
            int iDb = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Db();
            z2 z2VarO = a3.f199467a.o(z7VarA, null);
            if (((z2VarO.a() && (x1VarM = z2VarO.f199952a.m(z2VarO.f199953b)) != null) ? x1VarM.f199919c : 0L) < jG) {
                kVar.f328386r = str;
                e0 e0Var = new e0(this, kVar);
                tl4.n0 n0Var = noteEditorUI.f177945n;
                tl4.d dVar = noteEditorUI.C1;
                dVar.getClass();
                WXRTEditText wXRTEditTextD = n0Var.d();
                if (wXRTEditTextD != null) {
                    posInDataList = wXRTEditTextD.getPosInDataList();
                    i16 = wXRTEditTextD.f177919p1;
                } else {
                    i16 = -1;
                }
                if (!dVar.s(e0Var, posInDataList, i16, wXRTEditTextD)) {
                    noteEditorUI.C1.t(kVar, noteEditorUI.f177945n.d(), true, true, false, true, false);
                }
            } else {
                co.a.makeText(noteEditorUI.getContext(), noteEditorUI.getString(R.string.cds, Integer.valueOf(iDb)), 1).show();
            }
        }
        noteEditorUI.n7(true, 100L);
        noteEditorUI.m7(1, 0L);
    }
}

package com.tencent.mm.plugin.wenote.ui.nativenote;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FavoriteOperationEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.ba;
import dl.ca;
import vz1.d2;
import vz1.f2;
import vz1.g4;

/* loaded from: classes13.dex */
public class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ c f177980d;

    public b(c cVar) {
        this.f177980d = cVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        c cVar = this.f177980d;
        NoteEditorUI noteEditorUI = cVar.f177983d;
        int i16 = NoteEditorUI.X1;
        noteEditorUI.X6();
        FavoriteOperationEvent favoriteOperationEvent = new FavoriteOperationEvent();
        ba baVar = favoriteOperationEvent.f51591g;
        baVar.f212390a = 32;
        baVar.f212394e = cVar.f177983d.B;
        favoriteOperationEvent.e();
        ca caVar = favoriteOperationEvent.f51592h;
        boolean z16 = caVar.f212480i;
        boolean z17 = caVar.f212472a != 0;
        m2.j("MicroMsg.Note.NoteEditorUI", "filter itemInfo localId:%s isPause:%s ret:%s", Long.valueOf(cVar.f177983d.B), Boolean.valueOf(caVar.f212480i), Integer.valueOf(caVar.f212472a));
        if (caVar.f212474c == null) {
            m2.j("MicroMsg.Note.NoteEditorUI", "[handleShareToFriend] path = null", null);
            tw4.e1.S(cVar.f177983d.getContext(), cVar.f177983d.getString(R.string.cck));
            return;
        }
        if (z16) {
            m2.j("MicroMsg.Note.NoteEditorUI", "[handleShareToFriend] notDownload", null);
            tw4.e1.S(cVar.f177983d.getContext(), cVar.f177983d.getString(R.string.i));
            return;
        }
        if (z17) {
            m2.j("MicroMsg.Note.NoteEditorUI", "[handleShareToFriend] notUpload", null);
            tw4.e1.S(cVar.f177983d.getContext(), cVar.f177983d.getString(R.string.j));
            return;
        }
        long jH = ho.c.h();
        NoteEditorUI noteEditorUI2 = cVar.f177983d;
        long j16 = noteEditorUI2.B;
        noteEditorUI2.getClass();
        d2 d2VarV = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().v(j16);
        long j17 = d2VarV != null ? d2VarV.field_datatotalsize : 0L;
        m2.j("MicroMsg.Note.NoteEditorUI", "note2Send, totalSize:%s", Long.valueOf(j17));
        if (j17 > jH) {
            tw4.e1.S(cVar.f177983d.getContext(), cVar.f177983d.getString(R.string.cf0, x8.e0(jH)));
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("Select_Conv_Type", 3);
        intent.putExtra("scene_from", 1);
        intent.putExtra("mutil_select_is_ret", true);
        intent.putExtra("select_fav_local_id", cVar.f177983d.B);
        NoteEditorUI.P6(cVar.f177983d, intent);
        oq4.l.v(cVar.f177983d, ".ui.transmit.SelectConversationUI", intent, 4102);
        f2.d(cVar.f177983d.B, 1, 0, -1);
        ((tv.y) ((uv.f0) bv4.n0.c(uv.f0.class))).db(5);
        cVar.f177983d.f95016h.f387318l++;
    }
}

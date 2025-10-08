package com.tencent.mm.plugin.wenote.ui.nativenote;

import com.tencent.mm.autogen.events.FavoriteOperationEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import dl.ba;
import java.util.Iterator;
import vz1.d2;
import vz1.g4;
import wq4.tl0;
import wq4.zk0;

/* loaded from: classes13.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NoteEditorUI f177983d;

    public c(NoteEditorUI noteEditorUI) {
        this.f177983d = noteEditorUI;
    }

    @Override // java.lang.Runnable
    public void run() throws InterruptedException {
        tl0 tl0Var;
        NoteEditorUI noteEditorUI = this.f177983d;
        tl4.d dVar = noteEditorUI.C1;
        String strP = dVar.p(true);
        if (noteEditorUI.T6(strP)) {
            FavoriteOperationEvent favoriteOperationEvent = new FavoriteOperationEvent();
            ba baVar = favoriteOperationEvent.f51591g;
            baVar.f212390a = 12;
            baVar.f212409t = 23;
            baVar.f212394e = noteEditorUI.B;
            favoriteOperationEvent.e();
        } else {
            if (noteEditorUI.H || noteEditorUI.F) {
                m2.j("MicroMsg.Note.NoteEditorUI", "syncWNNoteFavItem noteeditorui, do savewnnotefavitem %s", Long.valueOf(noteEditorUI.B));
                tl4.n0 n0Var = noteEditorUI.f177945n;
                noteEditorUI.o7(strP, true, true, n0Var.f365680n, n0Var.f365681o, n0Var.f365682p, dVar.n(strP));
            } else if (noteEditorUI.G) {
                m2.j("MicroMsg.Note.NoteEditorUI", "syncWNNoteFavItem noteeditorui, do updateWNNoteFavitem %s", Long.valueOf(noteEditorUI.B));
                tl4.n0 n0Var2 = noteEditorUI.f177945n;
                noteEditorUI.o7(strP, false, true, n0Var2.f365680n, n0Var2.f365681o, n0Var2.f365682p, dVar.n(strP));
            }
            noteEditorUI.f177955s1 = true;
        }
        if (noteEditorUI.O1 == null) {
            return;
        }
        d2 d2VarV = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().v(noteEditorUI.B);
        if (d2VarV != null && (tl0Var = d2VarV.field_favProto) != null) {
            Iterator it = tl0Var.f410838f.iterator();
            while (it.hasNext()) {
                zk0 zk0Var = (zk0) it.next();
                if (zk0Var.I == 3 && (zk0Var.f416089j2 != 0 || zk0Var.M1 != 0)) {
                    x3.h(new a(this));
                    return;
                }
            }
        }
        x3.h(new b(this));
    }
}

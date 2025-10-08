package com.tencent.mm.plugin.wenote.ui.nativenote;

import android.app.ProgressDialog;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.tencent.mm.plugin.wenote.model.nativenote.manager.WXRTEditText;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.t2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.util.ArrayList;
import vz1.p4;
import wq4.zk0;

/* loaded from: classes13.dex */
public class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f177987d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ NoteEditorUI f177988e;

    public d0(NoteEditorUI noteEditorUI, ArrayList arrayList) {
        this.f177988e = noteEditorUI;
        this.f177987d = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        NoteEditorUI noteEditorUI;
        int i16;
        int i17;
        int i18;
        int i19;
        int i26;
        String strT;
        ArrayList arrayList = new ArrayList();
        int posInDataList = 0;
        int i27 = 0;
        while (true) {
            ArrayList arrayList2 = this.f177987d;
            int size = arrayList2.size();
            String str = null;
            noteEditorUI = this.f177988e;
            if (i27 >= size) {
                break;
            }
            String origPath = (String) arrayList2.get(i27);
            pl4.f fVar = new pl4.f();
            fVar.f328385q = true;
            fVar.f328384p = 2;
            fVar.f328383o = noteEditorUI.C1.j();
            fVar.f328355a = ol4.k.b(fVar.toString(), 18);
            zk0 zk0Var = new zk0();
            noteEditorUI.Q = zk0Var;
            zk0Var.h0(fVar.f328355a);
            String thumbFullPath = ol4.k.c(noteEditorUI.Q);
            rj.j jVar = xl4.c.f424744a;
            if (x8.K0(thumbFullPath)) {
                thumbFullPath = p4.c() + "/" + (rj.k.g((origPath + System.currentTimeMillis()).getBytes()) + "_HD");
            }
            if (w6.k(thumbFullPath)) {
                str = thumbFullPath;
            } else {
                BitmapFactory.Options optionsJ0 = com.tencent.mm.sdk.platformtools.x.j0(origPath);
                if (optionsJ0 == null || (i17 = optionsJ0.outWidth) <= 0 || (i18 = optionsJ0.outHeight) <= 0) {
                    m2.e("MicroMsg.WNNoteUtil", "GetImageOptions Error", null);
                } else {
                    int i28 = i17 > 1280 ? 1280 : i17;
                    int i29 = i18 <= 1280 ? i18 : 1280;
                    if (i18 < i17) {
                        int i36 = i28;
                        i28 = i29;
                        i29 = i36;
                    }
                    if (t2.d(origPath) > 0) {
                        i26 = optionsJ0.outHeight;
                        i19 = optionsJ0.outWidth;
                    } else {
                        i19 = i28;
                        i26 = i29;
                    }
                    Bitmap.CompressFormat format = Bitmap.CompressFormat.JPEG;
                    kotlin.jvm.internal.o.g(origPath, "origPath");
                    kotlin.jvm.internal.o.g(format, "format");
                    kotlin.jvm.internal.o.g(thumbFullPath, "thumbFullPath");
                    if (com.tencent.mm.sdk.platformtools.x.u(origPath, i26, i19, format, 95, thumbFullPath, true) && (strT = com.tencent.mm.sdk.platformtools.x.T(origPath)) != null) {
                        com.tencent.mm.sdk.platformtools.x.H0(strT, thumbFullPath);
                    }
                    str = thumbFullPath;
                }
            }
            fVar.f328389s = str;
            fVar.f328386r = xl4.c.c(str, ol4.k.e(noteEditorUI.Q));
            arrayList.add(fVar);
            i27++;
        }
        ProgressDialog progressDialog = noteEditorUI.N;
        if (progressDialog == null || !progressDialog.isShowing()) {
            m2.j("MicroMsg.Note.NoteEditorUI", "user canceled", null);
            return;
        }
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
        if (!dVar.s(arrayList, posInDataList, i16, wXRTEditTextD)) {
            noteEditorUI.C1.u(arrayList, noteEditorUI.f177945n.d(), true, true, false, true, false);
        }
        noteEditorUI.n7(true, 100L);
        noteEditorUI.m7(1, 0L);
    }
}

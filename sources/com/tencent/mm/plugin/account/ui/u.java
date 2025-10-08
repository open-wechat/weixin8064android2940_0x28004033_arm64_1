package com.tencent.mm.plugin.account.ui;

import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.MenuItem;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes7.dex */
public class u implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseLoginVoiceUI f69851d;

    public u(BaseLoginVoiceUI baseLoginVoiceUI) {
        this.f69851d = baseLoginVoiceUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        int i17;
        BaseLoginVoiceUI baseLoginVoiceUI = this.f69851d;
        int i18 = baseLoginVoiceUI.G;
        if (i18 == 0) {
            i17 = !cv0.c.i() ? 7 : 6;
        } else {
            int i19 = ((i18 & 2) == 0 && (i18 & 4) == 0) ? 0 : 2;
            if ((i18 & 4) != 0) {
                i19 |= 4;
            }
            i17 = (i18 & 1) != 0 ? i19 | 1 : i19;
        }
        LayoutInflater.from(baseLoginVoiceUI);
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) baseLoginVoiceUI, 1, false);
        ArrayList arrayList = new ArrayList();
        new ArrayList();
        h1 h1Var = new h1(i17 | 8, baseLoginVoiceUI);
        i1 i1Var2 = new i1(baseLoginVoiceUI, null, null, null);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            tw4.h4 h4Var = (tw4.h4) ((MenuItem) it.next());
            h4Var.f367668x = null;
            h4Var.f367669y = null;
        }
        arrayList.clear();
        tw4.g4 g4Var = new tw4.g4(baseLoginVoiceUI);
        h1Var.onCreateMMMenu(g4Var);
        if (g4Var.z()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMSubMenuHelper", "show, menu empty", null);
            return;
        }
        i1Var.f198461i = h1Var;
        i1Var.f198469q = i1Var2;
        i1Var.f198453d = null;
        i1Var.E = null;
        i1Var.u();
    }
}

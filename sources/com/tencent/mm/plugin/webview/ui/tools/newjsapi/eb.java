package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.graphics.drawable.BitmapDrawable;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class eb implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ gj4.j f175958d;

    public eb(gj4.j jVar) {
        this.f175958d = jVar;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        ArrayList<ab> arrayList;
        bb bbVar = ib.f176130h;
        if (bbVar == null || (arrayList = bbVar.f175899c) == null) {
            return;
        }
        for (ab abVar : arrayList) {
            g4Var.n(abVar.f175875b, abVar.f175874a, new BitmapDrawable(this.f175958d.f247396a.getResources(), abVar.f175877d), 0);
        }
    }
}

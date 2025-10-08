package com.tencent.mm.plugin.finder.ui;

import android.content.Context;
import android.graphics.Bitmap;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class b7 implements com.tencent.mm.ui.tools.j4 {

    /* renamed from: a */
    public final /* synthetic */ FinderImagePreviewUI f121272a;

    /* renamed from: b */
    public final /* synthetic */ ArrayList f121273b;

    public b7(FinderImagePreviewUI finderImagePreviewUI, ArrayList arrayList) {
        this.f121272a = finderImagePreviewUI;
        this.f121273b = arrayList;
    }

    @Override // com.tencent.mm.ui.tools.j4
    public final void a() {
        String str;
        Bitmap bitmap;
        ArrayList arrayList = this.f121273b;
        if (arrayList == null || (str = (String) ph5.n0.X(arrayList)) == null) {
            str = "";
        }
        int i16 = FinderImagePreviewUI.E;
        FinderImagePreviewUI finderImagePreviewUI = this.f121272a;
        finderImagePreviewUI.getClass();
        if ((str.length() == 0) || (bitmap = finderImagePreviewUI.D) == null) {
            return;
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) finderImagePreviewUI, 1, false);
        i1Var.f198461i = new f7(finderImagePreviewUI);
        i1Var.f198469q = new h7(finderImagePreviewUI, str, bitmap);
        i1Var.u();
    }
}

package com.tencent.mm.ui.tools;

import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class b9 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f197049d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ShowImageUI f197050e;

    public b9(ShowImageUI showImageUI, ArrayList arrayList) {
        this.f197050e = showImageUI;
        this.f197049d = arrayList;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        ShowImageUI showImageUI = this.f197050e;
        g4Var.h(1, showImageUI.getString(R.string.i29), R.raw.icons_filled_share, showImageUI.getResources().getColor(R.color.f35342m));
        ArrayList arrayList = this.f197049d;
        arrayList.add(1);
        if (showImageUI.f196945e) {
            oq4.l.g("favorite");
            g4Var.h(3, showImageUI.getString(R.string.hjg), R.raw.bottomsheet_icon_fav, 0);
            arrayList.add(2);
        }
    }
}

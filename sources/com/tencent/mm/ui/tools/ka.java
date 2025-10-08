package com.tencent.mm.ui.tools;

import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class ka implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f197226d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ShowVideoUI f197227e;

    public ka(ShowVideoUI showVideoUI, ArrayList arrayList) {
        this.f197227e = showVideoUI;
        this.f197226d = arrayList;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        ShowVideoUI showVideoUI = this.f197227e;
        if (!showVideoUI.f196981r) {
            if (com.tencent.mm.vfs.w6.k(showVideoUI.f196972f)) {
                g4Var.add(0, 1, 0, showVideoUI.getString(R.string.ccw));
            }
            if (showVideoUI.f196982s) {
                g4Var.add(0, 3, 0, showVideoUI.getString(R.string.mfz));
            }
            g4Var.add(0, 2, 0, showVideoUI.getString(R.string.i8d));
            return;
        }
        boolean zK = com.tencent.mm.vfs.w6.k(showVideoUI.f196972f);
        ArrayList arrayList = this.f197226d;
        if (zK) {
            g4Var.h(1, showVideoUI.getString(R.string.i29), R.raw.icons_filled_share, showVideoUI.getResources().getColor(R.color.f35342m));
            arrayList.add(1);
        }
        if (showVideoUI.f196982s) {
            g4Var.h(3, showVideoUI.getString(R.string.hjg), R.raw.bottomsheet_icon_fav, 0);
            arrayList.add(2);
        }
    }
}

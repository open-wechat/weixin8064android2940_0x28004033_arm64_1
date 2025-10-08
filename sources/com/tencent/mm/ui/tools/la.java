package com.tencent.mm.ui.tools;

import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class la implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f197239d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ShowVideoUI f197240e;

    public la(ShowVideoUI showVideoUI, ArrayList arrayList) {
        this.f197240e = showVideoUI;
        this.f197239d = arrayList;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        g4Var.g(2, this.f197240e.getString(R.string.i8d), R.raw.icons_outlined_download);
        this.f197239d.add(4);
    }
}

package com.tencent.mm.ui.gridviewheaders;

import android.database.DataSetObserver;

/* loaded from: classes10.dex */
public class r extends DataSetObserver {

    /* renamed from: a */
    public final /* synthetic */ s f195606a;

    public r(s sVar) {
        this.f195606a = sVar;
    }

    @Override // android.database.DataSetObserver
    public void onChanged() {
        this.f195606a.notifyDataSetChanged();
    }

    @Override // android.database.DataSetObserver
    public void onInvalidated() {
        this.f195606a.notifyDataSetInvalidated();
    }
}

package com.tencent.mm.ui.gridviewheaders;

import android.database.DataSetObserver;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class c extends DataSetObserver {

    /* renamed from: a */
    public final /* synthetic */ h f195578a;

    public c(h hVar) {
        this.f195578a = hVar;
    }

    @Override // android.database.DataSetObserver
    public void onChanged() {
        h hVar = this.f195578a;
        hVar.f195591f = 0;
        b bVar = hVar.f195589d;
        int iE = bVar.e();
        if (iE == 0) {
            hVar.f195591f = bVar.getCount();
        } else {
            for (int i16 = 0; i16 < iE; i16++) {
                hVar.f195591f += bVar.b(i16) + hVar.f195594i;
            }
        }
        hVar.notifyDataSetChanged();
    }

    @Override // android.database.DataSetObserver
    public void onInvalidated() {
        h hVar = this.f195578a;
        ((ArrayList) hVar.f195593h).clear();
        hVar.notifyDataSetInvalidated();
    }
}

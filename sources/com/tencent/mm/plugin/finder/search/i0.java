package com.tencent.mm.plugin.finder.search;

import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class i0 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final /* synthetic */ FinderFansSearchUI f118280d;

    public i0(FinderFansSearchUI finderFansSearchUI) {
        this.f118280d = finderFansSearchUI;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f118280d.f118089u.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:146:0x01b1  */
    @Override // androidx.recyclerview.widget.c2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(androidx.recyclerview.widget.h3 r28, int r29) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 562
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.search.i0.onBindViewHolder(androidx.recyclerview.widget.h3, int):void");
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        FinderFansSearchUI finderFansSearchUI = this.f118280d;
        AppCompatActivity context = finderFansSearchUI.getContext();
        kotlin.jvm.internal.o.d(context);
        View viewInflate = context.getLayoutInflater().inflate(R.layout.agt, parent, false);
        kotlin.jvm.internal.o.d(viewInflate);
        return new f0(finderFansSearchUI, viewInflate);
    }
}

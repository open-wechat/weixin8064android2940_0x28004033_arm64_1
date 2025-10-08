package com.tencent.mm.plugin.record.ui;

import android.content.DialogInterface;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FavoriteOperationEvent;
import com.tencent.mm.ui.widget.dialog.r3;
import dl.ba;

/* loaded from: classes7.dex */
public class k implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f146206d;

    public k(l lVar) {
        this.f146206d = lVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        l lVar = this.f146206d;
        r3 r3VarP = tw4.e1.P(lVar.f146220d.f146226d.getContext(), "", lVar.f146220d.f146226d.getString(R.string.f46340t2), false, false, null);
        FavoriteOperationEvent favoriteOperationEvent = new FavoriteOperationEvent();
        ba baVar = favoriteOperationEvent.f51591g;
        baVar.f212390a = 12;
        baVar.f212409t = 20;
        baVar.f212394e = lVar.f146220d.f146226d.f146040w;
        baVar.f212399j = new j(this, r3VarP);
        favoriteOperationEvent.e();
    }
}

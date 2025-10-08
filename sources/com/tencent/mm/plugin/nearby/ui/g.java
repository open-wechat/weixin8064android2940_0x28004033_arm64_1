package com.tencent.mm.plugin.nearby.ui;

import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class g implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ l f143312d;

    public g(l lVar) {
        this.f143312d = lVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        sb3.f fVar = new sb3.f(2, 0.0f, 0.0f, 0, 0, "", "");
        l lVar = this.f143312d;
        lVar.f143333h = fVar;
        rg0.j1.d().g(lVar.f143333h);
        Context context = lVar.f143330e;
        lVar.f143332g = tw4.e1.P(context, context.getString(R.string.yv), lVar.f143330e.getString(R.string.h5z), true, true, new f(this));
    }
}

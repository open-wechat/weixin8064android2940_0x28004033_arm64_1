package com.tencent.mm.plugin.finder.feed.ui;

import android.content.DialogInterface;
import org.json.JSONException;
import wq4.mh5;
import wq4.vr5;

/* loaded from: classes3.dex */
public final class vi implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderSharePostUI f104825d;

    public vi(FinderSharePostUI finderSharePostUI) {
        this.f104825d = finderSharePostUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) throws JSONException {
        String string;
        String string2;
        FinderSharePostUI finderSharePostUI = this.f104825d;
        vr5 vr5Var = finderSharePostUI.f103807x;
        if (vr5Var == null) {
            kotlin.jvm.internal.o.o("shareData");
            throw null;
        }
        mh5 mh5Var = (mh5) vr5Var.getCustom(1);
        String str = "";
        if (mh5Var == null || (string = mh5Var.getString(0)) == null) {
            string = "";
        }
        vr5 vr5Var2 = finderSharePostUI.f103807x;
        if (vr5Var2 == null) {
            kotlin.jvm.internal.o.o("shareData");
            throw null;
        }
        mh5 mh5Var2 = (mh5) vr5Var2.getCustom(1);
        if (mh5Var2 != null && (string2 = mh5Var2.getString(1)) != null) {
            str = string2;
        }
        finderSharePostUI.V6(-6, "teenmode", string, str);
        finderSharePostUI.finish();
    }
}

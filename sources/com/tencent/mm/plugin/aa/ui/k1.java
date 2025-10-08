package com.tencent.mm.plugin.aa.ui;

import android.content.DialogInterface;
import java.util.List;

/* loaded from: classes7.dex */
public class k1 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ List f68507d;

    /* renamed from: e */
    public final /* synthetic */ m1 f68508e;

    public k1(m1 m1Var, List list) {
        this.f68508e = m1Var;
        this.f68507d = list;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        AASelectContactUI.o7(this.f68508e.f68525d, this.f68507d);
    }
}

package com.tencent.mm.app;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.g9;

/* loaded from: classes8.dex */
public class a7 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g9 f50647d;

    public a7(g9 g9Var) {
        this.f50647d = g9Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        f4.a aVar = this.f50647d.f182107h;
        if (aVar != null) {
            aVar.accept(-1);
        }
    }
}

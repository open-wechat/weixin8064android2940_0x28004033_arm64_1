package com.tencent.mm.console;

import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class b0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f61710d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f61711e;

    public b0(String str, Context context) {
        this.f61710d = str;
        this.f61711e = context;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.b0.e(this.f61710d);
        co.a.makeText(this.f61711e, R.string.kbv, 0).show();
    }
}

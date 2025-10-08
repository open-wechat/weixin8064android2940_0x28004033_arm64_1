package com.tencent.mm.console;

import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class g0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f61720d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f61721e;

    public g0(String str, Context context) {
        this.f61720d = str;
        this.f61721e = context;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.b0.e(this.f61720d);
        co.a.makeText(this.f61721e, R.string.kbv, 0).show();
    }
}

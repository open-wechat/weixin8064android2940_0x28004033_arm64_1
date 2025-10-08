package com.tencent.mm.console;

import android.content.Context;
import android.content.DialogInterface;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class o implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f61744d;

    /* renamed from: e */
    public final /* synthetic */ int f61745e;

    /* renamed from: f */
    public final /* synthetic */ ArrayList f61746f;

    /* renamed from: g */
    public final /* synthetic */ Context f61747g;

    public o(String str, int i16, ArrayList arrayList, Context context) {
        this.f61744d = str;
        this.f61745e = i16;
        this.f61746f = arrayList;
        this.f61747g = context;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        ((rd5.t0) rd5.t0.f344539d).g(new n(this));
    }
}

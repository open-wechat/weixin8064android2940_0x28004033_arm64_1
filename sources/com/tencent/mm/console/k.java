package com.tencent.mm.console;

import android.content.Context;
import android.content.DialogInterface;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class k implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ int f61730d;

    /* renamed from: e */
    public final /* synthetic */ ArrayList f61731e;

    /* renamed from: f */
    public final /* synthetic */ Context f61732f;

    public k(int i16, ArrayList arrayList, Context context) {
        this.f61730d = i16;
        this.f61731e = arrayList;
        this.f61732f = context;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        ((rd5.t0) rd5.t0.f344539d).g(new j(this));
    }
}

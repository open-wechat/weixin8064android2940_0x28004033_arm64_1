package com.tencent.mm.plugin.fav.ui;

import android.app.Dialog;
import java.security.NoSuchAlgorithmException;
import java.util.List;

/* loaded from: classes13.dex */
public class x0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ List f95902d;

    /* renamed from: e */
    public final /* synthetic */ Dialog f95903e;

    /* renamed from: f */
    public final /* synthetic */ y0 f95904f;

    public x0(y0 y0Var, List list, Dialog dialog) {
        this.f95904f = y0Var;
        this.f95902d = list;
        this.f95903e = dialog;
    }

    @Override // java.lang.Runnable
    public void run() throws NoSuchAlgorithmException {
        vz1.o1.o(this.f95902d, 29);
        com.tencent.mm.sdk.platformtools.x3.h(new w0(this));
    }
}

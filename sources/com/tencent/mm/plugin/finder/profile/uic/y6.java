package com.tencent.mm.plugin.finder.profile.uic;

import android.content.res.Resources;
import org.json.JSONException;
import wq4.ws2;

/* loaded from: classes2.dex */
public final class y6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lb f117506d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ws2 f117507e;

    public y6(lb lbVar, ws2 ws2Var) {
        this.f117506d = lbVar;
        this.f117507e = ws2Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException, Resources.NotFoundException {
        lb lbVar = this.f117506d;
        ws2 ws2Var = this.f117507e;
        lbVar.u4(ws2Var, false);
        lbVar.E3(ws2Var);
    }
}

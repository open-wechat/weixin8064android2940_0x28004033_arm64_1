package com.tencent.mm.pluginsdk.model.app;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.opensdk.channel.MMessageActV2;
import com.tencent.mm.opensdk.modelmsg.ShowMessageFromWX;

/* loaded from: classes7.dex */
public class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShowMessageFromWX.Req f178769d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f178770e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f178771f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ t4 f178772g;

    public p(ShowMessageFromWX.Req req, String str, Context context, t4 t4Var) {
        this.f178769d = req;
        this.f178770e = str;
        this.f178771f = context;
        this.f178772g = t4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        Bundle bundle = new Bundle();
        this.f178769d.toBundle(bundle);
        k1.g(bundle);
        k1.h(bundle);
        MMessageActV2.Args args = new MMessageActV2.Args();
        args.targetPkgName = this.f178770e;
        args.bundle = bundle;
        args.flags = 268435456;
        boolean zSend = MMessageActV2.send(this.f178771f, args);
        t4 t4Var = this.f178772g;
        if (t4Var != null) {
            t4Var.a(zSend, false);
        }
    }
}

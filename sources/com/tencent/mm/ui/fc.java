package com.tencent.mm.ui;

import android.content.Context;
import com.tencent.mm.plugin.sandbox.SubCoreSandBox;

/* loaded from: classes9.dex */
public class fc implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f195477d;

    /* renamed from: e */
    public final /* synthetic */ String f195478e;

    /* renamed from: f */
    public final /* synthetic */ Context f195479f;

    public fc(int i16, String str, Context context) {
        this.f195477d = i16;
        this.f195478e = str;
        this.f195479f = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f195477d == 4 && com.tencent.mm.pluginsdk.model.app.b.c() == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMErrorProcessor", "alphaUpdateInfo expired", null);
        } else if (bv4.n0.c(e73.f.class) != null) {
            ((SubCoreSandBox) ((e73.f) bv4.n0.c(e73.f.class))).getClass();
            if (com.tencent.mm.sandbox.monitor.l.c(this.f195478e, false) != null) {
                com.tencent.mm.sdk.platformtools.x3.h(new ec(this));
            }
        }
    }
}

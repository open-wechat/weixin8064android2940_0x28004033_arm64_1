package com.tencent.mm.plugin.appbrand.launching;

import android.database.Cursor;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.tipsmsg.TipsMsgInfo;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class e0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandInitConfigWC f79692d;

    public e0(AppBrandInitConfigWC appBrandInitConfigWC) {
        this.f79692d = appBrandInitConfigWC;
    }

    @Override // java.lang.Runnable
    public void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        ic1.n nVar = (ic1.n) com.tencent.mm.plugin.appbrand.app.h9.Ma(ic1.n.class);
        if (nVar != null) {
            AppBrandInitConfigWC appBrandInitConfigWC = this.f79692d;
            String appId = appBrandInitConfigWC.f72848d;
            kotlin.jvm.internal.o.g(appId, "appId");
            ArrayList arrayList = new ArrayList();
            Cursor cursorRawQuery = nVar.rawQuery("select * from TipsMsgInfo where appId = '" + appId + '\'', new String[0]);
            while (cursorRawQuery.moveToNext()) {
                try {
                    TipsMsgInfo tipsMsgInfo = new TipsMsgInfo();
                    tipsMsgInfo.convertFrom(cursorRawQuery);
                    if (tipsMsgInfo.field_expireTime < com.tencent.mm.sdk.platformtools.x8.i1()) {
                        ic1.m.b(tipsMsgInfo, 4);
                        ic1.m.a(tipsMsgInfo);
                    } else {
                        arrayList.add(tipsMsgInfo);
                    }
                } catch (Throwable th6) {
                    try {
                        throw th6;
                    } catch (Throwable th7) {
                        ai5.b.a(cursorRawQuery, th6);
                        throw th7;
                    }
                }
            }
            ai5.b.a(cursorRawQuery, null);
            if (arrayList.size() > 0) {
                com.tencent.mm.plugin.appbrand.task.s0.B().N(appBrandInitConfigWC.f72848d, new d0(this, arrayList));
            }
        }
    }
}

package com.tencent.mm.plugin.lite;

import com.tencent.mm.plugin.lite.logic.z0;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes12.dex */
public class f0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f134966d;

    public f0(w wVar, String str) {
        this.f134966d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        z0 z0VarR = z0.r();
        String str = this.f134966d;
        synchronized (z0VarR.f135467n) {
            r4 r4VarH = r4.H("liteapp_schedule_data");
            if (((ConcurrentHashMap) z0VarR.f135466m).containsKey(str)) {
                ((e4) ((ConcurrentHashMap) z0VarR.f135466m).get(str)).d();
            }
            ((ConcurrentHashMap) z0VarR.f135466m).remove(str);
            r4VarH.remove(str);
        }
    }
}

package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes4.dex */
public class b8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f154319d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f154320e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x7 f154321f;

    public b8(x7 x7Var, int i16, boolean z16) {
        this.f154321f = x7Var;
        this.f154319d = i16;
        this.f154320e = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.UploadManager$4");
        if (l4.Fd()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.UploadManager", "is invalid to getSnsInfoStorage", null);
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.UploadManager$4");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.model.UploadManager");
        Set set = this.f154321f.f155016e;
        SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.model.UploadManager");
        Iterator it = ((HashSet) set).iterator();
        while (it.hasNext()) {
            e8 e8Var = (e8) it.next();
            if (e8Var != null) {
                e8Var.onPostEnd(this.f154319d, this.f154320e);
            }
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.UploadManager$4");
    }
}

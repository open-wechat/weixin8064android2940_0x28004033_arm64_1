package com.tencent.mm.plugin.webview.luggage.ipc;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.plugin.game.luggage.page.c0;
import com.tencent.mm.sdk.platformtools.m2;
import lj4.a;

/* loaded from: classes6.dex */
public class ActiveMainProcessTask extends MainProcessTask {
    public static final Parcelable.Creator<ActiveMainProcessTask> CREATOR = new a();

    /* renamed from: f, reason: collision with root package name */
    public Runnable f172196f;

    public /* synthetic */ ActiveMainProcessTask(Parcel parcel, a aVar) {
        this(parcel);
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        m2.j("MicroMsg.ActiveMainProcessTask", "runInClientProcess", null);
        Runnable runnable = this.f172196f;
        if (runnable != null) {
            ((c0) runnable).run();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        m2.j("MicroMsg.ActiveMainProcessTask", "active", null);
        c();
    }

    public ActiveMainProcessTask() {
    }

    private ActiveMainProcessTask(Parcel parcel) {
    }
}

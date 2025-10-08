package com.tencent.mm.pluginsdk.res.downloader.checkresupdate;

import com.tencent.mm.autogen.events.CheckResUpdatePreOperationEvent;
import dl.u2;

/* loaded from: classes6.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f179251d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f179252e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f179253f;

    public b(p pVar, int i16, int i17, int i18, boolean z16) {
        this.f179251d = i16;
        this.f179252e = i17;
        this.f179253f = i18;
    }

    @Override // java.lang.Runnable
    public void run() {
        CheckResUpdatePreOperationEvent checkResUpdatePreOperationEvent = new CheckResUpdatePreOperationEvent();
        int i16 = this.f179251d;
        u2 u2Var = checkResUpdatePreOperationEvent.f51402g;
        u2Var.f214202c = i16;
        u2Var.f214200a = this.f179252e;
        u2Var.f214201b = this.f179253f;
        u2Var.getClass();
        checkResUpdatePreOperationEvent.e();
    }
}

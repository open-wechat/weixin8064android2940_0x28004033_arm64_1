package com.tencent.mm.plugin.exdevice.model;

import com.tencent.mm.autogen.events.ExDeviceOpInChattingUIEvent;
import dl.q6;

/* loaded from: classes7.dex */
public class h0 implements z1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ExDeviceOpInChattingUIEvent f93369a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o0 f93370b;

    public h0(o0 o0Var, ExDeviceOpInChattingUIEvent exDeviceOpInChattingUIEvent) {
        this.f93370b = o0Var;
        this.f93369a = exDeviceOpInChattingUIEvent;
    }

    @Override // com.tencent.mm.plugin.exdevice.model.z1
    public void a(boolean z16) {
        if (z16) {
            q6 q6Var = this.f93369a.f51502g;
            this.f93370b.i(q6Var.f213902a, q6Var.f213903b);
        }
    }
}

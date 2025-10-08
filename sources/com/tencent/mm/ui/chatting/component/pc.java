package com.tencent.mm.ui.chatting.component;

/* loaded from: classes7.dex */
public class pc implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f187945d;

    /* renamed from: e */
    public final /* synthetic */ qc f187946e;

    public pc(qc qcVar, int i16) {
        this.f187946e = qcVar;
        this.f187945d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f187946e.f188008d.f188114p.h(this.f187945d);
    }
}

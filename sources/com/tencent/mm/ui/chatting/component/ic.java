package com.tencent.mm.ui.chatting.component;

/* loaded from: classes7.dex */
public class ic implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f187540d;

    /* renamed from: e */
    public final /* synthetic */ jc f187541e;

    public ic(jc jcVar, String str) {
        this.f187541e = jcVar;
        this.f187540d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        jc jcVar = this.f187541e;
        if (com.tencent.mm.sdk.platformtools.x8.K0(jcVar.f187606d.f188109h)) {
            return;
        }
        String str = this.f187540d;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || !str.equals(jcVar.f187606d.f188109h)) {
            return;
        }
        jcVar.f187606d.F0(false);
    }
}

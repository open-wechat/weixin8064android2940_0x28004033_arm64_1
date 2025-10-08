package com.tencent.mm.plugin.account.ui;

/* loaded from: classes3.dex */
public class w0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f69906d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ContactsSyncUI f69907e;

    public w0(ContactsSyncUI contactsSyncUI, String str) {
        this.f69907e = contactsSyncUI;
        this.f69906d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        Boolean bool = Boolean.TRUE;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactsSyncUI", "summerper checkPermission checkContacts [%b], oldPermission[%s], stack[%s]", bool, this.f69906d, new com.tencent.mm.sdk.platformtools.c4());
        this.f69907e.initView();
    }

    public String toString() {
        return super.toString() + "|checkContacts";
    }
}

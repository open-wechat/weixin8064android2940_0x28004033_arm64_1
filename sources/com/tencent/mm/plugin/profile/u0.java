package com.tencent.mm.plugin.profile;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public class u0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f144883d;

    /* renamed from: e */
    public final /* synthetic */ String f144884e;

    public u0(String str, String str2) {
        this.f144883d = str;
        this.f144884e = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zM1 = yv0.w.aa().m1(this.f144883d, 1);
        if (!zM1) {
            zM1 = yv0.w.aa().m1(this.f144884e, 1);
        }
        m2.j("MicroMsg.ProfileUtils", "processModContact, update state(ADDED) FMessageConversation, ret = " + zM1, null);
    }
}

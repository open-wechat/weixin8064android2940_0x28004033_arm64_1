package com.tencent.mm.ui;

import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes7.dex */
public class i9 implements yi0.b {

    /* renamed from: a */
    public final /* synthetic */ m9 f195746a;

    public i9(m9 m9Var) {
        this.f195746a = m9Var;
    }

    public void a(String str) {
        m9 m9Var = this.f195746a;
        String str2 = m9Var.f195955a;
        if (str2 == null || !str2.equals(str)) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiveTalkRoomTipsBarController", "liveTipsBarStorage notify, hostRoomId:%s", m9Var.f195955a);
        m9Var.f195956b = ((yi0.e) ((n40.k) ((o40.i) bv4.n0.c(o40.i.class))).aa()).O0(m9Var.f195955a);
        HashSet hashSet = m9.f195954d;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                com.tencent.mm.sdk.platformtools.x3.h(new j9((k9) it.next(), str));
            }
        }
    }
}

package com.tencent.mm.ui.contact;

import java.util.HashSet;
import java.util.List;

/* loaded from: classes7.dex */
public class g5 extends e5 {

    /* renamed from: n, reason: collision with root package name */
    public final HashSet f193799n;

    public g5(MMBaseSelectContactUI mMBaseSelectContactUI, List list, boolean z16, String str) {
        super(mMBaseSelectContactUI, list, z16, 0);
        HashSet hashSet = new HashSet();
        this.f193799n = hashSet;
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            hashSet.addAll(com.tencent.mm.sdk.platformtools.x8.P1(str.split(",")));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSearchSportContactAdapter", "matchUsernameSet %s", Integer.valueOf(hashSet.size()));
        }
        ((c90.o0) ((d90.c1) this.f193755m)).f20974v = new f5(this);
    }
}

package com.tencent.mm.plugin.finder.assist;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.protocal.protobuf.FinderContact;

/* loaded from: classes2.dex */
public final class f3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f96674d;

    /* renamed from: e */
    public final /* synthetic */ BaseFinderFeed f96675e;

    public f3(String str, BaseFinderFeed baseFinderFeed) {
        this.f96674d = str;
        this.f96675e = baseFinderFeed;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderContact contact;
        b32.g gVar = b32.h.f11556a;
        if (gVar.b(this.f96674d) != null || (contact = this.f96675e.getFeedObject().getFeedObject().getContact()) == null) {
            return;
        }
        b32.g.m(gVar, contact, false, 2, null);
    }
}

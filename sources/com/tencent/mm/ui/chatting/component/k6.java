package com.tencent.mm.ui.chatting.component;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class k6 implements hx4.n1 {

    /* renamed from: a */
    public final Object f187643a = new Object();

    /* renamed from: b */
    public volatile int f187644b = 0;

    /* renamed from: c */
    public volatile int f187645c = 0;

    /* renamed from: d */
    public volatile boolean f187646d = false;

    /* renamed from: e */
    public volatile long f187647e = 0;

    public void a(String str) {
        try {
            com.tencent.mm.storage.p3 p3VarP = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().p(str);
            this.f187644b = p3VarP != null ? p3VarP.g1() : 0;
            if (this.f187644b < 1) {
                return;
            }
            List listE6 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().e6(str, this.f187644b);
            ArrayList arrayList = (ArrayList) listE6;
            if (arrayList.isEmpty()) {
                return;
            }
            b(listE6, new ArrayList(arrayList.size()));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("ChattingServiceNotifyGroupHelper", "getAndHandleUnReadList ", e16);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x01f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(java.util.List r18, java.util.List r19) {
        /*
            Method dump skipped, instructions count: 575
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.component.k6.b(java.util.List, java.util.List):void");
    }
}

package com.tencent.mm.plugin.multitalk.model;

import com.tencent.mm.modeltalkroom.MultiTalkGroup;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class r1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MultiTalkGroup f141282d;

    public r1(v0 v0Var, MultiTalkGroup multiTalkGroup) {
        this.f141282d = multiTalkGroup;
    }

    @Override // java.lang.Runnable
    public void run() {
        MultiTalkGroup multiTalkGroup = this.f141282d;
        if (x8.K0(multiTalkGroup.f67482d)) {
            String str = multiTalkGroup.f67483e;
        }
    }
}

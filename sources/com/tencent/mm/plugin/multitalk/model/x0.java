package com.tencent.mm.plugin.multitalk.model;

import com.tencent.mm.modeltalkroom.MultiTalkGroup;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class x0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MultiTalkGroup f141392d;

    public x0(v0 v0Var, MultiTalkGroup multiTalkGroup) {
        this.f141392d = multiTalkGroup;
    }

    @Override // java.lang.Runnable
    public void run() {
        MultiTalkGroup multiTalkGroup = this.f141392d;
        if (x8.K0(multiTalkGroup.f67482d)) {
            String str = multiTalkGroup.f67483e;
        }
    }
}

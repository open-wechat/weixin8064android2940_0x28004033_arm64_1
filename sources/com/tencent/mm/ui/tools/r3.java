package com.tencent.mm.ui.tools;

import android.app.Activity;

/* loaded from: classes12.dex */
public abstract class r3 {

    /* renamed from: a */
    public Activity f197386a;

    public final Activity a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.KeyBoardHeightChangeObs", "getActivity: activity:%s", this.f197386a);
        return this.f197386a;
    }

    public abstract void b(int i16, boolean z16);
}

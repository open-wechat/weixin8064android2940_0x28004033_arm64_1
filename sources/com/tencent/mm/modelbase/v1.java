package com.tencent.mm.modelbase;

import android.os.Looper;
import android.os.Message;

/* loaded from: classes7.dex */
public class v1 extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s1 f66722a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(s1 s1Var, Looper looper) {
        super(looper);
        this.f66722a = s1Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        this.f66722a.g((n1) message.obj);
    }
}

package com.tencent.mm.plugin.sns.ui.wsfold;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.security.NoSuchAlgorithmException;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class g0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f161519d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SnsWsFoldDetailUIV3 f161520e;

    /* renamed from: f, reason: collision with root package name */
    public int f161521f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(SnsWsFoldDetailUIV3 snsWsFoldDetailUIV3, Continuation continuation) {
        super(continuation);
        this.f161520e = snsWsFoldDetailUIV3;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws NoSuchAlgorithmException {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDetailUIV3$wsFoldSetting$1");
        this.f161519d = obj;
        this.f161521f |= Integer.MIN_VALUE;
        Object objM6 = SnsWsFoldDetailUIV3.M6(this.f161520e, 0, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDetailUIV3$wsFoldSetting$1");
        return objM6;
    }
}

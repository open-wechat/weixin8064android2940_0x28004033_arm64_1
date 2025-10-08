package com.tencent.mm.plugin.backup.roambackup;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class x implements com.tencent.wechat.aff.affroam.b1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Continuation f87498a;

    public x(Continuation continuation) {
        this.f87498a = continuation;
    }

    @Override // com.tencent.wechat.aff.affroam.b1
    public final void a(int i16, ArrayList arrayList) {
        m2.j("MicroMsg.NewRoamBackupManager", "[createBackupPackage] error = " + i16 + ", packageId = " + arrayList, null);
        Continuation continuation = this.f87498a;
        if (i16 != 0 || arrayList.isEmpty()) {
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(new w1(i16, "Fail to create backup pacakge"))));
        } else {
            Result.Companion companion2 = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(arrayList.get(0)));
        }
    }
}

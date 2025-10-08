package com.tencent.mm.plugin.backup.roambackup;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes.dex */
public final class d0 implements com.tencent.wechat.aff.affroam.d1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f87159a;

    public d0(kotlinx.coroutines.q qVar) {
        this.f87159a = qVar;
    }

    @Override // com.tencent.wechat.aff.affroam.d1
    public final void a(int i16, ArrayList arrayList) {
        m2.j("MicroMsg.NewRoamBackupManager", "[getAllBackupPackage] GetAllBackupPackages complete, error=" + i16 + ", pkgs.size=" + arrayList.size(), null);
        kotlinx.coroutines.q qVar = this.f87159a;
        if (i16 == 0) {
            qVar.resumeWith(Result.m311constructorimpl(arrayList));
        } else {
            Result.Companion companion = Result.INSTANCE;
            qVar.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(new w1(i16, "Fail to get all backup package"))));
        }
    }
}

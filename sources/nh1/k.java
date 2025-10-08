package nh1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.aff.affroam.q1;

/* loaded from: classes7.dex */
public final class k implements q1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ih1.d f311479a;

    public k(ih1.d dVar) {
        this.f311479a = dVar;
    }

    @Override // com.tencent.wechat.aff.affroam.q1
    public final void complete(int i16) {
        m2.j("BackupUIUtils", "Result of disconnect is " + i16 + ", device=" + this.f311479a, null);
    }
}

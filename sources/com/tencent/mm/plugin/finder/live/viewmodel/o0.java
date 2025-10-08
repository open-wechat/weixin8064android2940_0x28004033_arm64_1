package com.tencent.mm.plugin.finder.live.viewmodel;

/* loaded from: classes3.dex */
public final class o0 implements pp4.b0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a1 f110835a;

    public o0(a1 a1Var) {
        this.f110835a = a1Var;
    }

    @Override // pp4.b0
    public final void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        Integer numK;
        a1 a1Var = this.f110835a;
        String str = a1Var.f110460d;
        StringBuilder sb6 = new StringBuilder("checkLivePermission() requestCode=");
        sb6.append(i16);
        sb6.append(" permissions=");
        sb6.append(strArr);
        sb6.append(" grantResults=");
        kotlin.jvm.internal.o.d(iArr);
        sb6.append(ph5.z.K(iArr));
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        if ((!(iArr.length == 0)) && (numK = ph5.z.K(iArr)) != null && numK.intValue() == 0) {
            com.tencent.mm.plugin.finder.assist.x2.f97169a.g(9, a1Var.f110473t);
            a1Var.O3();
        }
    }
}

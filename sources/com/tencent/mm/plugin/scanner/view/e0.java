package com.tencent.mm.plugin.scanner.view;

import android.os.Bundle;
import com.tencent.mm.plugin.scanner.ui.m1;
import com.tencent.mm.sdk.platformtools.d4;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes13.dex */
public final class e0 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t0 f150562d;

    public e0(t0 t0Var) {
        this.f150562d = t0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() throws JSONException {
        t0 t0Var = this.f150562d;
        t0Var.x(22);
        t0Var.f150626w = false;
        String str = t0Var.f150617o;
        Bundle bundle = new Bundle();
        ArrayList arrayList = new ArrayList();
        byte[] bArr = t0Var.C;
        if (bArr != null) {
            arrayList.add(bArr);
        }
        byte[] bArr2 = t0Var.G;
        if (bArr2 != null) {
            arrayList.add(bArr2);
        }
        byte[] bArr3 = t0Var.M;
        if (bArr3 != null) {
            arrayList.add(bArr3);
        }
        bundle.putSerializable("param_card_bitmap", arrayList);
        u uVar = t0Var.f150621r;
        if (uVar == null) {
            return true;
        }
        ((m1) uVar).a(0L, bundle);
        return true;
    }
}

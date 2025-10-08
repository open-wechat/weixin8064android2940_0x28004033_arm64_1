package cq2;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes10.dex */
public class c1 implements b2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d1 f205276a;

    public c1(d1 d1Var, y0 y0Var) {
        this.f205276a = d1Var;
    }

    @Override // cq2.b2
    public void a(String str) {
        if (!TextUtils.isEmpty(str)) {
            x3.h(new b1(this, str));
        } else {
            x3.h(new a1(this));
            m2.e("MicroMsg.HwFingerprintOpenDelegate", "GenRsaKeySync.callback rsaKey is empty!", null);
        }
    }
}

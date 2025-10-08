package com.tencent.mm.advertise.impl.jsapi;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.z;
import ph5.c0;

/* loaded from: classes.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final m f50526d = new m();

    public m() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        String[] strArr = new String[7];
        strArr[0] = w9.a(R.string.fy9);
        strArr[1] = w9.a(R.string.fye);
        strArr[2] = w9.a(R.string.fyd);
        strArr[3] = "pa.ugdtimg.com";
        String str = z.f182616a;
        strArr[4] = vs4.c.a() ? "test-xj.gdt.qq.com" : "";
        strArr[5] = "h5.gdt.qq.com";
        strArr[6] = "xj.gdt.qq.com";
        return c0.i(strArr);
    }
}

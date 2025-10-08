package com.tencent.mm.plugin.voip.ui;

import android.util.Base64;
import com.tencent.wxmm.v2encoder;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class m0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f166928d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(ArrayList arrayList) {
        super(1);
        this.f166928d = arrayList;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        byte[] bArrDecode = Base64.decode(it, 0);
        kotlin.jvm.internal.o.f(bArrDecode, "decode(...)");
        this.f166928d.add(new w(bArrDecode[2], bArrDecode[3], bArrDecode[4], bArrDecode[5], bArrDecode[6], bArrDecode[7], (((byte) (bArrDecode[8] & 127)) << 0) | (((byte) (bArrDecode[9] & 127)) << 8) | (((byte) (bArrDecode[10] & 127)) << v2encoder.enumCODEC_vcodec2) | (((byte) (bArrDecode[11] & 127)) << 24)));
        return oh5.f0.f319900a;
    }
}

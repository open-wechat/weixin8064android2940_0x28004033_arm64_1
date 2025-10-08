package com.tencent.mm.ui.chatting;

import android.content.Context;
import android.graphics.Point;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;

/* loaded from: classes.dex */
public final class ua extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ va f190233d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ua(va vaVar) {
        super(0);
        this.f190233d = vaVar;
    }

    @Override // di5.a
    public Object invoke() {
        int i16;
        Context context = this.f190233d.getContext();
        if (context == null) {
            context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        }
        int iC = nk.c(context);
        Point pointB = nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a);
        int i17 = pointB.x;
        int i18 = pointB.y;
        System.nanoTime();
        boolean z16 = oj.y() || oj.Q() || oj.A();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (z16) {
            i16 = i18 - iC;
        } else {
            if (i18 >= i17) {
                i17 = i18;
            }
            i16 = i17 - iC;
        }
        return Integer.valueOf(i16);
    }
}

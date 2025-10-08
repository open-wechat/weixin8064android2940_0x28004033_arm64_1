package com.tencent.mm.plugin.appbrand;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;

/* loaded from: classes6.dex */
public final class c6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f72614d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(boolean z16) {
        super(0);
        this.f72614d = z16;
    }

    @Override // di5.a
    public Object invoke() {
        String[] strArr = rg0.j1.f345510l;
        for (int i16 = 0; i16 < 5; i16++) {
            String str = com.tencent.mm.sdk.platformtools.a3.f181961b + strArr[i16];
            if (com.tencent.mm.sdk.platformtools.a3.r(str)) {
                com.tencent.mm.ipcinvoker.f.a(str, new IPCBoolean(this.f72614d), b6.f72354d, null);
            }
        }
        return oh5.f0.f319900a;
    }
}

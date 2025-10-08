package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class y extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f176519d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(ArrayList arrayList) {
        super(1);
        this.f176519d = arrayList;
    }

    @Override // di5.l
    public Object invoke(Object item) {
        int iIntValue;
        kotlin.jvm.internal.o.g(item, "item");
        boolean z16 = item instanceof String;
        if (z16) {
            iIntValue = com.tencent.mm.sdk.platformtools.x8.D1(z16 ? (String) item : null, 0);
        } else {
            iIntValue = item instanceof Integer ? ((Number) item).intValue() : -1;
        }
        if (iIntValue != -1) {
            this.f176519d.add(Integer.valueOf(iIntValue));
        }
        return oh5.f0.f319900a;
    }
}

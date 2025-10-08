package com.tencent.mm.plugin.finder.activity.poi.ui;

import wq4.r71;

/* loaded from: classes10.dex */
public final class e0 {

    /* renamed from: a, reason: collision with root package name */
    public r71 f96143a;

    /* renamed from: b, reason: collision with root package name */
    public r71 f96144b;

    public final boolean a(h0 streamType) {
        kotlin.jvm.internal.o.g(streamType, "streamType");
        int iOrdinal = streamType.ordinal();
        if (iOrdinal == 0) {
            r71 r71Var = this.f96143a;
            if (r71Var == null || r71Var.getInteger(2) != 1) {
                return false;
            }
        } else if (iOrdinal != 1) {
            r71 r71Var2 = this.f96143a;
            if (!(r71Var2 != null && r71Var2.getInteger(2) == 1)) {
                r71 r71Var3 = this.f96144b;
                if (!(r71Var3 != null && r71Var3.getInteger(2) == 1)) {
                    return false;
                }
            }
        } else {
            r71 r71Var4 = this.f96144b;
            if (r71Var4 == null || r71Var4.getInteger(2) != 1) {
                return false;
            }
        }
        return true;
    }
}

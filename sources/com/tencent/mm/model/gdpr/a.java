package com.tencent.mm.model.gdpr;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes.dex */
public enum a {
    /* JADX INFO: Fake field, exist only in values array */
    MINI_PROGRAM("miniProgram", 1),
    BIZ("officialAccount", 0),
    OPENSDK("OPENSDK", 2);


    /* renamed from: d, reason: collision with root package name */
    public final String f66263d;

    /* renamed from: e, reason: collision with root package name */
    public final int f66264e;

    a(String str, int i16) {
        this.f66263d = str;
        this.f66264e = i16;
    }

    public static a a(String str) {
        if (x8.K0(str)) {
            return null;
        }
        for (a aVar : values()) {
            if (str.equals(aVar.f66263d)) {
                return aVar;
            }
        }
        return null;
    }
}

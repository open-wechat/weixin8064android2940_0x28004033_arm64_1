package com.google.protobuf;

import java.util.Map;
import java.util.logging.Logger;

/* loaded from: classes14.dex */
public class oa {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f26985b = 0;

    /* renamed from: a, reason: collision with root package name */
    public final Map f26986a;

    static {
        Logger.getLogger(oa.class.getName());
    }

    public oa(Map map) {
        this.f26986a = map;
    }

    public final r3 a(String str) throws y6 {
        String[] strArrSplit = str.split("/");
        if (strArrSplit.length == 1) {
            throw new y6(str.length() != 0 ? "Invalid type url found: ".concat(str) : new String("Invalid type url found: "));
        }
        return (r3) this.f26986a.get(strArrSplit[strArrSplit.length - 1]);
    }
}

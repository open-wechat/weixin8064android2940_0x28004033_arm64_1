package com.unionpay;

import java.util.Comparator;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class e implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public final String f204681d;

    public e(String str) {
        this.f204681d = "";
        this.f204681d = str;
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        String str = this.f204681d;
        long jOptLong = ((JSONObject) obj).optLong(str);
        long jOptLong2 = ((JSONObject) obj2).optLong(str);
        if (jOptLong < jOptLong2) {
            return -1;
        }
        return jOptLong > jOptLong2 ? 1 : 0;
    }
}

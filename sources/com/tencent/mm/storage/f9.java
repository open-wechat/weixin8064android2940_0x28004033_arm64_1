package com.tencent.mm.storage;

/* loaded from: classes7.dex */
public class f9 {

    /* renamed from: a, reason: collision with root package name */
    public final String f183397a;

    public f9(String str) {
        int iIndexOf = str.indexOf("@");
        if (iIndexOf < 0) {
            this.f183397a = "";
        } else {
            str.substring(0, iIndexOf);
            this.f183397a = str.substring(iIndexOf);
        }
    }
}

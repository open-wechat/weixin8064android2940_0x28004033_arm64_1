package com.tencent.mm.plugin.finder.search;

import com.tencent.mm.plugin.finder.assist.j9;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;

/* loaded from: classes2.dex */
public final class i5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final i5 f118287d = new i5();

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb6 = new StringBuilder();
        j9 j9Var = j9.f96800a;
        sb6.append(j9.f96811l);
        sb6.append("ringtone-search-history.info");
        String string = sb6.toString();
        r6 r6Var = new r6(string);
        j5 j5Var = j5.f118298a;
        byte[] byteArray = j5.f118299b.toByteArray();
        if (!w6.k(String.valueOf(r6Var.r()))) {
            w6.v(String.valueOf(r6Var.r()));
        }
        w6.S(string, byteArray);
    }
}

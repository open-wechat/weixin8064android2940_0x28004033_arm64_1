package com.tencent.mm.plugin.finder.search;

import com.tencent.mm.plugin.finder.assist.j9;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import wq4.ch2;

/* loaded from: classes2.dex */
public final class w3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final w3 f118531d = new w3();

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb6 = new StringBuilder();
        j9 j9Var = j9.f96800a;
        sb6.append(j9.f96811l);
        sb6.append("popular.info");
        String string = sb6.toString();
        r6 r6Var = new r6(string);
        ch2 ch2Var = x3.f118538c;
        byte[] byteArray = ch2Var != null ? ch2Var.toByteArray() : null;
        if (!w6.k(String.valueOf(r6Var.r()))) {
            w6.v(String.valueOf(r6Var.r()));
        }
        w6.S(string, byteArray);
    }
}

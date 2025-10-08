package com.tencent.xweb;

import gg5.w3;

/* loaded from: classes6.dex */
public class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f204531d;

    public s(String str) {
        this.f204531d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        StringBuilder sb6 = new StringBuilder("cleanTempFile, do delete ");
        String str = this.f204531d;
        sb6.append(str);
        w3.f("FileReaderXWeb", sb6.toString());
        gg5.v.i(str);
    }
}

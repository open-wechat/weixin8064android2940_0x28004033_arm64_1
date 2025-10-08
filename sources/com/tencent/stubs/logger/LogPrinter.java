package com.tencent.stubs.logger;

import android.util.Printer;

/* loaded from: classes10.dex */
public class LogPrinter implements Printer {
    private final int mPriority;
    private final String mTag;

    public LogPrinter(int i16, String str) {
        this.mPriority = i16;
        this.mTag = str;
    }

    @Override // android.util.Printer
    public void println(String str) {
        Log.println(this.mPriority, this.mTag, str);
    }
}

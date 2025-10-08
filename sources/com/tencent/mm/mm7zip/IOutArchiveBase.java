package com.tencent.mm.mm7zip;

import java.io.PrintStream;

/* loaded from: classes11.dex */
public interface IOutArchiveBase {
    PrintStream getTracePrintStream();

    boolean isTrace();

    void setTrace(boolean z16);

    void setTracePrintStream(PrintStream printStream);
}

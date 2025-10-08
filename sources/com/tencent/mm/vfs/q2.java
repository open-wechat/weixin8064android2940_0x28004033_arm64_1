package com.tencent.mm.vfs;

import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.WritableByteChannel;

/* loaded from: classes10.dex */
public interface q2 {
    boolean B(String str);

    InputStream a(String str);

    OutputStream c(String str, boolean z16);

    boolean d(String str, boolean z16);

    boolean e(String str);

    o2 g(String str);

    WritableByteChannel h(String str, boolean z16);

    long i(String str, q2 q2Var, String str2, boolean z16);

    Iterable list(String str);

    x1 m(String str);

    boolean o(String str, long j16);

    int p();

    void r(CancellationSignal cancellationSignal);

    boolean t(String str);

    ReadableByteChannel u(String str);

    boolean v(String str, q2 q2Var, String str2);

    ParcelFileDescriptor w(String str, String str2);

    FileSystem x();

    Iterable y(String str);

    String z(String str, boolean z16);
}

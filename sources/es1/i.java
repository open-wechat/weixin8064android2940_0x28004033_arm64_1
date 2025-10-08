package es1;

import android.net.LocalServerSocket;
import android.os.Process;

/* loaded from: classes8.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final i f223612d = new i();

    public i() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        return new LocalServerSocket("mm_" + Process.myPid() + "_devtools_remote");
    }
}

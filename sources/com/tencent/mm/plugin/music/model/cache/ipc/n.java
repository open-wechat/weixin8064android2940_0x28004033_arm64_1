package com.tencent.mm.plugin.music.model.cache.ipc;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.ipcinvoker.type.IPCInteger;
import com.tencent.mm.ipcinvoker.type.IPCLong;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.music.cache.ipc.IPCAudioParamRequest;
import com.tencent.mm.plugin.music.cache.ipc.IPCAudioParamResponse;
import com.tencent.mm.sdk.platformtools.z9;

/* loaded from: classes6.dex */
public abstract class n {
    public static void a(String str) {
        com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, new IPCString(str), a.class);
    }

    public static String b() {
        IPCString iPCString = (IPCString) com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, null, b.class);
        if (iPCString == null) {
            return null;
        }
        return iPCString.f64406d;
    }

    public static long c() {
        IPCLong iPCLong = (IPCLong) com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, null, c.class);
        if (iPCLong == null) {
            return 0L;
        }
        return iPCLong.f64405d;
    }

    public static String d(String str) {
        IPCString iPCString = (IPCString) com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, new IPCString(str), d.class);
        if (iPCString == null) {
            return null;
        }
        return iPCString.f64406d;
    }

    public static IPCAudioParamResponse e(String str) {
        return (IPCAudioParamResponse) com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, new IPCString(str), e.class);
    }

    public static int f(int i16) {
        IPCInteger iPCInteger = (IPCInteger) com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, new IPCInteger(i16), f.class);
        return iPCInteger == null ? i16 : iPCInteger.f64404d;
    }

    public static void g(long j16) {
        com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, new IPCLong(j16), h.class);
    }

    public static void h(String str, String str2) {
        IPCAudioParamRequest iPCAudioParamRequest = new IPCAudioParamRequest();
        iPCAudioParamRequest.f141802d = str;
        iPCAudioParamRequest.f141804f = str2;
        com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, iPCAudioParamRequest, i.class);
    }

    public static boolean i() {
        IPCBoolean iPCBoolean = (IPCBoolean) com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, null, j.class);
        if (iPCBoolean == null) {
            return false;
        }
        return iPCBoolean.f64400d;
    }

    public static void j(String str, int i16) {
        IPCAudioParamRequest iPCAudioParamRequest = new IPCAudioParamRequest();
        iPCAudioParamRequest.f141802d = str;
        iPCAudioParamRequest.f141803e = i16;
        com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, iPCAudioParamRequest, m.class);
    }

    public static void k(String str, byte[] bArr) {
        IPCAudioParamRequest iPCAudioParamRequest = new IPCAudioParamRequest();
        iPCAudioParamRequest.f141802d = str;
        iPCAudioParamRequest.f141805g = bArr;
        com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, iPCAudioParamRequest, k.class);
    }

    public static String l(String str) {
        IPCString iPCString = (IPCString) com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, new IPCString(str), l.class);
        return iPCString == null ? pa3.c.b(str) : iPCString.f64406d;
    }
}

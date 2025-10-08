package com.tencent.mm.plugin.appbrand.appcache;

import com.tencent.wcdb.core.Database;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes6.dex */
public abstract class v3 {

    /* renamed from: a, reason: collision with root package name */
    public static final Map f71598a = new HashMap();

    public static final String a(u3 u3Var, String path) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(u3Var, "<this>");
        kotlin.jvm.internal.o.g(path, "path");
        InputStream inputStreamC = u3Var.c(path);
        try {
            kotlin.jvm.internal.o.d(inputStreamC);
            String str = new String(ai5.a.c(inputStreamC), wk5.c.f393260a);
            ai5.b.a(inputStreamC, null);
            return str;
        } finally {
        }
    }

    public static final com.tencent.mm.plugin.appbrand.appstorage.i1 b(u3 u3Var, String path, long j16, long j17, zc1.e0 pByteBuffer) {
        kotlin.jvm.internal.o.g(u3Var, "<this>");
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(pByteBuffer, "pByteBuffer");
        InputStream inputStreamC = u3Var.c(path);
        if (inputStreamC == null) {
            return com.tencent.mm.plugin.appbrand.appstorage.i1.RET_NOT_EXISTS;
        }
        try {
            try {
                long jAvailable = inputStreamC.available();
                com.tencent.mm.plugin.appbrand.appstorage.i1 i1Var = com.tencent.mm.plugin.appbrand.appstorage.i1.OK;
                com.tencent.mm.plugin.appbrand.appstorage.i1 i1Var2 = (j16 < 0 || j16 > jAvailable - 1) ? com.tencent.mm.plugin.appbrand.appstorage.i1.ERR_ILLEGAL_READ_POSITION : (j17 < 1 || j17 > jAvailable - j16) ? com.tencent.mm.plugin.appbrand.appstorage.i1.ERR_ILLEGAL_READ_LENGTH : i1Var;
                if (i1Var2 != i1Var) {
                    return i1Var2;
                }
                long jAvailable2 = j17 == Database.DictDefaultMatchValue ? inputStreamC.available() - j16 : j17;
                ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(inputStreamC.available());
                if ((j16 == 0 && jAvailable2 == ((long) inputStreamC.available())) && (inputStreamC instanceof ue.a)) {
                    byteBufferAllocateDirect.put(((ue.a) inputStreamC).f372511d);
                } else {
                    byteBufferAllocateDirect.put(ByteBuffer.wrap(zc1.h.c(inputStreamC, j16, jAvailable2)));
                }
                byteBufferAllocateDirect.rewind();
                pByteBuffer.f443487a = byteBufferAllocateDirect;
                e(u3Var, path);
                return i1Var;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.IWxaPkg.Extend", e16, "readFile", new Object[0]);
                com.tencent.mm.sdk.platformtools.x8.v1(inputStreamC);
                return com.tencent.mm.plugin.appbrand.appstorage.i1.ERR_OP_FAIL;
            }
        } finally {
            com.tencent.mm.sdk.platformtools.x8.v1(inputStreamC);
        }
    }

    public static final com.tencent.mm.plugin.appbrand.appstorage.i1 c(u3 u3Var, String path, zc1.e0 pByteBuffer) {
        kotlin.jvm.internal.o.g(u3Var, "<this>");
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(pByteBuffer, "pByteBuffer");
        InputStream inputStreamC = u3Var.c(path);
        try {
            if (inputStreamC == null) {
                return com.tencent.mm.plugin.appbrand.appstorage.i1.RET_NOT_EXISTS;
            }
            try {
                int iAvailable = inputStreamC.available();
                com.tencent.mm.sdk.platformtools.x8.v1(inputStreamC);
                return b(u3Var, path, 0L, iAvailable, pByteBuffer);
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.IWxaPkg.Extend", e16, "readFile", new Object[0]);
                com.tencent.mm.plugin.appbrand.appstorage.i1 i1Var = com.tencent.mm.plugin.appbrand.appstorage.i1.ERR_OP_FAIL;
                com.tencent.mm.sdk.platformtools.x8.v1(inputStreamC);
                return i1Var;
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.x8.v1(inputStreamC);
            throw th6;
        }
    }

    public static final String d(u3 u3Var, String path) {
        String str;
        kotlin.jvm.internal.o.g(u3Var, "<this>");
        kotlin.jvm.internal.o.g(path, "path");
        InputStream inputStreamC = u3Var.c(path);
        if (inputStreamC != null) {
            try {
                str = new String(ai5.a.c(inputStreamC), wk5.c.f393260a);
            } finally {
            }
        } else {
            str = "";
        }
        ai5.b.a(inputStreamC, null);
        return str;
    }

    public static final void e(u3 u3Var, String str) {
        if (!wk5.i0.w(str, "/", false)) {
            str = "/".concat(str);
        }
        if (!wk5.n0.A(str, "\\", false, 2, null)) {
            int length = str.length() - 1;
            int i16 = 0;
            boolean z16 = false;
            while (i16 <= length) {
                boolean z17 = kotlin.jvm.internal.o.i(str.charAt(!z16 ? i16 : length), 32) <= 0;
                if (z16) {
                    if (!z17) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z17) {
                    i16++;
                } else {
                    z16 = true;
                }
            }
            if (!(str.subSequence(i16, length + 1).toString().length() == 0)) {
                ArrayList arrayList = new ArrayList();
                while (true) {
                    if (!kotlin.jvm.internal.o.b(str, "")) {
                        if (wk5.i0.m(str, "/", false, 2, null)) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.IWxaPkg.Extend", "updateDirAccessTimeRecord: file = [%s] is illegal", str);
                            break;
                        }
                        str = str.substring(0, wk5.n0.M(str, "/", 0, false, 6, null));
                        kotlin.jvm.internal.o.f(str, "substring(...)");
                        if (kotlin.jvm.internal.o.b(str, "")) {
                            arrayList.add("/");
                        } else {
                            arrayList.add(str.concat("/"));
                        }
                    } else {
                        break;
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((HashMap) f71598a).put((String) it.next(), Long.valueOf(System.currentTimeMillis() / 1000));
                }
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.IWxaPkg.Extend", "updateDirAccessTimeRecord: path = [%s] is illegal", str);
    }
}

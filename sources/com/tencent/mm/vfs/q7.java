package com.tencent.mm.vfs;

import android.content.Context;
import android.util.Pair;
import com.tencent.mm.autogen.events.CoreAccountInitializationNotifiedEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* loaded from: classes10.dex */
public abstract class q7 {

    /* renamed from: b */
    public static volatile boolean f199828b = false;

    /* renamed from: c */
    public static boolean f199829c = false;

    /* renamed from: d */
    public static volatile String f199830d = "";

    /* renamed from: e */
    public static String f199831e;

    /* renamed from: g */
    public static volatile List f199833g;

    /* renamed from: a */
    public static final r7 f199827a = new r7(null);

    /* renamed from: f */
    public static final Pattern f199832f = Pattern.compile("^[0-9a-f]{32}$");

    public static List a(boolean z16) throws IOException {
        String str;
        HashSet hashSet = new HashSet();
        q2 q2VarB = new NativeFileSystem("${data}/MicroMsg").b(a3.f199467a.c());
        Iterable list = q2VarB.list("");
        if (list == null) {
            list = Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            Pattern pattern = f199832f;
            if (!zHasNext) {
                Iterator it5 = arrayList.iterator();
                while (it5.hasNext()) {
                    Pair pair = (Pair) it5.next();
                    if (hashSet.contains(pair.first)) {
                        com.tencent.mm.sdk.platformtools.m2.s("VFS.VFSStrategy", "Detected accountSalt in data: " + ((String) pair.first), null);
                        it5.remove();
                    }
                }
                if (z16) {
                    HashSet hashSet2 = new HashSet();
                    Iterator it6 = arrayList.iterator();
                    while (it6.hasNext()) {
                        Pair pair2 = (Pair) it6.next();
                        hashSet2.add((String) pair2.first);
                        hashSet2.add((String) pair2.second);
                    }
                    Iterable<x1> list2 = new NativeFileSystem("${extData}/MicroMsg").b(a3.f199467a.c()).list("");
                    if (list2 == null) {
                        list2 = Collections.emptyList();
                    }
                    for (x1 x1Var : list2) {
                        if (x1Var.f199922f) {
                            String str2 = x1Var.f199918b;
                            if (pattern.matcher(str2).matches() && !hashSet2.contains(str2)) {
                                com.tencent.mm.sdk.platformtools.m2.j("VFS.VFSStrategy", "Dropped account directory: " + str2, null);
                                arrayList.add(new Pair(String.format("\u200b%04d", 0), str2));
                            }
                        }
                    }
                }
                return arrayList;
            }
            x1 x1Var2 = (x1) it.next();
            if (x1Var2.f199922f) {
                String str3 = x1Var2.f199918b;
                if (pattern.matcher(str3).matches()) {
                    try {
                        InputStream inputStreamA = q2VarB.a(x1Var2.f199917a + "/account.mapping");
                        try {
                            byte[] bArr = new byte[32];
                            int i16 = 0;
                            while (i16 < 32) {
                                int i17 = inputStreamA.read(bArr, i16, 32 - i16);
                                if (i17 == -1) {
                                    break;
                                }
                                i16 += i17;
                            }
                            str = new String(bArr, 0, i16);
                            hashSet.add(str);
                            if (inputStreamA != null) {
                                inputStreamA.close();
                            }
                        } catch (Throwable th6) {
                            if (inputStreamA != null) {
                                try {
                                    inputStreamA.close();
                                } catch (Throwable th7) {
                                    th6.addSuppressed(th7);
                                }
                            }
                            throw th6;
                        }
                    } catch (IOException e16) {
                        com.tencent.mm.sdk.platformtools.m2.s("VFS.VFSStrategy", "No mapping for account '%s' : %s", str3, e16.getMessage());
                        str = str3;
                    }
                    arrayList.add(new Pair(str3, str));
                    com.tencent.mm.sdk.platformtools.m2.j("VFS.VFSStrategy", "Account pair: %s <-> %s", str3, str);
                } else {
                    continue;
                }
            }
        }
    }

    public static String b(String str) {
        b3 b3Var = a3.f199467a;
        return e7.f199597a.c(str);
    }

    public static List c() throws IOException {
        List list = f199833g;
        if (list != null) {
            return list;
        }
        List listA = a(false);
        b3 b3Var = a3.f199467a;
        String strD = e8.d(b3Var.c(), "account");
        String strD2 = e8.d(b3Var.c(), "accountSalt");
        ArrayList arrayList = (ArrayList) listA;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            if (((String) pair.first).equals(strD) || ((String) pair.first).equals("ee1da3ae2100e09165c2e52382cfe79f") || ((String) pair.first).equals(strD2) || ((String) pair.second).equals(strD2)) {
                it.remove();
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("VFS.VFSStrategy", " * Other account pair: %s / %s", pair.first, pair.second);
            }
        }
        HashSet hashSet = new HashSet();
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            Pair pair2 = (Pair) it5.next();
            hashSet.add((String) pair2.first);
            hashSet.add((String) pair2.second);
        }
        ArrayList arrayList2 = new ArrayList(hashSet);
        f199833g = arrayList2;
        return arrayList2;
    }

    public static boolean d(String str) {
        z7 z7VarD = a3.f199467a.d(z7.a(str));
        if (z7VarD == null || !"wcf".equals(z7VarD.f199963d)) {
            return false;
        }
        e7 e7Var = e7.f199597a;
        String fsName = z7VarD.f199964e;
        kotlin.jvm.internal.o.g(fsName, "fsName");
        return ph5.v.g(e7.f199601e, fsName, 0, 0, 6, null) >= 0;
    }

    public static void e(int i16) {
        new IListener<CoreAccountInitializationNotifiedEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.vfs.VFSStrategy$1

            /* renamed from: d */
            public final /* synthetic */ int f199443d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public VFSStrategy$1(androidx.lifecycle.y yVar, int i162) {
                super(yVar);
                i = i162;
                this.__eventId = 19430116;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                if (!q7.f199828b) {
                    return false;
                }
                ql3.f.INSTANCE.m(1146, i, 0, 1, true);
                return false;
            }
        }.alive();
    }

    public static boolean f(String str, long j16, int i16, boolean z16) throws IOException {
        String strD;
        int iIndexOf;
        if (w6.k(str) || (strD = e8.d(a3.f199467a.c(), "accountSalt")) == null || strD.isEmpty() || (iIndexOf = str.indexOf(strD)) < 0) {
            return false;
        }
        File file = new File(str);
        List<String> listC = c();
        StringBuilder sb6 = new StringBuilder(str.length());
        for (String str2 : listC) {
            sb6.setLength(0);
            sb6.append((CharSequence) str, 0, iIndexOf);
            sb6.append(str2);
            sb6.append((CharSequence) str, strD.length() + iIndexOf, str.length());
            File file2 = new File(sb6.toString());
            if (file2.isFile() && (j16 < 0 || file2.length() == j16)) {
                if (!z16) {
                    file2.renameTo(file);
                }
                c1.f(i16);
                com.tencent.mm.sdk.platformtools.m2.s("VFS.VFSStrategy", "Found wrong moving file: " + file.getAbsolutePath() + ", dryRun: " + z16, null);
                return true;
            }
        }
        return false;
    }

    public static void g(String id6, boolean z16) {
        ((r5) a3.f199467a.a()).b(id6);
        HashMap map = m3.f199757b;
        kotlin.jvm.internal.o.g(id6, "id");
        HashMap map2 = m3.f199757b;
        synchronized (map2) {
            ArrayList arrayList = (ArrayList) map2.get(id6);
            if (arrayList != null) {
                ph5.h0.A(arrayList, new j3(z16));
            }
            if (z16) {
                m3.f199758c.remove(id6);
            } else {
                m3.f199758c.add(id6);
            }
        }
    }

    public static t2 h(t2 t2Var) {
        String path;
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        com.tencent.mm.sdk.platformtools.m2.j("VFS.VFSStrategy", "Update SDCard status: isSDCardAvailAndSysPathOk = true", null);
        String str = vj0.b.Z() + "/tencent";
        String strE0 = vj0.b.e0();
        File externalCacheDir = context.getExternalCacheDir();
        t2Var.e("sdFrom", str);
        t2Var.e("sdTo", externalCacheDir == null ? str : externalCacheDir.getParent());
        if (externalCacheDir == null) {
            path = str + "/MicroMsg";
        } else {
            path = externalCacheDir.getPath();
        }
        t2Var.e("sdToCache", path);
        t2Var.e("extSDFrom", strE0);
        return t2Var;
    }
}

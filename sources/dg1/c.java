package dg1;

import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.z;
import rg0.j1;

/* loaded from: classes7.dex */
public abstract class c {

    /* renamed from: a */
    public static boolean f211099a;

    /* renamed from: b */
    public static final boolean f211100b;

    /* renamed from: c */
    public static final boolean f211101c;

    /* renamed from: d */
    public static final r4 f211102d;

    static {
        boolean z16;
        boolean z17 = false;
        if (qy1.d.g().l("clicfg_recover_new_img_name", true, true, true) || vs4.c.a()) {
            z16 = true;
        } else {
            String str = z.f182616a;
            z16 = false;
        }
        f211100b = z16;
        if (qy1.d.g().l("clicfg_recover_new_voice_name", false, true, true) || vs4.c.a()) {
            z17 = true;
        } else {
            String str2 = z.f182616a;
        }
        f211101c = z17;
        f211102d = r4.E("BackupMsgLogic", j1.b().h(), 1);
    }

    public static void a(long j16, String str) {
        f211102d.A(String.valueOf(j16), str);
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static wq4.gc b(com.tencent.mm.storage.i8 r12, boolean r13, java.lang.String r14, com.tencent.mm.pointers.PLong r15, java.util.LinkedList r16, boolean r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 363
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: dg1.c.b(com.tencent.mm.storage.i8, boolean, java.lang.String, com.tencent.mm.pointers.PLong, java.util.LinkedList, boolean, boolean):wq4.gc");
    }

    /* JADX WARN: Removed duplicated region for block: B:148:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.util.Pair c(wq4.gc r18, java.util.Map r19, java.util.HashMap r20, android.util.Pair r21, java.lang.String r22, com.tencent.mm.pointers.PString r23, com.tencent.mm.pointers.PBool r24, dg1.a r25, java.util.List r26) {
        /*
            Method dump skipped, instructions count: 622
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: dg1.c.c(wq4.gc, java.util.Map, java.util.HashMap, android.util.Pair, java.lang.String, com.tencent.mm.pointers.PString, com.tencent.mm.pointers.PBool, dg1.a, java.util.List):android.util.Pair");
    }

    public static boolean d(int i16) {
        return i16 == 1 || i16 == 3 || i16 == 34 || i16 == 42 || i16 == 66 || i16 == 43 || i16 == 44 || i16 == 47 || i16 == 48 || i16 == 49 || i16 == 62 || i16 == 10000 || i16 == 838860849;
    }
}

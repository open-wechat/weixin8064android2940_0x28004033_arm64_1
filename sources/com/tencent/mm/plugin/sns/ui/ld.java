package com.tencent.mm.plugin.sns.ui;

import android.os.AsyncTask;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes6.dex */
public class ld extends AsyncTask {

    /* renamed from: f */
    public static final Set f159726f = new HashSet();

    /* renamed from: g */
    public static final byte[] f159727g = new byte[0];

    /* renamed from: a */
    public final String f159728a;

    /* renamed from: b */
    public final String f159729b;

    /* renamed from: c */
    public final kd f159730c;

    /* renamed from: d */
    public final com.tencent.mm.sdk.platformtools.q3 f159731d;

    /* renamed from: e */
    public final int f159732e;

    public ld(String str, String str2, com.tencent.mm.sdk.platformtools.q3 q3Var, kd kdVar, int i16) {
        com.tencent.mm.vfs.w6.v(str);
        this.f159728a = str + "/" + str2;
        StringBuilder sb6 = new StringBuilder("temp_");
        sb6.append(str2);
        this.f159729b = str + "/" + sb6.toString();
        this.f159731d = q3Var;
        this.f159732e = i16;
        this.f159730c = new jd(this, q3Var, kdVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:286:0x01dc A[Catch: IOException -> 0x01df, TRY_LEAVE, TryCatch #16 {IOException -> 0x01df, blocks: (B:284:0x01d7, B:286:0x01dc), top: B:329:0x01d7 }] */
    /* JADX WARN: Removed duplicated region for block: B:312:0x01e1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:314:0x01b2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:316:0x01f9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:329:0x01d7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:333:0x019a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v16, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v20, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v24, types: [java.util.HashSet] */
    @Override // android.os.AsyncTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object doInBackground(java.lang.Object[] r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 543
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.ld.doInBackground(java.lang.Object[]):java.lang.Object");
    }
}

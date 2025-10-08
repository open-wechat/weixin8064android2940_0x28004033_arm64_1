package rl5;

import bm5.h0;
import bm5.v;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

/* loaded from: classes14.dex */
public final class i {

    /* renamed from: a */
    public final String f346883a;

    /* renamed from: b */
    public final long[] f346884b;

    /* renamed from: c */
    public final File[] f346885c;

    /* renamed from: d */
    public final File[] f346886d;

    /* renamed from: e */
    public boolean f346887e;

    /* renamed from: f */
    public h f346888f;

    /* renamed from: g */
    public long f346889g;

    /* renamed from: h */
    public final /* synthetic */ k f346890h;

    public i(k kVar, String str) {
        this.f346890h = kVar;
        this.f346883a = str;
        int i16 = kVar.f346902n;
        this.f346884b = new long[i16];
        this.f346885c = new File[i16];
        this.f346886d = new File[i16];
        StringBuilder sb6 = new StringBuilder(str);
        sb6.append('.');
        int length = sb6.length();
        for (int i17 = 0; i17 < kVar.f346902n; i17++) {
            sb6.append(i17);
            File[] fileArr = this.f346885c;
            String string = sb6.toString();
            File file = kVar.f346896e;
            fileArr[i17] = new File(file, string);
            sb6.append(".tmp");
            this.f346886d[i17] = new File(file, sb6.toString());
            sb6.setLength(length);
        }
    }

    public j a() throws IOException {
        h0 h0Var;
        k kVar = this.f346890h;
        if (!Thread.holdsLock(kVar)) {
            throw new AssertionError();
        }
        h0[] h0VarArr = new h0[kVar.f346902n];
        long[] jArr = (long[]) this.f346884b.clone();
        int i16 = 0;
        while (true) {
            try {
                k kVar2 = this.f346890h;
                if (i16 >= kVar2.f346902n) {
                    return new j(kVar2, this.f346883a, this.f346889g, h0VarArr, jArr);
                }
                wl5.b bVar = kVar2.f346895d;
                File file = this.f346885c[i16];
                ((wl5.a) bVar).getClass();
                h0VarArr[i16] = v.e(file);
                i16++;
            } catch (FileNotFoundException unused) {
                for (int i17 = 0; i17 < kVar.f346902n && (h0Var = h0VarArr[i17]) != null; i17++) {
                    ql5.e.c(h0Var);
                }
                try {
                    kVar.v(this);
                    return null;
                } catch (IOException unused2) {
                    return null;
                }
            }
        }
    }
}

package com.tencent.tmsqmsp.oaid2;

import android.os.Bundle;
import com.tencent.tmsqmsp.oaid2.i;

/* loaded from: classes15.dex */
public abstract /* synthetic */ class l {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f202216a;

    /* loaded from: classes8.dex */
    public class b extends i.a {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ n1 f202217a;

        public b(n1 n1Var) {
            this.f202217a = n1Var;
        }

        @Override // com.tencent.tmsqmsp.oaid2.i
        public void a(int i16, long j16, boolean z16, float f16, double d16, String str) {
        }

        @Override // com.tencent.tmsqmsp.oaid2.i
        public void a(int i16, Bundle bundle) {
            if (bundle == null) {
                t0.a("honor get oaid,bundle is null");
            } else {
                String string = bundle.getString("oa_id_flag");
                this.f202217a.f202234e.f202228a = string;
                t0.b("honor got oaid is ".concat(String.valueOf(string)));
            }
            this.f202217a.f202233d.countDown();
        }
    }

    /* loaded from: classes8.dex */
    public class c extends i.a {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ n1 f202218a;

        public c(n1 n1Var) {
            this.f202218a = n1Var;
        }

        @Override // com.tencent.tmsqmsp.oaid2.i
        public void a(int i16, long j16, boolean z16, float f16, double d16, String str) {
        }

        @Override // com.tencent.tmsqmsp.oaid2.i
        public void a(int i16, Bundle bundle) {
            if (bundle == null) {
                t0.a("honor get oaid_limit_state,bundle is null");
            } else {
                boolean z16 = bundle.getBoolean("oa_id_limit_state");
                this.f202218a.f202234e.f202229b = z16;
                t0.b("honor got oaid_limit_state is ".concat(String.valueOf(z16)));
            }
            this.f202218a.f202233d.countDown();
        }
    }

    static {
        int[] iArr = new int[d.c().length];
        f202216a = iArr;
        try {
            iArr[d.f202173b.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f202216a[d.f202174c.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f202216a[d.f202175d.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f202216a[d.f202176e.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f202216a[d.f202177f.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f202216a[d.f202178g.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            f202216a[d.f202179h.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            f202216a[d.f202180i.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            f202216a[d.f202181j.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            f202216a[d.f202182k.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            f202216a[d.f202183l.ordinal()] = 11;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            f202216a[d.f202172a.ordinal()] = 12;
        } catch (NoSuchFieldError unused12) {
        }
    }
}

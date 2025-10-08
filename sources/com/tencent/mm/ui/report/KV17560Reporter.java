package com.tencent.mm.ui.report;

import android.app.Activity;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.WeakHashMap;

/* loaded from: classes3.dex */
public class KV17560Reporter implements Parcelable {

    /* renamed from: d, reason: collision with root package name */
    public String f196441d;

    /* renamed from: e, reason: collision with root package name */
    public d0 f196442e;

    /* renamed from: f, reason: collision with root package name */
    public int f196443f;

    /* renamed from: g, reason: collision with root package name */
    public String f196444g;

    /* renamed from: h, reason: collision with root package name */
    public String f196445h;

    /* renamed from: i, reason: collision with root package name */
    public b0 f196446i;

    /* renamed from: m, reason: collision with root package name */
    public static final WeakHashMap f196440m = new WeakHashMap(4);
    public static final Parcelable.Creator<KV17560Reporter> CREATOR = new a0();

    public KV17560Reporter() {
        this.f196442e = d0.Unknown;
        this.f196446i = b0.Unknown;
    }

    public static synchronized KV17560Reporter c(Activity activity) {
        if (activity == null) {
            return new KV17560Reporter() { // from class: com.tencent.mm.ui.report.KV17560Reporter.2
                @Override // com.tencent.mm.ui.report.KV17560Reporter
                public void b(c0 c0Var) {
                    m2.s("MicroMsg.KV17560Reporter", "[!] report with OpType %s was ignored since contextAnchor was null.", c0Var);
                }
            };
        }
        KV17560Reporter kV17560Reporter = (KV17560Reporter) f196440m.get(activity);
        if (kV17560Reporter != null) {
            return kV17560Reporter;
        }
        Intent intent = activity.getIntent();
        KV17560Reporter kV17560Reporter2 = null;
        if (intent != null) {
            try {
                kV17560Reporter2 = (KV17560Reporter) intent.getParcelableExtra("KV17560Reporter_Data");
            } catch (Throwable th6) {
                m2.n("MicroMsg.KV17560Reporter", th6, "[-] fail to deserialize.", new Object[0]);
            }
        }
        if (kV17560Reporter2 == null) {
            kV17560Reporter2 = new KV17560Reporter();
        }
        f196440m.put(activity, kV17560Reporter2);
        return kV17560Reporter2;
    }

    public void a(Intent intent) {
        try {
            intent.putExtra("KV17560Reporter_Data", this);
        } catch (Throwable th6) {
            m2.n("MicroMsg.KV17560Reporter", th6, "[-] fail to serialize.", new Object[0]);
        }
    }

    public void b(c0 c0Var) {
        if (c0Var == null) {
            m2.s("MicroMsg.KV17560Reporter", "[!] opType is null, skip report.", null);
            return;
        }
        b0 b0Var = this.f196446i;
        if (b0Var == null || b0Var == b0.Unknown) {
            m2.s("MicroMsg.KV17560Reporter", "[!] mediaType is null or unknown, skip report.", null);
            return;
        }
        d0 d0Var = this.f196442e;
        if (d0Var == null || d0Var == d0.Unknown) {
            m2.s("MicroMsg.KV17560Reporter", "[!] scene is null or unknown, skip report.", null);
            return;
        }
        if (TextUtils.isEmpty(this.f196441d)) {
            m2.s("MicroMsg.KV17560Reporter", "[!] chatname is null or empty, skip report.", null);
            return;
        }
        if (TextUtils.isEmpty(this.f196444g)) {
            m2.s("MicroMsg.KV17560Reporter", "[!] enter session id is null or empty, skip report.", null);
            return;
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[7];
        objArr[0] = Integer.valueOf(c0Var.f196479d);
        objArr[1] = Integer.valueOf(this.f196446i.f196458d);
        objArr[2] = Integer.valueOf(this.f196442e.f196488d);
        String str = this.f196441d;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        objArr[3] = str;
        objArr[4] = this.f196445h;
        objArr[5] = Integer.valueOf(this.f196443f);
        String str2 = this.f196444g;
        objArr[6] = str2 != null ? str2 : "";
        g0Var.c(17560, objArr);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f196441d);
        d0 d0Var = this.f196442e;
        parcel.writeInt(d0Var != null ? d0Var.f196488d : 0);
        parcel.writeInt(this.f196443f);
        parcel.writeString(this.f196444g);
        parcel.writeString(this.f196445h);
        b0 b0Var = this.f196446i;
        parcel.writeInt(b0Var != null ? b0Var.f196458d : 0);
    }

    public KV17560Reporter(String str, d0 d0Var, int i16, String str2, String str3, b0 b0Var, a0 a0Var) {
        this.f196441d = str;
        this.f196442e = d0Var;
        this.f196443f = i16;
        this.f196444g = str2;
        this.f196445h = str3;
        this.f196446i = b0Var;
    }
}

package com.tencent.mm.plugin.hp.util;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Base64;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import hj1.n;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import ly2.b;
import wq4.pr4;
import wq4.qr4;
import wq4.rf5;
import wq4.rr4;
import wq4.uf4;

/* loaded from: classes9.dex */
public class TinkerSyncResponse implements n, Parcelable {
    public static final Parcelable.Creator<TinkerSyncResponse> CREATOR = new b();
    public final String A;
    public int B;
    public int C;

    /* renamed from: d */
    public final Integer f133938d;

    /* renamed from: e */
    public final HashMap f133939e;

    /* renamed from: f */
    public Integer f133940f;

    /* renamed from: g */
    public final Integer f133941g;

    /* renamed from: h */
    public final String f133942h;

    /* renamed from: i */
    public final String f133943i;

    /* renamed from: m */
    public final String f133944m;

    /* renamed from: n */
    public final int f133945n;

    /* renamed from: o */
    public String f133946o;

    /* renamed from: p */
    public String f133947p;

    /* renamed from: q */
    public final int f133948q;

    /* renamed from: r */
    public String f133949r;

    /* renamed from: s */
    public final String f133950s;

    /* renamed from: t */
    public final String f133951t;

    /* renamed from: u */
    public final String f133952u;

    /* renamed from: v */
    public boolean f133953v;

    /* renamed from: w */
    public final long f133954w;

    /* renamed from: x */
    public boolean f133955x;

    /* renamed from: y */
    public boolean f133956y;

    /* renamed from: z */
    public boolean f133957z;

    public TinkerSyncResponse(rr4 rr4Var) {
        this.f133939e = new HashMap();
        this.f133953v = true;
        this.f133954w = 0L;
        this.f133955x = true;
        this.f133956y = true;
        this.f133957z = true;
        if (rr4Var == null) {
            this.f133938d = 1;
            this.f133942h = "";
            this.f133943i = "";
            this.f133940f = -1;
            this.f133941g = -1;
            this.f133944m = "";
            this.f133945n = 0;
            this.f133946o = "";
            this.f133947p = "";
            this.f133948q = 0;
            this.f133949r = "";
            this.f133950s = "";
            this.f133951t = "";
            this.f133952u = "";
            return;
        }
        rf5 rf5Var = rr4Var.f409240i;
        if (rf5Var != null) {
            this.f133943i = rf5Var.f409024d;
            this.f133942h = rf5Var.f409026f;
            this.f133945n = rf5Var.f409031n;
        } else {
            this.f133943i = "";
            this.f133942h = "";
            this.f133945n = 0;
        }
        this.f133938d = Integer.valueOf(rr4Var.f409236e);
        this.f133941g = Integer.valueOf(rr4Var.f409239h);
        LinkedList linkedList = rr4Var.f409237f;
        if (linkedList != null && !linkedList.isEmpty()) {
            int size = linkedList.size();
            for (int i16 = 0; i16 < size; i16++) {
                qr4 qr4Var = (qr4) linkedList.get(i16);
                LinkedList linkedList2 = qr4Var.f408467e;
                if (linkedList2 != null && !linkedList2.isEmpty()) {
                    this.f133939e.put(Integer.valueOf(qr4Var.f408466d), qr4Var.f408467e);
                }
            }
        }
        this.f133940f = Integer.valueOf(rr4Var.f409238g);
        this.f133944m = rr4Var.f409235d;
        LinkedList linkedList3 = rr4Var.f409242n;
        if (linkedList3 == null || linkedList3.isEmpty()) {
            this.f133946o = "";
            this.f133947p = "";
            this.f133948q = 0;
            this.f133949r = "";
            this.f133950s = "";
            this.f133951t = "";
            this.f133952u = "";
            this.f133956y = true;
            this.f133957z = false;
            this.f133955x = true;
            this.C = 1;
            this.B = 6;
            return;
        }
        Iterator it = linkedList3.iterator();
        while (it.hasNext()) {
            pr4 pr4Var = (pr4) it.next();
            if (pr4Var != null && !x8.K0(pr4Var.f407586d)) {
                if (pr4Var.f407586d.equalsIgnoreCase("newApkMd5")) {
                    this.f133946o = pr4Var.f407587e;
                } else if (pr4Var.f407586d.equalsIgnoreCase("oldApkMd5")) {
                    this.f133947p = pr4Var.f407587e;
                } else if (pr4Var.f407586d.equalsIgnoreCase(AssistantStore.DownloadInfos.DownloadInfoColumns.VERSIONCODE)) {
                    this.f133948q = x8.D1(pr4Var.f407587e, 0);
                } else if (pr4Var.f407586d.equalsIgnoreCase("clientVersion")) {
                    this.f133949r = pr4Var.f407587e;
                } else if (pr4Var.f407586d.equalsIgnoreCase("alphaTitle")) {
                    String str = pr4Var.f407587e;
                    this.f133950s = !x8.K0(str) ? new String(Base64.decode(str, 0)) : "";
                } else if (pr4Var.f407586d.equalsIgnoreCase("alphaContent")) {
                    String str2 = pr4Var.f407587e;
                    this.f133951t = !x8.K0(str2) ? new String(Base64.decode(str2, 0)) : "";
                } else if (pr4Var.f407586d.equalsIgnoreCase("alphaUrl")) {
                    this.f133952u = pr4Var.f407587e;
                } else if (pr4Var.f407586d.equalsIgnoreCase("isShowNotification")) {
                    this.f133955x = x8.D1(pr4Var.f407587e, 1) == 1;
                } else if (pr4Var.f407586d.equalsIgnoreCase("isShowRedot")) {
                    this.f133956y = x8.D1(pr4Var.f407587e, 1) == 1;
                } else if (pr4Var.f407586d.equalsIgnoreCase("isShowDialog")) {
                    this.f133957z = x8.D1(pr4Var.f407587e, 0) == 1;
                } else if (pr4Var.f407586d.equalsIgnoreCase("showDialogMaxTimes")) {
                    this.C = x8.D1(pr4Var.f407587e, 1);
                } else if (pr4Var.f407586d.equalsIgnoreCase("showDialogIntervalTime")) {
                    this.B = x8.D1(pr4Var.f407587e, 6);
                }
            }
        }
    }

    public boolean a() {
        Integer num = this.f133938d;
        if (num.intValue() > 4 || num.intValue() < 1) {
            m2.e("Tinker.TinkerSyncResponse", "responseState: %d must between %d and %d", num, 1, 4);
            g0.INSTANCE.idkeyStat(614L, 24L, 1L, false);
            return false;
        }
        if (i()) {
            if (TextUtils.isEmpty(this.f133944m)) {
                m2.e("Tinker.TinkerSyncResponse", "sync response patchId should not be null", null);
                g0.INSTANCE.idkeyStat(614L, 25L, 1L, false);
                return false;
            }
            if (TextUtils.isEmpty(this.f133942h)) {
                m2.e("Tinker.TinkerSyncResponse", "sync response cdnUrl should not be null", null);
                g0.INSTANCE.idkeyStat(614L, 26L, 1L, false);
                return false;
            }
            if (TextUtils.isEmpty(this.f133943i)) {
                m2.e("Tinker.TinkerSyncResponse", "sync response fileMd5 should not be null", null);
                g0.INSTANCE.idkeyStat(614L, 27L, 1L, false);
                return false;
            }
        }
        return true;
    }

    public String b() {
        HashMap map = this.f133939e;
        return map != null && !map.isEmpty() && map.containsKey(4) ? d(map, 4) : "";
    }

    public int c() {
        Object[] objArr = new Object[2];
        String str = this.f133949r;
        if (str == null) {
            str = "";
        }
        objArr[0] = str;
        objArr[1] = z.f182622g;
        m2.j("Tinker.TinkerSyncResponse", "clientVersion %s currentVersion %s", objArr);
        if (!x8.K0(this.f133949r)) {
            try {
                return Integer.decode(this.f133949r).intValue();
            } catch (Exception e16) {
                m2.n("Tinker.TinkerSyncResponse", e16, "getClientVersionCode", new Object[0]);
            }
        }
        return 0;
    }

    public final String d(HashMap map, int i16) {
        LinkedList linkedList;
        String str = "";
        if (map != null && !map.isEmpty() && (linkedList = (LinkedList) map.get(Integer.valueOf(i16))) != null && !linkedList.isEmpty()) {
            int size = linkedList.size();
            for (int i17 = 0; i17 < size; i17++) {
                uf4 uf4Var = (uf4) linkedList.get(i17);
                if (uf4Var.f411578d.equalsIgnoreCase("default")) {
                    str = new String(Base64.decode(uf4Var.f411579e, 0));
                } else if (uf4Var.f411578d.equalsIgnoreCase(k2.d())) {
                    return new String(Base64.decode(uf4Var.f411579e, 0));
                }
            }
        }
        return str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int e() {
        return this.f133940f.intValue();
    }

    public boolean f() {
        Object[] objArr = new Object[2];
        String str = this.f133949r;
        if (str == null) {
            str = "";
        }
        objArr[0] = str;
        objArr[1] = z.f182622g;
        m2.j("Tinker.TinkerSyncResponse", "clientVersion %s currentVersion %s", objArr);
        if (!x8.K0(this.f133949r)) {
            try {
                return (Integer.decode(this.f133949r).intValue() & (-256)) < (Integer.decode(z.f182622g).intValue() & (-256));
            } catch (Exception e16) {
                m2.n("Tinker.TinkerSyncResponse", e16, "isLowerClientVersion", new Object[0]);
            }
        }
        return false;
    }

    public boolean g() {
        Context context = a3.f181960a;
        if (!w4.s(context)) {
            return false;
        }
        Integer num = this.f133941g;
        return num.intValue() == 1 || num.intValue() != 3 || w4.i(context) == 0;
    }

    public boolean h() {
        return this.f133938d.intValue() == 3;
    }

    public boolean i() {
        Integer num = this.f133938d;
        return num.intValue() == 2 || num.intValue() == 4;
    }

    public String toString() {
        return "\nutils packageType:" + this.f133940f + "\nisAuto:" + this.f133953v + "\nresponseState:" + this.f133938d + "\ncdnUrl:" + this.f133942h + "\nfileMd5:" + this.f133943i + "\nnetworkType:" + this.f133941g + "\npatchId:" + this.f133944m + "\nisShowNotification:" + this.f133955x + "\nisShowDialog:" + this.f133957z + "\nisShowRedot:" + this.f133956y + "\nnewApkMd5:" + this.f133946o + "\noldApkMd5:" + this.f133947p + "\nclientVersion:" + this.f133949r + "\ngetClientVersionCode:" + c();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeValue(this.f133938d);
        parcel.writeSerializable(this.f133939e);
        parcel.writeValue(this.f133940f);
        parcel.writeValue(this.f133941g);
        parcel.writeString(this.f133942h);
        parcel.writeString(this.f133943i);
        parcel.writeString(this.f133944m);
        parcel.writeInt(this.f133945n);
        parcel.writeString(this.f133946o);
        parcel.writeString(this.f133947p);
        parcel.writeInt(this.f133948q);
        parcel.writeString(this.f133949r);
        parcel.writeString(this.f133950s);
        parcel.writeString(this.f133951t);
        parcel.writeString(this.f133952u);
        parcel.writeByte(this.f133953v ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f133954w);
        parcel.writeByte(this.f133955x ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f133956y ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f133957z ? (byte) 1 : (byte) 0);
        parcel.writeString(this.A);
        parcel.writeInt(this.B);
        parcel.writeInt(this.C);
    }

    public TinkerSyncResponse(Parcel parcel) {
        this.f133939e = new HashMap();
        this.f133953v = true;
        this.f133954w = 0L;
        this.f133955x = true;
        this.f133956y = true;
        this.f133957z = true;
        this.f133938d = (Integer) parcel.readValue(Integer.class.getClassLoader());
        this.f133939e = (HashMap) parcel.readSerializable();
        this.f133940f = (Integer) parcel.readValue(Integer.class.getClassLoader());
        this.f133941g = (Integer) parcel.readValue(Integer.class.getClassLoader());
        this.f133942h = parcel.readString();
        this.f133943i = parcel.readString();
        this.f133944m = parcel.readString();
        this.f133945n = parcel.readInt();
        this.f133946o = parcel.readString();
        this.f133947p = parcel.readString();
        this.f133948q = parcel.readInt();
        this.f133949r = parcel.readString();
        this.f133950s = parcel.readString();
        this.f133951t = parcel.readString();
        this.f133952u = parcel.readString();
        this.f133953v = parcel.readByte() != 0;
        this.f133954w = parcel.readLong();
        this.f133955x = parcel.readByte() != 0;
        this.f133956y = parcel.readByte() != 0;
        this.f133957z = parcel.readByte() != 0;
        this.A = parcel.readString();
        this.B = parcel.readInt();
        this.C = parcel.readInt();
    }
}

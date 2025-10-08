package com.tencent.mm.plugin.brandservice.api;

import android.os.Parcel;
import android.os.Parcelable;
import sj1.h0;
import wq4.nh5;
import wq4.us3;

/* loaded from: classes6.dex */
public class TransferRequestInfo implements Parcelable {
    public static final Parcelable.Creator<TransferRequestInfo> CREATOR = new h0();

    /* renamed from: d, reason: collision with root package name */
    public int f88494d;

    /* renamed from: e, reason: collision with root package name */
    public String f88495e;

    /* renamed from: f, reason: collision with root package name */
    public String f88496f;

    /* renamed from: g, reason: collision with root package name */
    public String f88497g;

    /* renamed from: h, reason: collision with root package name */
    public us3 f88498h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f88499i;

    /* renamed from: m, reason: collision with root package name */
    public nh5 f88500m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f88501n;

    /* renamed from: o, reason: collision with root package name */
    public String f88502o;

    /* renamed from: p, reason: collision with root package name */
    public String f88503p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f88504q;

    /* renamed from: r, reason: collision with root package name */
    public String f88505r;

    /* renamed from: s, reason: collision with root package name */
    public String f88506s;

    public TransferRequestInfo() {
        this.f88494d = -1;
        this.f88495e = "";
        this.f88496f = "";
        this.f88497g = "";
        this.f88498h = null;
        this.f88499i = false;
        this.f88500m = null;
        this.f88501n = false;
        this.f88502o = null;
        this.f88503p = null;
        this.f88504q = false;
        this.f88505r = null;
        this.f88506s = null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:30:0x0041
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel r3, int r4) {
        /*
            r2 = this;
            int r4 = r2.f88494d
            r3.writeInt(r4)
            java.lang.String r4 = r2.f88495e
            r3.writeString(r4)
            java.lang.String r4 = r2.f88496f
            r3.writeString(r4)
            java.lang.String r4 = r2.f88497g
            r3.writeString(r4)
            boolean r4 = r2.f88499i
            r3.writeByte(r4)
            boolean r4 = r2.f88501n
            r3.writeByte(r4)
            java.lang.String r4 = r2.f88502o
            r3.writeString(r4)
            boolean r4 = r2.f88504q
            r3.writeByte(r4)
            r4 = 0
            wq4.us3 r0 = r2.f88498h     // Catch: java.lang.Exception -> L41
            if (r0 == 0) goto L41
            byte[] r0 = r0.toByteArray()     // Catch: java.lang.Exception -> L41
            if (r0 == 0) goto L3e
            int r1 = r0.length     // Catch: java.lang.Exception -> L41
            if (r1 <= 0) goto L3e
            int r1 = r0.length     // Catch: java.lang.Exception -> L41
            r3.writeInt(r1)     // Catch: java.lang.Exception -> L41
            r3.writeByteArray(r0)     // Catch: java.lang.Exception -> L41
            goto L41
        L3e:
            r3.writeInt(r4)     // Catch: java.lang.Exception -> L41
        L41:
            boolean r0 = r2.f88499i     // Catch: java.lang.Exception -> L5d
            if (r0 == 0) goto L5d
            wq4.nh5 r0 = r2.f88500m     // Catch: java.lang.Exception -> L5d
            if (r0 == 0) goto L5d
            byte[] r0 = r0.toByteArray()     // Catch: java.lang.Exception -> L5d
            if (r0 == 0) goto L5a
            int r1 = r0.length     // Catch: java.lang.Exception -> L5d
            if (r1 <= 0) goto L5a
            int r4 = r0.length     // Catch: java.lang.Exception -> L5d
            r3.writeInt(r4)     // Catch: java.lang.Exception -> L5d
            r3.writeByteArray(r0)     // Catch: java.lang.Exception -> L5d
            goto L5d
        L5a:
            r3.writeInt(r4)     // Catch: java.lang.Exception -> L5d
        L5d:
            java.lang.String r4 = r2.f88505r
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.f182599a
            java.lang.String r0 = ""
            if (r4 != 0) goto L66
            r4 = r0
        L66:
            r3.writeString(r4)
            java.lang.String r4 = r2.f88506s
            if (r4 != 0) goto L6e
            goto L6f
        L6e:
            r0 = r4
        L6f:
            r3.writeString(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.brandservice.api.TransferRequestInfo.writeToParcel(android.os.Parcel, int):void");
    }

    public TransferRequestInfo(Parcel parcel) {
        this.f88494d = -1;
        this.f88495e = "";
        this.f88496f = "";
        this.f88497g = "";
        this.f88498h = null;
        this.f88499i = false;
        this.f88500m = null;
        this.f88501n = false;
        this.f88502o = null;
        this.f88503p = null;
        this.f88504q = false;
        this.f88505r = null;
        this.f88506s = null;
        this.f88494d = parcel.readInt();
        this.f88495e = parcel.readString();
        this.f88496f = parcel.readString();
        this.f88497g = parcel.readString();
        this.f88499i = parcel.readByte() != 0;
        this.f88501n = parcel.readByte() != 0;
        this.f88502o = parcel.readString();
        this.f88504q = parcel.readByte() != 0;
        try {
            int i16 = parcel.readInt();
            if (i16 > 0) {
                byte[] bArr = new byte[i16];
                parcel.readByteArray(bArr);
                us3 us3Var = new us3();
                this.f88498h = us3Var;
                us3Var.parseFrom(bArr);
            }
        } catch (Exception unused) {
        }
        if (this.f88499i) {
            try {
                int i17 = parcel.readInt();
                if (i17 > 0) {
                    byte[] bArr2 = new byte[i17];
                    parcel.readByteArray(bArr2);
                    nh5 nh5Var = new nh5();
                    this.f88500m = nh5Var;
                    nh5Var.b(bArr2);
                }
            } catch (Exception unused2) {
            }
        }
        this.f88505r = parcel.readString();
        this.f88506s = parcel.readString();
    }
}

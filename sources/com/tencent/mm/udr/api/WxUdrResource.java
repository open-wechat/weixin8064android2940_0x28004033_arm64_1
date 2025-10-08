package com.tencent.mm.udr.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import wv4.k;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/udr/api/WxUdrResource;", "Landroid/os/Parcelable;", "udr-common_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class WxUdrResource implements Parcelable {
    public static final Parcelable.Creator<WxUdrResource> CREATOR = new k();

    /* renamed from: A, reason: from toString */
    public String virtualPath;

    /* renamed from: B, reason: from toString */
    public int storageType;

    /* renamed from: C, reason: from toString */
    public String uinMd5;
    public int D;

    /* renamed from: E, reason: from toString */
    public long encryptFileSize;

    /* renamed from: F, reason: from toString */
    public String encryptMd5;
    public byte[] G;
    public byte[] H;
    public byte[] I;

    /* renamed from: J */
    public byte[] f184877J;

    /* renamed from: d */
    public String f184878d;

    /* renamed from: e */
    public String f184879e;

    /* renamed from: f, reason: from toString */
    public int version;

    /* renamed from: g, reason: from toString */
    public String url;

    /* renamed from: h */
    public String f184882h;

    /* renamed from: i, reason: from toString */
    public long size;

    /* renamed from: m */
    public String f184884m;

    /* renamed from: n, reason: from toString */
    public String postPath;

    /* renamed from: o, reason: from toString */
    public int category;

    /* renamed from: p, reason: from toString */
    public int type;

    /* renamed from: q, reason: from toString */
    public long createTime;

    /* renamed from: r, reason: from toString */
    public long updateTime;

    /* renamed from: s, reason: from toString */
    public long extId;

    /* renamed from: t, reason: from toString */
    public String signatureKey;

    /* renamed from: u, reason: from toString */
    public String fileKey;

    /* renamed from: v */
    public String f184893v;

    /* renamed from: w, reason: from toString */
    public long expireTime;

    /* renamed from: x, reason: from toString */
    public byte[] extInfo;

    /* renamed from: y */
    public List f184896y;

    /* renamed from: z, reason: from toString */
    public String specifiedExtInfo;

    public WxUdrResource() {
        this.D = 1;
    }

    public final void A(String str) {
        o.g(str, "<set-?>");
        this.f184882h = str;
    }

    public final void B(String str) {
        o.g(str, "<set-?>");
        this.f184879e = str;
    }

    public final void C(String str) {
        o.g(str, "<set-?>");
        this.f184884m = str;
    }

    public final void D(String str) {
        this.postPath = str;
    }

    public final void E(String str) {
        o.g(str, "<set-?>");
        this.f184878d = str;
    }

    public final void F(String str) {
        this.signatureKey = str;
    }

    public final void G(long j16) {
        this.size = j16;
    }

    public final void H(String str) {
        this.specifiedExtInfo = str;
    }

    public final void I(int i16) {
        this.storageType = i16;
    }

    public final void J(String str) {
        this.uinMd5 = str;
    }

    public final void K(long j16) {
        this.updateTime = j16;
    }

    public final void L(String str) {
        this.url = str;
    }

    public final void N(int i16) {
        this.version = i16;
    }

    public final void O(String str) {
        this.virtualPath = str;
    }

    /* renamed from: a, reason: from getter */
    public final byte[] getF184877J() {
        return this.f184877J;
    }

    /* renamed from: b, reason: from getter */
    public final byte[] getH() {
        return this.H;
    }

    /* renamed from: c, reason: from getter */
    public final byte[] getG() {
        return this.G;
    }

    /* renamed from: d, reason: from getter */
    public final byte[] getI() {
        return this.I;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: e, reason: from getter */
    public final List getF184896y() {
        return this.f184896y;
    }

    public final String f() {
        String str = this.f184893v;
        if (str != null) {
            return str;
        }
        o.o("key");
        throw null;
    }

    public final String g() {
        String str = this.f184878d;
        if (str != null) {
            return str;
        }
        o.o("projectId");
        throw null;
    }

    public final String getMd5() {
        String str = this.f184882h;
        if (str != null) {
            return str;
        }
        o.o("md5");
        throw null;
    }

    public final String getName() {
        String str = this.f184879e;
        if (str != null) {
            return str;
        }
        o.o(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
        throw null;
    }

    public final String getPath() {
        String str = this.f184884m;
        if (str != null) {
            return str;
        }
        o.o(ConstantsKinda.INTENT_LITEAPP_PATH);
        throw null;
    }

    public final int getType() {
        return this.type;
    }

    /* renamed from: h, reason: from getter */
    public final String getSignatureKey() {
        return this.signatureKey;
    }

    /* renamed from: i, reason: from getter */
    public final String getSpecifiedExtInfo() {
        return this.specifiedExtInfo;
    }

    /* renamed from: l, reason: from getter */
    public final int getStorageType() {
        return this.storageType;
    }

    /* renamed from: m, reason: from getter */
    public final int getVersion() {
        return this.version;
    }

    public final void n(int i16) {
        this.category = i16;
    }

    public final void o(long j16) {
        this.createTime = j16;
    }

    public final void p(byte[] bArr) {
        this.f184877J = bArr;
    }

    public final void q(int i16) {
        this.D = i16;
    }

    public final void r(long j16) {
        this.encryptFileSize = j16;
    }

    public final void s(byte[] bArr) {
        this.H = bArr;
    }

    public final void setType(int i16) {
        this.type = i16;
    }

    public final void t(byte[] bArr) {
        this.G = bArr;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("WxUdrResource{projectId='");
        sb6.append(g());
        sb6.append("', name='");
        sb6.append(getName());
        sb6.append("', version='");
        sb6.append(this.version);
        sb6.append("', url='");
        sb6.append(this.url);
        sb6.append("', md5='");
        sb6.append(getMd5());
        sb6.append("', size='");
        sb6.append(this.size);
        sb6.append("', path='");
        sb6.append(getPath());
        sb6.append("', postPath='");
        sb6.append(this.postPath);
        sb6.append("', category='");
        sb6.append(this.category);
        sb6.append("', type='");
        sb6.append(this.type);
        sb6.append("', createTime=");
        sb6.append(this.createTime);
        sb6.append(", updateTime=");
        sb6.append(this.updateTime);
        sb6.append(", extId=");
        sb6.append(this.extId);
        sb6.append(", signatureKey='");
        sb6.append(this.signatureKey);
        sb6.append("', fileKey='");
        sb6.append(this.fileKey);
        sb6.append("', key='");
        sb6.append(f());
        sb6.append("', expireTime='");
        sb6.append(this.expireTime);
        sb6.append("', extInfo='");
        String string = Arrays.toString(this.extInfo);
        o.f(string, "toString(...)");
        sb6.append(string);
        sb6.append("', specifiedExtInfo='");
        sb6.append(this.specifiedExtInfo);
        sb6.append("', virtualPath='");
        sb6.append(this.virtualPath);
        sb6.append("', storageType='");
        sb6.append(this.storageType);
        sb6.append("', uinMd5='");
        sb6.append(this.uinMd5);
        sb6.append("', encryptFileSize='");
        sb6.append(this.encryptFileSize);
        sb6.append("', encryptMd5='");
        sb6.append(this.encryptMd5);
        sb6.append("'}");
        return sb6.toString();
    }

    public final void u(String str) {
        this.encryptMd5 = str;
    }

    public final void v(byte[] bArr) {
        this.I = bArr;
    }

    public final void w(long j16) {
        this.expireTime = j16;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0086 A[Catch: Exception -> 0x0109, TryCatch #0 {Exception -> 0x0109, blocks: (B:89:0x0065, B:92:0x006d, B:96:0x0073, B:101:0x007a, B:104:0x0086, B:105:0x0089, B:107:0x008d, B:111:0x0093, B:116:0x009a, B:119:0x00a6, B:120:0x00a9, B:122:0x00ad, B:126:0x00b3, B:131:0x00ba, B:134:0x00c6, B:135:0x00c9, B:137:0x00cd, B:141:0x00d3, B:146:0x00da, B:149:0x00e6, B:150:0x00e9, B:152:0x00ed, B:156:0x00f3, B:161:0x00fa, B:164:0x0105), top: B:170:0x0065 }] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x008d A[Catch: Exception -> 0x0109, TryCatch #0 {Exception -> 0x0109, blocks: (B:89:0x0065, B:92:0x006d, B:96:0x0073, B:101:0x007a, B:104:0x0086, B:105:0x0089, B:107:0x008d, B:111:0x0093, B:116:0x009a, B:119:0x00a6, B:120:0x00a9, B:122:0x00ad, B:126:0x00b3, B:131:0x00ba, B:134:0x00c6, B:135:0x00c9, B:137:0x00cd, B:141:0x00d3, B:146:0x00da, B:149:0x00e6, B:150:0x00e9, B:152:0x00ed, B:156:0x00f3, B:161:0x00fa, B:164:0x0105), top: B:170:0x0065 }] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x00a6 A[Catch: Exception -> 0x0109, TryCatch #0 {Exception -> 0x0109, blocks: (B:89:0x0065, B:92:0x006d, B:96:0x0073, B:101:0x007a, B:104:0x0086, B:105:0x0089, B:107:0x008d, B:111:0x0093, B:116:0x009a, B:119:0x00a6, B:120:0x00a9, B:122:0x00ad, B:126:0x00b3, B:131:0x00ba, B:134:0x00c6, B:135:0x00c9, B:137:0x00cd, B:141:0x00d3, B:146:0x00da, B:149:0x00e6, B:150:0x00e9, B:152:0x00ed, B:156:0x00f3, B:161:0x00fa, B:164:0x0105), top: B:170:0x0065 }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x00ad A[Catch: Exception -> 0x0109, TryCatch #0 {Exception -> 0x0109, blocks: (B:89:0x0065, B:92:0x006d, B:96:0x0073, B:101:0x007a, B:104:0x0086, B:105:0x0089, B:107:0x008d, B:111:0x0093, B:116:0x009a, B:119:0x00a6, B:120:0x00a9, B:122:0x00ad, B:126:0x00b3, B:131:0x00ba, B:134:0x00c6, B:135:0x00c9, B:137:0x00cd, B:141:0x00d3, B:146:0x00da, B:149:0x00e6, B:150:0x00e9, B:152:0x00ed, B:156:0x00f3, B:161:0x00fa, B:164:0x0105), top: B:170:0x0065 }] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x00c6 A[Catch: Exception -> 0x0109, TryCatch #0 {Exception -> 0x0109, blocks: (B:89:0x0065, B:92:0x006d, B:96:0x0073, B:101:0x007a, B:104:0x0086, B:105:0x0089, B:107:0x008d, B:111:0x0093, B:116:0x009a, B:119:0x00a6, B:120:0x00a9, B:122:0x00ad, B:126:0x00b3, B:131:0x00ba, B:134:0x00c6, B:135:0x00c9, B:137:0x00cd, B:141:0x00d3, B:146:0x00da, B:149:0x00e6, B:150:0x00e9, B:152:0x00ed, B:156:0x00f3, B:161:0x00fa, B:164:0x0105), top: B:170:0x0065 }] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x00cd A[Catch: Exception -> 0x0109, TryCatch #0 {Exception -> 0x0109, blocks: (B:89:0x0065, B:92:0x006d, B:96:0x0073, B:101:0x007a, B:104:0x0086, B:105:0x0089, B:107:0x008d, B:111:0x0093, B:116:0x009a, B:119:0x00a6, B:120:0x00a9, B:122:0x00ad, B:126:0x00b3, B:131:0x00ba, B:134:0x00c6, B:135:0x00c9, B:137:0x00cd, B:141:0x00d3, B:146:0x00da, B:149:0x00e6, B:150:0x00e9, B:152:0x00ed, B:156:0x00f3, B:161:0x00fa, B:164:0x0105), top: B:170:0x0065 }] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x00e6 A[Catch: Exception -> 0x0109, TryCatch #0 {Exception -> 0x0109, blocks: (B:89:0x0065, B:92:0x006d, B:96:0x0073, B:101:0x007a, B:104:0x0086, B:105:0x0089, B:107:0x008d, B:111:0x0093, B:116:0x009a, B:119:0x00a6, B:120:0x00a9, B:122:0x00ad, B:126:0x00b3, B:131:0x00ba, B:134:0x00c6, B:135:0x00c9, B:137:0x00cd, B:141:0x00d3, B:146:0x00da, B:149:0x00e6, B:150:0x00e9, B:152:0x00ed, B:156:0x00f3, B:161:0x00fa, B:164:0x0105), top: B:170:0x0065 }] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x00ed A[Catch: Exception -> 0x0109, TryCatch #0 {Exception -> 0x0109, blocks: (B:89:0x0065, B:92:0x006d, B:96:0x0073, B:101:0x007a, B:104:0x0086, B:105:0x0089, B:107:0x008d, B:111:0x0093, B:116:0x009a, B:119:0x00a6, B:120:0x00a9, B:122:0x00ad, B:126:0x00b3, B:131:0x00ba, B:134:0x00c6, B:135:0x00c9, B:137:0x00cd, B:141:0x00d3, B:146:0x00da, B:149:0x00e6, B:150:0x00e9, B:152:0x00ed, B:156:0x00f3, B:161:0x00fa, B:164:0x0105), top: B:170:0x0065 }] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0105 A[Catch: Exception -> 0x0109, TRY_LEAVE, TryCatch #0 {Exception -> 0x0109, blocks: (B:89:0x0065, B:92:0x006d, B:96:0x0073, B:101:0x007a, B:104:0x0086, B:105:0x0089, B:107:0x008d, B:111:0x0093, B:116:0x009a, B:119:0x00a6, B:120:0x00a9, B:122:0x00ad, B:126:0x00b3, B:131:0x00ba, B:134:0x00c6, B:135:0x00c9, B:137:0x00cd, B:141:0x00d3, B:146:0x00da, B:149:0x00e6, B:150:0x00e9, B:152:0x00ed, B:156:0x00f3, B:161:0x00fa, B:164:0x0105), top: B:170:0x0065 }] */
    @Override // android.os.Parcelable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void writeToParcel(android.os.Parcel r6, int r7) {
        /*
            Method dump skipped, instructions count: 312
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.udr.api.WxUdrResource.writeToParcel(android.os.Parcel, int):void");
    }

    public final void x(long j16) {
        this.extId = j16;
    }

    public final void y(byte[] bArr) {
        this.extInfo = bArr;
    }

    public final void z(String str) {
        this.fileKey = str;
    }

    public WxUdrResource(Parcel source) {
        byte[] bArr;
        byte[] bArr2;
        byte[] bArr3;
        byte[] bArr4;
        o.g(source, "source");
        boolean z16 = true;
        this.D = 1;
        this.f184878d = String.valueOf(source.readString());
        this.f184879e = String.valueOf(source.readString());
        this.version = source.readInt();
        this.url = source.readString();
        this.f184882h = String.valueOf(source.readString());
        this.size = source.readLong();
        this.f184884m = String.valueOf(source.readString());
        this.postPath = source.readString();
        this.category = source.readInt();
        this.type = source.readInt();
        this.createTime = source.readLong();
        this.updateTime = source.readLong();
        this.extId = source.readLong();
        this.signatureKey = source.readString();
        this.fileKey = source.readString();
        this.f184893v = String.valueOf(source.readString());
        this.expireTime = source.readLong();
        try {
            Integer numValueOf = Integer.valueOf(source.readInt());
            byte[] bArr5 = null;
            if (!(numValueOf.intValue() > 0)) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                bArr = new byte[numValueOf.intValue()];
                source.readByteArray(bArr);
            } else {
                bArr = null;
            }
            this.extInfo = bArr;
            Integer numValueOf2 = Integer.valueOf(source.readInt());
            if (!(numValueOf2.intValue() > 0)) {
                numValueOf2 = null;
            }
            if (numValueOf2 != null) {
                bArr2 = new byte[numValueOf2.intValue()];
                source.readByteArray(bArr2);
            } else {
                bArr2 = null;
            }
            this.G = bArr2;
            Integer numValueOf3 = Integer.valueOf(source.readInt());
            if (!(numValueOf3.intValue() > 0)) {
                numValueOf3 = null;
            }
            if (numValueOf3 != null) {
                bArr3 = new byte[numValueOf3.intValue()];
                source.readByteArray(bArr3);
            } else {
                bArr3 = null;
            }
            this.H = bArr3;
            Integer numValueOf4 = Integer.valueOf(source.readInt());
            if (!(numValueOf4.intValue() > 0)) {
                numValueOf4 = null;
            }
            if (numValueOf4 != null) {
                bArr4 = new byte[numValueOf4.intValue()];
                source.readByteArray(bArr4);
            } else {
                bArr4 = null;
            }
            this.I = bArr4;
            Integer numValueOf5 = Integer.valueOf(source.readInt());
            if (numValueOf5.intValue() <= 0) {
                z16 = false;
            }
            if (!z16) {
                numValueOf5 = null;
            }
            if (numValueOf5 != null) {
                bArr5 = new byte[numValueOf5.intValue()];
                source.readByteArray(bArr5);
            }
            this.f184877J = bArr5;
        } catch (Exception e16) {
            m2.n("WxUdrResource", e16, "read ByteArray exception", new Object[0]);
        }
        this.specifiedExtInfo = source.readString();
        this.virtualPath = source.readString();
        this.storageType = source.readInt();
        this.uinMd5 = source.readString();
        this.D = source.readInt();
        this.encryptFileSize = source.readLong();
        this.encryptMd5 = source.readString();
    }
}

package com.tencent.mm.plugin.recordvideo.jumper;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.tencent.mm.component.api.jumper.UICustomParam;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.xlabeffect.XEffectConfig;
import com.tencent.mm.pluginsdk.ui.k1;
import com.tencent.mm.vfs.w6;
import gi3.g;
import go.b;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes10.dex */
public class RecordConfigProvider implements Parcelable {
    public static final Parcelable.Creator<RecordConfigProvider> CREATOR = new g();
    public String A;
    public String B;
    public String C;
    public String D;
    public String E;
    public int F;
    public final ArrayList G;
    public final ArrayList H;
    public VideoCaptureReportInfo I;

    /* renamed from: J, reason: collision with root package name */
    public long f146454J;
    public boolean K;
    public boolean L;
    public Bundle M;
    public boolean N;
    public final HashMap P;
    public final XEffectConfig Q;
    public String R;
    public final boolean S;
    public boolean T;
    public boolean U;
    public boolean V;
    public String W;

    /* renamed from: d, reason: collision with root package name */
    public int f146455d;

    /* renamed from: e, reason: collision with root package name */
    public final Boolean f146456e;

    /* renamed from: f, reason: collision with root package name */
    public final int f146457f;

    /* renamed from: g, reason: collision with root package name */
    public final int f146458g;

    /* renamed from: h, reason: collision with root package name */
    public final int f146459h;

    /* renamed from: i, reason: collision with root package name */
    public final Boolean f146460i;

    /* renamed from: m, reason: collision with root package name */
    public final Boolean f146461m;

    /* renamed from: n, reason: collision with root package name */
    public VideoTransPara f146462n;

    /* renamed from: o, reason: collision with root package name */
    public UICustomParam f146463o;

    /* renamed from: p, reason: collision with root package name */
    public k1 f146464p;

    /* renamed from: q, reason: collision with root package name */
    public int f146465q;

    /* renamed from: r, reason: collision with root package name */
    public Boolean f146466r;

    /* renamed from: s, reason: collision with root package name */
    public Boolean f146467s;

    /* renamed from: t, reason: collision with root package name */
    public Boolean f146468t;

    /* renamed from: u, reason: collision with root package name */
    public Boolean f146469u;

    /* renamed from: v, reason: collision with root package name */
    public Boolean f146470v;

    /* renamed from: w, reason: collision with root package name */
    public int f146471w;

    /* renamed from: x, reason: collision with root package name */
    public int f146472x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f146473y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f146474z;

    public RecordConfigProvider() {
        this.f146455d = 1;
        Boolean bool = Boolean.FALSE;
        this.f146456e = bool;
        this.f146457f = 1080;
        this.f146458g = 2;
        this.f146459h = 1;
        this.f146460i = bool;
        this.f146461m = bool;
        ((HashMap) new UICustomParam((go.a) null).f61692h).put("plugin_filter", Boolean.TRUE);
        b bVar = new b();
        bVar.e(true);
        bVar.g(true);
        bVar.c(true);
        this.f146463o = bVar.f254736a;
        this.f146464p = k1.DEFAULT;
        this.f146465q = 1;
        this.f146466r = bool;
        Boolean bool2 = Boolean.TRUE;
        this.f146467s = bool2;
        this.f146468t = bool2;
        this.f146469u = bool2;
        this.f146470v = bool2;
        this.f146471w = 10000;
        this.f146472x = -1;
        this.f146473y = false;
        this.f146474z = true;
        this.f146454J = 259200000L;
        this.K = true;
        this.L = false;
        this.M = new Bundle();
        this.N = false;
        this.P = new HashMap();
        this.Q = new XEffectConfig();
        this.R = "";
        this.S = false;
        this.T = false;
        this.U = false;
        this.V = false;
        this.W = "";
    }

    public static RecordConfigProvider b(String str, String str2) {
        RecordConfigProvider recordConfigProvider = new RecordConfigProvider();
        recordConfigProvider.D = w6.i(str, false);
        recordConfigProvider.E = w6.i(str2, true);
        recordConfigProvider.f146473y = true;
        recordConfigProvider.f146465q = 3;
        return recordConfigProvider;
    }

    public static RecordConfigProvider c(String str, String str2, String str3) {
        RecordConfigProvider recordConfigProvider = new RecordConfigProvider();
        recordConfigProvider.A = w6.i(str, false);
        recordConfigProvider.B = w6.i(str2, true);
        recordConfigProvider.C = str3;
        if (!TextUtils.isEmpty(str3)) {
            recordConfigProvider.C = w6.i(str3, true);
        }
        recordConfigProvider.f146473y = true;
        recordConfigProvider.f146465q = 4;
        return recordConfigProvider;
    }

    public static RecordConfigProvider d(String str, String str2) {
        RecordConfigProvider recordConfigProvider = new RecordConfigProvider();
        recordConfigProvider.B = w6.i(str, true);
        recordConfigProvider.C = str2;
        if (!TextUtils.isEmpty(str2)) {
            recordConfigProvider.C = w6.i(str2, true);
        }
        recordConfigProvider.f146473y = true;
        recordConfigProvider.f146465q = 4;
        return recordConfigProvider;
    }

    public static RecordConfigProvider e(VideoTransPara videoTransPara, int i16, int i17) {
        RecordConfigProvider recordConfigProvider = new RecordConfigProvider();
        recordConfigProvider.f146462n = videoTransPara;
        Boolean bool = Boolean.TRUE;
        recordConfigProvider.f146467s = bool;
        recordConfigProvider.f146469u = bool;
        recordConfigProvider.f146470v = Boolean.FALSE;
        recordConfigProvider.f146471w = i16;
        recordConfigProvider.F = i17;
        return recordConfigProvider;
    }

    public static RecordConfigProvider f(String str, String str2, VideoTransPara videoTransPara, int i16, int i17) {
        RecordConfigProvider recordConfigProvider = new RecordConfigProvider();
        recordConfigProvider.f146462n = videoTransPara;
        Boolean bool = Boolean.TRUE;
        recordConfigProvider.f146467s = bool;
        recordConfigProvider.f146469u = bool;
        recordConfigProvider.f146470v = Boolean.FALSE;
        recordConfigProvider.f146471w = i16;
        recordConfigProvider.B = w6.i(str, true);
        recordConfigProvider.C = str2;
        if (!TextUtils.isEmpty(str2)) {
            recordConfigProvider.C = w6.i(str2, true);
        }
        recordConfigProvider.F = i17;
        return recordConfigProvider;
    }

    public static RecordConfigProvider g(int i16) {
        RecordConfigProvider recordConfigProvider = new RecordConfigProvider();
        Boolean bool = Boolean.TRUE;
        recordConfigProvider.f146467s = bool;
        recordConfigProvider.f146469u = bool;
        recordConfigProvider.f146470v = Boolean.FALSE;
        recordConfigProvider.F = i16;
        return recordConfigProvider;
    }

    public void a(int i16, String str) {
        this.P.put(Integer.valueOf(i16), str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "RecordConfigProvider{remuxType=" + this.f146455d + ", useCPUCrop=" + this.f146456e + ", resolutionLimit=" + this.f146457f + ", recordType=" + this.f146458g + ", recordLevel=" + this.f146459h + ", useCameraApi2=" + this.f146460i + ", useImageStream=" + this.f146461m + ", videoParam=" + this.f146462n + ", uiParam=" + this.f146463o + ", outputType=" + this.f146465q + ", previewForceFullScreen=" + this.f146466r + ", enablePicture=" + this.f146467s + ", enableVideo=" + this.f146468t + ", forceForegroundMix=" + this.f146469u + ", enableAlbum=" + this.f146470v + ", maxRecordTimeMs=" + this.f146471w + ", saveSourceMedia=" + this.f146473y + ", savaToSysAlbumIfMediaEdited=" + this.f146474z + ", inputVideoPath='" + this.A + "', outputVideoPath='" + this.B + "', thumbPath='" + this.C + "', inputPhotoPath='" + this.D + "', outputPhotoPath='" + this.E + "', scene=" + this.F + ", images=" + this.G + ", videos=" + this.H + ", reportInfo=" + this.I + ", expiredTimeMsIfMixInBackground=" + this.f146454J + ", supportCaptureLandscape=" + this.K + ", forcePortrait=" + this.L + ", autoAdjustFoldingScreen=" + this.N + ", router=" + this.P + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f146455d);
        parcel.writeValue(this.f146456e);
        parcel.writeInt(this.f146457f);
        parcel.writeInt(this.f146458g);
        parcel.writeInt(this.f146459h);
        parcel.writeValue(this.f146460i);
        parcel.writeValue(this.f146461m);
        parcel.writeParcelable(this.f146462n, i16);
        parcel.writeParcelable(this.f146463o, i16);
        k1 k1Var = this.f146464p;
        parcel.writeInt(k1Var == null ? -1 : k1Var.ordinal());
        parcel.writeInt(this.f146465q);
        parcel.writeValue(this.f146466r);
        parcel.writeValue(this.f146467s);
        parcel.writeValue(this.f146468t);
        parcel.writeValue(this.f146469u);
        parcel.writeValue(this.f146470v);
        parcel.writeInt(this.f146471w);
        parcel.writeByte(this.f146473y ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f146474z ? (byte) 1 : (byte) 0);
        parcel.writeString(this.A);
        parcel.writeString(this.B);
        parcel.writeString(this.C);
        parcel.writeString(this.D);
        parcel.writeString(this.E);
        parcel.writeInt(this.F);
        parcel.writeStringList(this.G);
        parcel.writeStringList(this.H);
        parcel.writeParcelable(this.I, i16);
        parcel.writeLong(this.f146454J);
        parcel.writeByte(this.K ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.L ? (byte) 1 : (byte) 0);
        parcel.writeBundle(this.M);
        parcel.writeByte(this.N ? (byte) 1 : (byte) 0);
        parcel.writeSerializable(this.P);
        parcel.writeParcelable(this.Q, i16);
        parcel.writeInt(this.f146472x);
        parcel.writeString(this.R);
        parcel.writeByte(this.S ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.T ? 1 : 0);
        parcel.writeInt(this.U ? 1 : 0);
        parcel.writeInt(this.V ? 1 : 0);
        parcel.writeString(this.W);
    }

    public RecordConfigProvider(Parcel parcel) {
        this.f146455d = 1;
        Boolean bool = Boolean.FALSE;
        this.f146456e = bool;
        this.f146457f = 1080;
        this.f146458g = 2;
        this.f146459h = 1;
        this.f146460i = bool;
        this.f146461m = bool;
        ((HashMap) new UICustomParam((go.a) null).f61692h).put("plugin_filter", Boolean.TRUE);
        b bVar = new b();
        bVar.e(true);
        bVar.g(true);
        bVar.c(true);
        this.f146463o = bVar.f254736a;
        this.f146464p = k1.DEFAULT;
        this.f146465q = 1;
        this.f146466r = bool;
        Boolean bool2 = Boolean.TRUE;
        this.f146467s = bool2;
        this.f146468t = bool2;
        this.f146469u = bool2;
        this.f146470v = bool2;
        this.f146471w = 10000;
        this.f146472x = -1;
        this.f146473y = false;
        this.f146474z = true;
        this.f146454J = 259200000L;
        this.K = true;
        this.L = false;
        this.M = new Bundle();
        this.N = false;
        this.P = new HashMap();
        this.Q = new XEffectConfig();
        this.R = "";
        this.S = false;
        this.T = false;
        this.U = false;
        this.V = false;
        this.W = "";
        this.f146455d = parcel.readInt();
        this.f146456e = (Boolean) parcel.readValue(Boolean.class.getClassLoader());
        this.f146457f = parcel.readInt();
        this.f146458g = parcel.readInt();
        this.f146459h = parcel.readInt();
        this.f146460i = (Boolean) parcel.readValue(Boolean.class.getClassLoader());
        this.f146461m = (Boolean) parcel.readValue(Boolean.class.getClassLoader());
        this.f146462n = (VideoTransPara) parcel.readParcelable(VideoTransPara.class.getClassLoader());
        this.f146463o = (UICustomParam) parcel.readParcelable(UICustomParam.class.getClassLoader());
        int i16 = parcel.readInt();
        this.f146464p = i16 != -1 ? k1.values()[i16] : null;
        this.f146465q = parcel.readInt();
        this.f146466r = (Boolean) parcel.readValue(Boolean.class.getClassLoader());
        this.f146467s = (Boolean) parcel.readValue(Boolean.class.getClassLoader());
        this.f146468t = (Boolean) parcel.readValue(Boolean.class.getClassLoader());
        this.f146469u = (Boolean) parcel.readValue(Boolean.class.getClassLoader());
        this.f146470v = (Boolean) parcel.readValue(Boolean.class.getClassLoader());
        this.f146471w = parcel.readInt();
        this.f146473y = parcel.readByte() != 0;
        this.f146474z = parcel.readByte() != 0;
        this.A = parcel.readString();
        this.B = parcel.readString();
        this.C = parcel.readString();
        this.D = parcel.readString();
        this.E = parcel.readString();
        this.F = parcel.readInt();
        this.G = parcel.createStringArrayList();
        this.H = parcel.createStringArrayList();
        this.I = (VideoCaptureReportInfo) parcel.readParcelable(VideoCaptureReportInfo.class.getClassLoader());
        this.f146454J = parcel.readLong();
        this.K = parcel.readByte() != 0;
        this.L = parcel.readByte() != 0;
        this.M = parcel.readBundle();
        this.N = parcel.readByte() != 0;
        this.P = (HashMap) parcel.readSerializable();
        this.Q = (XEffectConfig) parcel.readParcelable(XEffectConfig.class.getClassLoader());
        this.f146472x = parcel.readInt();
        this.R = parcel.readString();
        this.S = parcel.readByte() != 0;
        this.T = parcel.readInt() == 1;
        this.U = parcel.readInt() == 1;
        this.V = parcel.readInt() == 1;
        this.W = parcel.readString();
    }
}

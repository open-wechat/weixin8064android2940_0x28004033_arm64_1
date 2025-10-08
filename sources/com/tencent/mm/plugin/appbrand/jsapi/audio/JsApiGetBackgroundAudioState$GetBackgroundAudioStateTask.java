package com.tencent.mm.plugin.appbrand.jsapi.audio;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
class JsApiGetBackgroundAudioState$GetBackgroundAudioStateTask extends MainProcessTask {
    public static final Parcelable.Creator<JsApiGetBackgroundAudioState$GetBackgroundAudioStateTask> CREATOR = new d0();

    /* renamed from: h, reason: collision with root package name */
    public double f74526h;

    /* renamed from: i, reason: collision with root package name */
    public int f74527i;

    /* renamed from: m, reason: collision with root package name */
    public double f74528m;

    /* renamed from: n, reason: collision with root package name */
    public String f74529n;

    /* renamed from: o, reason: collision with root package name */
    public String f74530o;

    /* renamed from: p, reason: collision with root package name */
    public String f74531p;

    /* renamed from: q, reason: collision with root package name */
    public String f74532q;

    /* renamed from: r, reason: collision with root package name */
    public String f74533r;

    /* renamed from: s, reason: collision with root package name */
    public String f74534s;

    /* renamed from: t, reason: collision with root package name */
    public String f74535t;

    /* renamed from: u, reason: collision with root package name */
    public int f74536u;

    /* renamed from: v, reason: collision with root package name */
    public String f74537v;

    /* renamed from: w, reason: collision with root package name */
    public double f74538w;

    /* renamed from: z, reason: collision with root package name */
    public String f74541z;

    /* renamed from: f, reason: collision with root package name */
    public String f74524f = "";

    /* renamed from: g, reason: collision with root package name */
    public double f74525g = 0.0d;

    /* renamed from: x, reason: collision with root package name */
    public String f74539x = null;

    /* renamed from: y, reason: collision with root package name */
    public boolean f74540y = false;

    public JsApiGetBackgroundAudioState$GetBackgroundAudioStateTask() {
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f74524f = parcel.readString();
        this.f74525g = parcel.readDouble();
        this.f74526h = parcel.readDouble();
        this.f74527i = parcel.readInt();
        this.f74528m = parcel.readDouble();
        this.f74529n = parcel.readString();
        this.f74530o = parcel.readString();
        this.f74531p = parcel.readString();
        this.f74532q = parcel.readString();
        this.f74533r = parcel.readString();
        this.f74534s = parcel.readString();
        this.f74535t = parcel.readString();
        this.f74537v = parcel.readString();
        this.f74536u = parcel.readInt();
        this.f74538w = parcel.readDouble();
        this.f74539x = parcel.readString();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        int i16;
        int i17;
        String str = com.tencent.mm.plugin.appbrand.media.music.f.f80824a.f80825a;
        if (!x8.K0(str) && !str.equals(this.f74524f)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetBackgroundAudioState", "appid not match cannot get background audio state, preAppId:%s, appId:%s", str, this.f74524f);
            this.f74540y = true;
            this.f74541z = "appid not match cannot get background audio state";
            c();
            return;
        }
        iv0.r rVarB = iv0.m.b();
        if (rVarB != null) {
            iv0.o oVarA = iv0.m.a();
            if (oVarA != null) {
                i16 = oVarA.f272599a;
                i17 = oVarA.f272600b;
            } else {
                i16 = -1;
                i17 = -1;
            }
            if (oVarA == null || i16 < 0 || i17 < 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiGetBackgroundAudioState", "return parameter is invalid, duration_t:%d, position:%d", Integer.valueOf(i16), Integer.valueOf(i17));
                this.f74540y = true;
                this.f74541z = "return parameter is invalid";
                c();
                return;
            }
            double d16 = i16 / 1000.0d;
            this.f74525g = d16;
            this.f74526h = i17 / 1000.0d;
            int i18 = oVarA.f272601c;
            this.f74528m = d16 > 0.0d ? (oVarA.f272602d * d16) / 100.0d : 0.0d;
            this.f74527i = i18 == 1 ? 0 : 1;
            this.f74529n = rVarB.f272614n;
            this.f74530o = rVarB.f272610g;
            this.f74531p = rVarB.f272612i;
            this.f74532q = rVarB.f272611h;
            this.f74533r = rVarB.f272613m;
            this.f74534s = rVarB.f272616p;
            this.f74535t = rVarB.F;
            this.f74536u = rVarB.D;
            this.f74537v = rVarB.f272617q;
            this.f74538w = rVarB.K;
            this.f74539x = rVarB.R;
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiGetBackgroundAudioState", "currentWrapper is null", null);
            this.f74540y = true;
            this.f74541z = "currentWrapper is null";
        }
        c();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f74524f);
        parcel.writeDouble(this.f74525g);
        parcel.writeDouble(this.f74526h);
        parcel.writeInt(this.f74527i);
        parcel.writeDouble(this.f74528m);
        parcel.writeString(this.f74529n);
        parcel.writeString(this.f74530o);
        parcel.writeString(this.f74531p);
        parcel.writeString(this.f74532q);
        parcel.writeString(this.f74533r);
        parcel.writeString(this.f74534s);
        parcel.writeString(this.f74535t);
        parcel.writeString(this.f74537v);
        parcel.writeInt(this.f74536u);
        parcel.writeDouble(this.f74538w);
        parcel.writeString(this.f74539x);
    }

    public JsApiGetBackgroundAudioState$GetBackgroundAudioStateTask(Parcel parcel) {
        q(parcel);
    }
}

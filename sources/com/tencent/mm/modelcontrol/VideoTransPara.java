package com.tencent.mm.modelcontrol;

import android.os.Parcel;
import android.os.Parcelable;
import mu0.w;

/* loaded from: classes10.dex */
public class VideoTransPara implements Parcelable, Cloneable {
    public static final Parcelable.Creator<VideoTransPara> CREATOR = new w();
    public int A;
    public int B;
    public int C;
    public int D;
    public int E;
    public int F;
    public int G;
    public boolean H;
    public int I;

    /* renamed from: J */
    public int f66752J;
    public int K;
    public boolean L;
    public float M;
    public int N;
    public int P;
    public int Q;

    /* renamed from: d */
    public int f66753d;

    /* renamed from: e */
    public int f66754e;

    /* renamed from: f */
    public int f66755f;

    /* renamed from: g */
    public int f66756g;

    /* renamed from: h */
    public int f66757h;

    /* renamed from: i */
    public int f66758i;

    /* renamed from: m */
    public int f66759m;

    /* renamed from: n */
    public int f66760n;

    /* renamed from: o */
    public int f66761o;

    /* renamed from: p */
    public int f66762p;

    /* renamed from: q */
    public int f66763q;

    /* renamed from: r */
    public int f66764r;

    /* renamed from: s */
    public boolean f66765s;

    /* renamed from: t */
    public int f66766t;

    /* renamed from: u */
    public int f66767u;

    /* renamed from: v */
    public int f66768v;

    /* renamed from: w */
    public float f66769w;

    /* renamed from: x */
    public float f66770x;

    /* renamed from: y */
    public int f66771y;

    /* renamed from: z */
    public int f66772z;

    public VideoTransPara() {
        this.f66762p = 1;
        this.f66766t = 0;
        this.H = false;
        this.f66752J = 0;
        this.K = 0;
        this.L = false;
    }

    public Object clone() {
        return super.clone();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "[isDefault " + this.f66765s + " width " + this.f66753d + " height " + this.f66754e + " fps " + this.f66755f + " video bitrate " + this.f66756g + " iFrame " + this.f66759m + " audio bitrate " + this.f66760n + " audioSampleRate " + this.f66761o + "audioChannelCount " + this.f66762p + " duration " + this.f66757h + " profile index " + this.f66763q + " preset index " + this.f66764r + " thumbSize " + this.f66766t + " abaSwitch " + this.f66767u + " qpSwitch " + this.f66768v + " swHevcRatio " + this.f66769w + " hwHevcRatio " + this.f66770x + " ceilingVideoBR " + this.f66771y + " flooringVideoBR " + this.f66772z + " isEnableHEVCEncode " + this.A + " isEnable1080p " + this.B + " maxVideoSize " + this.C + " minQP " + this.D + " maxQP " + this.E + " takePhotosVideoBR " + this.F + " remuxScene " + this.G + " enableHdrTransCode " + this.H + " hdrType " + this.I + " hwEnableHevc " + this.f66752J + " swEnableHevc " + this.K + " crf " + this.M + " vbvBufferSize " + this.N + " vcodec2Preset " + this.P + " roiSwitch " + this.Q + "]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f66753d);
        parcel.writeInt(this.f66754e);
        parcel.writeInt(this.f66755f);
        parcel.writeInt(this.f66756g);
        parcel.writeInt(this.f66757h);
        parcel.writeInt(this.f66759m);
        parcel.writeInt(this.f66760n);
        parcel.writeInt(this.f66761o);
        parcel.writeInt(this.f66763q);
        parcel.writeInt(this.f66764r);
        parcel.writeInt(this.f66765s ? 1 : 0);
        parcel.writeInt(this.f66766t);
        parcel.writeInt(this.f66767u);
        parcel.writeInt(this.f66768v);
        parcel.writeFloat(this.f66769w);
        parcel.writeFloat(this.f66770x);
        parcel.writeInt(this.f66771y);
        parcel.writeInt(this.f66772z);
        parcel.writeInt(this.A);
        parcel.writeInt(this.B);
        parcel.writeInt(this.C);
        parcel.writeInt(this.D);
        parcel.writeInt(this.E);
        parcel.writeInt(this.F);
        parcel.writeInt(this.G);
        parcel.writeInt(this.H ? 1 : 0);
        parcel.writeInt(this.I);
        parcel.writeInt(this.f66762p);
        parcel.writeInt(this.f66752J);
        parcel.writeInt(this.K);
        parcel.writeInt(this.f66758i);
        parcel.writeFloat(this.M);
        parcel.writeInt(this.N);
        parcel.writeInt(this.P);
        parcel.writeInt(this.Q);
    }

    public VideoTransPara(VideoTransPara videoTransPara) {
        this.f66762p = 1;
        this.f66766t = 0;
        this.H = false;
        this.f66752J = 0;
        this.K = 0;
        this.L = false;
        this.f66753d = videoTransPara.f66753d;
        this.f66754e = videoTransPara.f66754e;
        this.f66755f = videoTransPara.f66755f;
        this.f66756g = videoTransPara.f66756g;
        this.f66757h = videoTransPara.f66757h;
        this.f66759m = videoTransPara.f66759m;
        this.f66760n = videoTransPara.f66760n;
        this.f66761o = videoTransPara.f66761o;
        this.f66763q = videoTransPara.f66763q;
        this.f66764r = videoTransPara.f66764r;
        this.f66765s = videoTransPara.f66765s;
        this.f66766t = videoTransPara.f66766t;
        this.f66767u = videoTransPara.f66767u;
        this.f66768v = videoTransPara.f66768v;
        this.f66769w = videoTransPara.f66769w;
        this.f66770x = videoTransPara.f66770x;
        this.f66771y = videoTransPara.f66771y;
        this.f66772z = videoTransPara.f66772z;
        this.A = videoTransPara.A;
        this.B = videoTransPara.B;
        this.C = videoTransPara.C;
        this.D = videoTransPara.D;
        this.E = videoTransPara.E;
        this.F = videoTransPara.F;
        this.G = videoTransPara.G;
        this.H = videoTransPara.H;
        this.I = videoTransPara.I;
        this.f66762p = videoTransPara.f66762p;
        this.f66752J = videoTransPara.f66752J;
        this.K = videoTransPara.K;
        this.f66758i = videoTransPara.f66758i;
        this.M = videoTransPara.M;
        this.N = videoTransPara.N;
        this.P = videoTransPara.P;
        this.Q = videoTransPara.Q;
    }

    public VideoTransPara(Parcel parcel) {
        this.f66762p = 1;
        this.f66766t = 0;
        this.H = false;
        this.f66752J = 0;
        this.K = 0;
        this.L = false;
        this.f66753d = parcel.readInt();
        this.f66754e = parcel.readInt();
        this.f66755f = parcel.readInt();
        this.f66756g = parcel.readInt();
        this.f66757h = parcel.readInt();
        this.f66759m = parcel.readInt();
        this.f66760n = parcel.readInt();
        this.f66761o = parcel.readInt();
        this.f66763q = parcel.readInt();
        this.f66764r = parcel.readInt();
        this.f66765s = parcel.readInt() > 0;
        this.f66766t = parcel.readInt();
        this.f66767u = parcel.readInt();
        this.f66768v = parcel.readInt();
        this.f66769w = parcel.readFloat();
        this.f66770x = parcel.readFloat();
        this.f66771y = parcel.readInt();
        this.f66772z = parcel.readInt();
        this.A = parcel.readInt();
        this.B = parcel.readInt();
        this.C = parcel.readInt();
        this.D = parcel.readInt();
        this.E = parcel.readInt();
        this.F = parcel.readInt();
        this.G = parcel.readInt();
        this.H = parcel.readInt() > 0;
        this.I = parcel.readInt();
        this.f66762p = parcel.readInt();
        this.f66752J = parcel.readInt();
        this.K = parcel.readInt();
        this.f66758i = parcel.readInt();
        this.M = parcel.readFloat();
        this.N = parcel.readInt();
        this.P = parcel.readInt();
        this.Q = parcel.readInt();
    }
}

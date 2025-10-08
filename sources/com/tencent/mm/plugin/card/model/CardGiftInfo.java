package com.tencent.mm.plugin.card.model;

import android.os.Parcel;
import android.os.Parcelable;
import gm1.c;
import java.util.LinkedList;

/* loaded from: classes13.dex */
public class CardGiftInfo implements Parcelable {
    public static final Parcelable.Creator<CardGiftInfo> CREATOR = new c();
    public String A;
    public String B;
    public int C;
    public String D;
    public String E;
    public String F;
    public String G;
    public String H;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public String f89276J;
    public String K;
    public String L;
    public final LinkedList M;
    public final LinkedList N;
    public String P;
    public int Q;
    public String R;
    public String S;
    public String T;
    public String U;
    public String V;
    public String W;
    public int X;
    public String Y;
    public String Z;

    /* renamed from: d, reason: collision with root package name */
    public String f89277d;

    /* renamed from: e, reason: collision with root package name */
    public String f89278e;

    /* renamed from: f, reason: collision with root package name */
    public String f89279f;

    /* renamed from: g, reason: collision with root package name */
    public String f89280g;

    /* renamed from: h, reason: collision with root package name */
    public String f89281h;

    /* renamed from: i, reason: collision with root package name */
    public String f89282i;

    /* renamed from: m, reason: collision with root package name */
    public String f89283m;

    /* renamed from: n, reason: collision with root package name */
    public String f89284n;

    /* renamed from: o, reason: collision with root package name */
    public String f89285o;

    /* renamed from: p, reason: collision with root package name */
    public String f89286p;

    /* renamed from: p0, reason: collision with root package name */
    public String f89287p0;

    /* renamed from: q, reason: collision with root package name */
    public String f89288q;

    /* renamed from: r, reason: collision with root package name */
    public String f89289r;

    /* renamed from: s, reason: collision with root package name */
    public String f89290s;

    /* renamed from: t, reason: collision with root package name */
    public String f89291t;

    /* renamed from: u, reason: collision with root package name */
    public String f89292u;

    /* renamed from: v, reason: collision with root package name */
    public String f89293v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f89294w;

    /* renamed from: x, reason: collision with root package name */
    public int f89295x;

    /* renamed from: x0, reason: collision with root package name */
    public String f89296x0;

    /* renamed from: y, reason: collision with root package name */
    public int f89297y;

    /* renamed from: z, reason: collision with root package name */
    public int f89298z;

    /* loaded from: classes10.dex */
    public static class AcceptedCardItem implements Parcelable {
        public static final Parcelable.Creator<AcceptedCardItem> CREATOR = new a();

        /* renamed from: d, reason: collision with root package name */
        public String f89299d;

        /* renamed from: e, reason: collision with root package name */
        public String f89300e;

        public AcceptedCardItem(Parcel parcel, c cVar) {
            this.f89299d = parcel.readString();
            this.f89300e = parcel.readString();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeString(this.f89299d);
            parcel.writeString(this.f89300e);
        }
    }

    public static class AccepterItem implements Parcelable {
        public static final Parcelable.Creator<AccepterItem> CREATOR = new b();

        /* renamed from: d, reason: collision with root package name */
        public String f89301d;

        /* renamed from: e, reason: collision with root package name */
        public String f89302e;

        /* renamed from: f, reason: collision with root package name */
        public String f89303f;

        /* renamed from: g, reason: collision with root package name */
        public String f89304g;

        public AccepterItem(Parcel parcel, c cVar) {
            this.f89301d = parcel.readString();
            this.f89302e = parcel.readString();
            this.f89303f = parcel.readString();
            this.f89304g = parcel.readString();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeString(this.f89301d);
            parcel.writeString(this.f89302e);
            parcel.writeString(this.f89303f);
            parcel.writeString(this.f89304g);
        }
    }

    public CardGiftInfo() {
        this.M = new LinkedList();
        this.N = new LinkedList();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "CardGiftInfo{toUserName='" + this.f89277d + "', fromUserName='" + this.f89278e + "', fromUserImgUrl='" + this.f89279f + "', fromUserContent='" + this.f89280g + "', fromUserContentPicUrl='" + this.f89281h + "', fromUserContentVideoUrl='" + this.f89282i + "', fromUserContentThumbPicUrl='" + this.f89283m + "', picAESKey='" + this.f89284n + "', videoAESKey='" + this.f89285o + "', thumbVideoAESKey='" + this.f89286p + "', cardBackgroundPicUrl='" + this.f89288q + "', cardLogoLUrl='" + this.f89289r + "', cardTitle='" + this.f89290s + "', cardPrice='" + this.f89291t + "', footerWording='" + this.f89292u + "', color='" + this.f89293v + "', needJump=" + this.f89294w + ", picDataLength=" + this.f89295x + ", videoDataLength=" + this.f89297y + ", thumbDataLength=" + this.f89298z + ", descTitle='" + this.A + "', descIconUrl='" + this.B + "', descLayoutMode=" + this.C + ", giftingMediaTitle='" + this.D + "', descriptionTitleColor='" + this.E + "', cardTitleColor='" + this.F + "', cardPriceTitleColor='" + this.G + "', userCardId='" + this.H + "', operationTitle='" + this.I + "', operationUrl='" + this.f89276J + "', cardTpId='" + this.K + "', cardCode='" + this.L + "', accepted_card_list_size='" + this.M.size() + "', accepter_list_size='" + this.N.size() + "', accepter_list_title='" + this.P + "', out_of_card='" + this.Q + "', operation_wxa_username='" + this.R + "', operation_wxa_path='" + this.S + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f89277d);
        parcel.writeString(this.f89278e);
        parcel.writeString(this.f89279f);
        parcel.writeString(this.f89280g);
        parcel.writeString(this.f89281h);
        parcel.writeString(this.f89282i);
        parcel.writeString(this.f89283m);
        parcel.writeString(this.f89284n);
        parcel.writeString(this.f89285o);
        parcel.writeString(this.f89286p);
        parcel.writeString(this.f89288q);
        parcel.writeString(this.f89289r);
        parcel.writeString(this.f89290s);
        parcel.writeString(this.f89291t);
        parcel.writeString(this.f89292u);
        parcel.writeString(this.f89293v);
        parcel.writeByte(this.f89294w ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f89295x);
        parcel.writeInt(this.f89297y);
        parcel.writeInt(this.f89298z);
        parcel.writeString(this.A);
        parcel.writeString(this.B);
        parcel.writeInt(this.C);
        parcel.writeString(this.D);
        parcel.writeString(this.E);
        parcel.writeString(this.F);
        parcel.writeString(this.G);
        parcel.writeString(this.H);
        parcel.writeString(this.I);
        parcel.writeString(this.f89276J);
        parcel.writeString(this.K);
        parcel.writeString(this.L);
        parcel.writeTypedList(this.M);
        parcel.writeTypedList(this.N);
        parcel.writeString(this.P);
        parcel.writeInt(this.Q);
        parcel.writeString(this.R);
        parcel.writeString(this.S);
        parcel.writeString(this.S);
        parcel.writeString(this.T);
        parcel.writeString(this.U);
        parcel.writeString(this.V);
        parcel.writeString(this.W);
        parcel.writeInt(this.X);
        parcel.writeString(this.Y);
        parcel.writeString(this.Z);
        parcel.writeString(this.f89287p0);
        parcel.writeString(this.f89296x0);
    }

    public CardGiftInfo(Parcel parcel) {
        LinkedList linkedList = new LinkedList();
        this.M = linkedList;
        LinkedList linkedList2 = new LinkedList();
        this.N = linkedList2;
        this.f89277d = parcel.readString();
        this.f89278e = parcel.readString();
        this.f89279f = parcel.readString();
        this.f89280g = parcel.readString();
        this.f89281h = parcel.readString();
        this.f89282i = parcel.readString();
        this.f89283m = parcel.readString();
        this.f89284n = parcel.readString();
        this.f89285o = parcel.readString();
        this.f89286p = parcel.readString();
        this.f89288q = parcel.readString();
        this.f89289r = parcel.readString();
        this.f89290s = parcel.readString();
        this.f89291t = parcel.readString();
        this.f89292u = parcel.readString();
        this.f89293v = parcel.readString();
        this.f89294w = parcel.readByte() != 0;
        this.f89295x = parcel.readInt();
        this.f89297y = parcel.readInt();
        this.f89298z = parcel.readInt();
        this.A = parcel.readString();
        this.B = parcel.readString();
        this.C = parcel.readInt();
        this.D = parcel.readString();
        this.E = parcel.readString();
        this.F = parcel.readString();
        this.G = parcel.readString();
        this.H = parcel.readString();
        this.I = parcel.readString();
        this.f89276J = parcel.readString();
        this.K = parcel.readString();
        this.L = parcel.readString();
        parcel.readTypedList(linkedList, AcceptedCardItem.CREATOR);
        parcel.readTypedList(linkedList2, AccepterItem.CREATOR);
        this.P = parcel.readString();
        this.Q = parcel.readInt();
        this.R = parcel.readString();
        this.S = parcel.readString();
        this.S = parcel.readString();
        this.T = parcel.readString();
        this.U = parcel.readString();
        this.V = parcel.readString();
        this.W = parcel.readString();
        this.X = parcel.readInt();
        this.Y = parcel.readString();
        this.Z = parcel.readString();
        this.f89287p0 = parcel.readString();
        this.f89296x0 = parcel.readString();
    }
}

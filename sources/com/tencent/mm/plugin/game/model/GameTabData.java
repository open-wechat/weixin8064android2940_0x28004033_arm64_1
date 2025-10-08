package com.tencent.mm.plugin.game.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public class GameTabData implements Parcelable {
    public static final Parcelable.Creator<GameTabData> CREATOR = new e2();

    /* renamed from: d, reason: collision with root package name */
    public LinkedHashMap f131722d;

    /* renamed from: e, reason: collision with root package name */
    public StatusBar f131723e;

    public static class TabItem implements Parcelable {
        public static final Parcelable.Creator<TabItem> CREATOR = new g2();

        /* renamed from: d, reason: collision with root package name */
        public String f131726d;

        /* renamed from: e, reason: collision with root package name */
        public String f131727e;

        /* renamed from: f, reason: collision with root package name */
        public String f131728f;

        /* renamed from: g, reason: collision with root package name */
        public boolean f131729g;

        /* renamed from: h, reason: collision with root package name */
        public boolean f131730h;

        /* renamed from: i, reason: collision with root package name */
        public int f131731i;

        /* renamed from: m, reason: collision with root package name */
        public int f131732m;

        /* renamed from: n, reason: collision with root package name */
        public String f131733n;

        /* renamed from: o, reason: collision with root package name */
        public String f131734o;

        /* renamed from: p, reason: collision with root package name */
        public String f131735p;

        /* renamed from: q, reason: collision with root package name */
        public boolean f131736q;

        /* renamed from: r, reason: collision with root package name */
        public int f131737r;

        /* renamed from: s, reason: collision with root package name */
        public int f131738s;

        /* renamed from: t, reason: collision with root package name */
        public String f131739t;

        public TabItem(Parcel parcel) {
            this.f131726d = parcel.readString();
            this.f131727e = parcel.readString();
            this.f131728f = parcel.readString();
            this.f131729g = parcel.readByte() != 0;
            this.f131730h = parcel.readByte() != 0;
            this.f131731i = parcel.readInt();
            this.f131732m = parcel.readInt();
            this.f131733n = parcel.readString();
            this.f131734o = parcel.readString();
            this.f131735p = parcel.readString();
            this.f131736q = parcel.readByte() != 0;
            this.f131737r = parcel.readInt();
            this.f131738s = parcel.readInt();
            this.f131739t = parcel.readString();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeString(this.f131726d);
            parcel.writeString(this.f131727e);
            parcel.writeString(this.f131728f);
            parcel.writeByte(this.f131729g ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f131730h ? (byte) 1 : (byte) 0);
            parcel.writeInt(this.f131731i);
            parcel.writeInt(this.f131732m);
            parcel.writeString(this.f131733n);
            parcel.writeString(this.f131734o);
            parcel.writeString(this.f131735p);
            parcel.writeByte(this.f131736q ? (byte) 1 : (byte) 0);
            parcel.writeInt(this.f131737r);
            parcel.writeInt(this.f131738s);
            parcel.writeString(this.f131739t);
        }
    }

    public GameTabData() {
        this.f131722d = new LinkedHashMap();
        this.f131723e = new StatusBar();
    }

    public List a() {
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = this.f131722d;
        if (linkedHashMap != null) {
            arrayList.addAll(linkedHashMap.values());
        }
        return arrayList;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f131722d.size());
        Iterator it = this.f131722d.entrySet().iterator();
        while (it.hasNext()) {
            parcel.writeParcelable((Parcelable) ((Map.Entry) it.next()).getValue(), i16);
        }
        parcel.writeParcelable(this.f131723e, i16);
    }

    public static class StatusBar implements Parcelable {
        public static final Parcelable.Creator<StatusBar> CREATOR = new f2();

        /* renamed from: d, reason: collision with root package name */
        public String f131724d;

        /* renamed from: e, reason: collision with root package name */
        public int f131725e;

        public StatusBar() {
            this.f131724d = null;
            this.f131725e = 0;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeString(this.f131724d);
            parcel.writeInt(this.f131725e);
        }

        public StatusBar(Parcel parcel) {
            this.f131724d = null;
            this.f131725e = 0;
            this.f131724d = parcel.readString();
            this.f131725e = parcel.readInt();
        }
    }

    public GameTabData(Parcel parcel, e2 e2Var) {
        int i16 = parcel.readInt();
        if (this.f131722d == null) {
            this.f131722d = new LinkedHashMap();
        }
        for (int i17 = 0; i17 < i16; i17++) {
            TabItem tabItem = (TabItem) parcel.readParcelable(TabItem.class.getClassLoader());
            if (tabItem != null) {
                this.f131722d.put(tabItem.f131726d, tabItem);
            }
        }
        this.f131723e = (StatusBar) parcel.readParcelable(StatusBar.class.getClassLoader());
    }
}

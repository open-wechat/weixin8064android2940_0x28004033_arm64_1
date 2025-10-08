package com.tencent.mm.plugin.msgquote.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.x8;
import l73.n;
import wn4.e;

/* loaded from: classes7.dex */
public class MsgQuoteItem implements Parcelable {
    public static final Parcelable.Creator<MsgQuoteItem> CREATOR = new n();

    /* renamed from: d, reason: collision with root package name */
    public int f140681d;

    /* renamed from: e, reason: collision with root package name */
    public long f140682e;

    /* renamed from: f, reason: collision with root package name */
    public String f140683f;

    /* renamed from: g, reason: collision with root package name */
    public String f140684g;

    /* renamed from: h, reason: collision with root package name */
    public String f140685h;

    /* renamed from: i, reason: collision with root package name */
    public String f140686i;

    /* renamed from: m, reason: collision with root package name */
    public String f140687m;

    /* renamed from: n, reason: collision with root package name */
    public String f140688n;

    /* renamed from: o, reason: collision with root package name */
    public int f140689o;

    /* renamed from: p, reason: collision with root package name */
    public String f140690p;

    /* renamed from: q, reason: collision with root package name */
    public long f140691q;

    /* renamed from: r, reason: collision with root package name */
    public e f140692r;

    public MsgQuoteItem(Parcel parcel) {
        this.f140681d = parcel.readInt();
        this.f140682e = parcel.readLong();
        this.f140683f = parcel.readString();
        this.f140684g = parcel.readString();
        this.f140685h = parcel.readString();
        this.f140686i = parcel.readString();
        this.f140687m = parcel.readString();
        this.f140688n = parcel.readString();
        this.f140689o = parcel.readInt();
        this.f140690p = parcel.readString();
        this.f140691q = parcel.readLong();
        String string = parcel.readString();
        if (x8.K0(string)) {
            return;
        }
        e eVar = new e();
        this.f140692r = eVar;
        eVar.fromXml(string);
    }

    public boolean a(MsgQuoteItem msgQuoteItem) {
        e eVar;
        if (msgQuoteItem == null) {
            return false;
        }
        if (this == msgQuoteItem) {
            return true;
        }
        if (this.f140682e != msgQuoteItem.f140682e || this.f140681d != msgQuoteItem.f140681d || this.f140689o != msgQuoteItem.f140689o || this.f140691q != msgQuoteItem.f140691q || !TextUtils.equals(this.f140683f, msgQuoteItem.f140683f) || !TextUtils.equals(this.f140684g, msgQuoteItem.f140684g) || !TextUtils.equals(this.f140685h, msgQuoteItem.f140685h) || !TextUtils.equals(this.f140686i, msgQuoteItem.f140686i) || !TextUtils.equals(this.f140687m, msgQuoteItem.f140687m) || !TextUtils.equals(this.f140688n, msgQuoteItem.f140688n) || !TextUtils.equals(this.f140690p, msgQuoteItem.f140690p)) {
            return false;
        }
        e eVar2 = this.f140692r;
        return ((eVar2 != null || msgQuoteItem.f140692r != null) ? (eVar2 == null || (eVar = msgQuoteItem.f140692r) == null) ? Boolean.FALSE : Boolean.valueOf(eVar2.compareContent(eVar)) : Boolean.TRUE).booleanValue();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        if (this.f140692r == null) {
            return "MsgQuoteItem{type=" + this.f140681d + ", svrid=" + this.f140682e + ", fromusr='" + this.f140683f + "', chatuser='" + this.f140684g + "', displayname='" + this.f140685h + "', msgsource='" + this.f140686i + "', content='" + this.f140687m + "', msgSource='" + this.f140688n + "', referfromscene='" + this.f140689o + "', strid='" + this.f140690p + "', createTime=" + this.f140691q + '}';
        }
        return "MsgQuoteItem{type=" + this.f140681d + ", svrid=" + this.f140682e + ", fromusr='" + this.f140683f + "', chatuser='" + this.f140684g + "', displayname='" + this.f140685h + "', msgsource='" + this.f140686i + "', content='" + this.f140687m + "', msgSource='" + this.f140688n + "', referfromscene='" + this.f140689o + "', strid='" + this.f140690p + "', createTime=" + this.f140691q + ", partialQuoteText= " + this.f140692r.toString() + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f140681d);
        parcel.writeLong(this.f140682e);
        parcel.writeString(this.f140683f);
        parcel.writeString(this.f140684g);
        parcel.writeString(this.f140685h);
        parcel.writeString(this.f140686i);
        parcel.writeString(this.f140687m);
        parcel.writeString(this.f140688n);
        parcel.writeInt(this.f140689o);
        parcel.writeString(this.f140690p);
        parcel.writeLong(this.f140691q);
        e eVar = this.f140692r;
        if (eVar != null) {
            parcel.writeString(eVar.toXml(false));
        } else {
            parcel.writeString(null);
        }
    }
}

package com.tencent.mm.plugin.luckymoney.model;

import android.os.Parcel;
import android.os.Parcelable;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class LuckyMoneyEmojiSwitch implements Parcelable {
    public static final Parcelable.Creator<LuckyMoneyEmojiSwitch> CREATOR = new a1();

    /* renamed from: d */
    public int f136489d;

    /* renamed from: e */
    public int f136490e;

    /* renamed from: f */
    public int f136491f;

    /* renamed from: g */
    public int f136492g;

    public LuckyMoneyEmojiSwitch() {
        this.f136489d = 0;
        this.f136490e = 0;
        this.f136491f = 0;
        this.f136492g = 0;
    }

    public static LuckyMoneyEmojiSwitch a(JSONObject jSONObject) {
        LuckyMoneyEmojiSwitch luckyMoneyEmojiSwitch = new LuckyMoneyEmojiSwitch();
        luckyMoneyEmojiSwitch.f136489d = jSONObject.optInt("showOpenNormalExpression", 0);
        luckyMoneyEmojiSwitch.f136490e = jSONObject.optInt("showDetailNormalExpression", 0);
        luckyMoneyEmojiSwitch.f136491f = jSONObject.optInt("enableAnswerByExpression", 0);
        luckyMoneyEmojiSwitch.f136492g = jSONObject.optInt("enableAnswerBySelfie", 0);
        return luckyMoneyEmojiSwitch;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "LuckyMoneyEmojiSwitch{showOpenNormalExpression=" + this.f136489d + ", showDetailNormalExpression=" + this.f136490e + ", enalbeAnswerByExpression=" + this.f136491f + ", enableAnswerBySelfie=" + this.f136492g + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f136489d);
        parcel.writeInt(this.f136490e);
        parcel.writeInt(this.f136491f);
        parcel.writeInt(this.f136492g);
    }

    public LuckyMoneyEmojiSwitch(Parcel parcel) {
        this.f136489d = 0;
        this.f136490e = 0;
        this.f136491f = 0;
        this.f136492g = 0;
        this.f136489d = parcel.readInt();
        this.f136490e = parcel.readInt();
        this.f136491f = parcel.readInt();
        this.f136492g = parcel.readInt();
    }
}

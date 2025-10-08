package com.tencent.mm.plugin.order.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ud3.i;

/* loaded from: classes10.dex */
public class MallTransactionObject implements Parcelable {
    public static final Parcelable.Creator<MallTransactionObject> CREATOR = new i();
    public String A;
    public String B;
    public String C;
    public String D;
    public String E;
    public String F;
    public String G;
    public String H;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public double f143978J;
    public String K;
    public String L;
    public String M;
    public String N;
    public String P;
    public int Q;
    public int R;
    public double S;
    public String T;
    public int U;
    public String V;
    public int W;
    public int X;
    public int Y;
    public String Z;

    /* renamed from: d, reason: collision with root package name */
    public int f143979d;

    /* renamed from: e, reason: collision with root package name */
    public int f143980e;

    /* renamed from: f, reason: collision with root package name */
    public int f143981f;

    /* renamed from: g, reason: collision with root package name */
    public String f143982g;

    /* renamed from: h, reason: collision with root package name */
    public String f143983h;

    /* renamed from: i, reason: collision with root package name */
    public String f143984i;

    /* renamed from: l1, reason: collision with root package name */
    public String f143985l1;

    /* renamed from: m, reason: collision with root package name */
    public String f143986m;

    /* renamed from: n, reason: collision with root package name */
    public String f143987n;

    /* renamed from: o, reason: collision with root package name */
    public String f143988o;

    /* renamed from: p, reason: collision with root package name */
    public final String f143989p;

    /* renamed from: p0, reason: collision with root package name */
    public String f143990p0;

    /* renamed from: p1, reason: collision with root package name */
    public String f143991p1;

    /* renamed from: q, reason: collision with root package name */
    public double f143992q;

    /* renamed from: q1, reason: collision with root package name */
    public double f143993q1;

    /* renamed from: r, reason: collision with root package name */
    public String f143994r;

    /* renamed from: r1, reason: collision with root package name */
    public String f143995r1;

    /* renamed from: s, reason: collision with root package name */
    public String f143996s;

    /* renamed from: s1, reason: collision with root package name */
    public List f143997s1;

    /* renamed from: t, reason: collision with root package name */
    public String f143998t;

    /* renamed from: t1, reason: collision with root package name */
    public int f143999t1;

    /* renamed from: u, reason: collision with root package name */
    public String f144000u;

    /* renamed from: v, reason: collision with root package name */
    public int f144001v;

    /* renamed from: w, reason: collision with root package name */
    public int f144002w;

    /* renamed from: x, reason: collision with root package name */
    public String f144003x;

    /* renamed from: x0, reason: collision with root package name */
    public String f144004x0;

    /* renamed from: y, reason: collision with root package name */
    public String f144005y;

    /* renamed from: y0, reason: collision with root package name */
    public String f144006y0;

    /* renamed from: z, reason: collision with root package name */
    public String f144007z;

    public MallTransactionObject() {
        this.f143992q = 0.0d;
        this.f143997s1 = new LinkedList();
        this.f143999t1 = -1;
    }

    public static MallTransactionObject a(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return null;
        }
        MallTransactionObject mallTransactionObject = new MallTransactionObject();
        jSONObject.optInt("rec_type", 1);
        mallTransactionObject.f143979d = jSONObject.optInt("sub_pay_type", 0);
        mallTransactionObject.f143980e = jSONObject.optInt("pay_scene");
        mallTransactionObject.f143981f = jSONObject.optInt("user_type");
        mallTransactionObject.f143982g = jSONObject.optString("buy_uin");
        mallTransactionObject.f143983h = jSONObject.optString("buy_name");
        mallTransactionObject.f143984i = jSONObject.optString("sale_uin");
        mallTransactionObject.f143986m = jSONObject.optString("sale_name");
        mallTransactionObject.f144003x = jSONObject.optString("trans_id");
        mallTransactionObject.f144005y = jSONObject.optString("sp_billno");
        mallTransactionObject.f143987n = jSONObject.optString("goods_name");
        mallTransactionObject.f143988o = jSONObject.optString("goods_detail");
        mallTransactionObject.f143992q = jSONObject.optDouble("fee") / 100.0d;
        mallTransactionObject.f143994r = jSONObject.optString("fee_color");
        mallTransactionObject.f143996s = jSONObject.optString("trade_state");
        mallTransactionObject.f143998t = jSONObject.optString("trade_state_name");
        mallTransactionObject.f144000u = jSONObject.optString("trade_state_color");
        mallTransactionObject.f144007z = jSONObject.optString("buy_bank_name");
        mallTransactionObject.A = jSONObject.optString("card_tail");
        mallTransactionObject.f144001v = jSONObject.optInt("create_timestamp");
        mallTransactionObject.f144002w = jSONObject.optInt("modify_timestamp");
        mallTransactionObject.B = jSONObject.optString("fee_type");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("appinfo");
        if (jSONObjectOptJSONObject != null) {
            mallTransactionObject.C = jSONObjectOptJSONObject.optString("app_username");
            mallTransactionObject.D = jSONObjectOptJSONObject.optString("app_telephone");
            mallTransactionObject.E = jSONObjectOptJSONObject.optString("app_nickname");
            mallTransactionObject.F = jSONObjectOptJSONObject.optString("app_icon_url");
            mallTransactionObject.N = jSONObjectOptJSONObject.optString("safeguard_url");
            mallTransactionObject.P = jSONObjectOptJSONObject.optString("display_name");
        }
        mallTransactionObject.G = jSONObject.optString("deliver_price");
        mallTransactionObject.H = jSONObject.optString("preferential_price");
        mallTransactionObject.I = jSONObject.optString("discount");
        mallTransactionObject.f143978J = jSONObject.optDouble("original_total_fee") / 100.0d;
        mallTransactionObject.K = jSONObject.optString("total_price");
        mallTransactionObject.L = jSONObject.optString("receipt_company");
        mallTransactionObject.M = jSONObject.optString("biz_pledge");
        mallTransactionObject.Q = jSONObject.optInt("pre_fetch_timestamp");
        mallTransactionObject.R = jSONObject.optInt("arrived_timestamp");
        mallTransactionObject.S = jSONObject.optDouble("transfer_fee") / 100.0d;
        mallTransactionObject.T = jSONObject.optString("receiver_name");
        mallTransactionObject.U = jSONObject.optInt("allow_resend_msg");
        mallTransactionObject.V = jSONObject.optString("charge_fee");
        mallTransactionObject.W = jSONObject.optInt("receive_timestamp");
        mallTransactionObject.X = jSONObject.optInt("refund_timestamp");
        mallTransactionObject.Y = jSONObject.optInt("create_timestamp");
        mallTransactionObject.Z = jSONObject.optString("buy_bank_type");
        mallTransactionObject.f143990p0 = jSONObject.optString("payer_name");
        mallTransactionObject.f144004x0 = jSONObject.optString("true_name");
        mallTransactionObject.f144006y0 = jSONObject.optString("refund_bank_type");
        mallTransactionObject.f143985l1 = jSONObject.optString("rateinfo");
        mallTransactionObject.f143991p1 = jSONObject.optString("original_feeinfo");
        mallTransactionObject.f143993q1 = jSONObject.optDouble("fetch_total_fee") / 100.0d;
        mallTransactionObject.f143995r1 = jSONObject.optString("fetch_total_fee_color");
        mallTransactionObject.f143999t1 = jSONObject.optInt("userroll_type");
        LinkedList linkedList = new LinkedList();
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("help_center");
            for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                MallOrderDetailObject$HelpCenter mallOrderDetailObject$HelpCenter = new MallOrderDetailObject$HelpCenter();
                JSONObject jSONObject2 = jSONArray.getJSONObject(i16);
                mallOrderDetailObject$HelpCenter.f143977f = jSONObject2.optBoolean("is_show_button");
                mallOrderDetailObject$HelpCenter.f143975d = jSONObject2.optString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
                mallOrderDetailObject$HelpCenter.f143976e = jSONObject2.optString("url");
                linkedList.add(mallOrderDetailObject$HelpCenter);
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.MallTransactionObject", e16, "", new Object[0]);
            m2.e("MicroMsg.MallTransactionObject", "parseHelpCenter error %s", e16.getMessage());
        }
        mallTransactionObject.f143997s1 = linkedList;
        return mallTransactionObject;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f143979d);
        parcel.writeInt(this.f143980e);
        parcel.writeInt(this.f143981f);
        parcel.writeString(this.f143982g);
        parcel.writeString(this.f143983h);
        parcel.writeString(this.f143984i);
        parcel.writeString(this.f143986m);
        parcel.writeString(this.f143987n);
        parcel.writeString(this.f143988o);
        parcel.writeString(this.f143989p);
        parcel.writeDouble(this.f143992q);
        parcel.writeString(this.f143994r);
        parcel.writeString(this.f143996s);
        parcel.writeString(this.f143998t);
        parcel.writeString(this.f144000u);
        parcel.writeInt(this.f144001v);
        parcel.writeInt(this.f144002w);
        parcel.writeString(this.f144003x);
        parcel.writeString(this.f144005y);
        parcel.writeString(this.f144007z);
        parcel.writeString(this.B);
        parcel.writeString(this.C);
        parcel.writeString(this.D);
        parcel.writeString(this.E);
        parcel.writeString(this.F);
        parcel.writeString(this.G);
        parcel.writeString(this.H);
        parcel.writeString(this.I);
        parcel.writeDouble(this.f143978J);
        parcel.writeString(this.K);
        parcel.writeString(this.L);
        parcel.writeString(this.M);
        parcel.writeString(this.N);
        parcel.writeInt(this.Q);
        parcel.writeInt(this.W);
        parcel.writeDouble(this.S);
        parcel.writeString(this.T);
        parcel.writeInt(this.U);
        parcel.writeString(this.V);
        parcel.writeInt(this.W);
        parcel.writeInt(this.X);
        parcel.writeInt(this.Y);
        parcel.writeString(this.Z);
        parcel.writeString(this.f143990p0);
        parcel.writeString(this.f144004x0);
        parcel.writeString(this.f144006y0);
        parcel.writeString(this.f143985l1);
        parcel.writeString(this.f143991p1);
        parcel.writeDouble(this.f143993q1);
        parcel.writeString(this.f143995r1);
        parcel.writeString(this.P);
        parcel.writeInt(this.f143999t1);
        parcel.writeInt(this.f143997s1.size());
        Iterator it = this.f143997s1.iterator();
        while (it.hasNext()) {
            parcel.writeParcelable((MallOrderDetailObject$HelpCenter) it.next(), i16);
        }
    }

    public MallTransactionObject(Parcel parcel) {
        this.f143992q = 0.0d;
        this.f143997s1 = new LinkedList();
        this.f143999t1 = -1;
        this.f143979d = parcel.readInt();
        this.f143980e = parcel.readInt();
        this.f143981f = parcel.readInt();
        this.f143982g = parcel.readString();
        this.f143983h = parcel.readString();
        this.f143984i = parcel.readString();
        this.f143986m = parcel.readString();
        this.f143987n = parcel.readString();
        this.f143988o = parcel.readString();
        this.f143989p = parcel.readString();
        this.f143992q = parcel.readDouble();
        this.f143994r = parcel.readString();
        this.f143996s = parcel.readString();
        this.f143998t = parcel.readString();
        this.f144000u = parcel.readString();
        this.f144001v = parcel.readInt();
        this.f144002w = parcel.readInt();
        this.f144003x = parcel.readString();
        this.f144005y = parcel.readString();
        this.f144007z = parcel.readString();
        this.B = parcel.readString();
        this.C = parcel.readString();
        this.D = parcel.readString();
        this.E = parcel.readString();
        this.F = parcel.readString();
        this.G = parcel.readString();
        this.H = parcel.readString();
        this.I = parcel.readString();
        this.f143978J = parcel.readDouble();
        this.K = parcel.readString();
        this.L = parcel.readString();
        this.M = parcel.readString();
        this.N = parcel.readString();
        this.Q = parcel.readInt();
        this.W = parcel.readInt();
        this.S = parcel.readDouble();
        this.T = parcel.readString();
        this.U = parcel.readInt();
        this.V = parcel.readString();
        this.W = parcel.readInt();
        this.X = parcel.readInt();
        this.Y = parcel.readInt();
        this.Z = parcel.readString();
        this.f143990p0 = parcel.readString();
        this.f144004x0 = parcel.readString();
        this.f144006y0 = parcel.readString();
        this.f143985l1 = parcel.readString();
        this.f143991p1 = parcel.readString();
        this.f143993q1 = parcel.readDouble();
        this.f143995r1 = parcel.readString();
        this.P = parcel.readString();
        this.f143999t1 = parcel.readInt();
        int i16 = parcel.readInt();
        this.f143997s1 = new LinkedList();
        for (int i17 = 0; i17 < i16; i17++) {
            this.f143997s1.add((MallOrderDetailObject$HelpCenter) parcel.readParcelable(MallOrderDetailObject$HelpCenter.class.getClassLoader()));
        }
    }
}

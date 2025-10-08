package com.tencent.mm.plugin.wallet_core.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.r1;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import cq2.d2;
import dq2.o;
import gl.d4;
import ht4.e0;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import me4.i0;
import me4.i1;
import me4.j0;
import me4.k0;
import me4.l0;
import me4.u0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import rf4.v0;
import rf4.w0;
import rg0.j1;
import wq4.q66;
import wq4.vn0;

/* loaded from: classes10.dex */
public class Orders implements Parcelable {
    public static final Parcelable.Creator<Orders> CREATOR = new v0();
    public int A;
    public boolean B;
    public String C;
    public String D;
    public long E;
    public String F;
    public String G;
    public Set H;
    public int I;

    /* renamed from: J */
    public String f169641J;
    public boolean K;
    public String L;
    public List M;
    public j0 N;
    public int P;
    public String Q;
    public String R;
    public DeductInfo S;
    public int T;
    public int U;
    public int V;
    public String W;
    public int X;
    public int Y;
    public ArrayList Z;

    /* renamed from: d */
    public long f169642d;

    /* renamed from: e */
    public String f169643e;

    /* renamed from: f */
    public final String f169644f;
    public ArrayList<q66> field_infos;

    /* renamed from: g */
    public String f169645g;

    /* renamed from: h */
    public double f169646h;

    /* renamed from: i */
    public int f169647i;

    /* renamed from: l1 */
    public String f169648l1;

    /* renamed from: m */
    public String f169649m;

    /* renamed from: n */
    public double f169650n;

    /* renamed from: o */
    public double f169651o;

    /* renamed from: p */
    public int f169652p;

    /* renamed from: p0 */
    public String f169653p0;

    /* renamed from: p1 */
    public String f169654p1;

    /* renamed from: q */
    public String f169655q;

    /* renamed from: q1 */
    public String f169656q1;

    /* renamed from: r */
    public String f169657r;

    /* renamed from: r1 */
    public String f169658r1;

    /* renamed from: s */
    public int f169659s;

    /* renamed from: s1 */
    public String f169660s1;

    /* renamed from: t */
    public String f169661t;

    /* renamed from: t1 */
    public int f169662t1;

    /* renamed from: u */
    public final String f169663u;

    /* renamed from: u1 */
    public SimpleCashierInfo f169664u1;

    /* renamed from: v */
    public final String f169665v;

    /* renamed from: w */
    public final String f169666w;

    /* renamed from: x */
    public final String f169667x;

    /* renamed from: x0 */
    public String f169668x0;

    /* renamed from: y */
    public String f169669y;

    /* renamed from: y0 */
    public String f169670y0;

    /* renamed from: z */
    public String f169671z;

    public static class DeductShowInfo implements Parcelable {
        public static final Parcelable.Creator<DeductShowInfo> CREATOR = new d();

        /* renamed from: d */
        public String f169704d;

        /* renamed from: e */
        public String f169705e;

        /* renamed from: f */
        public int f169706f;

        /* renamed from: g */
        public String f169707g;

        /* renamed from: h */
        public String f169708h;

        /* renamed from: i */
        public String f169709i;

        public DeductShowInfo(Parcel parcel) {
            this.f169704d = parcel.readString();
            this.f169705e = parcel.readString();
            this.f169706f = parcel.readInt();
            this.f169707g = parcel.readString();
            this.f169708h = parcel.readString();
            this.f169709i = parcel.readString();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeString(this.f169704d);
            parcel.writeString(this.f169705e);
            parcel.writeInt(this.f169706f);
            parcel.writeString(this.f169707g);
            parcel.writeString(this.f169708h);
            parcel.writeString(this.f169709i);
        }
    }

    public static class DiscountInfo implements Parcelable {
        public static final Parcelable.Creator<DiscountInfo> CREATOR = new e();

        /* renamed from: d */
        public double f169710d;

        /* renamed from: e */
        public String f169711e;

        public DiscountInfo(Parcel parcel) {
            this.f169710d = parcel.readDouble();
            this.f169711e = parcel.readString();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeDouble(this.f169710d);
            parcel.writeString(this.f169711e);
        }
    }

    public static class FinderInfo implements Parcelable {
        public static final Parcelable.Creator<FinderInfo> CREATOR = new f();

        /* renamed from: d */
        public int f169712d;

        /* renamed from: e */
        public String f169713e;

        /* renamed from: f */
        public String f169714f;

        /* renamed from: g */
        public String f169715g;

        /* renamed from: h */
        public String f169716h;

        /* renamed from: i */
        public String f169717i;

        /* renamed from: m */
        public String f169718m;

        /* renamed from: n */
        public String f169719n;

        /* renamed from: o */
        public String f169720o;

        /* renamed from: p */
        public String f169721p;

        /* renamed from: q */
        public String f169722q;

        /* renamed from: r */
        public int f169723r;

        /* renamed from: s */
        public String f169724s;

        /* renamed from: t */
        public String f169725t;

        /* renamed from: u */
        public String f169726u;

        public FinderInfo(Parcel parcel) {
            this.f169712d = parcel.readInt();
            this.f169713e = parcel.readString();
            this.f169714f = parcel.readString();
            this.f169715g = parcel.readString();
            this.f169716h = parcel.readString();
            this.f169717i = parcel.readString();
            this.f169718m = parcel.readString();
            this.f169719n = parcel.readString();
            this.f169720o = parcel.readString();
            this.f169721p = parcel.readString();
            this.f169722q = parcel.readString();
            this.f169724s = parcel.readString();
            this.f169725t = parcel.readString();
            this.f169726u = parcel.readString();
            this.f169723r = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeInt(this.f169712d);
            parcel.writeString(this.f169713e);
            parcel.writeString(this.f169714f);
            parcel.writeString(this.f169715g);
            parcel.writeString(this.f169716h);
            parcel.writeString(this.f169717i);
            parcel.writeString(this.f169718m);
            parcel.writeString(this.f169719n);
            parcel.writeString(this.f169720o);
            parcel.writeString(this.f169721p);
            parcel.writeString(this.f169722q);
            parcel.writeString(this.f169724s);
            parcel.writeString(this.f169725t);
            parcel.writeString(this.f169726u);
            parcel.writeInt(this.f169723r);
        }
    }

    public static class LeadTailViewInfo implements Parcelable {
        public static final Parcelable.Creator<LeadTailViewInfo> CREATOR = new g();

        /* renamed from: d */
        public String f169727d;

        /* renamed from: e */
        public String f169728e;

        /* renamed from: f */
        public String f169729f;

        /* renamed from: g */
        public String f169730g;

        /* renamed from: h */
        public String f169731h;

        /* renamed from: i */
        public int f169732i;

        /* renamed from: m */
        public int f169733m;

        /* renamed from: n */
        public String f169734n;

        /* renamed from: o */
        public String f169735o;

        /* renamed from: p */
        public String f169736p;

        /* renamed from: q */
        public String f169737q;

        /* renamed from: r */
        public String f169738r;

        /* renamed from: s */
        public String f169739s;

        /* renamed from: t */
        public String f169740t;

        public LeadTailViewInfo(Parcel parcel) {
            this.f169727d = parcel.readString();
            this.f169728e = parcel.readString();
            this.f169729f = parcel.readString();
            this.f169730g = parcel.readString();
            this.f169731h = parcel.readString();
            this.f169732i = parcel.readInt();
            this.f169733m = parcel.readInt();
            this.f169734n = parcel.readString();
            this.f169735o = parcel.readString();
            this.f169736p = parcel.readString();
            this.f169737q = parcel.readString();
            this.f169738r = parcel.readString();
            this.f169739s = parcel.readString();
            this.f169740t = parcel.readString();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeString(this.f169727d);
            parcel.writeString(this.f169728e);
            parcel.writeString(this.f169729f);
            parcel.writeString(this.f169730g);
            parcel.writeString(this.f169731h);
            parcel.writeInt(this.f169732i);
            parcel.writeInt(this.f169733m);
            parcel.writeString(this.f169734n);
            parcel.writeString(this.f169735o);
            parcel.writeString(this.f169736p);
            parcel.writeString(this.f169737q);
            parcel.writeString(this.f169738r);
            parcel.writeString(this.f169739s);
            parcel.writeString(this.f169740t);
        }
    }

    public static class Promotions implements Parcelable {
        public static final Parcelable.Creator<Promotions> CREATOR = new h();
        public fl5.c A;

        /* renamed from: d */
        public int f169741d;

        /* renamed from: e */
        public String f169742e;

        /* renamed from: f */
        public String f169743f;

        /* renamed from: g */
        public String f169744g;

        /* renamed from: h */
        public String f169745h;

        /* renamed from: i */
        public String f169746i;

        /* renamed from: m */
        public String f169747m;

        /* renamed from: n */
        public int f169748n;

        /* renamed from: o */
        public long f169749o;

        /* renamed from: p */
        public int f169750p;

        /* renamed from: q */
        public int f169751q;

        /* renamed from: r */
        public int f169752r;

        /* renamed from: s */
        public int f169753s;

        /* renamed from: t */
        public String f169754t;

        /* renamed from: u */
        public String f169755u;

        /* renamed from: v */
        public String f169756v;

        /* renamed from: w */
        public long f169757w;

        /* renamed from: x */
        public int f169758x;

        /* renamed from: y */
        public String f169759y;

        /* renamed from: z */
        public String f169760z;

        public Promotions(Parcel parcel) {
            this.f169741d = parcel.readInt();
            this.f169742e = parcel.readString();
            this.f169743f = parcel.readString();
            this.f169744g = parcel.readString();
            this.f169745h = parcel.readString();
            this.f169746i = parcel.readString();
            this.f169747m = parcel.readString();
            this.f169748n = parcel.readInt();
            this.f169749o = parcel.readLong();
            this.f169750p = parcel.readInt();
            this.f169751q = parcel.readInt();
            this.f169752r = parcel.readInt();
            this.f169753s = parcel.readInt();
            this.f169754t = parcel.readString();
            this.f169755u = parcel.readString();
            this.f169756v = parcel.readString();
            this.f169757w = parcel.readLong();
            this.f169758x = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeInt(this.f169741d);
            parcel.writeString(this.f169742e);
            parcel.writeString(this.f169743f);
            parcel.writeString(this.f169744g);
            parcel.writeString(this.f169745h);
            parcel.writeString(this.f169746i);
            parcel.writeString(this.f169747m);
            parcel.writeInt(this.f169748n);
            parcel.writeLong(this.f169749o);
            parcel.writeInt(this.f169750p);
            parcel.writeInt(this.f169751q);
            parcel.writeInt(this.f169752r);
            parcel.writeInt(this.f169753s);
            parcel.writeString(this.f169754t);
            parcel.writeString(this.f169755u);
            parcel.writeString(this.f169756v);
            parcel.writeLong(this.f169757w);
            parcel.writeInt(this.f169758x);
        }
    }

    public static class RecommendTinyAppInfo implements Parcelable {
        public static final Parcelable.Creator<RecommendTinyAppInfo> CREATOR = new i();

        /* renamed from: d */
        public String f169761d;

        /* renamed from: e */
        public String f169762e;

        /* renamed from: f */
        public String f169763f;

        /* renamed from: g */
        public String f169764g;

        /* renamed from: h */
        public String f169765h;

        /* renamed from: i */
        public String f169766i;

        /* renamed from: m */
        public long f169767m;

        /* renamed from: n */
        public long f169768n;

        /* renamed from: o */
        public int f169769o;

        /* renamed from: p */
        public int f169770p;

        /* renamed from: q */
        public long f169771q;

        /* renamed from: r */
        public int f169772r;

        public RecommendTinyAppInfo(Parcel parcel) {
            this.f169761d = parcel.readString();
            this.f169762e = parcel.readString();
            this.f169763f = parcel.readString();
            this.f169764g = parcel.readString();
            this.f169765h = parcel.readString();
            this.f169772r = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeString(this.f169761d);
            parcel.writeString(this.f169762e);
            parcel.writeString(this.f169763f);
            parcel.writeString(this.f169764g);
            parcel.writeString(this.f169765h);
            parcel.writeInt(this.f169772r);
        }
    }

    public static class RemarksInfo implements Parcelable {
        public static final Parcelable.Creator<RemarksInfo> CREATOR = new j();

        /* renamed from: d */
        public String f169773d;

        /* renamed from: e */
        public String f169774e;

        public RemarksInfo(Parcel parcel) {
            this.f169773d = parcel.readString();
            this.f169774e = parcel.readString();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeString(this.f169773d);
            parcel.writeString(this.f169774e);
        }
    }

    public static class ShowInfo implements Parcelable {
        public static final Parcelable.Creator<ShowInfo> CREATOR = new k();

        /* renamed from: d */
        public String f169775d;

        /* renamed from: e */
        public String f169776e;

        /* renamed from: f */
        public String f169777f;

        /* renamed from: g */
        public String f169778g;

        /* renamed from: h */
        public int f169779h;

        /* renamed from: i */
        public String f169780i;

        /* renamed from: m */
        public String f169781m;

        /* renamed from: n */
        public String f169782n;

        /* renamed from: o */
        public int f169783o;

        public ShowInfo(Parcel parcel) {
            this.f169775d = parcel.readString();
            this.f169776e = parcel.readString();
            this.f169777f = parcel.readString();
            this.f169778g = parcel.readString();
            this.f169779h = parcel.readInt();
            this.f169780i = parcel.readString();
            this.f169781m = parcel.readString();
            this.f169782n = parcel.readString();
            this.f169783o = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return String.format("ShowInfo name:%s, value:%s, nameColor:%s, valueColor:%s, linkType:%s, linkWeApp:%s, linkAddr:%s, linkUrl:%s, textAttr:%s", this.f169775d, this.f169776e, this.f169777f, this.f169778g, Integer.valueOf(this.f169779h), this.f169780i, this.f169781m, this.f169782n, Integer.valueOf(this.f169783o));
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeString(this.f169775d);
            parcel.writeString(this.f169776e);
            parcel.writeString(this.f169777f);
            parcel.writeString(this.f169778g);
            parcel.writeInt(this.f169779h);
            parcel.writeString(this.f169780i);
            parcel.writeString(this.f169781m);
            parcel.writeString(this.f169782n);
            parcel.writeInt(this.f169783o);
        }
    }

    public static class SimpleCashierInfo implements Parcelable {
        public static final Parcelable.Creator<SimpleCashierInfo> CREATOR = new l();

        /* renamed from: d */
        public int f169784d;

        /* renamed from: e */
        public String f169785e;

        /* renamed from: f */
        public String f169786f;

        public SimpleCashierInfo(Parcel parcel) {
            this.f169784d = parcel.readInt();
            this.f169785e = parcel.readString();
            this.f169786f = parcel.readString();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeInt(this.f169784d);
            parcel.writeString(this.f169785e);
            parcel.writeString(this.f169786f);
        }
    }

    public Orders() {
        this.f169643e = "";
        this.f169644f = "";
        this.f169645g = "0";
        this.f169646h = 0.0d;
        this.f169651o = 0.0d;
        this.B = false;
        this.C = "";
        this.D = "";
        this.E = 0L;
        this.F = "";
        this.H = new HashSet();
        this.I = 0;
        this.L = "";
        this.M = new ArrayList();
        this.N = new j0();
        this.P = 0;
        this.Q = "";
        this.R = "";
        this.T = 0;
        this.U = 0;
        this.V = 0;
        this.W = "";
        this.X = 0;
        this.Y = 0;
        this.Z = new ArrayList();
        this.f169653p0 = "";
        this.f169668x0 = "";
        this.field_infos = new ArrayList<>();
        this.f169670y0 = "";
        this.f169656q1 = "";
    }

    public static Orders a(JSONObject jSONObject) throws JSONException {
        int i16;
        if (jSONObject == null) {
            return null;
        }
        Orders orders = new Orders();
        try {
            boolean z16 = x8.f182599a;
            orders.f169642d = System.currentTimeMillis();
            int i17 = 2;
            orders.f169646h = r1.j(jSONObject.optString("total_fee"), "100", 2, RoundingMode.HALF_UP);
            orders.f169645g = jSONObject.getString("num");
            boolean z17 = true;
            orders.f169647i = jSONObject.optInt("bank_card_tag", 1);
            orders.f169649m = jSONObject.optString("fee_type", "");
            orders.f169650n = r1.j(jSONObject.optString("charge_fee"), "100", 2, RoundingMode.HALF_UP);
            orders.f169651o = r1.j(jSONObject.optString("fetch_fee"), "100", 2, RoundingMode.HALF_UP);
            orders.f169652p = jSONObject.optInt("is_assign_userinfo_pay");
            orders.f169655q = jSONObject.optString("true_name");
            orders.f169657r = jSONObject.optString("cre_id");
            orders.f169659s = jSONObject.optInt("ce_type");
            orders.f169661t = jSONObject.optString("assign_pay_info");
            JSONArray jSONArray = jSONObject.getJSONArray("Array");
            jSONObject.optLong("free_fee");
            jSONObject.optLong("remain_fee");
            orders.T = jSONObject.optInt("not_support_bind_card", 0);
            orders.U = jSONObject.optInt("not_support_retry", 0);
            boolean z18 = jSONObject.optInt("support_all_bank", 0) == 1;
            if (z18) {
                try {
                    orders.H = new HashSet();
                } catch (JSONException e16) {
                    e = e16;
                    i16 = 0;
                    m2.n("MicroMsg.Orders", e, "", new Object[i16]);
                    return orders;
                }
            }
            int length = jSONArray.length();
            int i18 = 0;
            while (i18 < length) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i18);
                Commodity commodity = new Commodity();
                commodity.f169677h = jSONObject2.getString("desc");
                JSONArray jSONArray2 = jSONArray;
                commodity.f169679m = r1.j(jSONObject2.optString("fee"), "100", i17, RoundingMode.HALF_UP);
                commodity.f169678i = "" + jSONObject2.optInt("count", 1);
                commodity.f169681o = jSONObject2.getString("pay_status");
                commodity.f169685s = jSONObject2.optString("buy_bank_name");
                commodity.f169682p = jSONObject2.getString("pay_status_name");
                commodity.f169675f = jSONObject2.optString("spid");
                commodity.f169676g = jSONObject2.optString("sp_name");
                commodity.f169683q = jSONObject2.optInt("modify_timestamp");
                commodity.f169684r = jSONObject2.getString(oa.b.TRANSACTION_ID);
                commodity.f169686t = jSONObject2.optString("fee_type");
                if (x8.K0(orders.f169649m)) {
                    orders.f169649m = commodity.f169686t;
                }
                commodity.f169687u = jSONObject2.optString("appusername");
                commodity.f169689w = jSONObject2.optString("app_telephone");
                ((ArrayList) orders.M).add(commodity);
                if (!z18) {
                    String strOptString = jSONObject2.optString("support_bank");
                    orders.G = strOptString;
                    orders.H = l(strOptString);
                }
                i18++;
                z17 = true;
                jSONArray = jSONArray2;
                i17 = 2;
            }
            boolean z19 = z17;
            if (jSONObject.has("is_open_fee_protocal")) {
                orders.B = r1.m0(jSONObject, "is_open_fee_protocal");
            } else {
                int i19 = orders.f169647i;
                e0 e0Var = Bankcard.f169543t3;
                orders.B = (i19 & 2) > 0 ? z19 : false;
            }
            orders.N = e(jSONObject);
            m(jSONObject, orders);
            orders.P = jSONObject.optInt("needbindcardtoshowfavinfo");
            orders.Q = jSONObject.optString("discount_wording");
            orders.R = jSONObject.optString("favor_rule_wording");
            c(orders, jSONObject.optJSONObject("entrustpayinfo"));
            String strOptString2 = jSONObject.optString("field_area_info");
            if (!x8.K0(strOptString2)) {
                try {
                    orders.field_infos.addAll(((vn0) new vn0().parseFrom(Base64.decode(strOptString2, 0))).field_info);
                } catch (IOException e17) {
                    m2.n("MicroMsg.Orders", e17, "", new Object[0]);
                }
            }
            orders.f169670y0 = jSONObject.optString("price_total_fee", "0");
            orders.f169648l1 = jSONObject.optString("price_fee_type", "");
            orders.f169654p1 = jSONObject.optString("price_fee_symbol", "");
            orders.f169656q1 = jSONObject.optString("settlement_fee", "0");
            orders.f169658r1 = jSONObject.optString("settlement_type", "");
            orders.f169660s1 = jSONObject.optString("settlement_symbol", "");
            orders.f169662t1 = jSONObject.optInt("is_open_field_area", 0);
            i(jSONObject, orders);
            return orders;
        } catch (JSONException e18) {
            e = e18;
            i16 = 0;
        }
    }

    public static void b(Commodity commodity, JSONObject jSONObject, int i16) throws JSONException {
        commodity.f169691y = jSONObject.optString("discount");
        commodity.f169681o = jSONObject.getString("pay_status");
        commodity.f169682p = jSONObject.getString("pay_status_name");
        commodity.f169685s = jSONObject.optString("buy_bank_name");
        commodity.f169683q = jSONObject.optInt("pay_timestamp");
        commodity.f169690x = jSONObject.optString("card_tail");
        commodity.f169692z = i16;
        commodity.B = jSONObject.optString("rateinfo");
        jSONObject.optString("discount_rateinfo");
        commodity.C = jSONObject.optString("original_feeinfo");
        if (jSONObject.has("total_fee")) {
            commodity.f169679m = jSONObject.optDouble("total_fee", 0.0d) / 100.0d;
        }
        commodity.f169680n = jSONObject.optDouble("original_total_fee", -1.0d) / 100.0d;
        commodity.f169686t = jSONObject.optString("fee_type", "");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("subscribe_biz_info");
        int i17 = 1;
        if (jSONObjectOptJSONObject != null) {
            Promotions promotions = new Promotions();
            promotions.f169741d = 0;
            promotions.f169743f = jSONObjectOptJSONObject.optString("nickname");
            String strOptString = jSONObjectOptJSONObject.optString(d4.COL_USERNAME);
            promotions.f169746i = strOptString;
            commodity.f169688v = strOptString;
            promotions.f169742e = jSONObjectOptJSONObject.optString("logo_round_url");
            promotions.f169745h = jSONObjectOptJSONObject.optString("subscribe_biz_url");
            if (!x8.K0(promotions.f169743f) && !x8.K0(promotions.f169745h)) {
                commodity.H.add(promotions);
                commodity.I = true;
            }
        }
        JSONArray jSONArray = jSONObject.getJSONArray("activity_info");
        int length = jSONArray.length();
        int i18 = 0;
        while (i18 < length) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i18);
            Promotions promotions2 = new Promotions();
            promotions2.f169741d = i17;
            promotions2.f169742e = jSONObject2.optString("icon");
            promotions2.f169743f = jSONObject2.optString("wording");
            promotions2.f169745h = jSONObject2.optString("url");
            promotions2.f169744g = jSONObject2.optString("btn_text");
            promotions2.f169748n = jSONObject2.optInt("type");
            promotions2.f169747m = jSONObject2.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            promotions2.f169749o = jSONObject2.optLong(ConstantsAPI.WXWebPage.KEY_ACTIVITY_ID);
            promotions2.f169750p = jSONObject2.optInt("activity_type", 0);
            promotions2.f169754t = jSONObject2.optString("small_title");
            promotions2.f169751q = jSONObject2.optInt("award_id");
            promotions2.f169752r = jSONObject2.optInt("send_record_id");
            promotions2.f169753s = jSONObject2.optInt("user_record_id");
            promotions2.f169755u = jSONObject2.optString("activity_tinyapp_username");
            promotions2.f169756v = jSONObject2.optString("activity_tinyapp_path");
            promotions2.f169757w = jSONObject2.optLong("activity_mch_id");
            promotions2.f169758x = jSONObject2.optInt("activity_tinyapp_version");
            promotions2.f169759y = jSONObject2.optString("get_award_params");
            promotions2.f169760z = jSONObject2.optString("query_award_status_params");
            d(promotions2, jSONObject2.optJSONObject("exposure_info"));
            commodity.H.add(promotions2);
            i18++;
            i17 = 1;
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("link_ativity_info");
        if (jSONObjectOptJSONObject2 != null) {
            String strOptString2 = jSONObjectOptJSONObject2.optString(MimeTypes.BASE_TYPE_TEXT);
            w0 w0Var = commodity.f169672J;
            w0Var.f345154a = strOptString2;
            w0Var.f345155b = jSONObjectOptJSONObject2.optString("url");
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("discount_array");
        if (jSONArrayOptJSONArray != null) {
            int length2 = jSONArrayOptJSONArray.length();
            for (int i19 = 0; i19 < length2; i19++) {
                JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(i19);
                DiscountInfo discountInfo = new DiscountInfo();
                if (jSONObjectOptJSONObject3 != null) {
                    discountInfo.f169710d = jSONObjectOptJSONObject3.optDouble("payment_amount");
                    discountInfo.f169711e = jSONObjectOptJSONObject3.optString("favor_desc");
                    commodity.A.add(discountInfo);
                }
            }
        }
        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("tinyapp_info");
        if (jSONObjectOptJSONObject4 != null) {
            if (commodity.D == null) {
                commodity.D = new RecommendTinyAppInfo();
            }
            commodity.D.f169761d = jSONObjectOptJSONObject4.optString("tinyapp_name");
            commodity.D.f169762e = jSONObjectOptJSONObject4.optString("tinyapp_logo");
            commodity.D.f169763f = jSONObjectOptJSONObject4.optString("tinyapp_desc");
            commodity.D.f169764g = jSONObjectOptJSONObject4.optString("tinyapp_username");
            commodity.D.f169765h = jSONObjectOptJSONObject4.optString("tinyapp_path");
            commodity.D.f169766i = jSONObjectOptJSONObject4.optString("activity_tinyapp_btn_text");
            commodity.D.f169767m = jSONObjectOptJSONObject4.optLong(ConstantsAPI.WXWebPage.KEY_ACTIVITY_ID);
            RecommendTinyAppInfo recommendTinyAppInfo = commodity.D;
            jSONObjectOptJSONObject4.optLong("activity_type");
            recommendTinyAppInfo.getClass();
            commodity.D.f169768n = jSONObjectOptJSONObject4.optLong("award_id");
            commodity.D.f169769o = jSONObjectOptJSONObject4.optInt("send_record_id");
            commodity.D.f169770p = jSONObjectOptJSONObject4.optInt("user_record_id");
            commodity.D.f169771q = jSONObjectOptJSONObject4.optLong("activity_mch_id");
            commodity.D.f169772r = jSONObjectOptJSONObject4.optInt("tinyapp_version");
        }
        JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("remarks_info");
        if (jSONObjectOptJSONObject5 != null) {
            if (commodity.G == null) {
                commodity.G = new RemarksInfo();
            }
            commodity.G.f169773d = jSONObjectOptJSONObject5.optString("remark_title");
            commodity.G.f169774e = jSONObjectOptJSONObject5.optString("remark_desc");
        }
    }

    public static void c(Orders orders, JSONObject jSONObject) {
        if (jSONObject == null) {
            m2.j("MicroMsg.Orders", "parseDeductInfo json is null", null);
            return;
        }
        m2.j("MicroMsg.Orders", "parseDeductInfo json is not null", null);
        DeductInfo deductInfo = new DeductInfo();
        orders.S = deductInfo;
        deductInfo.f169693d = jSONObject.optString("contract_title");
        orders.S.f169694e = jSONObject.optString("contract_desc");
        orders.S.f169695f = jSONObject.optInt("auto_deduct_flag", 0);
        orders.S.f169696g = jSONObject.optString("contract_url");
        orders.S.f169698i = jSONObject.optInt("is_select_pay_way", 0);
        orders.S.f169699m = jSONObject.optInt("deduct_show_type", 0);
        orders.S.f169700n = jSONObject.optString("button_wording", "");
        orders.S.f169701o = jSONObject.optString("deduct_rule_wording", "");
        orders.S.f169702p = jSONObject.optString("open_deduct_wording", "");
        orders.S.f169703q = jSONObject.optString("open_deduct_wording_color", "");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("show_info");
        int length = jSONArrayOptJSONArray.length();
        if (length <= 0) {
            m2.e("MicroMsg.Orders", "parseDeductInfo's showInfo len is " + length, null);
            return;
        }
        orders.S.f169697h = new ArrayList();
        for (int i16 = 0; i16 < length; i16++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i16);
            if (jSONObjectOptJSONObject != null) {
                DeductShowInfo deductShowInfo = new DeductShowInfo();
                deductShowInfo.f169704d = jSONObjectOptJSONObject.optString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
                deductShowInfo.f169705e = jSONObjectOptJSONObject.optString("value");
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("value_attr");
                if (jSONObjectOptJSONObject2 != null) {
                    deductShowInfo.f169706f = jSONObjectOptJSONObject2.optInt("link_type", 0);
                    deductShowInfo.f169707g = jSONObjectOptJSONObject2.optString("link_weapp");
                    deductShowInfo.f169708h = jSONObjectOptJSONObject2.optString("link_addr");
                    deductShowInfo.f169709i = jSONObjectOptJSONObject2.optString("link_url");
                }
                orders.S.f169697h.add(deductShowInfo);
            } else {
                m2.e("MicroMsg.Orders", "parseDeductInfo's showInfo get a null value from json,index=" + i16, null);
            }
        }
    }

    public static void d(Promotions promotions, JSONObject jSONObject) throws JSONException {
        String str;
        String str2;
        m2.j("MicroMsg.Orders", "parseExposureInfo: %s", jSONObject);
        if (jSONObject == null) {
            promotions.A = null;
            return;
        }
        try {
            fl5.c cVar = new fl5.c();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("single_exposure_info_list");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                cVar.f231569d = new LinkedList();
                for (int i16 = 0; i16 < jSONArrayOptJSONArray.length(); i16++) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i16);
                    fl5.i iVar = new fl5.i();
                    iVar.f231614d = jSONObject2.optString("logo");
                    iVar.f231615e = jSONObject2.optString("award_name");
                    iVar.f231616f = jSONObject2.optString("award_description");
                    iVar.f231617g = jSONObject2.optString("background_img");
                    iVar.f231619i = jSONObject2.optString("award_description_color");
                    iVar.f231618h = jSONObject2.optString("award_name_color");
                    cVar.f231569d.add(iVar);
                }
            }
            cVar.f231570e = jSONObject.optInt("is_query_others", 0);
            cVar.f231571f = jSONObject.optString("draw_lottery_params");
            cVar.f231572g = jSONObject.optInt("is_show_btn");
            cVar.f231578p = jSONObject.optString("background_img_whole");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("btn_info");
            str = "MicroMsg.Orders";
            if (jSONObjectOptJSONObject != null) {
                try {
                    fl5.a aVar = new fl5.a();
                    cVar.f231573h = aVar;
                    str2 = "";
                    aVar.f231556d = jSONObjectOptJSONObject.optString("btn_words");
                    cVar.f231573h.f231557e = jSONObjectOptJSONObject.optString("btn_color");
                    cVar.f231573h.f231558f = jSONObjectOptJSONObject.optInt("btn_op_type");
                    cVar.f231573h.f231559g = jSONObjectOptJSONObject.optString("url");
                    cVar.f231573h.f231561i = jSONObjectOptJSONObject.optString("get_lottery_params");
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("mini_app_info");
                    if (jSONObjectOptJSONObject2 != null) {
                        cVar.f231573h.f231560h = new fl5.g();
                        cVar.f231573h.f231560h.f231607d = jSONObjectOptJSONObject2.optString("activity_tinyapp_username");
                        cVar.f231573h.f231560h.f231608e = jSONObjectOptJSONObject2.optString("activity_tinyapp_path");
                        cVar.f231573h.f231560h.f231609f = jSONObjectOptJSONObject2.optInt("activity_tinyapp_version");
                    }
                } catch (Exception e16) {
                    e = e16;
                    m2.n(str, e, "parseExposureInfo error: %s", e.getMessage());
                    return;
                }
            } else {
                str2 = "";
            }
            cVar.f231574i = jSONObject.optString("exposure_info_modify_params");
            cVar.f231575m = jSONObject.optInt("user_opertaion_type");
            cVar.f231576n = jSONObject.optInt("is_show_layer");
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("layer_info");
            if (jSONObjectOptJSONObject3 != null) {
                fl5.f fVar = new fl5.f();
                cVar.f231577o = fVar;
                fVar.f231598d = jSONObjectOptJSONObject3.optString("layer_title");
                cVar.f231577o.f231599e = jSONObjectOptJSONObject3.optString("layer_logo");
                cVar.f231577o.f231600f = jSONObjectOptJSONObject3.optString("layer_type");
                cVar.f231577o.f231601g = jSONObjectOptJSONObject3.optString("layer_name");
                cVar.f231577o.f231602h = jSONObjectOptJSONObject3.optString("layer_description");
                cVar.f231577o.f231603i = jSONObjectOptJSONObject3.optInt("is_show_layer_btn");
                if (!x8.K0(jSONObjectOptJSONObject3.optString("voice_url"))) {
                    cVar.f231577o.f231605n = new com.tencent.mm.protobuf.g(jSONObjectOptJSONObject3.optString("voice_url").getBytes());
                }
                if (!x8.K0(jSONObjectOptJSONObject3.optString("voice_data"))) {
                    cVar.f231577o.f231606o = new com.tencent.mm.protobuf.g(jSONObjectOptJSONObject3.optString("voice_data").getBytes());
                }
                JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("layer_btn_info");
                if (jSONObjectOptJSONObject4 != null) {
                    cVar.f231577o.f231604m = new fl5.e();
                    cVar.f231577o.f231604m.f231592d = jSONObjectOptJSONObject4.optString("btn_words");
                    cVar.f231577o.f231604m.f231593e = jSONObjectOptJSONObject4.optString("btn_color");
                    cVar.f231577o.f231604m.f231594f = jSONObjectOptJSONObject4.optInt("btn_op_type");
                    cVar.f231577o.f231604m.f231595g = jSONObjectOptJSONObject4.optString("get_lottery_params");
                    cVar.f231577o.f231604m.f231596h = jSONObjectOptJSONObject4.optString("url");
                    JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject4.optJSONObject("mini_app_info");
                    if (jSONObjectOptJSONObject5 != null) {
                        cVar.f231577o.f231604m.f231597i = new fl5.g();
                        cVar.f231577o.f231604m.f231597i.f231607d = jSONObjectOptJSONObject5.optString("activity_tinyapp_username");
                        cVar.f231577o.f231604m.f231597i.f231608e = jSONObjectOptJSONObject5.optString("activity_tinyapp_path");
                        cVar.f231577o.f231604m.f231597i.f231609f = jSONObjectOptJSONObject5.optInt("activity_tinyapp_version");
                    }
                }
            }
            JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject("draw_lottery_info");
            if (jSONObjectOptJSONObject6 != null) {
                fl5.b bVar = new fl5.b();
                cVar.f231579q = bVar;
                bVar.f231563e = jSONObjectOptJSONObject6.optString("url");
                cVar.f231579q.f231564f = jSONObjectOptJSONObject6.optString("animation_wording");
                cVar.f231579q.f231565g = jSONObjectOptJSONObject6.optString("animation_wording_color");
                cVar.f231579q.f231567i = jSONObjectOptJSONObject6.optString("after_animation_wording");
                cVar.f231579q.f231568m = jSONObjectOptJSONObject6.optString("after_animation_wording_color");
                cVar.f231579q.f231566h = jSONObjectOptJSONObject6.optInt("op_type");
                JSONObject jSONObjectOptJSONObject7 = jSONObjectOptJSONObject6.optJSONObject("mini_app_info");
                if (jSONObjectOptJSONObject7 != null) {
                    cVar.f231579q.f231562d = new fl5.g();
                    cVar.f231579q.f231562d.f231607d = jSONObjectOptJSONObject7.optString("activity_tinyapp_username");
                    cVar.f231579q.f231562d.f231608e = jSONObjectOptJSONObject7.optString("activity_tinyapp_path");
                    cVar.f231579q.f231562d.f231609f = jSONObjectOptJSONObject7.optInt("activity_tinyapp_version");
                }
            }
            JSONObject jSONObjectOptJSONObject8 = jSONObject.optJSONObject("follow_cardbd_mch_info");
            if (jSONObjectOptJSONObject8 != null) {
                fl5.d dVar = new fl5.d();
                cVar.f231580r = dVar;
                dVar.f231581d = jSONObjectOptJSONObject8.optInt("is_followed_cardbd_mch", 0);
                String str3 = str2;
                cVar.f231580r.f231583f = jSONObjectOptJSONObject8.optString("follow_logo", str3);
                cVar.f231580r.f231582e = jSONObjectOptJSONObject8.optString("follow_tips", str3);
                cVar.f231580r.f231584g = jSONObjectOptJSONObject8.optString("follow_tips_color", str3);
                cVar.f231580r.f231585h = jSONObjectOptJSONObject8.optLong("follow_tips_size", 0L);
                cVar.f231580r.f231589o = jSONObjectOptJSONObject8.optString("follow_logo_after", str3);
                cVar.f231580r.f231591q = jSONObjectOptJSONObject8.optString("follow_tips_after", str3);
                cVar.f231580r.f231590p = jSONObjectOptJSONObject8.optString("follow_tips_color_after", str3);
                cVar.f231580r.f231586i = jSONObjectOptJSONObject8.optString("follow_param", str3);
                cVar.f231580r.f231587m = jSONObjectOptJSONObject8.optInt("is_show_pop_up", 0);
                JSONObject jSONObjectOptJSONObject9 = jSONObjectOptJSONObject8.optJSONObject("pop_up_window_info");
                if (jSONObjectOptJSONObject9 != null) {
                    cVar.f231580r.f231588n = new fl5.h();
                    cVar.f231580r.f231588n.f231610d = jSONObjectOptJSONObject9.optString("pop_up_title");
                    cVar.f231580r.f231588n.f231611e = jSONObjectOptJSONObject9.optString("pop_up_text");
                    cVar.f231580r.f231588n.f231613g = jSONObjectOptJSONObject9.optString("pop_up_button_text");
                    cVar.f231580r.f231588n.f231612f = jSONObjectOptJSONObject9.optString("pop_up_image_url");
                }
            }
            promotions.A = cVar;
        } catch (Exception e17) {
            e = e17;
            str = "MicroMsg.Orders";
        }
    }

    public static j0 e(JSONObject jSONObject) throws JSONException {
        int i16;
        j0 j0Var = new j0();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("favinfo");
        if (jSONObjectOptJSONObject == null) {
            return j0Var;
        }
        j0Var.f304549d = jSONObjectOptJSONObject.optLong("tradeAmount") / 100.0d;
        j0Var.f304550e = jSONObjectOptJSONObject.optLong("totalFavAmount") / 100.0d;
        String str = "afterFavorTradeAmount";
        j0Var.f304551f = jSONObjectOptJSONObject.optLong("afterFavorTradeAmount") / 100.0d;
        j0Var.f304552g = jSONObjectOptJSONObject.optString("favorComposeId");
        j0Var.f304555m = jSONObjectOptJSONObject.optInt("useNaturalDefense");
        j0Var.f304556n = jSONObjectOptJSONObject.optString("discountWording");
        j0Var.f304557o = jSONObjectOptJSONObject.optString("favorRuleWording");
        String str2 = "showFavorAmount";
        j0Var.f304558p = jSONObjectOptJSONObject.optDouble("showFavorAmount", 0.0d) / 100.0d;
        j0Var.f304559q = jSONObjectOptJSONObject.optDouble("invariableFavorAmount", 0.0d) / 100.0d;
        j0Var.f304560r = jSONObjectOptJSONObject.optInt("isVariableFavor");
        j0Var.f304561s = jSONObjectOptJSONObject.optString("invariableFavorDesc");
        String str3 = "variableFavorDesc";
        j0Var.f304562t = jSONObjectOptJSONObject.optString("variableFavorDesc");
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("tradeFavList");
        int i17 = 0;
        while (i17 < jSONArrayOptJSONArray.length()) {
            JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i17);
            i1 i1Var = new i1();
            i1Var.f304530d = jSONObject2.optInt("favType");
            i1Var.f304531e = jSONObject2.optInt("favSubType");
            String str4 = str3;
            JSONArray jSONArray = jSONArrayOptJSONArray;
            i1Var.f304532f = jSONObject2.optLong("favProperty");
            i1Var.f304533g = jSONObject2.optString("favorTypeDesc");
            i1Var.f304534h = jSONObject2.optString("favId");
            i1Var.f304535i = jSONObject2.optString("favName");
            i1Var.f304536m = jSONObject2.optString("favDesc");
            i1Var.f304537n = jSONObject2.optString("favorUseManual");
            i1Var.f304538o = jSONObject2.optString("favorRemarks");
            i1Var.f304539p = jSONObject2.optLong("favPrice") / 100.0d;
            i1Var.f304540q = jSONObject2.optLong("realFavFee") / 100.0d;
            i1Var.f304541r = jSONObject2.optInt("needBankPay");
            i1Var.f304542s = jSONObject2.optString("bankNo");
            i1Var.f304543t = jSONObject2.optString("bankName");
            i1Var.f304544u = jSONObject2.optString("bankLogoUrl");
            JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("bind_serial_list");
            if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                for (int i18 = 0; i18 < jSONArrayOptJSONArray2.length(); i18++) {
                    i1Var.f304545v.add(com.tencent.mm.protobuf.g.b(jSONArrayOptJSONArray2.optString(i18).getBytes()));
                }
            }
            j0Var.f304553h.add(i1Var);
            i17++;
            str3 = str4;
            jSONArrayOptJSONArray = jSONArray;
        }
        String str5 = str3;
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("favorComposeList");
        if (jSONObjectOptJSONObject2 != null) {
            j0Var.f304554i = new k0();
            JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject2.optJSONArray("favorComposeInfo");
            int i19 = 0;
            while (i19 < jSONArrayOptJSONArray3.length()) {
                JSONObject jSONObject3 = jSONArrayOptJSONArray3.getJSONObject(i19);
                l0 l0Var = new l0();
                l0Var.f304569d = jSONObject3.optString("faovrComposeId");
                l0Var.f304570e = jSONObject3.optLong("totalFavorAmount") / 100.0d;
                l0Var.f304571f = jSONObject3.optLong(str) / 100.0d;
                String str6 = str;
                String str7 = str2;
                l0Var.f304574i = jSONObject3.optDouble(str2, 0.0d) / 100.0d;
                l0Var.f304575m = jSONObject3.optDouble("invariableFavorAmount", 0.0d) / 100.0d;
                l0Var.f304576n = jSONObject3.optInt("isVariableFavor");
                l0Var.f304577o = jSONObject3.optString("invariableFavorDesc");
                String str8 = str5;
                l0Var.f304578p = jSONObject3.optString(str8);
                JSONArray jSONArrayOptJSONArray4 = jSONObject3.optJSONArray("composeArray");
                int i26 = 0;
                while (i26 < jSONArrayOptJSONArray4.length()) {
                    JSONObject jSONObject4 = jSONArrayOptJSONArray4.getJSONObject(i26);
                    me4.j jVar = new me4.j();
                    jVar.f304546d = jSONObject4.optString("favId");
                    jVar.f304547e = jSONObject4.optString("favorUseManual");
                    jVar.f304548f = jSONObject4.optString("favorRemarks");
                    l0Var.f304572g.add(jVar);
                    i26++;
                    str8 = str8;
                }
                str5 = str8;
                j0Var.f304554i.f304566d.add(l0Var);
                i19++;
                str = str6;
                str2 = str7;
            }
        }
        me4.a aVar = new me4.a();
        JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("bank_card_info");
        if (jSONObjectOptJSONObject3 != null) {
            JSONArray jSONArrayOptJSONArray5 = jSONObjectOptJSONObject3.optJSONArray("bind_serial_favor_info_list");
            if (jSONArrayOptJSONArray5 != null) {
                for (int i27 = 0; i27 < jSONArrayOptJSONArray5.length(); i27++) {
                    me4.c cVar = new me4.c();
                    JSONObject jSONObject5 = jSONArrayOptJSONArray5.getJSONObject(i27);
                    cVar.f304501d = jSONObject5.optString("bind_serial");
                    JSONArray jSONArrayOptJSONArray6 = jSONObject5.optJSONArray("bind_serial_favor_list");
                    if (jSONArrayOptJSONArray6 != null && jSONArrayOptJSONArray6.length() > 0) {
                        for (int i28 = 0; i28 < jSONArrayOptJSONArray6.length(); i28++) {
                            me4.d dVar = new me4.d();
                            JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray6.optJSONObject(i28);
                            dVar.f304503d = jSONObjectOptJSONObject4.optString("favor_desc");
                            dVar.f304504e = jSONObjectOptJSONObject4.optInt("is_default_show", 0);
                            cVar.f304502e.add(dVar);
                        }
                    }
                    aVar.f304469d.add(cVar);
                }
            }
            i16 = 0;
            JSONArray jSONArrayOptJSONArray7 = jSONObjectOptJSONObject3.optJSONObject("new_bind_card_info").optJSONArray("new_bind_card_favor_list");
            if (jSONArrayOptJSONArray7 != null && jSONArrayOptJSONArray7.length() > 0) {
                aVar.f304470e = new me4.v0();
                for (int i29 = 0; i29 < jSONArrayOptJSONArray7.length(); i29++) {
                    me4.w0 w0Var = new me4.w0();
                    w0Var.f304605d = jSONArrayOptJSONArray7.optJSONObject(i29).optString("favor_desc");
                    aVar.f304470e.f304604d.add(w0Var);
                }
            }
        } else {
            i16 = 0;
        }
        j0Var.f304563u = aVar;
        JSONArray jSONArrayOptJSONArray8 = jSONObjectOptJSONObject.optJSONArray("favcombid_forbindcard_list");
        if (jSONArrayOptJSONArray8 != null) {
            int length = jSONArrayOptJSONArray8.length();
            for (int i36 = i16; i36 < length; i36++) {
                JSONObject jSONObjectOptJSONObject5 = jSONArrayOptJSONArray8.optJSONObject(i36);
                if (jSONObjectOptJSONObject5 != null) {
                    i0 i0Var = new i0();
                    i0Var.f304529e = jSONObjectOptJSONObject5.optString("default_fav_comb_id");
                    JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject5.optJSONObject("payment_channel");
                    if (jSONObjectOptJSONObject6 != null) {
                        u0 u0Var = new u0();
                        u0Var.f304601f = jSONObjectOptJSONObject6.optString("bind_serial");
                        u0Var.f304600e = jSONObjectOptJSONObject6.optInt("selected");
                        u0Var.f304599d = jSONObjectOptJSONObject6.optString("bankCode");
                        i0Var.f304528d = u0Var;
                    }
                    j0Var.f304564v.add(i0Var);
                }
            }
        }
        me4.b bVar = new me4.b();
        JSONObject jSONObjectOptJSONObject7 = jSONObjectOptJSONObject.optJSONObject("bank_fav_guide");
        if (jSONObjectOptJSONObject7 != null) {
            u0 u0Var2 = new u0();
            JSONObject jSONObjectOptJSONObject8 = jSONObjectOptJSONObject7.optJSONObject("payment_channel");
            if (jSONObjectOptJSONObject8 != null) {
                u0Var2.f304599d = jSONObjectOptJSONObject8.optString("bankCode");
                u0Var2.f304600e = jSONObjectOptJSONObject8.optInt("selected");
                u0Var2.f304601f = jSONObjectOptJSONObject8.optString("bind_serial");
                bVar.f304476d = u0Var2;
            }
            bVar.f304477e = jSONObjectOptJSONObject7.optInt("is_show_guide");
            bVar.f304478f = jSONObjectOptJSONObject7.optString("default_fav_comb_id");
            bVar.f304479g = jSONObjectOptJSONObject7.optString("guide_content");
            bVar.f304480h = jSONObjectOptJSONObject7.optString("guide_content_color");
            bVar.f304481i = jSONObjectOptJSONObject7.optString("guide_btn_text");
            bVar.f304482m = jSONObjectOptJSONObject7.optString("guide_btn_text_color");
            bVar.f304483n = jSONObjectOptJSONObject7.optString("guide_btn_bg_color");
            bVar.f304484o = jSONObjectOptJSONObject7.optString("guide_logo");
            j0Var.f304565w = bVar;
        }
        return j0Var;
    }

    public static void f(JSONObject jSONObject, Orders orders, int i16) throws JSONException {
        List list = orders.M;
        orders.C = jSONObject.optString("pay_result_tips");
        JSONArray jSONArray = jSONObject.getJSONArray("payresult");
        int length = jSONArray.length();
        for (int i17 = 0; i17 < length; i17++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i17);
            if (list != null && list.size() == 1) {
                Commodity commodity = (Commodity) list.get(0);
                commodity.H = new ArrayList();
                commodity.A = new ArrayList();
                commodity.f169684r = jSONObject2.getString(oa.b.TRANSACTION_ID);
                b(commodity, jSONObject2, i16);
            } else if (list != null) {
                String string = jSONObject2.getString(oa.b.TRANSACTION_ID);
                Iterator it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Commodity commodity2 = (Commodity) it.next();
                        if (string != null && string.equals(commodity2.f169684r)) {
                            b(commodity2, jSONObject2, i16);
                            break;
                        }
                    }
                }
            }
        }
    }

    public static Orders g(JSONObject jSONObject, Orders orders) {
        if (jSONObject == null || orders == null) {
            m2.s("MicroMsg.Orders", "oldOrders is null", null);
        } else {
            try {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("appservice");
                if (jSONObjectOptJSONObject != null) {
                    orders.f169669y = jSONObjectOptJSONObject.optString("app_recommend_desc");
                    orders.f169671z = jSONObjectOptJSONObject.optString("app_telephone");
                    orders.A = jSONObjectOptJSONObject.optInt("recommend_level", 2);
                    orders.D = jSONObjectOptJSONObject.optString("share_to_friends_url");
                }
                f(jSONObject, orders, orders.A);
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("extinfo");
                if (jSONObjectOptJSONObject2 != null) {
                    orders.E = jSONObjectOptJSONObject2.optLong("fetch_pre_arrive_time") * 1000;
                    orders.F = jSONObjectOptJSONObject2.optString("fetch_pre_arrive_time_wording");
                }
                orders.V = jSONObject.optInt("is_use_new_paid_succ_page", 0);
                orders.W = jSONObject.optString("pay_succ_btn_wording");
                orders.Y = jSONObject.optInt("is_jsapi_close_page");
                orders.f169653p0 = jSONObject.optString("jsapi_tinyapp_username");
                orders.f169668x0 = jSONObject.optString("jsapi_tinyapp_path");
                h(orders, jSONObject);
            } catch (JSONException e16) {
                m2.n("MicroMsg.Orders", e16, "", new Object[0]);
            }
        }
        return orders;
    }

    public static void h(Orders orders, JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                int iOptInt = jSONObject.optInt("is_use_show_info", 0);
                orders.X = iOptInt;
                m2.j("MicroMsg.Orders", "is_use_show_info: %s", Integer.valueOf(iOptInt));
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("show_info");
                if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                    return;
                }
                m2.j("MicroMsg.Orders", "showInfo size: %s", Integer.valueOf(jSONArrayOptJSONArray.length()));
                orders.Z = new ArrayList();
                for (int i16 = 0; i16 < jSONArrayOptJSONArray.length(); i16++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i16);
                    if (jSONObjectOptJSONObject != null) {
                        ShowInfo showInfo = new ShowInfo();
                        showInfo.f169775d = jSONObjectOptJSONObject.optString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
                        showInfo.f169776e = jSONObjectOptJSONObject.optString("value");
                        showInfo.f169777f = jSONObjectOptJSONObject.optString("name_color");
                        showInfo.f169778g = jSONObjectOptJSONObject.optString("value_color");
                        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("value_attr");
                        if (jSONObjectOptJSONObject2 != null) {
                            showInfo.f169779h = jSONObjectOptJSONObject2.optInt("link_type");
                            showInfo.f169780i = jSONObjectOptJSONObject2.optString("link_weapp");
                            showInfo.f169781m = jSONObjectOptJSONObject2.optString("link_addr");
                            showInfo.f169782n = jSONObjectOptJSONObject2.optString("link_url");
                            showInfo.f169783o = jSONObjectOptJSONObject2.optInt("text_attr");
                        }
                        if (!x8.K0(showInfo.f169775d) || !x8.K0(showInfo.f169776e)) {
                            orders.Z.add(showInfo);
                        }
                    }
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.Orders", e16, "parseShowInfo error", new Object[0]);
            }
        }
    }

    public static void i(JSONObject jSONObject, Orders orders) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("bindqueryresp");
        if (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("simple_cashier_info")) == null) {
            return;
        }
        SimpleCashierInfo simpleCashierInfo = new SimpleCashierInfo();
        orders.f169664u1 = simpleCashierInfo;
        simpleCashierInfo.f169784d = jSONObjectOptJSONObject.optInt("use_simple_cashier");
        orders.f169664u1.f169785e = jSONObjectOptJSONObject.optString("bank_type");
        orders.f169664u1.f169786f = jSONObjectOptJSONObject.optString("bind_serial");
    }

    public static HashSet l(String str) {
        HashSet hashSet = new HashSet();
        if (!x8.K0(str)) {
            for (String str2 : str.split("\\|")) {
                hashSet.add(str2);
            }
            if (hashSet.size() > 0) {
                hashSet.retainAll(hashSet);
            } else {
                hashSet.clear();
            }
        }
        return hashSet;
    }

    public static void m(JSONObject jSONObject, Orders orders) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("bindqueryresp");
        if (jSONObjectOptJSONObject == null) {
            m2.e("MicroMsg.Orders", "bindqueryresp is null ", null);
            return;
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("user_info");
        if (jSONObjectOptJSONObject2 == null) {
            m2.e("MicroMsg.Orders", "user_info is null ", null);
            return;
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("touch_info");
        if (jSONObjectOptJSONObject3 == null) {
            m2.e("MicroMsg.Orders", "touch_info is null ", null);
            return;
        }
        orders.I = ((o) j1.s(o.class)).T4() || ((o) j1.s(o.class)).E0() ? jSONObjectOptJSONObject3.optInt("use_touch_pay", 0) : 0;
        orders.L = jSONObjectOptJSONObject3.optString("touch_forbidword");
        String strOptString = jSONObjectOptJSONObject3.optString("touch_challenge");
        boolean z16 = 1 == jSONObjectOptJSONObject3.optInt("need_change_auth_key");
        orders.f169641J = strOptString;
        orders.K = z16;
        d2 d2Var = d2.IML;
        d2Var.f205292d = strOptString;
        d2Var.f205294f = z16;
        m2.j("MicroMsg.Orders", "hy: use_touch_pay is %s, challenge is: %s, is need change: %b", Integer.valueOf(orders.I), strOptString, Boolean.valueOf(z16));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "reqKey:" + this.f169643e + "\ntoken" + this.f169644f + "\nnum" + this.f169645g + "\ntotalFee" + this.f169646h + "\n";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeLong(this.f169642d);
        parcel.writeString(this.f169643e);
        parcel.writeString(this.f169644f);
        parcel.writeString(this.f169645g);
        parcel.writeDouble(this.f169646h);
        parcel.writeInt(this.f169647i);
        parcel.writeString(this.f169649m);
        parcel.writeDouble(this.f169650n);
        parcel.writeDouble(this.f169651o);
        parcel.writeInt(this.f169652p);
        parcel.writeString(this.f169655q);
        parcel.writeString(this.f169657r);
        parcel.writeInt(this.f169659s);
        parcel.writeString(this.f169661t);
        parcel.writeString(this.f169663u);
        parcel.writeString(this.f169665v);
        parcel.writeString(this.f169666w);
        parcel.writeString(this.f169667x);
        parcel.writeString(this.f169669y);
        parcel.writeString(this.f169671z);
        parcel.writeInt(this.A);
        parcel.writeInt(this.B ? 1 : 0);
        parcel.writeString(this.C);
        parcel.writeString(this.D);
        parcel.writeLong(this.E);
        parcel.writeString(this.F);
        parcel.writeTypedList(this.M);
        parcel.writeString(this.G);
        parcel.writeInt(this.I);
        parcel.writeString(this.L);
        parcel.writeParcelable(this.S, 1);
        parcel.writeInt(this.T);
        parcel.writeInt(this.U);
        parcel.writeInt(this.Y);
        parcel.writeString(this.f169668x0);
        parcel.writeString(this.f169653p0);
        parcel.writeInt(this.X);
        parcel.writeTypedList(this.Z);
        parcel.writeParcelable(this.f169664u1, 1);
        parcel.writeString(this.f169641J);
        parcel.writeInt(this.K ? 1 : 0);
    }

    public static class DeductInfo implements Parcelable {
        public static final Parcelable.Creator<DeductInfo> CREATOR = new c();

        /* renamed from: d */
        public String f169693d;

        /* renamed from: e */
        public String f169694e;

        /* renamed from: f */
        public int f169695f;

        /* renamed from: g */
        public String f169696g;

        /* renamed from: h */
        public List f169697h = new ArrayList();

        /* renamed from: i */
        public int f169698i;

        /* renamed from: m */
        public int f169699m;

        /* renamed from: n */
        public String f169700n;

        /* renamed from: o */
        public String f169701o;

        /* renamed from: p */
        public String f169702p;

        /* renamed from: q */
        public String f169703q;

        public DeductInfo() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeString(this.f169693d);
            parcel.writeString(this.f169694e);
            parcel.writeInt(this.f169695f);
            parcel.writeString(this.f169696g);
            parcel.writeInt(this.f169698i);
            parcel.writeTypedList(this.f169697h);
            parcel.writeInt(this.f169699m);
            parcel.writeString(this.f169700n);
            parcel.writeString(this.f169701o);
            parcel.writeString(this.f169702p);
            parcel.writeString(this.f169703q);
        }

        public DeductInfo(Parcel parcel) {
            this.f169693d = parcel.readString();
            this.f169694e = parcel.readString();
            this.f169695f = parcel.readInt();
            this.f169696g = parcel.readString();
            this.f169698i = parcel.readInt();
            parcel.readTypedList(this.f169697h, DeductShowInfo.CREATOR);
            this.f169699m = parcel.readInt();
            this.f169700n = parcel.readString();
            this.f169701o = parcel.readString();
            this.f169702p = parcel.readString();
            this.f169703q = parcel.readString();
        }
    }

    public static class Commodity implements Parcelable {
        public static final Parcelable.Creator<Commodity> CREATOR = new b();
        public List A;
        public String B;
        public String C;
        public RecommendTinyAppInfo D;
        public FinderInfo E;
        public LeadTailViewInfo F;
        public RemarksInfo G;
        public List H;
        public boolean I;

        /* renamed from: J */
        public final w0 f169672J;

        /* renamed from: d */
        public String f169673d;

        /* renamed from: e */
        public String f169674e;

        /* renamed from: f */
        public String f169675f;

        /* renamed from: g */
        public String f169676g;

        /* renamed from: h */
        public String f169677h;

        /* renamed from: i */
        public String f169678i;

        /* renamed from: m */
        public double f169679m;

        /* renamed from: n */
        public double f169680n;

        /* renamed from: o */
        public String f169681o;

        /* renamed from: p */
        public String f169682p;

        /* renamed from: q */
        public int f169683q;

        /* renamed from: r */
        public String f169684r;

        /* renamed from: s */
        public String f169685s;

        /* renamed from: t */
        public String f169686t;

        /* renamed from: u */
        public String f169687u;

        /* renamed from: v */
        public String f169688v;

        /* renamed from: w */
        public String f169689w;

        /* renamed from: x */
        public String f169690x;

        /* renamed from: y */
        public String f169691y;

        /* renamed from: z */
        public int f169692z;

        public Commodity() {
            this.f169679m = 0.0d;
            this.f169680n = 0.0d;
            this.A = new ArrayList();
            this.D = null;
            this.E = null;
            this.F = null;
            this.H = new ArrayList();
            this.I = false;
            this.f169672J = new w0();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeString(this.f169673d);
            parcel.writeString(this.f169674e);
            parcel.writeString(this.f169675f);
            parcel.writeString(this.f169676g);
            parcel.writeString(this.f169677h);
            parcel.writeString(this.f169678i);
            parcel.writeDouble(this.f169679m);
            parcel.writeString(this.f169681o);
            parcel.writeString(this.f169682p);
            parcel.writeInt(this.f169683q);
            parcel.writeString(this.f169684r);
            parcel.writeString(this.f169685s);
            parcel.writeString(this.f169686t);
            parcel.writeString(this.f169687u);
            parcel.writeString(this.f169689w);
            parcel.writeString(this.f169690x);
            parcel.writeString(this.f169691y);
            parcel.writeTypedList(this.A);
            parcel.writeString(this.B);
            parcel.writeString(this.C);
            parcel.writeParcelable(this.D, 0);
            parcel.writeParcelable(this.E, 0);
            parcel.writeParcelable(this.F, 0);
            parcel.writeTypedList(this.H);
            parcel.writeParcelable(this.G, 0);
            parcel.writeByte(this.I ? (byte) 1 : (byte) 0);
        }

        public Commodity(Parcel parcel) {
            this.f169679m = 0.0d;
            this.f169680n = 0.0d;
            this.A = new ArrayList();
            this.D = null;
            this.E = null;
            this.F = null;
            this.H = new ArrayList();
            this.I = false;
            this.f169672J = new w0();
            this.f169673d = parcel.readString();
            this.f169674e = parcel.readString();
            this.f169675f = parcel.readString();
            this.f169676g = parcel.readString();
            this.f169677h = parcel.readString();
            this.f169678i = parcel.readString();
            this.f169679m = parcel.readDouble();
            this.f169681o = parcel.readString();
            this.f169682p = parcel.readString();
            this.f169683q = parcel.readInt();
            this.f169684r = parcel.readString();
            this.f169685s = parcel.readString();
            this.f169686t = parcel.readString();
            this.f169687u = parcel.readString();
            this.f169689w = parcel.readString();
            this.f169690x = parcel.readString();
            this.f169691y = parcel.readString();
            parcel.readTypedList(this.A, DiscountInfo.CREATOR);
            this.B = parcel.readString();
            this.C = parcel.readString();
            this.D = (RecommendTinyAppInfo) parcel.readParcelable(RecommendTinyAppInfo.class.getClassLoader());
            this.E = (FinderInfo) parcel.readParcelable(FinderInfo.class.getClassLoader());
            this.F = (LeadTailViewInfo) parcel.readParcelable(LeadTailViewInfo.class.getClassLoader());
            parcel.readTypedList(this.H, Promotions.CREATOR);
            this.G = (RemarksInfo) parcel.readParcelable(RemarksInfo.class.getClassLoader());
            this.I = parcel.readByte() != 0;
        }
    }

    public Orders(Parcel parcel) {
        this.f169643e = "";
        this.f169644f = "";
        this.f169645g = "0";
        this.f169646h = 0.0d;
        this.f169651o = 0.0d;
        this.B = false;
        this.C = "";
        this.D = "";
        this.E = 0L;
        this.F = "";
        this.H = new HashSet();
        this.I = 0;
        this.L = "";
        this.M = new ArrayList();
        this.N = new j0();
        this.P = 0;
        this.Q = "";
        this.R = "";
        this.T = 0;
        this.U = 0;
        this.V = 0;
        this.W = "";
        this.X = 0;
        this.Y = 0;
        this.Z = new ArrayList();
        this.f169653p0 = "";
        this.f169668x0 = "";
        this.field_infos = new ArrayList<>();
        this.f169670y0 = "";
        this.f169656q1 = "";
        this.f169642d = parcel.readLong();
        this.f169643e = parcel.readString();
        this.f169644f = parcel.readString();
        this.f169645g = parcel.readString();
        this.f169646h = parcel.readDouble();
        this.f169647i = parcel.readInt();
        this.f169649m = parcel.readString();
        this.f169650n = parcel.readDouble();
        this.f169651o = parcel.readDouble();
        this.f169652p = parcel.readInt();
        this.f169655q = parcel.readString();
        this.f169657r = parcel.readString();
        this.f169659s = parcel.readInt();
        this.f169661t = parcel.readString();
        this.f169663u = parcel.readString();
        this.f169665v = parcel.readString();
        this.f169666w = parcel.readString();
        this.f169667x = parcel.readString();
        this.f169669y = parcel.readString();
        this.f169671z = parcel.readString();
        this.A = parcel.readInt();
        this.B = parcel.readInt() == 1;
        this.C = parcel.readString();
        this.D = parcel.readString();
        this.E = parcel.readLong();
        this.F = parcel.readString();
        parcel.readTypedList(this.M, Commodity.CREATOR);
        String string = parcel.readString();
        this.G = string;
        this.H = l(string);
        this.I = parcel.readInt();
        this.L = parcel.readString();
        this.S = (DeductInfo) parcel.readParcelable(DeductInfo.class.getClassLoader());
        this.T = parcel.readInt();
        this.U = parcel.readInt();
        this.Y = parcel.readInt();
        this.f169668x0 = parcel.readString();
        this.f169653p0 = parcel.readString();
        this.X = parcel.readInt();
        parcel.readTypedList(this.Z, ShowInfo.CREATOR);
        this.f169664u1 = (SimpleCashierInfo) parcel.readParcelable(SimpleCashierInfo.class.getClassLoader());
        this.f169641J = parcel.readString();
        this.K = parcel.readInt() == 1;
    }
}

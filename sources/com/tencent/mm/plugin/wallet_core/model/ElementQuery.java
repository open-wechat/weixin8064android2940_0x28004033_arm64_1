package com.tencent.mm.plugin.wallet_core.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.r1;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import rf4.v;

/* loaded from: classes10.dex */
public class ElementQuery implements Parcelable {
    public static final Parcelable.Creator<ElementQuery> CREATOR = new v();
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public String f169614J;
    public String K;
    public List L;
    public boolean M;
    public String N;
    public int P;
    public ArrayList Q;
    public boolean R;

    /* renamed from: d, reason: collision with root package name */
    public final String f169615d;

    /* renamed from: e, reason: collision with root package name */
    public String f169616e;

    /* renamed from: f, reason: collision with root package name */
    public String f169617f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f169618g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f169619h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f169620i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f169621m;

    /* renamed from: n, reason: collision with root package name */
    public String f169622n;

    /* renamed from: o, reason: collision with root package name */
    public String f169623o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f169624p;

    /* renamed from: q, reason: collision with root package name */
    public int f169625q;

    /* renamed from: r, reason: collision with root package name */
    public int f169626r;

    /* renamed from: s, reason: collision with root package name */
    public String f169627s;

    /* renamed from: t, reason: collision with root package name */
    public String f169628t;

    /* renamed from: u, reason: collision with root package name */
    public String f169629u;

    /* renamed from: v, reason: collision with root package name */
    public String f169630v;

    /* renamed from: w, reason: collision with root package name */
    public String f169631w;

    /* renamed from: x, reason: collision with root package name */
    public String f169632x;

    /* renamed from: y, reason: collision with root package name */
    public String f169633y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f169634z;

    public ElementQuery() {
        this.L = null;
        this.R = false;
    }

    public List a() {
        List list = this.L;
        if (list != null) {
            return list;
        }
        if (x8.K0(this.f169614J)) {
            return null;
        }
        this.L = new ArrayList();
        for (String str : this.f169614J.split("\\|")) {
            int iO = x8.O(str, 0);
            if (iO > 0) {
                this.L.add(Integer.valueOf(iO));
            }
        }
        return this.L;
    }

    public boolean b() {
        return 1 == this.f169626r;
    }

    public boolean c() {
        String str = this.f169629u;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        return "0".equals(str.trim());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void d(JSONObject jSONObject) {
        this.f169616e = jSONObject.optString("bank_name");
        this.f169627s = jSONObject.optString("bank_type");
        this.f169628t = jSONObject.optString("bankacc_type_name");
        this.f169630v = jSONObject.optString("bank_phone");
        this.f169633y = jSONObject.optString("forbid_word");
        this.f169632x = jSONObject.optString("bank_recommend_desc");
        this.f169631w = jSONObject.optString("bank_app_user_name");
        this.f169626r = jSONObject.optInt("bankacc_type", 1);
        this.f169618g = r1.m0(jSONObject, "canModifyName");
        this.f169619h = r1.m0(jSONObject, "canModifyCreID");
        this.f169624p = "0".equals(jSONObject.optString("is_sure"));
        this.f169620i = "1".equals(jSONObject.optString("needCVV"));
        this.f169621m = "1".equals(jSONObject.optString("needValiDate"));
        this.f169617f = jSONObject.optString("time_stamp");
        this.f169623o = jSONObject.optString("uesr_name");
        this.f169629u = jSONObject.optString("bank_flag");
        this.f169634z = r1.m0(jSONObject, "needFirstName");
        this.A = r1.m0(jSONObject, "needLastName");
        this.B = r1.m0(jSONObject, "needCountry");
        this.C = r1.m0(jSONObject, "needArea");
        this.D = r1.m0(jSONObject, "needCity");
        this.E = r1.m0(jSONObject, "needAddress");
        this.F = r1.m0(jSONObject, "needZip");
        this.G = r1.m0(jSONObject, "needPhone");
        this.H = r1.m0(jSONObject, "needEmail");
        this.M = r1.m0(jSONObject, "needShowProtocol");
        this.f169614J = jSONObject.optString("support_cre_type");
        this.f169622n = jSONObject.optString("cre_id");
        int iOptInt = jSONObject.optInt("bank_card_tag", 1);
        this.I = iOptInt;
        if (iOptInt == 1) {
            if (!r1.m0(jSONObject, "IsSaveYfq")) {
                this.f169625q = 0;
            } else if (r1.m0(jSONObject, "canReturnYfq")) {
                this.f169625q = 4;
            } else {
                this.f169625q = 3;
            }
        } else if (jSONObject.optInt("auth_mode") == 1) {
            this.f169625q = 1;
        } else {
            this.f169625q = 2;
        }
        String strOptString = jSONObject.optString("support_micropay");
        if (TextUtils.isEmpty(strOptString) || "1".equals(strOptString)) {
            this.R = true;
        } else if ("0".equals(strOptString)) {
            this.R = false;
        }
        this.K = jSONObject.optString("arrive_type");
        this.N = jSONObject.optString("pre_auth_word");
        this.P = jSONObject.optInt("support_foreign_mobile", 0);
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("cre_rule_array");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i16 = 0; i16 < length; i16++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i16);
                CreExtInfo creExtInfo = null;
                if (jSONObjectOptJSONObject != null) {
                    CreTypeRuleInfo creTypeRuleInfo = new CreTypeRuleInfo();
                    creTypeRuleInfo.f169595d = jSONObjectOptJSONObject.optInt("support_cre_type", 0);
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("cre_need_info");
                    if (jSONObjectOptJSONObject2 != null) {
                        creExtInfo = new CreExtInfo();
                        creExtInfo.f169591d = jSONObjectOptJSONObject2.optInt("need_creid_renewal", 0);
                        creExtInfo.f169592e = jSONObjectOptJSONObject2.optInt("need_birth_date", 0);
                        creExtInfo.f169593f = jSONObjectOptJSONObject2.optInt("need_cre_expire_date", 0);
                        creExtInfo.f169594g = jSONObjectOptJSONObject2.optInt("need_show_cre_type", 0);
                    }
                    creTypeRuleInfo.f169596e = creExtInfo;
                    creExtInfo = creTypeRuleInfo;
                }
                if (creExtInfo != null) {
                    arrayList.add(creExtInfo);
                }
            }
        }
        this.Q = arrayList;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        boolean z16 = x8.f182599a;
        String str = this.f169615d;
        parcel.writeString(str == null ? "" : str);
        String str2 = this.f169616e;
        if (str2 == null) {
            str2 = "";
        }
        parcel.writeString(str2);
        String str3 = this.f169617f;
        if (str3 == null) {
            str3 = "";
        }
        parcel.writeString(str3);
        parcel.writeInt(this.f169618g ? 1 : 0);
        parcel.writeInt(this.f169619h ? 1 : 0);
        parcel.writeInt(this.f169620i ? 1 : 0);
        parcel.writeInt(this.f169621m ? 1 : 0);
        String str4 = this.f169623o;
        if (str4 == null) {
            str4 = "";
        }
        parcel.writeString(str4);
        if (str == null) {
            str = "";
        }
        parcel.writeString(str);
        parcel.writeInt(this.f169624p ? 1 : 0);
        parcel.writeInt(this.f169625q);
        parcel.writeInt(this.f169626r);
        String str5 = this.f169627s;
        if (str5 == null) {
            str5 = "";
        }
        parcel.writeString(str5);
        String str6 = this.f169628t;
        if (str6 == null) {
            str6 = "";
        }
        parcel.writeString(str6);
        String str7 = this.f169629u;
        if (str7 == null) {
            str7 = "";
        }
        parcel.writeString(str7);
        String str8 = this.f169630v;
        if (str8 == null) {
            str8 = "";
        }
        parcel.writeString(str8);
        String str9 = this.f169633y;
        if (str9 == null) {
            str9 = "";
        }
        parcel.writeString(str9);
        String str10 = this.f169632x;
        if (str10 == null) {
            str10 = "";
        }
        parcel.writeString(str10);
        String str11 = this.f169631w;
        parcel.writeString(str11 != null ? str11 : "");
        parcel.writeInt(this.f169634z ? 1 : 0);
        parcel.writeInt(this.A ? 1 : 0);
        parcel.writeInt(this.B ? 1 : 0);
        parcel.writeInt(this.C ? 1 : 0);
        parcel.writeInt(this.D ? 1 : 0);
        parcel.writeInt(this.E ? 1 : 0);
        parcel.writeInt(this.G ? 1 : 0);
        parcel.writeInt(this.F ? 1 : 0);
        parcel.writeInt(this.H ? 1 : 0);
        parcel.writeInt(this.I);
        parcel.writeString(this.f169614J);
        parcel.writeInt(this.R ? 1 : 0);
        parcel.writeString(this.K);
        parcel.writeInt(this.M ? 1 : 0);
        parcel.writeString(this.N);
        parcel.writeInt(this.P);
        parcel.writeList(this.Q);
    }

    public ElementQuery(Parcel parcel) {
        this.L = null;
        this.R = false;
        this.f169615d = parcel.readString();
        this.f169616e = parcel.readString();
        this.f169617f = parcel.readString();
        this.f169618g = 1 == parcel.readInt();
        this.f169619h = 1 == parcel.readInt();
        this.f169620i = 1 == parcel.readInt();
        this.f169621m = 1 == parcel.readInt();
        this.f169623o = parcel.readString();
        this.f169615d = parcel.readString();
        this.f169624p = 1 == parcel.readInt();
        this.f169625q = parcel.readInt();
        this.f169626r = parcel.readInt();
        this.f169627s = parcel.readString();
        this.f169628t = parcel.readString();
        this.f169629u = parcel.readString();
        this.f169630v = parcel.readString();
        this.f169633y = parcel.readString();
        this.f169632x = parcel.readString();
        this.f169631w = parcel.readString();
        this.f169634z = 1 == parcel.readInt();
        this.A = 1 == parcel.readInt();
        this.B = 1 == parcel.readInt();
        this.C = 1 == parcel.readInt();
        this.D = 1 == parcel.readInt();
        this.E = 1 == parcel.readInt();
        this.G = 1 == parcel.readInt();
        this.F = 1 == parcel.readInt();
        this.H = 1 == parcel.readInt();
        this.I = parcel.readInt();
        this.f169614J = parcel.readString();
        this.R = 1 == parcel.readInt();
        this.K = parcel.readString();
        this.M = 1 == parcel.readInt();
        this.N = parcel.readString();
        this.P = parcel.readInt();
        this.Q = parcel.readArrayList(CreTypeRuleInfo.class.getClassLoader());
    }
}

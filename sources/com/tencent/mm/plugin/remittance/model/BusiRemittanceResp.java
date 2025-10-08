package com.tencent.mm.plugin.remittance.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import gl.d4;
import java.io.IOException;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.an;
import wq4.au6;
import wq4.bu6;
import wq4.cu6;
import wq4.jj0;
import wq4.kj0;
import wq4.mm0;
import wq4.nm0;

/* loaded from: classes10.dex */
public class BusiRemittanceResp implements Parcelable {
    public static final Parcelable.Creator<BusiRemittanceResp> CREATOR = new c();

    /* renamed from: d, reason: collision with root package name */
    public final int f147446d;

    /* renamed from: e, reason: collision with root package name */
    public final String f147447e;

    /* renamed from: f, reason: collision with root package name */
    public final String f147448f;

    /* renamed from: g, reason: collision with root package name */
    public final int f147449g;

    /* renamed from: h, reason: collision with root package name */
    public final String f147450h;

    /* renamed from: i, reason: collision with root package name */
    public final String f147451i;

    /* renamed from: m, reason: collision with root package name */
    public final List f147452m;

    /* renamed from: n, reason: collision with root package name */
    public final an f147453n;

    /* renamed from: o, reason: collision with root package name */
    public final bu6 f147454o;

    /* renamed from: p, reason: collision with root package name */
    public final int f147455p;

    /* renamed from: q, reason: collision with root package name */
    public final int f147456q;

    /* renamed from: r, reason: collision with root package name */
    public final String f147457r;

    /* renamed from: s, reason: collision with root package name */
    public final String f147458s;

    /* renamed from: t, reason: collision with root package name */
    public final int f147459t;

    /* renamed from: u, reason: collision with root package name */
    public final kj0 f147460u;

    /* renamed from: v, reason: collision with root package name */
    public final String f147461v;

    /* renamed from: w, reason: collision with root package name */
    public final String f147462w;

    /* renamed from: x, reason: collision with root package name */
    public final Boolean f147463x;

    public BusiRemittanceResp(JSONObject jSONObject) throws JSONException {
        this.f147446d = 0;
        this.f147447e = "";
        this.f147448f = "";
        this.f147452m = new LinkedList();
        this.f147455p = 0;
        this.f147456q = 0;
        this.f147459t = 400;
        this.f147446d = jSONObject.optInt("show_photo", 0);
        this.f147447e = jSONObject.optString("photo_url", "");
        this.f147448f = jSONObject.optString("favor_desc", "");
        this.f147449g = jSONObject.optInt("scan_scene", 0);
        this.f147450h = jSONObject.optString("favor_req_sign", "");
        this.f147451i = jSONObject.optString("favor_req_extend", "");
        this.f147457r = jSONObject.optString("paying_rcvr_info", "");
        this.f147458s = jSONObject.optString("succpage_rcvr_info", "");
        this.f147455p = jSONObject.optInt("get_favor_flag", 0);
        this.f147456q = jSONObject.optInt("photo_style", 0);
        this.f147459t = jSONObject.optInt("get_favor_interval", 400);
        this.f147452m = b.b(jSONObject.optJSONArray("favor_list"));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("favor_comm_resp");
        if (jSONObjectOptJSONObject != null) {
            an anVar = new an();
            this.f147453n = anVar;
            anVar.f394909f = jSONObjectOptJSONObject.optString("default_fav_compose_id");
            anVar.f394907d = b.b(jSONObjectOptJSONObject.optJSONArray("favor_info_list"));
            anVar.f394910g = jSONObjectOptJSONObject.optString("favor_resp_sign");
            anVar.f394911h = jSONObjectOptJSONObject.optString("no_compose_wording");
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("favor_compose_result_list");
            LinkedList linkedList = new LinkedList();
            if (jSONArrayOptJSONArray != null) {
                for (int i16 = 0; i16 < jSONArrayOptJSONArray.length(); i16++) {
                    try {
                        JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i16);
                        mm0 mm0Var = new mm0();
                        mm0Var.f405019d = jSONObject2.optString("favor_compose_id");
                        mm0Var.f405021f = jSONObject2.optLong("show_favor_amount");
                        mm0Var.f405022g = jSONObject2.optLong("show_pay_amount");
                        mm0Var.f405023h = jSONObject2.optString("total_favor_amount");
                        mm0Var.f405024i = jSONObject2.optString("favor_desc");
                        mm0Var.f405025m = jSONObject2.optLong("compose_sort_flag");
                        mm0Var.f405026n = jSONObject2.optString("extend_str");
                        mm0Var.f405020e = b.b(jSONObject2.optJSONArray("favor_info_list"));
                        linkedList.add(mm0Var);
                    } catch (Exception e16) {
                        m2.n("MicroMsg.BusiFavorInfoParser", e16, "", new Object[0]);
                    }
                }
            }
            anVar.f394908e = linkedList;
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("notice");
        if (jSONObjectOptJSONObject2 != null) {
            bu6 bu6Var = new bu6();
            this.f147454o = bu6Var;
            bu6Var.f395923d = jSONObjectOptJSONObject2.optInt("is_show_notice");
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("text_info");
            cu6 cu6Var = new cu6();
            jSONObjectOptJSONObject3 = jSONObjectOptJSONObject3 == null ? new JSONObject() : jSONObjectOptJSONObject3;
            cu6Var.f396781d = jSONObjectOptJSONObject3.optString("wording");
            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("jump_info");
            au6 au6Var = new au6();
            jSONObjectOptJSONObject4 = jSONObjectOptJSONObject4 == null ? new JSONObject() : jSONObjectOptJSONObject4;
            au6Var.f395113d = jSONObjectOptJSONObject4.optInt("type");
            au6Var.f395114e = jSONObjectOptJSONObject4.optString("url");
            au6Var.f395115f = jSONObjectOptJSONObject4.optString(d4.COL_USERNAME);
            au6Var.f395116g = jSONObjectOptJSONObject4.optString("pagepath");
            cu6Var.f396782e = au6Var;
            bu6Var.f395924e = cu6Var;
            bu6Var.f395925f = jSONObjectOptJSONObject2.optString("text_color");
            bu6Var.f395926g = jSONObjectOptJSONObject2.optString("text_dark_color");
            bu6Var.f395927h = jSONObjectOptJSONObject2.optString("lefticon");
            bu6Var.f395928i = jSONObjectOptJSONObject2.optString("lefticon_dark");
            bu6Var.f395929m = jSONObjectOptJSONObject2.optString("righticon");
            bu6Var.f395930n = jSONObjectOptJSONObject2.optString("righticon_dark");
        }
        JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("extra_buy");
        if (jSONObjectOptJSONObject5 != null) {
            kj0 kj0Var = new kj0();
            this.f147460u = kj0Var;
            kj0Var.f403177d = jSONObjectOptJSONObject5.optString("select_wording");
            kj0Var.f403178e = jSONObjectOptJSONObject5.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject5.optJSONArray("extra_buy_detail_infos");
            LinkedList linkedList2 = new LinkedList();
            if (jSONArrayOptJSONArray2 != null) {
                for (int i17 = 0; i17 < jSONArrayOptJSONArray2.length(); i17++) {
                    try {
                        JSONObject jSONObject3 = jSONArrayOptJSONArray2.getJSONObject(i17);
                        jj0 jj0Var = new jj0();
                        jj0Var.f402424d = jSONObject3.optLong("extra_buy_id");
                        jj0Var.f402425e = jSONObject3.optString("extra_buy_name");
                        jj0Var.f402426f = jSONObject3.optLong("good_original_price");
                        jj0Var.f402427g = jSONObject3.optLong("good_add_price");
                        jj0Var.f402428h = jSONObject3.optString("extra_buy_good_name");
                        jj0Var.f402429i = jSONObject3.optString("extra_buy_good_pic");
                        jj0Var.f402430m = jSONObject3.optInt("unavailable");
                        jj0Var.f402431n = jSONObject3.optString("unavailable_reason");
                        jj0Var.f402432o = jSONObject3.optBoolean("selected");
                        linkedList2.add(jj0Var);
                    } catch (Exception e17) {
                        m2.n("MicroMsg.BusiExtraBuyInfoParser", e17, "", new Object[0]);
                    }
                }
            }
            kj0Var.f403179f = linkedList2;
        }
        this.f147461v = jSONObject.optString("favor_title");
        this.f147462w = jSONObject.optString("extra_buy_title");
        this.f147463x = Boolean.valueOf(jSONObject.optBoolean("enable_union_pay"));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f147446d);
        parcel.writeString(this.f147447e);
        parcel.writeString(this.f147448f);
        parcel.writeInt(this.f147449g);
        parcel.writeString(this.f147450h);
        parcel.writeString(this.f147451i);
        parcel.writeInt(this.f147455p);
        parcel.writeInt(this.f147456q);
        parcel.writeString(this.f147457r);
        parcel.writeString(this.f147458s);
        parcel.writeInt(this.f147459t);
        List list = this.f147452m;
        parcel.writeInt(((LinkedList) list).size());
        if (((LinkedList) list).size() > 0) {
            for (int i17 = 0; i17 < ((LinkedList) list).size(); i17++) {
                byte[] byteArray = new byte[0];
                try {
                    byteArray = ((nm0) ((LinkedList) list).get(i17)).toByteArray();
                } catch (Exception e16) {
                    m2.n("MicroMsg.BusiRemittanceResp", e16, "", new Object[0]);
                }
                parcel.writeInt(byteArray.length);
                if (byteArray.length > 0) {
                    parcel.writeByteArray(byteArray);
                }
            }
        }
        byte[] byteArray2 = new byte[0];
        an anVar = this.f147453n;
        if (anVar != null) {
            try {
                byteArray2 = anVar.toByteArray();
            } catch (IOException e17) {
                m2.n("MicroMsg.BusiRemittanceResp", e17, "", new Object[0]);
            }
        }
        parcel.writeInt(byteArray2.length);
        if (byteArray2.length > 0) {
            parcel.writeByteArray(byteArray2);
        }
        byte[] byteArray3 = new byte[0];
        bu6 bu6Var = this.f147454o;
        if (bu6Var != null) {
            try {
                byteArray3 = bu6Var.toByteArray();
            } catch (IOException e18) {
                m2.n("MicroMsg.BusiRemittanceResp", e18, "", new Object[0]);
            }
        }
        parcel.writeInt(byteArray3.length);
        if (byteArray3.length > 0) {
            parcel.writeByteArray(byteArray3);
        }
        byte[] byteArray4 = new byte[0];
        kj0 kj0Var = this.f147460u;
        if (kj0Var != null) {
            try {
                byteArray4 = kj0Var.toByteArray();
            } catch (Exception e19) {
                m2.n("MicroMsg.BusiRemittanceResp", e19, "", new Object[0]);
            }
        }
        parcel.writeInt(byteArray4.length);
        if (byteArray4.length > 0) {
            parcel.writeByteArray(byteArray4);
        }
        parcel.writeString(this.f147461v);
        parcel.writeString(this.f147462w);
        parcel.writeInt(this.f147463x.booleanValue() ? 1 : 0);
    }

    public BusiRemittanceResp(Parcel parcel) {
        this.f147446d = 0;
        this.f147447e = "";
        this.f147448f = "";
        this.f147452m = new LinkedList();
        this.f147455p = 0;
        this.f147456q = 0;
        this.f147459t = 400;
        this.f147446d = parcel.readInt();
        this.f147447e = parcel.readString();
        this.f147448f = parcel.readString();
        this.f147449g = parcel.readInt();
        this.f147450h = parcel.readString();
        this.f147451i = parcel.readString();
        this.f147455p = parcel.readInt();
        this.f147456q = parcel.readInt();
        this.f147457r = parcel.readString();
        this.f147458s = parcel.readString();
        this.f147459t = parcel.readInt();
        this.f147452m = new LinkedList();
        int i16 = parcel.readInt();
        for (int i17 = 0; i17 < i16; i17++) {
            int i18 = parcel.readInt();
            if (i18 > 0) {
                byte[] bArr = new byte[i18];
                parcel.readByteArray(bArr);
                try {
                    nm0 nm0Var = new nm0();
                    nm0Var.parseFrom(bArr);
                    this.f147452m.add(nm0Var);
                } catch (Exception e16) {
                    m2.n("MicroMsg.BusiRemittanceResp", e16, "", new Object[0]);
                }
            }
        }
        int i19 = parcel.readInt();
        if (i19 > 0) {
            byte[] bArr2 = new byte[i19];
            parcel.readByteArray(bArr2);
            an anVar = new an();
            this.f147453n = anVar;
            try {
                anVar.parseFrom(bArr2);
            } catch (Exception e17) {
                m2.n("MicroMsg.BusiRemittanceResp", e17, "", new Object[0]);
            }
        }
        int i26 = parcel.readInt();
        if (i26 > 0) {
            byte[] bArr3 = new byte[i26];
            parcel.readByteArray(bArr3);
            bu6 bu6Var = new bu6();
            this.f147454o = bu6Var;
            try {
                bu6Var.parseFrom(bArr3);
            } catch (Exception e18) {
                m2.n("MicroMsg.BusiRemittanceResp", e18, "", new Object[0]);
            }
        }
        int i27 = parcel.readInt();
        if (i27 > 0) {
            byte[] bArr4 = new byte[i27];
            parcel.readByteArray(bArr4);
            kj0 kj0Var = new kj0();
            this.f147460u = kj0Var;
            try {
                kj0Var.parseFrom(bArr4);
            } catch (Exception e19) {
                m2.n("MicroMsg.BusiRemittanceResp", e19, "", new Object[0]);
            }
        }
        this.f147461v = parcel.readString();
        this.f147462w = parcel.readString();
        this.f147463x = Boolean.valueOf(parcel.readInt() == 1);
    }
}

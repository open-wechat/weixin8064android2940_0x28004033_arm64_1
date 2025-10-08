package com.tencent.mm.plugin.location.ui;

import android.content.Intent;
import android.os.Bundle;
import b13.p;
import bv4.n0;
import com.tencent.mm.autogen.events.PublishLocationEvent;
import com.tencent.mm.autogen.events.SendMsgEvent;
import com.tencent.mm.autogen.events.TalkRoomUitlEvent;
import com.tencent.mm.hellhoundlib.activities.HellActivity;
import com.tencent.mm.modelgeo.Addr;
import com.tencent.mm.plugin.location_soso.SoSoProxyUI;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.pluginsdk.location.LocationIntent;
import com.tencent.mm.pluginsdk.ui.tools.p0;
import com.tencent.mm.repairer.config.global.RepairerConfigLocationPoiDrawer;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import cs.g;
import dl.mt;
import dl.yo;
import dx.m;
import eo4.e;
import i50.u;
import j50.x;
import java.io.Serializable;
import mv0.c;
import pp2.l8;
import qy1.d;
import rg0.j1;
import tw4.a;
import v55.c1;
import x03.j0;
import yy0.o1;

@a(23)
/* loaded from: classes13.dex */
public class RedirectUI extends HellActivity {

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ int f135979o = 0;

    /* renamed from: m, reason: collision with root package name */
    public int f135986m;

    /* renamed from: d, reason: collision with root package name */
    public int f135980d = 0;

    /* renamed from: e, reason: collision with root package name */
    public double f135981e = 0.0d;

    /* renamed from: f, reason: collision with root package name */
    public double f135982f = 0.0d;

    /* renamed from: g, reason: collision with root package name */
    public String f135983g = "";

    /* renamed from: h, reason: collision with root package name */
    public int f135984h = 0;

    /* renamed from: i, reason: collision with root package name */
    public String f135985i = "";

    /* renamed from: n, reason: collision with root package name */
    public final q3 f135987n = new q3();

    public final void B6(Intent intent, double d16, double d17) {
        if (intent == null) {
            finish();
            return;
        }
        intent.putExtra("kShowshare", getIntent().getBooleanExtra("kShowshare", true));
        intent.putExtra("kimg_path", py2.a.a());
        String stringExtra = getIntent().getStringExtra("kPoi_url");
        boolean z16 = x8.f182599a;
        if (stringExtra == null) {
            stringExtra = "";
        }
        intent.putExtra("kPoi_url", stringExtra);
        intent.putExtra("map_view_type", getIntent().getIntExtra("map_view_type", 0));
        intent.putExtra("map_indoor_support", getIntent().getIntExtra("map_indoor_support", 0));
        intent.putExtra("kFavInfoLocalId", getIntent().getLongExtra("kFavInfoLocalId", -1L));
        intent.putExtra("kFavCanDel", getIntent().getBooleanExtra("kFavCanDel", true));
        intent.putExtra("kFavShowIconType", getIntent().getIntExtra("kFavShowIconType", 0));
        intent.putExtra("KFavOriginDataId", getIntent().getStringExtra("KFavOriginDataId"));
        intent.putExtra("kFavOriginFavInfoLocalId", getIntent().getLongExtra("kFavOriginFavInfoLocalId", -1L));
        intent.putExtra("kFavCanRemark", getIntent().getBooleanExtra("kFavCanRemark", true));
        intent.putExtra("kwebmap_slat", d16);
        intent.putExtra("kwebmap_lng", d17);
        intent.putExtra("kPoiid", getIntent().getStringExtra("kPoiid"));
        intent.putExtra("KIsFromPoiList", getIntent().getBooleanExtra("KIsFromPoiList", false));
        intent.putExtra("KPoiCategoryTips", getIntent().getStringExtra("KPoiCategoryTips"));
        intent.putExtra("kPoiBusinessHour", getIntent().getStringExtra("kPoiBusinessHour"));
        intent.putExtra("KPoiPhone", getIntent().getStringExtra("KPoiPhone"));
        intent.putExtra("KPoiPriceTips", getIntent().getFloatExtra("KPoiPriceTips", 0.0f));
        intent.putExtra("kBuildingID", getIntent().getStringExtra("kBuildingID"));
        intent.putExtra("kFloorName", getIntent().getStringExtra("kFloorName"));
        intent.putExtra("kPoiName", getIntent().getStringExtra("kPoiName"));
        String stringExtra2 = getIntent().getStringExtra("kisUsername");
        intent.putExtra("kisUsername", stringExtra2 != null ? stringExtra2 : "");
        intent.putExtra("map_talker_name", this.f135983g);
        intent.putExtra("KFavLocSigleView", getIntent().getBooleanExtra("KFavLocSigleView", false));
        TalkRoomUitlEvent talkRoomUitlEvent = new TalkRoomUitlEvent();
        talkRoomUitlEvent.f52224g.getClass();
        talkRoomUitlEvent.e();
        int i16 = this.f135980d;
        if (i16 == 6) {
            intent.putExtra("kMsgId", getIntent().getLongExtra("kMsgId", -1L));
            intent.putExtra("kRemark", getIntent().getStringExtra("kRemark"));
            int i17 = this.f135984h;
            if (i17 > 0) {
                intent.putExtra("kwebmap_scale", i17);
            }
            intent.putExtra("Kwebmap_locaion", this.f135985i);
            intent.putExtra("soso_street_view_url", getIntent().getStringExtra("soso_street_view_url"));
            startActivityForResult(intent, 3);
            return;
        }
        if (i16 == 1 || i16 == 2 || i16 == 12 || i16 == 13 || i16 == 11 || i16 == 7 || i16 == 14 || i16 == 9 || i16 == 10) {
            intent.putExtra("kMsgId", getIntent().getLongExtra("kMsgId", -1L));
            intent.putExtra("kRemark", getIntent().getStringExtra("kRemark"));
            intent.putExtra("kTags", getIntent().getStringArrayListExtra("kTags"));
            int i18 = this.f135984h;
            if (i18 > 0) {
                intent.putExtra("kwebmap_scale", i18);
            }
            intent.putExtra("Kwebmap_locaion", this.f135985i);
            intent.putExtra("soso_street_view_url", getIntent().getStringExtra("soso_street_view_url"));
            intent.putExtra("key_fav_search_report_obj", getIntent().getByteArrayExtra("key_fav_search_report_obj"));
            startActivityForResult(intent, 3);
            return;
        }
        if (i16 == 0) {
            startActivityForResult(intent, 2);
            return;
        }
        if (i16 == 3) {
            startActivityForResult(intent, 5);
        } else if (i16 == 8) {
            intent.putExtra("KPickPoiLat", d16);
            intent.putExtra("KPickPoiLong", d17);
            startActivityForResult(intent, 6);
        }
    }

    public void C6(double d16, double d17) {
        Serializable serializableExtra = getIntent().getSerializableExtra("key_from_type");
        Intent intent = new Intent(this, (Class<?>) SoSoProxyUI.class);
        RepairerConfigLocationPoiDrawer repairerConfigLocationPoiDrawer = new RepairerConfigLocationPoiDrawer();
        if ((((!(d.g().c(repairerConfigLocationPoiDrawer) == 1 || c1.f378898a.g(repairerConfigLocationPoiDrawer) == 1)) | (serializableExtra == null)) || !serializableExtra.equals(l8.f329502f)) && !l8.f329504h.equals(serializableExtra)) {
            intent.addFlags(67108864);
        }
        intent.putExtra("type_tag", getIntent().getIntExtra("type_tag", 0));
        intent.putExtra("key_geo_coder_four_level", getIntent().getBooleanExtra("key_geo_coder_four_level", false));
        intent.putExtra("type_pick_location_btn", getIntent().getIntExtra("type_pick_location_btn", 1));
        intent.putExtra("key_drawer_allow_no_poiid", getIntent().getBooleanExtra("key_drawer_allow_no_poiid", false));
        intent.putExtra("key_drawer_expend", getIntent().getBooleanExtra("key_drawer_expend", false));
        intent.putExtra("key_from_type", getIntent().getSerializableExtra("key_from_type"));
        intent.putExtra("KEY_ENTER_MEDIA_TAB_TYPE", getIntent().getIntExtra("KEY_ENTER_MEDIA_TAB_TYPE", 0));
        intent.putExtra("key_context_id", getIntent().getStringExtra("key_context_id"));
        intent.putExtra("key_from_object_id", getIntent().getLongExtra("key_from_object_id", 0L));
        intent.putExtra("key_enable_flutter_poi", getIntent().getBooleanExtra("key_enable_flutter_poi", false));
        intent.putExtra("poi_from_chat_report_bundle", getIntent().getBundleExtra("poi_from_chat_report_bundle"));
        switch (this.f135980d) {
            case 0:
            case 3:
            case 8:
                x8.O(((com.tencent.mm.plugin.zero.a) ((e) j1.s(e.class))).a().b(1, "ShowConfig", "hidePoiOversea"), 1);
                intent.putExtra("intent_map_key", 2);
                break;
            case 1:
            case 2:
            case 7:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
                intent.putExtra("intent_map_key", 4);
                break;
            case 4:
            case 5:
            default:
                intent = null;
                break;
            case 6:
                String stringExtra = getIntent().getStringExtra("fromWhereShare");
                intent.putExtra("intent_map_key", 5);
                if (!x8.K0(stringExtra)) {
                    intent.putExtra("fromWhereShare", stringExtra);
                    break;
                }
                break;
            case 9:
                intent.putExtra("intent_map_key", 4);
                break;
        }
        if (this.f135980d == 0) {
            intent.putExtra("location_scene", 1);
        }
        if (o1.f440449a) {
            this.f135987n.postDelayed(new p(this, intent, d16, d17), 2000L);
        } else {
            B6(intent, d16, d17);
        }
    }

    @Override // android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        int i18;
        Intent intent2;
        RedirectUI redirectUI = this;
        m2.j("MicroMsg.RedirectUI", "onAcvityResult requestCode:" + i16, null);
        if (i17 != -1) {
            finish();
            return;
        }
        if (intent == null) {
            finish();
            return;
        }
        if (i16 != 2) {
            if (i16 == 5) {
                LocationIntent locationIntent = (LocationIntent) intent.getParcelableExtra("KLocationIntent");
                m2.j("MicroMsg.RedirectUI", "locationintent " + locationIntent.a(), null);
                if (locationIntent.f178529n == 3) {
                    g0.INSTANCE.c(10822, 1, locationIntent.f178528m, 1);
                } else {
                    g0.INSTANCE.c(10822, 1, locationIntent.f178528m, 0);
                }
                intent.putExtra("kwebmap_slat", locationIntent.f178522d);
                intent.putExtra("kwebmap_lng", locationIntent.f178523e);
                intent.putExtra("kwebmap_scale", locationIntent.f178524f);
                intent.putExtra("Kwebmap_locaion", locationIntent.f178525g);
                intent.putExtra("kTags", intent.getStringArrayListExtra("kTags"));
                intent.putExtra("kPoiName", locationIntent.f178526h.equals("") ? "" : locationIntent.f178526h);
                intent.putExtra("kPoiid", locationIntent.f178531p);
                intent.putExtra("kNearByPoiid", locationIntent.f178537v);
                intent.putExtra("KIsFromPoiList", locationIntent.f178532q);
                intent.putExtra("KPoiCategoryTips", locationIntent.f178533r);
                intent.putExtra("kPoiBusinessHour", locationIntent.f178534s);
                intent.putExtra("KPoiPhone", locationIntent.f178535t);
                intent.putExtra("KPoiPriceTips", locationIntent.f178536u);
            } else if (i16 == 6) {
                LocationIntent locationIntent2 = (LocationIntent) intent.getParcelableExtra("KLocationIntent");
                m2.j("MicroMsg.RedirectUI", "locationintent " + locationIntent2.a(), null);
                Addr addr = locationIntent2.f178530o;
                if (addr != null) {
                    addr.toString();
                }
                intent.putExtra("key_pick_addr", locationIntent2.f178530o);
            }
            i18 = i17;
            intent2 = intent;
        } else {
            String str = redirectUI.f135983g;
            LocationIntent locationIntent3 = (LocationIntent) intent.getParcelableExtra("KLocationIntent");
            m2.j("MicroMsg.RedirectUI", "locationintent " + locationIntent3.a(), null);
            PublishLocationEvent publishLocationEvent = new PublishLocationEvent();
            int i19 = redirectUI.f135986m;
            yo yoVar = publishLocationEvent.f51977g;
            yoVar.f214667a = i19;
            yoVar.f214668b = locationIntent3.f178522d;
            yoVar.f214669c = locationIntent3.f178523e;
            yoVar.f214670d = locationIntent3.f178524f;
            yoVar.f214671e = locationIntent3.f178525g;
            yoVar.f214672f = locationIntent3.f178526h;
            publishLocationEvent.e();
            String str2 = locationIntent3.f178531p;
            if (x8.K0(str2) && !x8.K0(locationIntent3.f178537v)) {
                str2 = locationIntent3.f178537v;
            }
            double d16 = locationIntent3.f178522d;
            double d17 = locationIntent3.f178523e;
            int i26 = locationIntent3.f178524f;
            String str3 = locationIntent3.f178525g;
            String str4 = locationIntent3.f178526h;
            String str5 = locationIntent3.f178527i;
            boolean z16 = locationIntent3.f178532q;
            String str6 = locationIntent3.f178533r;
            String str7 = locationIntent3.f178534s;
            String str8 = locationIntent3.f178535t;
            float f16 = locationIntent3.f178536u;
            String str9 = locationIntent3.f178538w;
            String str10 = locationIntent3.f178539x;
            if (str4 == null) {
                str4 = "";
            }
            if (str6 == null) {
                str6 = "";
            }
            if (str7 == null) {
                str7 = "";
            }
            if (str8 == null) {
                str8 = "";
            }
            String str11 = "<msg><location x=\"" + d16 + "\" y=\"" + d17 + "\" scale=\"" + i26 + "\" label=\"" + x8.p(str3) + "\" poiname=\"" + x8.p(str4) + "\" infourl=\"" + x8.p(str5) + "\" maptype=\"0\" poiid=\"" + str2 + "\" isFromPoiList=\"" + z16 + "\" poiCategoryTips=\"" + str6 + "\" poiBusinessHour=\"" + str7 + "\" poiPhone=\"" + str8 + "\" poiPriceTips=\"" + f16 + "\" buildingId=\"" + str9 + "\" floorName=\"" + str10 + "\" /></msg>";
            SendMsgEvent sendMsgEvent = new SendMsgEvent();
            mt mtVar = sendMsgEvent.f52094g;
            mtVar.f213611a = str;
            mtVar.f213612b = str11;
            mtVar.f213613c = 48;
            mtVar.f213614d = 0;
            sendMsgEvent.e();
            ((u) ((x) n0.c(x.class))).aa(2004, (float) locationIntent3.f178523e, (float) locationIntent3.f178522d, 0);
            ((g) ((ds.n0) n0.c(ds.n0.class))).getClass();
            p0.a();
            redirectUI = this;
            i18 = i17;
            intent2 = intent;
        }
        redirectUI.setResult(i18, intent2);
        finish();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        x8.s(this, bundle);
        super.onCreate(bundle);
        getWindow().addFlags(Integer.MIN_VALUE);
        getWindow().setStatusBarColor(0);
        if (x8.H1(Long.valueOf(x8.r1((Long) j1.u().d().l(81938, null))).longValue()) * 1000 > 86400000) {
            ((cx.a) ((m) n0.c(m.class))).getClass();
            if (c.f307174f == null) {
                c.f307174f = new c();
            }
            c.f307174f.a();
        }
        int intExtra = getIntent().getIntExtra("map_view_type", -1);
        this.f135980d = intExtra;
        if (intExtra == -1) {
            finish();
        }
        this.f135983g = getIntent().getStringExtra("map_talker_name");
        switch (this.f135980d) {
            case 0:
            case 3:
            case 8:
                getIntent().getStringExtra("map_sender_name");
                getIntent().getIntExtra("view_type_key", 1);
                this.f135986m = getIntent().getIntExtra("key_get_location_type", 0);
                this.f135981e = getIntent().getDoubleExtra("KPickPoiLat", -85.0d);
                double doubleExtra = getIntent().getDoubleExtra("KPickPoiLong", -85.0d);
                this.f135982f = doubleExtra;
                C6(this.f135981e, doubleExtra);
                break;
            case 1:
            case 2:
            case 7:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
                this.f135981e = getIntent().getDoubleExtra("kwebmap_slat", -85.0d);
                this.f135982f = getIntent().getDoubleExtra("kwebmap_lng", -1000.0d);
                this.f135984h = getIntent().getIntExtra("kwebmap_scale", 0);
                this.f135985i = getIntent().getStringExtra("Kwebmap_locaion");
                C6(this.f135981e, this.f135982f);
                break;
            case 6:
                w03.a aVarC = j0.ya().c(this.f135983g);
                StringBuilder sb6 = new StringBuilder("resume try to enter trackRoom ");
                sb6.append(aVarC != null);
                m2.j("MicroMsg.RedirectUI", sb6.toString(), null);
                if (aVarC == null) {
                    C6(-1000.0d, -1000.0d);
                    break;
                } else {
                    double d16 = aVarC.f388249g;
                    this.f135981e = d16;
                    this.f135982f = aVarC.f388248f;
                    this.f135985i = aVarC.f388250h;
                    m2.j("MicroMsg.RedirectUI", "resume lat %f lng %f %s member size %d", Double.valueOf(d16), Double.valueOf(this.f135982f), this.f135985i, Integer.valueOf(aVarC.f388247e.size()));
                    this.f135984h = 0;
                    C6(this.f135981e, this.f135982f);
                    break;
                }
        }
    }
}

package fk2;

import android.content.Context;
import android.util.ArrayMap;
import android.util.Base64;
import android.util.LongSparseArray;
import android.util.SparseArray;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderCommentReportEvent;
import com.tencent.mm.autogen.mmdata.rpt.ActivityBrowseClickStruct;
import com.tencent.mm.autogen.mmdata.rpt.DailyPaperExpoClickStruct;
import com.tencent.mm.autogen.mmdata.rpt.FeedManuClickStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderAdIconExpoClickNewStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderAtFeedReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderBacktoTopStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderClickPatMusicIconStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderClickStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderCommentClickStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderEnterSharedCardStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderExpandSubCommentStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderFeedAvatarClickStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderFeedDataStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderFeedTabSwitchStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderForwardStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderHotSearchClickStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderHottabClickStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderInteractionSearchStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderLiveStatisticsReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderLocationRequestStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderModeMessageStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderMsgItemClickStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderPersonalCenterEventStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderProfileAtPersonStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderProfileFeedClickStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderRedDotCancelStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderRedDotStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderSearchActionReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderSearchClickStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderSearchResultExposeClickStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderSettingCheckStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderSettingExposeStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderShowInWXProfileStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderSysMsgActionStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderSysMsgItemClickStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderTagClickStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderTagForwardStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderTopicFilterTextExposeStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderTraceActionStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderUnflodActionStruct;
import com.tencent.mm.autogen.mmdata.rpt.MentionedFeedFilterStruct;
import com.tencent.mm.autogen.mmdata.rpt.NewPoiDetailFinderStruct;
import com.tencent.mm.autogen.mmdata.rpt.OpenSmallappShopStruct;
import com.tencent.mm.autogen.mmdata.rpt.WeAppAtChannelsStruct;
import com.tencent.mm.plugin.finder.assist.j8;
import com.tencent.mm.plugin.finder.feed.ui.FinderAtTimelineUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderSelfHistoryContentFragment;
import com.tencent.mm.plugin.finder.feed.ui.FinderTopicFeedUI;
import com.tencent.mm.plugin.finder.feed.ui.fragment.FinderRecommendReasonFragment;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.protocal.protobuf.NativeInfo;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dl.ya;
import dz0.qa;
import dz0.w6;
import g32.z5;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import nt0.kc;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.j9;
import wq4.al2;
import wq4.bb2;
import wq4.bd2;
import wq4.cd2;
import wq4.ed2;
import wq4.ft0;
import wq4.om2;
import wq4.q04;
import wq4.ss0;
import wq4.um2;
import wq4.zc2;
import wq4.zd2;
import x52.nl;

@cv4.b
/* loaded from: classes14.dex */
public final class f3 extends bv4.w implements j9 {

    /* renamed from: r */
    public static final c3 f230312r = new c3(null);

    /* renamed from: d */
    public String f230313d = "";

    /* renamed from: e */
    public String f230314e = "";

    /* renamed from: f */
    public final LongSparseArray f230315f = new LongSparseArray();

    /* renamed from: g */
    public final HashMap f230316g = new HashMap();

    /* renamed from: h */
    public LinkedList f230317h;

    /* renamed from: i */
    public final LongSparseArray f230318i;

    /* renamed from: m */
    public final SparseArray f230319m;

    /* renamed from: n */
    public final BigInteger f230320n;

    /* renamed from: o */
    public boolean f230321o;

    /* renamed from: p */
    public boolean f230322p;

    /* renamed from: q */
    public lf0.g f230323q;

    public f3() {
        new HashMap();
        new ArrayMap();
        this.f230318i = new LongSparseArray();
        this.f230319m = new SparseArray();
        this.f230320n = BigInteger.ONE.shiftLeft(64);
    }

    public static /* synthetic */ void Ma(f3 f3Var, int i16, String str, String str2, al2 al2Var, String str3, int i17, Object obj) {
        if ((i17 & 16) != 0) {
            str3 = null;
        }
        f3Var.Ka(i16, str, str2, al2Var, str3);
    }

    public static void Mc(f3 f3Var, Context context, long j16, long j17, boolean z16, int i16, int i17, String udfKv, int i18, Object obj) {
        if ((i18 & 8) != 0) {
            z16 = false;
        }
        if ((i18 & 16) != 0) {
            i16 = 1;
        }
        if ((i18 & 32) != 0) {
            i17 = 1;
        }
        if ((i18 & 64) != 0) {
            udfKv = "";
        }
        f3Var.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(udfKv, "udfKv");
        FinderSettingExposeStruct finderSettingExposeStruct = new FinderSettingExposeStruct();
        finderSettingExposeStruct.f54976d = j16;
        finderSettingExposeStruct.f54977e = j17;
        finderSettingExposeStruct.f54978f = z16 ? 1L : 0L;
        finderSettingExposeStruct.f54979g = i16;
        finderSettingExposeStruct.f54980h = i17;
        finderSettingExposeStruct.f54981i = finderSettingExposeStruct.b("udf_kv", udfKv, true);
        finderSettingExposeStruct.k();
        f3Var.Dg(finderSettingExposeStruct);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String Qd(fk2.f3 r1, long r2, int r4, int r5, java.lang.String r6, int r7, java.lang.Object r8) {
        /*
            r7 = r7 & 8
            if (r7 == 0) goto L5
            r6 = 0
        L5:
            java.lang.String r7 = ""
            if (r6 == 0) goto L14
            r1.getClass()
            java.lang.String r8 = "_"
            java.lang.String r6 = r8.concat(r6)
            if (r6 != 0) goto L15
        L14:
            r6 = r7
        L15:
            java.util.HashMap r1 = r1.f230316g
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r2)
            r0 = 95
            r8.append(r0)
            r8.append(r4)
            r8.append(r6)
            java.lang.String r4 = r8.toString()
            java.lang.Object r4 = r1.get(r4)
            fk2.s5 r4 = (fk2.s5) r4
            r8 = 1
            if (r4 == 0) goto L44
            wq4.cd2 r4 = r4.f230623a
            if (r4 == 0) goto L44
            java.lang.String r4 = r4.getString(r8)
            if (r4 != 0) goto L42
            goto L44
        L42:
            r7 = r4
            goto L6d
        L44:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r2)
            r4.append(r0)
            r4.append(r5)
            r4.append(r6)
            java.lang.String r2 = r4.toString()
            java.lang.Object r1 = r1.get(r2)
            fk2.s5 r1 = (fk2.s5) r1
            if (r1 == 0) goto L6d
            wq4.cd2 r1 = r1.f230623a
            if (r1 == 0) goto L6d
            java.lang.String r1 = r1.getString(r8)
            if (r1 != 0) goto L6c
            goto L6d
        L6c:
            r7 = r1
        L6d:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: fk2.f3.Qd(fk2.f3, long, int, int, java.lang.String, int, java.lang.Object):java.lang.String");
    }

    public static void Sa(f3 f3Var, al2 al2Var, String requestId, int i16, int i17, String tagText, String queryText, int i18, long j16, int i19, int i26, Object obj) {
        if ((i26 & 64) != 0) {
            i18 = 0;
        }
        if ((i26 & 128) != 0) {
            j16 = 0;
        }
        if ((i26 & 256) != 0) {
            i19 = 0;
        }
        f3Var.getClass();
        kotlin.jvm.internal.o.g(requestId, "requestId");
        kotlin.jvm.internal.o.g(tagText, "tagText");
        kotlin.jvm.internal.o.g(queryText, "queryText");
        FinderInteractionSearchStruct finderInteractionSearchStruct = new FinderInteractionSearchStruct();
        finderInteractionSearchStruct.f54124f = finderInteractionSearchStruct.b("SearchSessionId", f3Var.f230314e, true);
        finderInteractionSearchStruct.f54125g = finderInteractionSearchStruct.b("RequestId", requestId, true);
        finderInteractionSearchStruct.f54126h = i16;
        finderInteractionSearchStruct.f54127i = i17;
        finderInteractionSearchStruct.f54129k = 0;
        finderInteractionSearchStruct.f54130l = finderInteractionSearchStruct.b("TagText", tagText, true);
        finderInteractionSearchStruct.f54131m = finderInteractionSearchStruct.b("QueryText", queryText, true);
        finderInteractionSearchStruct.f54132n = i18;
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        finderInteractionSearchStruct.f54133o = finderInteractionSearchStruct.b("ItemId", fx1.b.s(j16), true);
        finderInteractionSearchStruct.f54134p = i19;
        if (al2Var != null) {
            finderInteractionSearchStruct.f54122d = finderInteractionSearchStruct.b("SessionId", al2Var.getString(0), true);
            finderInteractionSearchStruct.f54128j = al2Var.getInteger(5);
            finderInteractionSearchStruct.f54123e = finderInteractionSearchStruct.b("ClicktabcontextId", al2Var.getString(2), true);
            finderInteractionSearchStruct.f54135q = finderInteractionSearchStruct.b("ContextID", al2Var.getString(1), true);
        }
        finderInteractionSearchStruct.k();
        f3Var.Dg(finderInteractionSearchStruct);
    }

    public static void Sf(f3 f3Var, Context context, long j16, int i16, int i17, String contextId, boolean z16, boolean z17, lf0.g data, int i18, int i19, int i26, int i27, int i28, String str, long j17, long j18, int i29, int i36, int i37, int i38, int i39, String str2, boolean z18, int i46, boolean z19, int i47, boolean z26, int i48, int i49, r42.a aVar, zc2 zc2Var, float f16, sf2.d1 d1Var, int i56, int i57, Object obj) throws JSONException {
        String str3;
        long j19;
        int i58;
        lf0.g gVar;
        int i59;
        Object obj2;
        int i66;
        long jC;
        lf0.g gVar2;
        int i67;
        boolean z27;
        int i68;
        boolean z28;
        int i69;
        long j26;
        r42.a aVar2;
        int i76;
        HashMap map;
        HashMap map2;
        r42.a aVar3;
        HashMap map3;
        boolean z29;
        int i77;
        StringBuilder sb6;
        int i78 = (i56 & 1024) != 0 ? 0 : i26;
        int i79 = (i56 & 2048) != 0 ? 0 : i27;
        int i86 = (i56 & 4096) != 0 ? 0 : i28;
        Object adPosId = (i56 & 8192) != 0 ? "" : str;
        long j27 = (i56 & 16384) != 0 ? 0L : j17;
        int i87 = (65536 & i56) != 0 ? 0 : i29;
        int i88 = (131072 & i56) != 0 ? 0 : i36;
        int i89 = (i56 & 262144) != 0 ? 0 : i37;
        int i96 = (i56 & 524288) != 0 ? 0 : i38;
        int i97 = (i56 & 1048576) != 0 ? 0 : i39;
        String playSequence = (i56 & 2097152) != 0 ? "" : str2;
        boolean z36 = (i56 & 4194304) != 0 ? false : z18;
        int i98 = (i56 & 8388608) != 0 ? 0 : i46;
        boolean z37 = (i56 & TPMediaCodecProfileLevel.HEVCMainTierLevel62) != 0 ? false : z19;
        int i99 = (i56 & TPMediaCodecProfileLevel.HEVCHighTierLevel62) != 0 ? 0 : i47;
        boolean z38 = (i56 & 67108864) != 0 ? false : z26;
        int i100 = (i56 & 134217728) != 0 ? 0 : i48;
        int i101 = (i56 & 268435456) != 0 ? -1 : i49;
        int i102 = i88;
        r42.a aVar4 = (i56 & 536870912) != 0 ? null : aVar;
        zc2 zc2Var2 = (i56 & 1073741824) != 0 ? null : zc2Var;
        float f17 = (i56 & Integer.MIN_VALUE) != 0 ? 0.0f : f16;
        sf2.d1 d1Var2 = (i57 & 1) != 0 ? null : d1Var;
        f3Var.getClass();
        r42.a aVar5 = aVar4;
        int i103 = i78;
        int i104 = i87;
        r42.b bVar = r42.b.f341954a;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(contextId, "contextId");
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(adPosId, "adPosId");
        kotlin.jvm.internal.o.g(playSequence, "playSequence");
        try {
            gVar = new lf0.g();
            if (z17) {
                obj2 = adPosId;
                i66 = 2;
                i59 = i86;
            } else {
                i59 = i86;
                obj2 = adPosId;
                i66 = 1;
            }
            jC = kc.c();
            gVar.o("report_type", i66);
            gVar.h("advert_group_id", data.optString(oa.b.GROUP_ID));
            gVar.h("trace_id", data.optString("traceid"));
            Object objOptString = data.optString("apurl");
            Object objOptString2 = data.optString("rl");
            if (!z17) {
                objOptString2 = objOptString;
            }
            gVar.h("report_link", objOptString2);
            gVar.o("pos_type", data.optInt("pos_type"));
            gVar.o("click_pos", 0);
            gVar.o("ad_w", i18);
            gVar.o("ad_h", i19);
            gVar.p("aid", j27);
            gVar.h("pt", data.opt("pt"));
            gVar.r("viewable", z16);
            gVar.o("screen_cnt", 1);
            gVar.o("from_h5", 0);
            gVar.o("from_game", 0);
            gVar.o("exposure_type", z16 ? 1 : 0);
            gVar2 = new lf0.g();
            gVar2.o("page_x", i79);
            int i105 = i59;
            gVar2.o("page_y", i105);
            gVar2.o("screen_x", i79);
            gVar2.o("screen_y", i105);
            gVar2.o("ad_number", 1);
            gVar2.o("ad_unit_number", 1);
            gVar2.o("ad_index", 0);
            j19 = j27;
        } catch (Exception e16) {
            e = e16;
            str3 = "Finder.FinderReportLogic";
            j19 = j27;
        }
        try {
            gVar2.p("page_enter_time", j18);
            j8 j8Var = j8.f96799a;
            gVar2.o("phone_screen_width", j8Var.c());
            gVar2.o("phone_screen_height", j8Var.a());
            gVar.h("wxa_report_detail", gVar2);
            lf0.g gVar3 = new lf0.g();
            gVar3.h("oaid", ((q90.g) ((r90.q3) bv4.n0.c(r90.q3.class))).q8());
            ((q90.g) ((r90.q3) bv4.n0.c(r90.q3.class))).fa();
            gVar3.h("imei", "");
            gVar3.h("common_device_id", ((q90.g) ((r90.q3) bv4.n0.c(r90.q3.class))).aa());
            gVar.h("ext_click_comm", gVar3.toString());
            gVar.h("pos_id", obj2);
            lf0.g gVar4 = new lf0.g();
            gVar4.h("context_id", contextId);
            gVar4.o("pos", i104);
            gVar.h("channels_extra_data", gVar4.toString());
            gVar.o("click_pos", i103);
            i58 = i102;
            try {
                gVar.o("outer_duration", i58);
                gVar.o("play_count", i89);
                i67 = i96;
                gVar.o("play_total_time", i67);
                gVar.o("video_total_time", i97);
                gVar.h("play_sequence", playSequence);
                gVar.h("report_extra_data", data.opt("report_extra_data"));
                z27 = z36;
                gVar.r("card_show_flag", z27);
                i68 = i98;
                gVar.o("card_delay_sec", i68);
                z28 = z37;
                gVar.r("card_expand_flag", z28);
                int i106 = i99;
                gVar.o("card_expand_sec", i106);
                boolean z39 = z38;
                gVar.r("hit_landpage_preload", z39);
                i69 = i100;
                gVar.o("landpage_preload_sec", i69);
                gVar.p("report_ts", jC);
                int i107 = i101;
                if (i107 >= 0) {
                    j26 = jC;
                    gVar.o("expose_report_mode", i107);
                } else {
                    j26 = jC;
                }
                if (aVar5 == null) {
                    aVar2 = aVar5;
                    i76 = i107;
                } else if (z17) {
                    aVar2 = aVar5;
                    i76 = i107;
                    gVar.o("carousel_index", aVar2.f341949a);
                } else {
                    aVar2 = aVar5;
                    i76 = i107;
                    gVar.h("carousel_show_sequence", aVar2.f341952d);
                    gVar.h("carousel_auto_sequence", aVar2.f341950b);
                    gVar.h("carousel_man_sequence", aVar2.f341951c);
                    gVar.h("carousel_click_sequence", aVar2.f341953e);
                }
                if (z17) {
                    gVar.h("current_play_sec", Float.valueOf(f17));
                }
                sf2.d1 d1Var3 = d1Var2;
                if (d1Var3 != null) {
                    try {
                        map = d1Var3.f355308c;
                        map2 = d1Var3.f355307b;
                        aVar3 = aVar2;
                        map3 = d1Var3.f355306a;
                        z29 = z39;
                        i77 = i106;
                        gVar.h("carousel_pic_show_sequence", d1Var3.a(map3));
                        gVar.h("carousel_pic_auto_sequence", d1Var3.a(map2));
                        gVar.h("carousel_pic_man_sequence", d1Var3.a(map));
                        str3 = "Finder.FinderReportLogic";
                    } catch (Exception e17) {
                        e = e17;
                        str3 = "Finder.FinderReportLogic";
                        r42.b.a(bVar, 4, j16, i16, j19, z16, "e=" + e, i17, i58, false, null, 768, null);
                        com.tencent.mm.sdk.platformtools.m2.n(str3, e, "reportExpose", new Object[0]);
                    }
                    try {
                        com.tencent.mm.sdk.platformtools.m2.j(str3, "reportHardAdvertisement image, carousel_pic_show_sequence: " + d1Var3.a(map3) + ", carousel_pic_auto_sequence: " + d1Var3.a(map2) + ", carousel_pic_man_sequence: " + d1Var3.a(map), null);
                    } catch (Exception e18) {
                        e = e18;
                        r42.b.a(bVar, 4, j16, i16, j19, z16, "e=" + e, i17, i58, false, null, 768, null);
                        com.tencent.mm.sdk.platformtools.m2.n(str3, e, "reportExpose", new Object[0]);
                    }
                } else {
                    str3 = "Finder.FinderReportLogic";
                    i77 = i106;
                    z29 = z39;
                    aVar3 = aVar2;
                }
                sb6 = new StringBuilder("reportHardAdvertisement actionType=");
            } catch (Exception e19) {
                e = e19;
                str3 = "Finder.FinderReportLogic";
            }
        } catch (Exception e26) {
            e = e26;
            str3 = "Finder.FinderReportLogic";
            i58 = i102;
            r42.b.a(bVar, 4, j16, i16, j19, z16, "e=" + e, i17, i58, false, null, 768, null);
            com.tencent.mm.sdk.platformtools.m2.n(str3, e, "reportExpose", new Object[0]);
        }
        try {
            sb6.append(i17);
            sb6.append(", reportType=");
            sb6.append(i66);
            sb6.append(", clickPos=");
            sb6.append(i103);
            sb6.append(", exposureType=");
            sb6.append(z16 ? 1 : 0);
            sb6.append(" outerDuration=");
            sb6.append(i58);
            sb6.append(", playTotalTime=");
            sb6.append(i67);
            sb6.append(", playSequence=");
            sb6.append(playSequence);
            sb6.append(", isCardShown=");
            sb6.append(z27);
            sb6.append(", cardDelaySec=");
            sb6.append(i68);
            sb6.append(", isCardExpand=");
            sb6.append(z28);
            sb6.append(", cardExpandSec=");
            sb6.append(i77);
            sb6.append(", hitPreload=");
            sb6.append(z29);
            sb6.append(", preloadSec=");
            sb6.append(i69);
            sb6.append(", reportTs=");
            sb6.append(j26);
            sb6.append(", exposeReportMode=");
            int i108 = i76;
            sb6.append(i108);
            sb6.append(", carouselData=");
            sb6.append(aVar3);
            sb6.append(", advertisementInfoAid=");
            zc2 zc2Var3 = zc2Var2;
            sb6.append(ah0.v.t(zc2Var3 != null ? zc2Var3.getLong(1) : 0L));
            com.tencent.mm.sdk.platformtools.m2.j(str3, sb6.toString(), null);
            String string = gVar.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            rg0.j1.d().g(new g32.y4(j16, i16, i17, string, zc2Var3));
            boolean z46 = i108 == 1;
            r42.b.a(bVar, z17 ? 1 : 0, j16, i16, j19, z16, string, i17, i58, z46, null, 512, null);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isViewable", z16);
            jSONObject.put("isVideoExpose", z46);
            jSONObject.put("isClick", z17);
            String str4 = z17 ? "click" : z16 ? "viewable" : z46 ? "original-video" : "original-component";
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            com.tencent.mm.plugin.finder.viewmodel.component.x1 x1Var = (com.tencent.mm.plugin.finder.viewmodel.component.x1) zVar.a((AppCompatActivity) context).e(com.tencent.mm.plugin.finder.viewmodel.component.x1.class);
            if (x1Var != null) {
                x1Var.B3(j16, "reportFinderAdHard-".concat(str4), jSONObject, j19);
            }
            if (z17) {
                return;
            }
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            com.tencent.mm.plugin.finder.viewmodel.component.x1 x1Var2 = (com.tencent.mm.plugin.finder.viewmodel.component.x1) zVar.a((AppCompatActivity) context).e(com.tencent.mm.plugin.finder.viewmodel.component.x1.class);
            if (x1Var2 != null) {
                x1Var2.f128243e.put(Long.valueOf(j16), Boolean.TRUE);
            }
        } catch (Exception e27) {
            e = e27;
            r42.b.a(bVar, 4, j16, i16, j19, z16, "e=" + e, i17, i58, false, null, 768, null);
            com.tencent.mm.sdk.platformtools.m2.n(str3, e, "reportExpose", new Object[0]);
        }
    }

    public static /* synthetic */ s5 Wd(f3 f3Var, long j16, int i16, String str, int i17, Object obj) {
        if ((i17 & 4) != 0) {
            str = null;
        }
        return f3Var.Rd(j16, i16, str);
    }

    public static void Ze(f3 f3Var, com.tencent.mm.plugin.finder.activity.poi.ui.l action, long j16, al2 al2Var, String str, String str2, String str3, long j17, int i16, Object obj) {
        if ((i16 & 64) != 0) {
            j17 = 0;
        }
        f3Var.getClass();
        kotlin.jvm.internal.o.g(action, "action");
        NewPoiDetailFinderStruct newPoiDetailFinderStruct = new NewPoiDetailFinderStruct();
        newPoiDetailFinderStruct.f56798d = action.ordinal();
        newPoiDetailFinderStruct.f56799e = kc.c();
        newPoiDetailFinderStruct.f56800f = j17;
        newPoiDetailFinderStruct.f56801g = j16;
        newPoiDetailFinderStruct.f56802h = newPoiDetailFinderStruct.b("Contextid", al2Var != null ? al2Var.getString(1) : null, true);
        newPoiDetailFinderStruct.f56803i = newPoiDetailFinderStruct.b("Sessionid", al2Var != null ? al2Var.getString(0) : null, true);
        newPoiDetailFinderStruct.f56804j = newPoiDetailFinderStruct.b("POIID", str, true);
        newPoiDetailFinderStruct.f56805k = newPoiDetailFinderStruct.b("POIDetail", str2, true);
        newPoiDetailFinderStruct.f56807m = newPoiDetailFinderStruct.b("sourceid", str3, true);
        newPoiDetailFinderStruct.k();
        f3Var.Dg(newPoiDetailFinderStruct);
    }

    public static void mc(f3 f3Var, String str, String str2, int i16, int i17, String str3, int i18, int i19, int i26, String str4, int i27, int i28, al2 al2Var, String str5, int i29, int i36, Object obj) {
        al2 al2Var2 = (i36 & 2048) != 0 ? null : al2Var;
        String str6 = (i36 & 4096) != 0 ? "" : str5;
        int i37 = (i36 & 8192) != 0 ? 0 : i29;
        f3Var.getClass();
        FinderSearchResultExposeClickStruct finderSearchResultExposeClickStruct = new FinderSearchResultExposeClickStruct();
        finderSearchResultExposeClickStruct.f54957d = finderSearchResultExposeClickStruct.b("RequestId", str == null ? "" : str, true);
        finderSearchResultExposeClickStruct.f54958e = finderSearchResultExposeClickStruct.b("Query", str2 == null ? "" : str2, true);
        finderSearchResultExposeClickStruct.f54959f = i16;
        finderSearchResultExposeClickStruct.f54960g = i17;
        finderSearchResultExposeClickStruct.f54961h = finderSearchResultExposeClickStruct.b("ItemId", str3, true);
        finderSearchResultExposeClickStruct.f54962i = i18;
        finderSearchResultExposeClickStruct.f54963j = i19;
        finderSearchResultExposeClickStruct.f54964k = i26;
        if (al2Var2 != null) {
            finderSearchResultExposeClickStruct.f54965l = finderSearchResultExposeClickStruct.b("SessionId", al2Var2.getString(0), true);
            finderSearchResultExposeClickStruct.f54967n = al2Var2.getInteger(5);
            finderSearchResultExposeClickStruct.f54966m = finderSearchResultExposeClickStruct.b("ClicktabcontextId", al2Var2.getString(2), true);
        }
        finderSearchResultExposeClickStruct.f54968o = finderSearchResultExposeClickStruct.b("SearchSessionid", str4, true);
        finderSearchResultExposeClickStruct.f54969p = i27;
        finderSearchResultExposeClickStruct.f54970q = i28;
        finderSearchResultExposeClickStruct.f54972s = finderSearchResultExposeClickStruct.b("hotWordId", str6 != null ? str6 : "", true);
        finderSearchResultExposeClickStruct.f54973t = i37;
        finderSearchResultExposeClickStruct.k();
        f3Var.Dg(finderSearchResultExposeClickStruct);
    }

    public static void ob(f3 f3Var, String currUI, int i16, int i17, int i18, int i19, int i26, String str, String str2, long j16, al2 al2Var, int i27, int i28, int i29, Object obj) {
        int i36 = (i29 & 16) != 0 ? 0 : i19;
        int i37 = (i29 & 32) != 0 ? 0 : i26;
        String str3 = (i29 & 64) != 0 ? "" : str;
        String redDotWording = (i29 & 128) != 0 ? "" : str2;
        long j17 = (i29 & 256) != 0 ? 0L : j16;
        al2 al2Var2 = (i29 & 512) != 0 ? null : al2Var;
        int i38 = (i29 & 1024) != 0 ? 0 : i27;
        int i39 = (i29 & 2048) != 0 ? 0 : i28;
        f3Var.getClass();
        kotlin.jvm.internal.o.g(currUI, "currUI");
        kotlin.jvm.internal.o.g(redDotWording, "redDotWording");
        f3Var.hb(currUI, i16, i17, i18, i36, i37, str3, redDotWording, j17, al2Var2, i38, i39, "");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [int] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r4v1, types: [lf0.g] */
    public static void og(f3 f3Var, Context context, boolean z16, long j16, boolean z17, int i16, Object obj) {
        boolean z18 = (i16 & 2) != 0 ? false : z16;
        ?? r36 = (i16 & 8) != 0 ? 0 : z17;
        f3Var.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        ?? gVar = new lf0.g();
        gVar.h("feedid", ah0.v.t(j16));
        gVar.o("is_spam", r36);
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        String strR = wk5.i0.r(string, ",", ";", false);
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        Ma(f3Var, z18 ? 1 : 0, "new_fav_add", strR, jzVar != null ? jzVar.J3() : null, null, 16, null);
    }

    public static void sg(f3 f3Var, Context context, d3 d3Var, b3 b3Var, a3 a3Var, y2 y2Var, z2 z2Var, int i16, Object obj) {
        b3 b3Var2 = (i16 & 4) != 0 ? null : b3Var;
        a3 a3Var2 = (i16 & 8) != 0 ? a3.f230201e : a3Var;
        y2 y2Var2 = (i16 & 16) != 0 ? null : y2Var;
        z2 z2Var2 = (i16 & 32) != 0 ? null : z2Var;
        f3Var.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        if (d3Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderReportLogic", "reportPreMovieAd: reportInfo is null", null);
            return;
        }
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        try {
            lf0.g gVar = new lf0.g();
            long jC = kc.c() / 1000;
            gVar.h("report_type", b3Var2 != null ? Integer.valueOf(b3Var2.f230223d) : null);
            gVar.h("exposure_type", a3Var2 != null ? Integer.valueOf(a3Var2.f230204d) : null);
            gVar.h("click_pos", y2Var2 != null ? Integer.valueOf(y2Var2.f230703d) : null);
            if (a3Var2 == a3.f230202f) {
                gVar.p("outer_duration", d3Var.f230244b);
                gVar.o("play_count", 1);
                gVar.p("play_total_time", d3Var.f230245c);
                gVar.p("video_total_time", d3Var.f230246d);
            }
            gVar.h("report_extra_data", d3Var.f230247e);
            gVar.p("report_ts", jC);
            gVar.h("ad_finish_type", z2Var2 != null ? Integer.valueOf(z2Var2.f230716d) : null);
            String string = gVar.toString();
            String str = string == null ? "" : string;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderReportLogic", "reportPreMovieAd: feedId=" + d3Var.f230243a + ", JSON data: " + str, null);
            long j16 = d3Var.f230243a;
            String str2 = d3Var.f230248f;
            new g32.m(j16, 0, str, str2 == null ? "" : str2, null, al2VarJ3).j().m(context instanceof MMActivity ? (MMActivity) context : null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("Finder.FinderReportLogic", e16, "reportFinderAdCgi", new Object[0]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:182:0x01f8  */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v21 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void vb(fk2.f3 r21, wq4.al2 r22, long r23, androidx.recyclerview.widget.RecyclerView r25, int r26, java.lang.String r27, long r28, java.lang.String r30, int r31, java.lang.Object r32) {
        /*
            Method dump skipped, instructions count: 560
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fk2.f3.vb(fk2.f3, wq4.al2, long, androidx.recyclerview.widget.RecyclerView, int, java.lang.String, long, java.lang.String, int, java.lang.Object):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:257:0x005f A[PHI: r16
  0x005f: PHI (r16v8 java.lang.String) = (r16v1 java.lang.String), (r16v9 java.lang.String) binds: [B:255:0x005a, B:251:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:277:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x03b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void xd(fk2.f3 r34, long r35, int r37, long r38, java.lang.String r40, wq4.al2 r41, long r42, com.tencent.mm.plugin.finder.storage.FinderItem r44, java.lang.Boolean r45, int r46, java.lang.Object r47) {
        /*
            Method dump skipped, instructions count: 1029
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fk2.f3.xd(fk2.f3, long, int, long, java.lang.String, wq4.al2, long, com.tencent.mm.plugin.finder.storage.FinderItem, java.lang.Boolean, int, java.lang.Object):void");
    }

    public final void Ad(int i16, String fromUser, String topic, int i17) {
        kotlin.jvm.internal.o.g(fromUser, "fromUser");
        kotlin.jvm.internal.o.g(topic, "topic");
        ql3.f.INSTANCE.kvStat(18944, ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya() + ',' + i16 + ",3," + fromUser + ",0,," + wk5.i0.r(Zd(topic, i17, 0L), ",", ";", false).concat(",,,"));
    }

    public final void Af(Context context, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(context, "context");
        if (this.f230321o) {
            lf0.g gVar = new lf0.g();
            gVar.o("hasfeed", z17 ? 1 : 0);
            String string = gVar.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            String strR = wk5.i0.r(string, ",", ";", false);
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            Ma(this, z16 ? 1 : 0, "post_moment", strR, jzVar != null ? jzVar.J3() : null, null, 16, null);
        }
    }

    public final void Ba(al2 contextObj, int i16, int i17) {
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        FinderBacktoTopStruct finderBacktoTopStruct = new FinderBacktoTopStruct();
        finderBacktoTopStruct.f53675g = contextObj.getInteger(5);
        boolean z16 = false;
        finderBacktoTopStruct.f53672d = finderBacktoTopStruct.b("Sessionid", contextObj.getString(0), true);
        finderBacktoTopStruct.f53673e = finderBacktoTopStruct.b("Contextid", contextObj.getString(1), true);
        finderBacktoTopStruct.f53674f = finderBacktoTopStruct.b("ClickTabContextId", contextObj.getString(2), true);
        finderBacktoTopStruct.f53676h = i16;
        if (i17 != 0) {
            to2.l0 l0Var = (to2.l0) d05.u.f207372a.e(w6.class).a(to2.l0.class);
            if (l0Var.f366284s) {
                if (rg0.j1.u().d().r(l0Var.B3(i17), 0) < 3) {
                    z16 = true;
                } else {
                    l0Var.f366284s = false;
                }
            }
            finderBacktoTopStruct.f53677i = z16 ? 1L : 0L;
        }
        finderBacktoTopStruct.k();
        Dg(finderBacktoTopStruct);
    }

    public final void Bf(String exposeFeedId, int i16, al2 contextObj) {
        kotlin.jvm.internal.o.g(exposeFeedId, "exposeFeedId");
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        ql3.f.INSTANCE.c(20585, exposeFeedId, Long.valueOf(kc.c()), Integer.valueOf(i16), Integer.valueOf(contextObj.getInteger(5)), contextObj.getString(2), contextObj.getString(0));
    }

    public final void Ca(long j16, int i16) {
        FinderItem finderItemLd = Ld(j16);
        if (finderItemLd != null) {
            FeedManuClickStruct feedManuClickStruct = new FeedManuClickStruct();
            String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
            if (strYa == null) {
                strYa = "";
            }
            feedManuClickStruct.f53527d = feedManuClickStruct.b("SessionId", strYa, true);
            feedManuClickStruct.f53528e = feedManuClickStruct.b("FeedId", ah0.v.t(finderItemLd.getId()), true);
            long j17 = i16;
            feedManuClickStruct.f53535l = j17;
            feedManuClickStruct.f53529f = finderItemLd.getLikeCount();
            feedManuClickStruct.f53530g = finderItemLd.getCommentCount();
            feedManuClickStruct.f53531h = finderItemLd.getFriendLikeCount();
            feedManuClickStruct.f53534k = finderItemLd.getMediaType();
            feedManuClickStruct.f53532i = feedManuClickStruct.b("CurrentPageName", "", true);
            feedManuClickStruct.f53533j = j17;
            feedManuClickStruct.k();
            Dg(feedManuClickStruct);
        }
    }

    public final void Cd(int i16, boolean z16, String topic, int i17, long j16, String receiver, int i18) {
        kotlin.jvm.internal.o.g(topic, "topic");
        kotlin.jvm.internal.o.g(receiver, "receiver");
        FinderTagForwardStruct finderTagForwardStruct = new FinderTagForwardStruct();
        String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
        if (strYa == null) {
            strYa = "";
        }
        finderTagForwardStruct.f55070d = finderTagForwardStruct.b("SessionId", strYa, true);
        finderTagForwardStruct.f55071e = i16;
        finderTagForwardStruct.f55072f = z16 ? 1L : 2L;
        finderTagForwardStruct.f55073g = finderTagForwardStruct.b("Tag", wk5.i0.r(Zd(topic, i17, j16), ",", ";", false), true);
        finderTagForwardStruct.f55074h = finderTagForwardStruct.b("TagId", "", true);
        finderTagForwardStruct.f55075i = j16;
        finderTagForwardStruct.f55076j = finderTagForwardStruct.b("ForwardToUsr", receiver, true);
        finderTagForwardStruct.k();
        Dg(finderTagForwardStruct);
    }

    public final int Ce(int i16) {
        if (i16 == 4) {
            return 1;
        }
        if (i16 == 5) {
            return 2;
        }
        if (i16 != 10001) {
            return i16 != 10002 ? 0 : 4;
        }
        return 3;
    }

    public final void Db(al2 contextObj, long j16, String finderUsername, int i16) {
        oh5.f0 f0Var;
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        FinderClickStruct finderClickStruct = new FinderClickStruct();
        finderClickStruct.f53803d = finderClickStruct.b("SessionId", contextObj.getString(0), true);
        finderClickStruct.f53804e = finderClickStruct.b("ClickUI", "", true);
        finderClickStruct.f53818s = contextObj.getInteger(5);
        finderClickStruct.f53806g = finderClickStruct.b("FeedUsr", finderUsername, true);
        finderClickStruct.f53807h = 3L;
        finderClickStruct.f53808i = i16;
        finderClickStruct.f53810k = finderClickStruct.b("ReplyUsr", "", true);
        finderClickStruct.f53811l = 2L;
        finderClickStruct.f53821v = finderClickStruct.b("ContextId", contextObj.getString(1), true);
        finderClickStruct.f53822w = finderClickStruct.b("ClickTabContextId", contextObj.getString(2), true);
        FinderItem finderItemLd = Ld(j16);
        if (finderItemLd != null) {
            finderClickStruct.f53805f = finderClickStruct.b("FeedId", sa(j16), true);
            finderClickStruct.f53812m = finderItemLd.getFeedObject().getLikeCount();
            finderClickStruct.f53813n = finderItemLd.getFeedObject().getCommentCount();
            finderClickStruct.f53814o = finderItemLd.getFeedObject().getFriendLikeCount();
            finderClickStruct.f53815p = finderItemLd.getMediaType();
            finderClickStruct.f53816q = finderClickStruct.b("Tag", wk5.i0.r(f230312r.a(finderItemLd), ",", ";", false), true);
            finderClickStruct.f53817r = finderClickStruct.b("TagId", "", true);
            finderClickStruct.f53823x = finderClickStruct.b("SessionBuffer", Md(j16, contextObj.getInteger(7)), true);
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            finderClickStruct.f53805f = finderClickStruct.b("FeedId", "0", true);
            finderClickStruct.f53816q = finderClickStruct.b("Tag", "", true);
            finderClickStruct.f53817r = finderClickStruct.b("TagId", "", true);
        }
        String string = contextObj.getString(11);
        finderClickStruct.f53825z = finderClickStruct.b("ExtraInfo", string != null ? wk5.i0.r(string, ",", ";", false) : "", true);
        String string2 = contextObj.getString(12);
        finderClickStruct.A = finderClickStruct.b("enterSourceInfo", string2 != null ? wk5.i0.r(string2, ",", ";", false) : "", true);
        finderClickStruct.k();
        Dg(finderClickStruct);
    }

    public void Dg(ql3.a struct) {
        kotlin.jvm.internal.o.g(struct, "struct");
        if (!(struct instanceof FinderFeedDataStruct)) {
            StringBuilder sb6 = new StringBuilder("report");
            sb6.append(struct.g());
            sb6.append(' ');
            String strN = struct.n();
            kotlin.jvm.internal.o.f(strN, "toShowString(...)");
            sb6.append(wk5.i0.r(strN, APLogFileUtil.SEPARATOR_LINE, " ", false));
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderReportLogic", sb6.toString(), null);
            return;
        }
        FinderFeedDataStruct finderFeedDataStruct = (FinderFeedDataStruct) struct;
        String str = finderFeedDataStruct.f53943k;
        try {
            FinderFeedDataStruct finderFeedDataStruct2 = (FinderFeedDataStruct) struct;
            String str2 = ((FinderFeedDataStruct) struct).f53943k;
            finderFeedDataStruct2.p(!(str2 == null || str2.length() == 0) ? "..." : str);
            String strN2 = struct.n();
            kotlin.jvm.internal.o.f(strN2, "toShowString(...)");
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderReportLogic", "report18054 ".concat(wk5.i0.r(strN2, APLogFileUtil.SEPARATOR_LINE, " ", false)), null);
        } finally {
            finderFeedDataStruct.p(str);
        }
    }

    public final void Ed(sf2.y0 rootComment, int i16, int i17) {
        kotlin.jvm.internal.o.g(rootComment, "rootComment");
        FinderItem finderItemLd = Ld(rootComment.f355659d.field_feedId);
        if (finderItemLd != null) {
            FinderExpandSubCommentStruct finderExpandSubCommentStruct = new FinderExpandSubCommentStruct();
            finderExpandSubCommentStruct.f53888d = i16;
            finderExpandSubCommentStruct.f53889e = rootComment.f355659d.S0().size();
            String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
            if (strYa == null) {
                strYa = "";
            }
            int i18 = 1;
            finderExpandSubCommentStruct.f53890f = finderExpandSubCommentStruct.b("SessionId", strYa, true);
            finderExpandSubCommentStruct.f53891g = finderExpandSubCommentStruct.b("FeedId", sa(finderItemLd.getId()), true);
            finderExpandSubCommentStruct.f53892h = finderExpandSubCommentStruct.b("FeedUsername", finderItemLd.getUserName(), true);
            finderExpandSubCommentStruct.f53895k = System.currentTimeMillis();
            finderExpandSubCommentStruct.f53893i = finderExpandSubCommentStruct.b("CommentUsername", rootComment.f355659d.e1(), true);
            finderExpandSubCommentStruct.f53894j = rootComment.f355659d.getLikeCount();
            finderExpandSubCommentStruct.f53896l = finderExpandSubCommentStruct.b("CommentId", sa(rootComment.getItemId()), true);
            finderExpandSubCommentStruct.f53897m = rootComment.f355659d.J0();
            if (i17 == 7 || i17 == 8) {
                finderExpandSubCommentStruct.f53898n = 1L;
            } else {
                finderExpandSubCommentStruct.f53898n = 2L;
            }
            if ((rootComment.f355659d.I0() & 8) <= 0 && (rootComment.f355659d.I0() & 2) <= 0) {
                i18 = 2;
            }
            finderExpandSubCommentStruct.f53899o = i18;
            finderExpandSubCommentStruct.f53900p = i17;
            finderExpandSubCommentStruct.k();
            Dg(finderExpandSubCommentStruct);
        }
    }

    public final void Fa(long j16, String topic, int i16, long j17, int i17) {
        kotlin.jvm.internal.o.g(topic, "topic");
        FinderItem finderItemLd = Ld(j16);
        if (finderItemLd != null) {
            FinderTagClickStruct finderTagClickStruct = new FinderTagClickStruct();
            String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
            if (strYa == null) {
                strYa = "";
            }
            finderTagClickStruct.f55060d = finderTagClickStruct.b("SessionId", strYa, true);
            finderTagClickStruct.f55061e = finderTagClickStruct.b("CurrentPageName", "", true);
            finderTagClickStruct.f55062f = i17;
            finderTagClickStruct.f55063g = finderTagClickStruct.b("feedid", sa(finderItemLd.getId()), true);
            finderTagClickStruct.f55064h = finderItemLd.getMediaType();
            finderTagClickStruct.f55065i = finderTagClickStruct.b("Tag", wk5.i0.r(Zd(topic, i16, j17), ",", ";", false), true);
            finderTagClickStruct.f55066j = finderTagClickStruct.b("TagId", "", true);
            finderTagClickStruct.f55067k = finderItemLd.getFeedObject().getLikeCount();
            finderTagClickStruct.f55068l = finderItemLd.getFeedObject().getCommentCount();
            finderTagClickStruct.f55069m = finderItemLd.getFeedObject().getFriendLikeCount();
            finderTagClickStruct.k();
            Dg(finderTagClickStruct);
        }
    }

    public final void Fd(String contextId, String action) {
        kotlin.jvm.internal.o.g(contextId, "contextId");
        kotlin.jvm.internal.o.g(action, "action");
        FinderTraceActionStruct finderTraceActionStruct = new FinderTraceActionStruct();
        finderTraceActionStruct.f55099f = finderTraceActionStruct.b("ContextId", contextId, true);
        finderTraceActionStruct.f55097d = finderTraceActionStruct.b("Action", action, true);
        finderTraceActionStruct.f55098e = kc.c();
        String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
        if (strYa == null) {
            strYa = "";
        }
        finderTraceActionStruct.f55100g = finderTraceActionStruct.b("SessionId", strYa, true);
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        finderTraceActionStruct.f55101h = 1L;
        finderTraceActionStruct.k();
        Dg(finderTraceActionStruct);
    }

    public final void Fe(FinderObject finderObject) {
        kotlin.jvm.internal.o.g(finderObject, "finderObject");
        if (finderObject.getClient_local_buffer() == null) {
            finderObject.setClient_local_buffer(new ed2());
            ed2 client_local_buffer = finderObject.getClient_local_buffer();
            if (client_local_buffer == null) {
                return;
            }
            client_local_buffer.set(0, Long.valueOf(kc.c()));
        }
    }

    public final void Hb(int i16, int i17, int i18, al2 contextObj) {
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        FinderHottabClickStruct finderHottabClickStruct = new FinderHottabClickStruct();
        finderHottabClickStruct.f54113d = contextObj.getInteger(5);
        finderHottabClickStruct.f54114e = finderHottabClickStruct.b("Sessionid", contextObj.getString(0), true);
        finderHottabClickStruct.f54115f = finderHottabClickStruct.b("Contextid", contextObj.getString(1), true);
        finderHottabClickStruct.f54116g = finderHottabClickStruct.b("ClickTabContextid", contextObj.getString(2), true);
        finderHottabClickStruct.f54114e = finderHottabClickStruct.b("Sessionid", contextObj.getString(0), true);
        finderHottabClickStruct.f54118i = kc.c();
        finderHottabClickStruct.f54117h = i16;
        finderHottabClickStruct.f54119j = i17;
        finderHottabClickStruct.f54120k = i18;
        finderHottabClickStruct.f54121l = 1L;
        finderHottabClickStruct.k();
        Dg(finderHottabClickStruct);
    }

    public final void He(Context context, boolean z16, int i16, boolean z17, boolean z18) {
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        FinderUnflodActionStruct finderUnflodActionStruct = new FinderUnflodActionStruct();
        finderUnflodActionStruct.f55117d = al2VarJ3 != null ? al2VarJ3.getInteger(5) : 0L;
        finderUnflodActionStruct.f55118e = finderUnflodActionStruct.b("Sessionid", al2VarJ3 != null ? al2VarJ3.getString(0) : null, true);
        finderUnflodActionStruct.f55119f = finderUnflodActionStruct.b("Contextid", al2VarJ3 != null ? al2VarJ3.getString(1) : null, true);
        finderUnflodActionStruct.f55120g = finderUnflodActionStruct.b("ClickTabContextid", al2VarJ3 != null ? al2VarJ3.getString(2) : null, true);
        finderUnflodActionStruct.f55121h = finderUnflodActionStruct.b("feedid", ah0.v.t(al2VarJ3 != null ? al2VarJ3.getLong(6) : 0L), true);
        finderUnflodActionStruct.f55122i = z16 ? 1L : 2L;
        finderUnflodActionStruct.f55123j = i16;
        finderUnflodActionStruct.f55124k = z17 ? 2L : 1L;
        finderUnflodActionStruct.f55125l = z18 ? 2L : 1L;
        finderUnflodActionStruct.k();
    }

    public final int Hg(int i16) {
        if (i16 == 15) {
            return 2;
        }
        if (i16 == 20) {
            return 4;
        }
        if (i16 == 353) {
            return 35;
        }
        if (i16 != 17) {
            return i16 != 18 ? 0 : 1;
        }
        return 3;
    }

    public final void Ia(long j16, int i16) {
        FinderItem finderItemLd = Ld(j16);
        if (finderItemLd != null) {
            FinderProfileFeedClickStruct finderProfileFeedClickStruct = new FinderProfileFeedClickStruct();
            String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
            if (strYa == null) {
                strYa = "";
            }
            finderProfileFeedClickStruct.f54807d = finderProfileFeedClickStruct.b("SessionId", strYa, true);
            finderProfileFeedClickStruct.f54808e = i16;
            finderProfileFeedClickStruct.f54809f = finderProfileFeedClickStruct.b("Tag", wk5.i0.r(f230312r.a(finderItemLd), ",", ";", false), true);
            finderProfileFeedClickStruct.f54810g = finderProfileFeedClickStruct.b("TagId", "", true);
            finderProfileFeedClickStruct.f54811h = finderProfileFeedClickStruct.b("feedid", sa(finderItemLd.getId()), true);
            finderProfileFeedClickStruct.f54812i = finderItemLd.getFeedObject().getLikeCount();
            finderProfileFeedClickStruct.k();
            Dg(finderProfileFeedClickStruct);
        }
    }

    public final void Ie(String profileUsername, int i16, int i17, int i18, int i19) {
        kotlin.jvm.internal.o.g(profileUsername, "profileUsername");
        ql3.f.INSTANCE.kvStat(20698, profileUsername + ',' + i16 + ',' + i17 + ',' + i18 + ',' + i19);
    }

    public final void Jb(al2 contextObj, long j16, int i16, int i17, int i18, String replyUsername, int i19, boolean z16, boolean z17, int i26) {
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        kotlin.jvm.internal.o.g(replyUsername, "replyUsername");
        FinderItem finderItemLd = Ld(j16);
        if (finderItemLd != null) {
            FinderClickStruct finderClickStruct = new FinderClickStruct();
            finderClickStruct.f53803d = finderClickStruct.b("SessionId", contextObj.getString(0), true);
            finderClickStruct.f53804e = finderClickStruct.b("ClickUI", "", true);
            finderClickStruct.f53805f = finderClickStruct.b("FeedId", sa(j16), true);
            finderClickStruct.f53806g = finderClickStruct.b("FeedUsr", finderItemLd.getUserName(), true);
            finderClickStruct.f53807h = i16;
            finderClickStruct.f53808i = i17;
            finderClickStruct.f53809j = i18;
            finderClickStruct.f53810k = finderClickStruct.b("ReplyUsr", replyUsername, true);
            finderClickStruct.f53811l = i19;
            finderClickStruct.f53812m = finderItemLd.getLikeCount();
            finderClickStruct.f53813n = finderItemLd.getCommentCount();
            finderClickStruct.f53814o = finderItemLd.getFriendLikeCount();
            finderClickStruct.f53815p = finderItemLd.getMediaType();
            finderClickStruct.f53816q = finderClickStruct.b("Tag", wk5.i0.r(f230312r.a(finderItemLd), ",", ";", false), true);
            finderClickStruct.f53817r = finderClickStruct.b("TagId", "", true);
            finderClickStruct.f53818s = contextObj.getInteger(5);
            finderClickStruct.f53819t = kotlin.jvm.internal.o.b(finderItemLd.getUserName(), np2.c.f(contextObj)) ? 1L : 0L;
            finderClickStruct.f53820u = z16 ? 1L : 0L;
            String string = contextObj.getString(1);
            if (string == null) {
                string = "";
            }
            finderClickStruct.f53821v = finderClickStruct.b("ContextId", string, true);
            String string2 = contextObj.getString(2);
            if (string2 == null) {
                string2 = "";
            }
            finderClickStruct.f53822w = finderClickStruct.b("ClickTabContextId", string2, true);
            finderClickStruct.f53823x = finderClickStruct.b("SessionBuffer", Md(j16, contextObj.getInteger(5)), true);
            finderClickStruct.f53824y = z17 ? 1L : 0L;
            String string3 = contextObj.getString(11);
            finderClickStruct.f53825z = finderClickStruct.b("ExtraInfo", string3 != null ? wk5.i0.r(string3, ",", ";", false) : "", true);
            String string4 = contextObj.getString(12);
            finderClickStruct.A = finderClickStruct.b("enterSourceInfo", string4 != null ? wk5.i0.r(string4, ",", ";", false) : "", true);
            finderClickStruct.B = i26;
            finderClickStruct.k();
            Dg(finderClickStruct);
        }
    }

    public final void Jc(int i16, int i17) {
        FinderSettingCheckStruct finderSettingCheckStruct = new FinderSettingCheckStruct();
        finderSettingCheckStruct.f54974d = i16;
        finderSettingCheckStruct.f54975e = i17;
        finderSettingCheckStruct.k();
        Dg(finderSettingCheckStruct);
    }

    public final String Jd(float f16, long j16, int i16, String traceId, String sourceFeedId, int i17, String clientUdfKv, int i18, int i19, long j17, int i26) throws JSONException {
        kotlin.jvm.internal.o.g(traceId, "traceId");
        kotlin.jvm.internal.o.g(sourceFeedId, "sourceFeedId");
        kotlin.jvm.internal.o.g(clientUdfKv, "clientUdfKv");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("video_duration", j16);
            jSONObject.put("current_play_sec", (int) f16);
            JSONObject jSONObject2 = clientUdfKv.length() == 0 ? new JSONObject() : new JSONObject(clientUdfKv);
            jSONObject2.put("video_play_info", jSONObject);
            jSONObject2.put("watch_cnt", i16);
            jSONObject2.put("feed_progress_duration", Float.valueOf(f16));
            jSONObject2.put("entrance_feed_index", i17);
            jSONObject2.put("entrance_feed_traceid", traceId);
            jSONObject2.put("source_feedid", sourceFeedId);
            if (i18 == 172) {
                jSONObject2.put("ref_commentscene", i19);
                jSONObject2.put("collection_id", ah0.v.t(j17));
            } else if (i18 == 355) {
                jSONObject2.put("feed_columnid", i26);
            }
            String string = jSONObject2.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            return string;
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderReportLogic", e16.getMessage(), null);
            return "";
        }
    }

    public final void Je(String fromUsername, int i16, int i17) {
        kotlin.jvm.internal.o.g(fromUsername, "fromUsername");
        ql3.f.INSTANCE.kvStat(20699, fromUsername + ',' + i16 + ',' + i17);
    }

    public int Jg(int i16) {
        if (i16 == 1) {
            return 18;
        }
        if (i16 == 2) {
            return 15;
        }
        if (i16 == 3) {
            return ((Number) a20.f118939a.L().p()).intValue() == 1 ? 155 : 17;
        }
        if (i16 == 4) {
            return 20;
        }
        if (i16 != 35) {
            return 3;
        }
        return com.tencent.mm.plugin.appbrand.jsapi.nfc.t.CTRL_INDEX;
    }

    public final void Ka(int i16, String eid, String udfKv, al2 al2Var, String str) {
        kotlin.jvm.internal.o.g(eid, "eid");
        kotlin.jvm.internal.o.g(udfKv, "udfKv");
        FinderShowInWXProfileStruct finderShowInWXProfileStruct = new FinderShowInWXProfileStruct();
        finderShowInWXProfileStruct.f54990g = i16;
        finderShowInWXProfileStruct.r(String.valueOf(kc.c()));
        finderShowInWXProfileStruct.q(eid);
        finderShowInWXProfileStruct.t(udfKv);
        finderShowInWXProfileStruct.f54997n = finderShowInWXProfileStruct.b("session_buffer", str, true);
        if (al2Var != null) {
            String string = al2Var.getString(0);
            if (string == null) {
                string = "";
            }
            finderShowInWXProfileStruct.s(string);
            String string2 = al2Var.getString(1);
            if (string2 == null) {
                string2 = "";
            }
            finderShowInWXProfileStruct.f54988e = finderShowInWXProfileStruct.b("findercontextid", string2, true);
            finderShowInWXProfileStruct.p(String.valueOf(al2Var.getInteger(5)));
            String string3 = al2Var.getString(2);
            finderShowInWXProfileStruct.f54994k = finderShowInWXProfileStruct.b("clicktabcontextid", string3 != null ? string3 : "", true);
            finderShowInWXProfileStruct.f54995l = finderShowInWXProfileStruct.b("ref_commentscene", String.valueOf(al2Var.getInteger(7)), true);
        }
        finderShowInWXProfileStruct.k();
        Dg(finderShowInWXProfileStruct);
    }

    public final JSONArray Kd(RecyclerView recyclerView) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        oh5.l lVarR = j42.a1.r(recyclerView, false);
        List<h42.q> listM = j42.a1.m(recyclerView, ((Number) lVarR.f319907d).intValue(), ((Number) lVarR.f319908e).intValue());
        JSONArray jSONArray = new JSONArray();
        for (h42.q qVar : listM) {
            lf0.g gVar = new lf0.g();
            gVar.h("feedid", ah0.v.t(qVar.f258958a.getItemId()));
            gVar.o("feedindex", qVar.f258959b);
            c75.v0 v0Var = qVar.f258960c;
            if (v0Var != null) {
                gVar.o("x", v0Var.f20451a + 1);
                gVar.o("width", v0Var.f20452b);
                gVar.o("height", v0Var.f20453c);
            }
            jSONArray.put(gVar);
        }
        return jSONArray;
    }

    public final void Ke(int i16, int i17, String msgId) {
        kotlin.jvm.internal.o.g(msgId, "msgId");
        FinderSysMsgActionStruct finderSysMsgActionStruct = new FinderSysMsgActionStruct();
        finderSysMsgActionStruct.f55054d = i16;
        finderSysMsgActionStruct.f55055e = i17;
        finderSysMsgActionStruct.f55056f = finderSysMsgActionStruct.b("msgId", msgId, true);
        finderSysMsgActionStruct.k();
        Dg(finderSysMsgActionStruct);
    }

    public final void Kg(FinderObject finderObject, al2 al2Var) {
        kotlin.jvm.internal.o.g(finderObject, "finderObject");
        if (al2Var != null) {
            bv4.m mVarC = bv4.n0.c(f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            ((f3) mVarC).se(finderObject, al2Var.getInteger(5), null);
        }
    }

    public final FinderItem Ld(long j16) {
        FinderItem finderItemH = cl2.k.f24702a.h(j16);
        if (finderItemH != null) {
            return finderItemH;
        }
        com.tencent.mm.plugin.finder.search.k4 k4Var = com.tencent.mm.plugin.finder.search.k4.f118307a;
        FinderItem finderItem = (FinderItem) com.tencent.mm.plugin.finder.search.k4.f118310d.get(Long.valueOf(j16));
        if (finderItem != null) {
            return finderItem;
        }
        ConcurrentHashMap concurrentHashMap = FinderTopicFeedUI.F;
        FinderItem finderItem2 = (FinderItem) FinderTopicFeedUI.F.get(Long.valueOf(j16));
        if (finderItem2 != null) {
            return finderItem2;
        }
        ConcurrentHashMap concurrentHashMap2 = FinderAtTimelineUI.H;
        FinderItem finderItem3 = (FinderItem) FinderAtTimelineUI.H.get(Long.valueOf(j16));
        if (finderItem3 != null) {
            return finderItem3;
        }
        ConcurrentHashMap concurrentHashMap3 = FinderSelfHistoryContentFragment.f103789y;
        FinderItem finderItem4 = (FinderItem) FinderSelfHistoryContentFragment.f103789y.get(Long.valueOf(j16));
        if (finderItem4 != null) {
            return finderItem4;
        }
        ConcurrentHashMap concurrentHashMap4 = FinderRecommendReasonFragment.f104302z;
        return (FinderItem) FinderRecommendReasonFragment.f104302z.get(Long.valueOf(j16));
    }

    public final String Md(long j16, int i16) {
        cd2 cd2Var;
        String string;
        HashMap map = this.f230316g;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(j16);
        sb6.append('_');
        sb6.append(i16);
        s5 s5Var = (s5) map.get(sb6.toString());
        return (s5Var == null || (cd2Var = s5Var.f230623a) == null || (string = cd2Var.getString(1)) == null) ? "" : string;
    }

    public final void Me(Context context, int i16, int i17, Integer num) {
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        FinderClickPatMusicIconStruct finderClickPatMusicIconStruct = new FinderClickPatMusicIconStruct();
        finderClickPatMusicIconStruct.f53798d = System.currentTimeMillis();
        finderClickPatMusicIconStruct.f53799e = i16;
        finderClickPatMusicIconStruct.f53800f = i17;
        finderClickPatMusicIconStruct.f53801g = al2VarJ3 != null ? al2VarJ3.getInteger(5) : 0L;
        finderClickPatMusicIconStruct.f53802h = num != null ? num.intValue() : 0L;
        finderClickPatMusicIconStruct.k();
    }

    public final void Na(int i16, int i17, int i18, boolean z16, int i19, int i26, int i27, boolean z17, boolean z18, al2 al2Var) {
        String string;
        String string2;
        String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(strYa);
        sb6.append(',');
        sb6.append(i16);
        sb6.append(',');
        sb6.append(i17);
        sb6.append(',');
        sb6.append(i18);
        sb6.append(',');
        sb6.append(z16 ? 1 : 0);
        sb6.append(',');
        sb6.append(i19);
        sb6.append(',');
        sb6.append(i26);
        sb6.append(',');
        sb6.append(i27);
        sb6.append(',');
        sb6.append(z17 ? 1 : 0);
        sb6.append(',');
        sb6.append(!z18 ? 1 : 0);
        sb6.append(',');
        String str = "";
        if (al2Var == null || (string = al2Var.getString(1)) == null) {
            string = "";
        }
        sb6.append(string);
        sb6.append(',');
        if (al2Var != null && (string2 = al2Var.getString(2)) != null) {
            str = string2;
        }
        sb6.append(str);
        String string3 = sb6.toString();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderReportLogic", "18947 " + string3, null);
        ql3.f.INSTANCE.kvStat(18947, string3);
    }

    public final void Nc(int i16, boolean z16, String receiver, long j16, String str, al2 al2Var) {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        kotlin.jvm.internal.o.g(receiver, "receiver");
        FinderForwardStruct finderForwardStruct = new FinderForwardStruct();
        finderForwardStruct.f54088r = al2Var != null ? al2Var.getInteger(5) : 0L;
        finderForwardStruct.f54075e = i16;
        finderForwardStruct.f54076f = z16 ? 1L : 2L;
        finderForwardStruct.f54092v = j16;
        finderForwardStruct.u(receiver);
        String str2 = "";
        if (al2Var == null || (string = al2Var.getString(0)) == null) {
            string = "";
        }
        finderForwardStruct.v(string);
        if (al2Var == null || (string2 = al2Var.getString(2)) == null) {
            string2 = "";
        }
        finderForwardStruct.p(string2);
        if (al2Var == null || (string3 = al2Var.getString(1)) == null) {
            string3 = "";
        }
        finderForwardStruct.r(string3);
        finderForwardStruct.t((al2Var == null || (string6 = al2Var.getString(11)) == null) ? "" : wk5.i0.r(string6, ",", ";", false));
        finderForwardStruct.s((al2Var == null || (string5 = al2Var.getString(12)) == null) ? "" : wk5.i0.r(string5, ",", ";", false));
        if (str == null) {
            str = "";
        }
        finderForwardStruct.C = finderForwardStruct.b("ActivityID", str, true);
        if (al2Var != null && (string4 = al2Var.getString(16)) != null) {
            str2 = string4;
        }
        finderForwardStruct.E = finderForwardStruct.b("jump_id", str2, true);
        lf0.g gVar = new lf0.g();
        gVar.p("menu_exp_time", n3.f230499b);
        gVar.h("feed_columnid", al2Var != null ? Integer.valueOf(al2Var.getInteger(20)) : null);
        String string7 = gVar.toString();
        kotlin.jvm.internal.o.f(string7, "toString(...)");
        finderForwardStruct.q(wk5.i0.r(string7, ",", ";", false));
        finderForwardStruct.k();
        Dg(finderForwardStruct);
    }

    public final void Oe(int i16, String userName, String profileBizUin, String str, al2 contextObj) {
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(profileBizUin, "profileBizUin");
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        FinderProfileAtPersonStruct finderProfileAtPersonStruct = new FinderProfileAtPersonStruct();
        finderProfileAtPersonStruct.f54799d = i16;
        finderProfileAtPersonStruct.f54801f = finderProfileAtPersonStruct.b("ProfileUsername", userName, true);
        finderProfileAtPersonStruct.f54802g = finderProfileAtPersonStruct.b("ProfileBizUin", profileBizUin, true);
        finderProfileAtPersonStruct.f54803h = finderProfileAtPersonStruct.b("ExtInfo", str, true);
        finderProfileAtPersonStruct.f54804i = finderProfileAtPersonStruct.b("Contextid", contextObj.getString(1), true);
        String string = contextObj.getString(11);
        finderProfileAtPersonStruct.f54805j = finderProfileAtPersonStruct.b("ExtraInfo", string != null ? wk5.i0.r(string, ",", ";", false) : "", true);
        String string2 = contextObj.getString(12);
        finderProfileAtPersonStruct.f54806k = finderProfileAtPersonStruct.b("EnterSourceInfo", string2 != null ? wk5.i0.r(string2, ",", ";", false) : "", true);
        finderProfileAtPersonStruct.k();
        Dg(finderProfileAtPersonStruct);
    }

    public final void Pa(long j16) {
        FinderItem finderItemLd = Ld(j16);
        if (finderItemLd != null) {
            FinderObject feedObject = finderItemLd.getFeedObject();
            String str = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya() + ',' + sa(feedObject.getId()) + ',' + feedObject.getUsername() + ',' + feedObject.getRecommendType() + ',' + finderItemLd.getMediaType();
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderReportLogic", "18974 " + str, null);
            ql3.f.INSTANCE.kvStat(18974, str);
        }
    }

    public final void Qb(int i16, int i17, int i18, int i19, long j16) {
        String str;
        FinderMsgItemClickStruct finderMsgItemClickStruct = new FinderMsgItemClickStruct();
        String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
        if (strYa == null) {
            strYa = "";
        }
        finderMsgItemClickStruct.f54584d = finderMsgItemClickStruct.b("SessionId", strYa, true);
        finderMsgItemClickStruct.f54585e = i16;
        finderMsgItemClickStruct.f54589i = i17;
        finderMsgItemClickStruct.f54586f = i18;
        finderMsgItemClickStruct.f54587g = i19;
        if (j16 == 0) {
            str = "0";
        } else if (j16 > 0) {
            str = Long.toString(j16, 10);
        } else {
            char[] cArr = new char[64];
            long j17 = (j16 >>> 1) / 5;
            long j18 = 10;
            int i26 = 63;
            cArr[63] = Character.forDigit((int) (j16 - (j17 * j18)), 10);
            while (j17 > 0) {
                i26--;
                cArr[i26] = Character.forDigit((int) (j17 % j18), 10);
                j17 /= j18;
            }
            str = new String(cArr, i26, 64 - i26);
        }
        finderMsgItemClickStruct.f54588h = finderMsgItemClickStruct.b("feedid", str, true);
        finderMsgItemClickStruct.k();
        Dg(finderMsgItemClickStruct);
    }

    public final void Qe(long j16, String action, long j17, String str, al2 al2Var) {
        kotlin.jvm.internal.o.g(action, "action");
        FinderAtFeedReportStruct finderAtFeedReportStruct = new FinderAtFeedReportStruct();
        finderAtFeedReportStruct.f53635d = j16;
        finderAtFeedReportStruct.f53636e = finderAtFeedReportStruct.b("Action", action, true);
        finderAtFeedReportStruct.f53641j = j17;
        finderAtFeedReportStruct.f53642k = finderAtFeedReportStruct.b("ActivityId", str, true);
        finderAtFeedReportStruct.f53640i = al2Var != null ? al2Var.getInteger(5) : 0L;
        finderAtFeedReportStruct.f53637f = finderAtFeedReportStruct.b("SessionId", al2Var != null ? al2Var.getString(0) : null, true);
        finderAtFeedReportStruct.f53638g = finderAtFeedReportStruct.b("ClickTabContextid", al2Var != null ? al2Var.getString(2) : null, true);
        finderAtFeedReportStruct.f53639h = finderAtFeedReportStruct.b("FinderContexId", al2Var != null ? al2Var.getString(1) : null, true);
        finderAtFeedReportStruct.k();
        Dg(finderAtFeedReportStruct);
    }

    public final void Ra(String str, String str2, int i16, int i17, int i18, int i19, al2 al2Var, String str3, String str4) {
        FinderHotSearchClickStruct finderHotSearchClickStruct = new FinderHotSearchClickStruct();
        if (al2Var != null) {
            finderHotSearchClickStruct.f54102d = finderHotSearchClickStruct.b("sessionid", al2Var.getString(0), true);
            finderHotSearchClickStruct.f54103e = finderHotSearchClickStruct.b("clickTabContextid", al2Var.getString(2), true);
            finderHotSearchClickStruct.f54104f = al2Var.getInteger(5);
        }
        finderHotSearchClickStruct.f54110l = finderHotSearchClickStruct.b("reasonId", str2 != null ? wk5.i0.r(str2, ",", ";", false) : "", true);
        finderHotSearchClickStruct.f54105g = finderHotSearchClickStruct.b("ItemId", str, true);
        finderHotSearchClickStruct.f54106h = i16;
        finderHotSearchClickStruct.f54107i = i17;
        finderHotSearchClickStruct.f54108j = i18;
        finderHotSearchClickStruct.f54109k = i19;
        finderHotSearchClickStruct.f54111m = finderHotSearchClickStruct.b("hotWordId", str3, true);
        finderHotSearchClickStruct.f54112n = finderHotSearchClickStruct.b("requestId", str4, true);
        finderHotSearchClickStruct.k();
        Dg(finderHotSearchClickStruct);
    }

    public final void Rb(int i16, int i17, int i18, long j16) {
        String str;
        FinderMsgItemClickStruct finderMsgItemClickStruct = new FinderMsgItemClickStruct();
        String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
        if (strYa == null) {
            strYa = "";
        }
        finderMsgItemClickStruct.f54584d = finderMsgItemClickStruct.b("SessionId", strYa, true);
        finderMsgItemClickStruct.f54585e = i16;
        finderMsgItemClickStruct.f54589i = 0L;
        finderMsgItemClickStruct.f54586f = i17;
        finderMsgItemClickStruct.f54587g = i18;
        if (j16 == 0) {
            str = "0";
        } else if (j16 > 0) {
            str = Long.toString(j16, 10);
        } else {
            char[] cArr = new char[64];
            long j17 = (j16 >>> 1) / 5;
            long j18 = 10;
            char cForDigit = Character.forDigit((int) (j16 - (j17 * j18)), 10);
            int i19 = 63;
            cArr[63] = cForDigit;
            while (j17 > 0) {
                i19--;
                cArr[i19] = Character.forDigit((int) (j17 % j18), 10);
                j17 /= j18;
            }
            str = new String(cArr, i19, 64 - i19);
        }
        finderMsgItemClickStruct.f54588h = finderMsgItemClickStruct.b("feedid", str, true);
        finderMsgItemClickStruct.k();
        Dg(finderMsgItemClickStruct);
    }

    public final s5 Rd(long j16, int i16, String str) {
        String strConcat;
        if (str == null || (strConcat = "_".concat(str)) == null) {
            strConcat = "";
        }
        return (s5) this.f230316g.get(j16 + '_' + i16 + strConcat);
    }

    public void Re(int i16, long j16, long j17, int i17, int i18, long j18, long j19, long j26, long j27, int i19, int i26, String statistics, int i27, int i28, String cgiErrmsg, int i29, int i36, String liveEventMsg, String extra, String snn, long j28, long j29, String session) {
        kotlin.jvm.internal.o.g(statistics, "statistics");
        kotlin.jvm.internal.o.g(cgiErrmsg, "cgiErrmsg");
        kotlin.jvm.internal.o.g(liveEventMsg, "liveEventMsg");
        kotlin.jvm.internal.o.g(extra, "extra");
        kotlin.jvm.internal.o.g(snn, "snn");
        kotlin.jvm.internal.o.g(session, "session");
        FinderLiveStatisticsReportStruct finderLiveStatisticsReportStruct = new FinderLiveStatisticsReportStruct();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        finderLiveStatisticsReportStruct.f54515d = 7L;
        finderLiveStatisticsReportStruct.f54516e = i16;
        finderLiveStatisticsReportStruct.f54517f = i17;
        finderLiveStatisticsReportStruct.f54518g = i18;
        ((f12.a1) ((qa) bv4.n0.c(qa.class))).getClass();
        uk2.e2 e2Var = uk2.e2.f373655a;
        finderLiveStatisticsReportStruct.f54519h = ((Number) ((oh5.n) uk2.e2.f373659e).getValue()).intValue();
        finderLiveStatisticsReportStruct.f54520i = j18;
        finderLiveStatisticsReportStruct.f54521j = j19;
        finderLiveStatisticsReportStruct.f54522k = j26;
        finderLiveStatisticsReportStruct.f54523l = j27;
        finderLiveStatisticsReportStruct.f54524m = i19;
        finderLiveStatisticsReportStruct.f54525n = i26;
        finderLiveStatisticsReportStruct.f54526o = finderLiveStatisticsReportStruct.b("statistics", wk5.i0.r(statistics, ",", ";", false), true);
        finderLiveStatisticsReportStruct.f54527p = i27;
        finderLiveStatisticsReportStruct.f54528q = i28;
        finderLiveStatisticsReportStruct.f54529r = finderLiveStatisticsReportStruct.b("cgiErrmsg", cgiErrmsg, true);
        finderLiveStatisticsReportStruct.f54530s = i29;
        finderLiveStatisticsReportStruct.f54531t = i36;
        finderLiveStatisticsReportStruct.f54532u = finderLiveStatisticsReportStruct.b("liveEventMsg", liveEventMsg, true);
        finderLiveStatisticsReportStruct.f54533v = finderLiveStatisticsReportStruct.b("extra", extra, true);
        finderLiveStatisticsReportStruct.f54534w = finderLiveStatisticsReportStruct.b("snn", snn, true);
        finderLiveStatisticsReportStruct.f54535x = j28;
        finderLiveStatisticsReportStruct.f54536y = j29;
        finderLiveStatisticsReportStruct.f54537z = finderLiveStatisticsReportStruct.b("localsession", session, true);
        finderLiveStatisticsReportStruct.A = j16;
        finderLiveStatisticsReportStruct.B = j17;
        if (i16 == 2) {
            lf0.g gVar = new lf0.g();
            nl nlVar = nl.f420402a;
            gVar.o("enableClickRedDotPreloadPlayer", ((Number) ((o32.g) ((oh5.n) nl.N0).getValue()).p()).intValue());
            String string = gVar.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            finderLiveStatisticsReportStruct.C = finderLiveStatisticsReportStruct.b("exptJson", wk5.i0.r(string, ",", ";", false), true);
        }
        finderLiveStatisticsReportStruct.k();
        Dg(finderLiveStatisticsReportStruct);
    }

    public final void Ta(Context context, int i16) {
        jz jzVar;
        kotlin.jvm.internal.o.g(context, "context");
        FinderLocationRequestStruct finderLocationRequestStruct = new FinderLocationRequestStruct();
        if (context instanceof MMFragmentActivity) {
            jzVar = (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class);
        } else {
            jzVar = null;
        }
        if (jzVar != null) {
            finderLocationRequestStruct.f54575e = finderLocationRequestStruct.b("SessionId", jzVar.f126833p, true);
        } else {
            String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
            if (strYa == null) {
                strYa = "";
            }
            finderLocationRequestStruct.f54575e = finderLocationRequestStruct.b("SessionId", strYa, true);
        }
        finderLocationRequestStruct.f54574d = i16;
        finderLocationRequestStruct.k();
        Dg(finderLocationRequestStruct);
    }

    public final void Te(String str, String str2, String str3, int i16, long j16, long j17, long j18, int i17) {
        ql3.f fVar = ql3.f.INSTANCE;
        Object[] objArr = new Object[8];
        if (str == null) {
            str = "";
        }
        objArr[0] = str;
        if (str2 == null) {
            str2 = "";
        }
        objArr[1] = str2;
        if (str3 == null) {
            str3 = "";
        }
        objArr[2] = str3;
        objArr[3] = Integer.valueOf(i16);
        objArr[4] = ah0.v.t(j16);
        objArr[5] = Long.valueOf(j17);
        objArr[6] = Long.valueOf(j18);
        objArr[7] = Integer.valueOf(Ce(i17));
        fVar.c(21834, objArr);
    }

    public final void Vc(long j16, int i16, long j17, String receiver, long j18, al2 al2Var) {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        kotlin.jvm.internal.o.g(receiver, "receiver");
        FinderForwardStruct finderForwardStruct = new FinderForwardStruct();
        finderForwardStruct.f54088r = al2Var != null ? al2Var.getInteger(5) : 0L;
        finderForwardStruct.f54075e = i16;
        finderForwardStruct.f54076f = j17;
        finderForwardStruct.f54092v = j18;
        finderForwardStruct.u(receiver);
        String str = "";
        if (al2Var == null || (string = al2Var.getString(0)) == null) {
            string = "";
        }
        finderForwardStruct.v(string);
        finderForwardStruct.f54091u = finderForwardStruct.b("SessionBuffer", Md(j16, al2Var != null ? al2Var.getInteger(5) : 0), true);
        if (al2Var == null || (string2 = al2Var.getString(2)) == null) {
            string2 = "";
        }
        finderForwardStruct.p(string2);
        if (al2Var == null || (string3 = al2Var.getString(1)) == null) {
            string3 = "";
        }
        finderForwardStruct.r(string3);
        finderForwardStruct.t((al2Var == null || (string6 = al2Var.getString(11)) == null) ? "" : wk5.i0.r(string6, ",", ";", false));
        finderForwardStruct.s((al2Var == null || (string5 = al2Var.getString(12)) == null) ? "" : wk5.i0.r(string5, ",", ";", false));
        finderForwardStruct.B = finderForwardStruct.b("ColumnId", ah0.v.t(j16), true);
        if (al2Var != null && (string4 = al2Var.getString(16)) != null) {
            str = string4;
        }
        finderForwardStruct.E = finderForwardStruct.b("jump_id", str, true);
        lf0.g gVar = new lf0.g();
        gVar.p("menu_exp_time", n3.f230499b);
        gVar.h("feed_columnid", al2Var != null ? Integer.valueOf(al2Var.getInteger(20)) : null);
        String string7 = gVar.toString();
        kotlin.jvm.internal.o.f(string7, "toString(...)");
        finderForwardStruct.q(wk5.i0.r(string7, ",", ";", false));
        finderForwardStruct.k();
        Dg(finderForwardStruct);
    }

    public final void Vf(String contextId, boolean z16, boolean z17, lf0.g data, int i16, int i17, int i18, int i19, int i26, String adPosId, long j16, long j17, int i27, float f16) {
        kotlin.jvm.internal.o.g(contextId, "contextId");
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(adPosId, "adPosId");
        try {
            lf0.g gVar = new lf0.g();
            gVar.o("report_type", z17 ? 2 : 1);
            gVar.h("advert_group_id", data.optString(oa.b.GROUP_ID));
            gVar.h("trace_id", data.optString("traceid"));
            String strOptString = data.optString("apurl");
            String strOptString2 = data.optString("rl");
            if (z17) {
                strOptString = strOptString2;
            }
            gVar.h("report_link", strOptString);
            gVar.o("pos_type", data.optInt("pos_type"));
            gVar.o("click_pos", i18);
            gVar.o("ad_w", i16);
            gVar.o("ad_h", i17);
            gVar.h("pt", data.opt("pt"));
            gVar.r("viewable", z16);
            gVar.o("screen_cnt", 1);
            gVar.o("from_h5", 0);
            gVar.o("from_game", 0);
            gVar.o("exposure_type", z16 ? 1 : 0);
            lf0.g gVar2 = new lf0.g();
            gVar2.o("screen_x", i19);
            gVar2.o("screen_y", i26);
            gVar2.o("ad_unit_number", 1);
            gVar2.o("ad_number", 1);
            gVar2.o("ad_index", 0);
            gVar2.p("page_enter_time", j17);
            j8 j8Var = j8.f96799a;
            gVar2.o("phone_screen_width", j8Var.c());
            gVar2.o("phone_screen_height", j8Var.a());
            gVar.h("wxa_report_detail", gVar2);
            lf0.g gVar3 = new lf0.g();
            gVar3.h("oaid", ((q90.g) ((r90.q3) bv4.n0.c(r90.q3.class))).q8());
            ((q90.g) ((r90.q3) bv4.n0.c(r90.q3.class))).fa();
            gVar3.h("imei", "");
            gVar3.h("common_device_id", ((q90.g) ((r90.q3) bv4.n0.c(r90.q3.class))).aa());
            gVar.h("ext_click_comm", gVar3.toString());
            gVar.h("pos_id", adPosId);
            gVar.p("aid", j16);
            lf0.g gVar4 = new lf0.g();
            gVar4.h("context_id", contextId);
            gVar4.o("pos", i27);
            gVar.h("channels_extra_data", gVar4.toString());
            if (z17) {
                gVar.h("current_play_sec", Float.valueOf(f16));
            }
            String string = gVar.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            rg0.j1.d().g(new z5(1, string));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("Finder.FinderReportLogic", e16, "reportExpose", new Object[0]);
        }
    }

    public final void Wc(om2 collection, long j16, String receiver, long j17, al2 al2Var) {
        String string;
        String string2;
        String string3;
        lf0.g gVar;
        String string4;
        String string5;
        kotlin.jvm.internal.o.g(collection, "collection");
        kotlin.jvm.internal.o.g(receiver, "receiver");
        FinderForwardStruct finderForwardStruct = new FinderForwardStruct();
        finderForwardStruct.f54088r = al2Var != null ? al2Var.getInteger(5) : 0L;
        if (collection.getInteger(13) > 0) {
            finderForwardStruct.f54088r = collection.getInteger(13);
        }
        finderForwardStruct.f54076f = j16;
        finderForwardStruct.f54092v = j17;
        finderForwardStruct.u(receiver);
        String str = "";
        if (al2Var == null || (string = al2Var.getString(0)) == null) {
            string = "";
        }
        finderForwardStruct.v(string);
        if (al2Var == null || (string2 = al2Var.getString(2)) == null) {
            string2 = "";
        }
        finderForwardStruct.p(string2);
        if (al2Var == null || (string3 = al2Var.getString(1)) == null) {
            string3 = "";
        }
        finderForwardStruct.r(string3);
        finderForwardStruct.s((al2Var == null || (string5 = al2Var.getString(12)) == null) ? "" : wk5.i0.r(string5, ",", ";", false));
        lf0.g gVar2 = new lf0.g();
        gVar2.p("menu_exp_time", n3.f230499b);
        gVar2.h("feed_columnid", al2Var != null ? Integer.valueOf(al2Var.getInteger(20)) : null);
        String string6 = gVar2.toString();
        kotlin.jvm.internal.o.f(string6, "toString(...)");
        finderForwardStruct.q(wk5.i0.r(string6, ",", ";", false));
        if (x8.K0(al2Var != null ? al2Var.getString(11) : null)) {
            gVar = new lf0.g();
        } else {
            try {
                if (al2Var != null && (string4 = al2Var.getString(11)) != null) {
                    str = string4;
                }
                gVar = new lf0.g(str);
            } catch (JSONException unused) {
                gVar = new lf0.g();
            }
        }
        gVar.h("collection_id", ah0.v.t(collection.getLong(0)));
        gVar.o("collection_feed_num", collection.getInteger(4));
        String string7 = gVar.toString();
        kotlin.jvm.internal.o.f(string7, "toString(...)");
        finderForwardStruct.t(wk5.i0.r(string7, ",", ";", false));
        finderForwardStruct.k();
        Dg(finderForwardStruct);
    }

    public final int Xd() {
        if (com.tencent.mm.sdk.platformtools.w4.y(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
            return 1;
        }
        if (com.tencent.mm.sdk.platformtools.w4.o(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
            return 2;
        }
        if (com.tencent.mm.sdk.platformtools.w4.p(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
            return 3;
        }
        if (com.tencent.mm.sdk.platformtools.w4.q(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
            return 4;
        }
        return com.tencent.mm.sdk.platformtools.w4.r(com.tencent.mm.sdk.platformtools.a3.f181960a) ? 5 : 0;
    }

    public void Xe(long j16, String appId, String clickId, long j17, String sessionid, String setting, String requestId) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(clickId, "clickId");
        kotlin.jvm.internal.o.g(sessionid, "sessionid");
        kotlin.jvm.internal.o.g(setting, "setting");
        kotlin.jvm.internal.o.g(requestId, "requestId");
        OpenSmallappShopStruct openSmallappShopStruct = new OpenSmallappShopStruct();
        openSmallappShopStruct.f56887d = System.currentTimeMillis();
        openSmallappShopStruct.f56888e = j16;
        openSmallappShopStruct.f56891h = openSmallappShopStruct.b("appid", appId, true);
        openSmallappShopStruct.f56894k = openSmallappShopStruct.b("clickid", clickId, true);
        openSmallappShopStruct.f56889f = j17;
        openSmallappShopStruct.f56893j = openSmallappShopStruct.b("finderid", k12.b.f285577e.A(), true);
        openSmallappShopStruct.f56892i = openSmallappShopStruct.b("session_id", sessionid, true);
        openSmallappShopStruct.f56890g = openSmallappShopStruct.b("setting", setting, true);
        openSmallappShopStruct.f56895l = openSmallappShopStruct.b("requestID", requestId, true);
        openSmallappShopStruct.k();
        Dg(openSmallappShopStruct);
    }

    public final void Ye(long j16, long j17, long j18, al2 al2Var) {
        ActivityBrowseClickStruct activityBrowseClickStruct = new ActivityBrowseClickStruct();
        activityBrowseClickStruct.f52361h = j16;
        activityBrowseClickStruct.f52362i = activityBrowseClickStruct.b("EventTime", String.valueOf(kc.c()), true);
        activityBrowseClickStruct.f52363j = j17;
        activityBrowseClickStruct.f52364k = activityBrowseClickStruct.b("ActivityId", ah0.v.t(j18), true);
        activityBrowseClickStruct.f52360g = al2Var != null ? al2Var.getInteger(5) : 0L;
        activityBrowseClickStruct.f52357d = activityBrowseClickStruct.b("SessionId", al2Var != null ? al2Var.getString(0) : null, true);
        activityBrowseClickStruct.f52358e = activityBrowseClickStruct.b("ClickTabContextid", al2Var != null ? al2Var.getString(2) : null, true);
        activityBrowseClickStruct.f52359f = activityBrowseClickStruct.b("FinderContexId", al2Var != null ? al2Var.getString(1) : null, true);
        activityBrowseClickStruct.k();
        Dg(activityBrowseClickStruct);
    }

    public final void Zb(int i16, String str, String str2, long j16, int i17) {
        FinderItem finderItemLd = Ld(j16);
        if (finderItemLd != null) {
            FinderCommentClickStruct finderCommentClickStruct = new FinderCommentClickStruct();
            String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
            if (strYa == null) {
                strYa = "";
            }
            finderCommentClickStruct.f53826d = finderCommentClickStruct.b("SessionId", strYa, true);
            finderCommentClickStruct.f53827e = finderCommentClickStruct.b("ClickUI", "", true);
            finderCommentClickStruct.f53828f = finderCommentClickStruct.b("FeedId", sa(j16), true);
            finderCommentClickStruct.f53829g = finderCommentClickStruct.b("FeedUsr", finderItemLd.getUserName(), true);
            finderCommentClickStruct.f53830h = finderItemLd.getLikeCount();
            finderCommentClickStruct.f53831i = finderItemLd.getCommentCount();
            finderCommentClickStruct.f53832j = finderItemLd.getFriendLikeCount();
            finderCommentClickStruct.f53833k = i17;
            finderCommentClickStruct.f53834l = i16;
            finderCommentClickStruct.f53835m = ((Number) a20.f118939a.m().p()).intValue() == 1 ? 1L : 0L;
            finderCommentClickStruct.f53836n = finderCommentClickStruct.b("ContextId", str, true);
            finderCommentClickStruct.f53837o = finderCommentClickStruct.b("ClickTabContextId", str2, true);
            finderCommentClickStruct.k();
            Dg(finderCommentClickStruct);
        }
    }

    public final String Zd(String str, int i16, long j16) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        try {
            JSONObject jSONObject = new JSONObject();
            if (i16 == 2) {
                String str2 = (String) ph5.n0.X(wk5.n0.b0(str, new String[]{"\u00b7"}, false, 0, 6, null));
                if (str2 != null) {
                    jSONObject.put("topic", str2);
                }
            } else {
                jSONObject.put("topic", str);
            }
            jSONObject.put("type", i16);
            jSONObject.put("count", j16);
            jSONArray.put(jSONObject);
        } catch (Exception unused) {
        }
        String string = jSONArray.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public final void aa(Context context, long j16, String key, y42.l0 infoEx) throws JSONException {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        FinderJumpInfo finderJumpInfo = infoEx.f429607a;
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        s5 s5VarRd = Rd(j16, jzVar != null ? jzVar.J3().getInteger(5) : 0, null);
        cd2 cd2Var = s5VarRd != null ? s5VarRd.f230623a : null;
        if (cd2Var != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("jumpinfoType", finderJumpInfo.getJumpinfo_type());
                NativeInfo native_info = finderJumpInfo.getNative_info();
                jSONObject.put("nativeType", native_info != null ? Integer.valueOf(native_info.getNative_type()) : null);
                jSONObject.put("wording", finderJumpInfo.getWording());
                String string = cd2Var.getString(5);
                if (string == null) {
                    string = "";
                }
                JSONObject jSONObject2 = string.length() == 0 ? new JSONObject() : new JSONObject(string);
                JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("jumpicon_info");
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                }
                jSONObjectOptJSONObject.put("jumpicon_info", jSONObject);
                jSONObject2.put(key, jSONObjectOptJSONObject);
                cd2Var.set(5, jSONObject2.toString());
            } catch (JSONException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderReportLogic", e16.getMessage(), null);
            }
        }
    }

    public final lf0.g ae() {
        if (this.f230323q == null) {
            lf0.g gVar = new lf0.g();
            gVar.o("screenwidth", is4.a.B(com.tencent.mm.sdk.platformtools.a3.f181960a));
            gVar.o("screenheight", is4.a.k(com.tencent.mm.sdk.platformtools.a3.f181960a));
            this.f230323q = gVar;
        }
        lf0.g gVar2 = this.f230323q;
        return gVar2 == null ? new lf0.g() : gVar2;
    }

    public final void cb(int i16, int i17, int i18) {
        FinderModeMessageStruct finderModeMessageStruct = new FinderModeMessageStruct();
        finderModeMessageStruct.f54576d = i16;
        finderModeMessageStruct.f54577e = i17;
        finderModeMessageStruct.f54578f = i18;
        finderModeMessageStruct.k();
        Dg(finderModeMessageStruct);
    }

    public final void cf(String appId, int i16, al2 al2Var, String resId) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(resId, "resId");
        WeAppAtChannelsStruct weAppAtChannelsStruct = new WeAppAtChannelsStruct();
        weAppAtChannelsStruct.f59311d = weAppAtChannelsStruct.b("AppID", appId, true);
        weAppAtChannelsStruct.f59312e = i16;
        weAppAtChannelsStruct.f59317j = weAppAtChannelsStruct.b("pageResrouceID", resId, true);
        if (al2Var != null) {
            weAppAtChannelsStruct.f59314g = weAppAtChannelsStruct.b("ContextId", al2Var.getString(1), true);
            weAppAtChannelsStruct.f59316i = al2Var.getInteger(5);
            weAppAtChannelsStruct.f59315h = weAppAtChannelsStruct.b("click_tab_context_id", al2Var.getString(2), true);
            weAppAtChannelsStruct.f59313f = weAppAtChannelsStruct.b("sessionID", al2Var.getString(0), true);
        }
        weAppAtChannelsStruct.k();
        Dg(weAppAtChannelsStruct);
    }

    public final void da(int i16, long j16, float f16, long j17, int i17, String traceId, String sourceFeedId, int i18, int i19, long j18, int i26) {
        kotlin.jvm.internal.o.g(traceId, "traceId");
        kotlin.jvm.internal.o.g(sourceFeedId, "sourceFeedId");
        s5 s5VarRd = Rd(j16, i16, null);
        cd2 cd2Var = s5VarRd != null ? s5VarRd.f230623a : null;
        if (cd2Var != null) {
            String string = cd2Var.getString(5);
            if (string == null) {
                string = "";
            }
            cd2Var.set(5, Jd(f16, j17, i17, traceId, sourceFeedId, i18, string, i16, i19, j18, i26));
        }
    }

    public final void dd(long j16, int i16, long j17, String fromUser, int i17, int i18, String str, String str2, int i19, long j18, String str3) {
        long j19;
        bd2 feedBgmInfo;
        bb2 bb2Var;
        bd2 feedBgmInfo2;
        bd2 feedBgmInfo3;
        kotlin.jvm.internal.o.g(fromUser, "fromUser");
        FinderEnterSharedCardStruct finderEnterSharedCardStruct = new FinderEnterSharedCardStruct();
        String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
        if (strYa == null) {
            strYa = "";
        }
        finderEnterSharedCardStruct.f53865d = finderEnterSharedCardStruct.b("SessionId", strYa, true);
        finderEnterSharedCardStruct.f53866e = i16;
        finderEnterSharedCardStruct.f53867f = j17;
        finderEnterSharedCardStruct.f53868g = finderEnterSharedCardStruct.b("SourceUsr", fromUser, true);
        finderEnterSharedCardStruct.f53869h = finderEnterSharedCardStruct.b("FeedId", sa(j16), true);
        finderEnterSharedCardStruct.f53874m = i17;
        finderEnterSharedCardStruct.f53875n = i18;
        if (str2 != null) {
            finderEnterSharedCardStruct.f53880s = finderEnterSharedCardStruct.b("contextid", str2, true);
        }
        if (str != null) {
            finderEnterSharedCardStruct.f53879r = finderEnterSharedCardStruct.b("ActivityID", str, true);
        }
        FinderItem finderItemLd = Ld(j16);
        if (finderItemLd != null) {
            finderEnterSharedCardStruct.f53870i = finderEnterSharedCardStruct.b("FeedUsr", finderItemLd.getFeedObject().getUsername(), true);
            finderEnterSharedCardStruct.f53871j = finderEnterSharedCardStruct.b("Tag", wk5.i0.r(f230312r.a(finderItemLd), ",", ";", false), true);
            LinkedList<q04> mediaList = finderItemLd.getMediaList();
            ArrayList arrayList = new ArrayList(ph5.d0.q(mediaList, 10));
            Iterator<T> it = mediaList.iterator();
            while (true) {
                j19 = 1;
                if (!it.hasNext()) {
                    break;
                }
                if (x8.K0(((q04) it.next()).getString(16))) {
                    j19 = 0;
                }
                finderEnterSharedCardStruct.f53873l = j19;
                arrayList.add(oh5.f0.f319900a);
            }
            FinderObjectDesc objectDesc = finderItemLd.getFinderObject().getObjectDesc();
            String string = null;
            finderEnterSharedCardStruct.f53876o = finderEnterSharedCardStruct.b("GroupID", (objectDesc == null || (feedBgmInfo3 = objectDesc.getFeedBgmInfo()) == null) ? null : feedBgmInfo3.getString(1), true);
            FinderObjectDesc objectDesc2 = finderItemLd.getFeedObject().getObjectDesc();
            if (((objectDesc2 == null || (feedBgmInfo2 = objectDesc2.getFeedBgmInfo()) == null) ? null : (bb2) feedBgmInfo2.getCustom(0)) != null) {
                FinderObjectDesc objectDesc3 = finderItemLd.getFeedObject().getObjectDesc();
                if (objectDesc3 != null && (feedBgmInfo = objectDesc3.getFeedBgmInfo()) != null && (bb2Var = (bb2) feedBgmInfo.getCustom(0)) != null) {
                    string = bb2Var.getString(0);
                }
                if (!(string == null || string.length() == 0)) {
                    j19 = 2;
                }
            }
            finderEnterSharedCardStruct.f53877p = j19;
        }
        finderEnterSharedCardStruct.f53881t = i19;
        finderEnterSharedCardStruct.f53883v = j18;
        finderEnterSharedCardStruct.f53884w = finderEnterSharedCardStruct.b("messageid", str3, true);
        finderEnterSharedCardStruct.k();
        Dg(finderEnterSharedCardStruct);
    }

    public final String de(List list, String str) {
        StringBuilder sb6 = new StringBuilder("");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            sb6.append((String) it.next());
            sb6.append(str);
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return wk5.n0.W(string, str);
    }

    public final void df(int i16, String eid, String udfKv, al2 al2Var) {
        kotlin.jvm.internal.o.g(eid, "eid");
        kotlin.jvm.internal.o.g(udfKv, "udfKv");
        MentionedFeedFilterStruct mentionedFeedFilterStruct = new MentionedFeedFilterStruct();
        mentionedFeedFilterStruct.f56279f = i16;
        mentionedFeedFilterStruct.f56280g = mentionedFeedFilterStruct.b("event_time", String.valueOf(kc.c()), true);
        mentionedFeedFilterStruct.f56281h = mentionedFeedFilterStruct.b("eid", eid, true);
        mentionedFeedFilterStruct.f56282i = mentionedFeedFilterStruct.b("udf_kv", wk5.i0.r(udfKv, ",", ";", false), true);
        if (al2Var != null) {
            mentionedFeedFilterStruct.f56277d = mentionedFeedFilterStruct.b("sessionid", al2Var.getString(0), true);
            mentionedFeedFilterStruct.f56278e = mentionedFeedFilterStruct.b("findercontextid", al2Var.getString(2), true);
        }
        mentionedFeedFilterStruct.k();
        Dg(mentionedFeedFilterStruct);
    }

    public final void ef(long j16, int i16, int i17, int i18, int i19, String mutualAdInfo, al2 al2Var) {
        kotlin.jvm.internal.o.g(mutualAdInfo, "mutualAdInfo");
        FinderAdIconExpoClickNewStruct finderAdIconExpoClickNewStruct = new FinderAdIconExpoClickNewStruct();
        finderAdIconExpoClickNewStruct.f53625d = finderAdIconExpoClickNewStruct.b("feedid", sa(j16), true);
        finderAdIconExpoClickNewStruct.f53627f = i16;
        finderAdIconExpoClickNewStruct.f53628g = i17;
        if (i17 == 2) {
            lf0.g gVar = new lf0.g();
            gVar.o("duration", i19);
            gVar.o("playpercent", (int) (((i18 * 1.0f) / i19) * 100));
            String string = gVar.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            finderAdIconExpoClickNewStruct.f53629h = finderAdIconExpoClickNewStruct.b("feedplayinfo", wk5.i0.r(string, ",", ";", false), true);
        }
        finderAdIconExpoClickNewStruct.f53630i = finderAdIconExpoClickNewStruct.b("MutualAdInfo", wk5.i0.r(mutualAdInfo, ",", ";", false), true);
        if (al2Var != null) {
            String string2 = al2Var.getString(11);
            finderAdIconExpoClickNewStruct.f53633l = finderAdIconExpoClickNewStruct.b("ExtraInfo", string2 != null ? wk5.i0.r(string2, ",", ";", false) : "", true);
            String string3 = al2Var.getString(12);
            finderAdIconExpoClickNewStruct.f53634m = finderAdIconExpoClickNewStruct.b("enterSourceInfo", string3 != null ? wk5.i0.r(string3, ",", ";", false) : "", true);
            finderAdIconExpoClickNewStruct.f53631j = finderAdIconExpoClickNewStruct.b("sessionbuffer", wk5.i0.r(((f3) bv4.n0.c(f3.class)).Md(j16, al2Var.getInteger(5)), ",", ";", false), true);
            finderAdIconExpoClickNewStruct.f53632k = finderAdIconExpoClickNewStruct.b("Contextid", al2Var.getString(1), true);
            finderAdIconExpoClickNewStruct.f53626e = al2Var.getInteger(5);
        }
        finderAdIconExpoClickNewStruct.k();
        Dg(finderAdIconExpoClickNewStruct);
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void fa(android.content.Context r21, com.tencent.mm.plugin.finder.storage.FinderItem r22) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fk2.f3.fa(android.content.Context, com.tencent.mm.plugin.finder.storage.FinderItem):void");
    }

    public final void ga(c75.s0 holder, long j16, FinderItem feedObject) {
        ss0 ss0Var;
        String string;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(feedObject, "feedObject");
        long j17 = 0;
        float currentPosMs = (((FinderVideoLayout) holder.n(R.id.e_k)) != null ? r1.getCurrentPosMs() : 0L) / 1000;
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        int integer = jzVar != null ? jzVar.J3().getInteger(5) : 0;
        q04 q04Var = (q04) ph5.n0.X(feedObject.getMediaList());
        int integer2 = q04Var != null ? q04Var.getInteger(3) : 0;
        int iB3 = ((to2.i2) d05.u.f207372a.e(w6.class).a(to2.i2.class)).B3(j16) + 1;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVar2 = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar2 != null ? jzVar2.J3() : null;
        int adapterPosition = holder.getAdapterPosition() - (al2VarJ3 != null ? al2VarJ3.getInteger(4) : 0);
        String str = "";
        String strT = al2VarJ3 != null ? ah0.v.t(al2VarJ3.getLong(6)) : "";
        if (al2VarJ3 != null && (string = al2VarJ3.getString(19)) != null) {
            str = string;
        }
        int integer3 = al2VarJ3 != null ? al2VarJ3.getInteger(7) : 0;
        zd2 object_extend = feedObject.getFeedObject().getObject_extend();
        if (object_extend != null && (ss0Var = (ss0) object_extend.getCustom(0)) != null) {
            j17 = ss0Var.getLong(0);
        }
        da(integer, j16, currentPosMs, integer2, iB3, str, strT, adapterPosition, integer3, j17, feedObject.getColumnId());
    }

    public final void gc(int i16, long j16) {
        FinderSysMsgItemClickStruct finderSysMsgItemClickStruct = new FinderSysMsgItemClickStruct();
        String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
        if (strYa == null) {
            strYa = "";
        }
        finderSysMsgItemClickStruct.f55057d = finderSysMsgItemClickStruct.b("SessionId", strYa, true);
        finderSysMsgItemClickStruct.f55058e = i16;
        finderSysMsgItemClickStruct.f55059f = j16;
        finderSysMsgItemClickStruct.k();
        Dg(finderSysMsgItemClickStruct);
    }

    public final String ge(Context context, long j16) {
        cd2 cd2Var;
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        s5 s5VarRd = Rd(j16, jzVar != null ? jzVar.J3().getInteger(5) : 0, null);
        if (s5VarRd == null || (cd2Var = s5VarRd.f230623a) == null) {
            return null;
        }
        return cd2Var.getString(5);
    }

    public final void gf(Context context, long j16, boolean z16, boolean z17, int i16, boolean z18) {
        kotlin.jvm.internal.o.g(context, "context");
        lf0.g gVar = new lf0.g();
        gVar.o("is_logo", z17 ? 1 : 0);
        gVar.o("finder_type", i16);
        if (z16) {
            gVar.o("click_type", z18 ? 1 : 2);
            gVar.h("feed_id", ah0.v.t(j16));
        }
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        String strR = wk5.i0.r(string, ",", ";", false);
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        Ma(this, z16 ? 1 : 0, "comment_avatar", strR, jzVar != null ? jzVar.J3() : null, null, 16, null);
    }

    public final void hb(String currUI, int i16, int i17, int i18, int i19, int i26, String str, String redDotWording, long j16, al2 al2Var, int i27, int i28, String report_ext_info) {
        String string;
        String string2;
        kotlin.jvm.internal.o.g(currUI, "currUI");
        kotlin.jvm.internal.o.g(redDotWording, "redDotWording");
        kotlin.jvm.internal.o.g(report_ext_info, "report_ext_info");
        FinderRedDotStruct finderRedDotStruct = new FinderRedDotStruct();
        String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
        String str2 = "";
        if (strYa == null) {
            strYa = "";
        }
        finderRedDotStruct.f54905d = finderRedDotStruct.b("SessionId", strYa, true);
        finderRedDotStruct.f54906e = finderRedDotStruct.b("CurrUI", currUI, true);
        finderRedDotStruct.f54907f = i16;
        finderRedDotStruct.f54908g = i17;
        finderRedDotStruct.f54910i = i18;
        String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
        finderRedDotStruct.f54911j = 2L;
        finderRedDotStruct.f54909h = i19;
        finderRedDotStruct.f54913l = finderRedDotStruct.b("RedDotId", str == null ? "" : str, true);
        finderRedDotStruct.f54912k = i26;
        finderRedDotStruct.f54914m = finderRedDotStruct.b("RedDotWording", redDotWording, true);
        finderRedDotStruct.f54915n = finderRedDotStruct.b("FeedId", sa(j16), true);
        if (al2Var == null || (string = al2Var.getString(1)) == null) {
            string = "";
        }
        finderRedDotStruct.f54916o = finderRedDotStruct.b("ContextId", string, true);
        if (al2Var != null && (string2 = al2Var.getString(2)) != null) {
            str2 = string2;
        }
        finderRedDotStruct.f54917p = finderRedDotStruct.b("ClickTabContextId", str2, true);
        finderRedDotStruct.f54918q = ((Number) a20.f118939a.Z().p()).intValue() == 1 ? 2L : 1L;
        finderRedDotStruct.f54919r = ((w6) bv4.n0.c(w6.class)).ke().f0() ? 1L : 2L;
        finderRedDotStruct.f54920s = i27;
        finderRedDotStruct.f54921t = i28;
        if (!x8.K0(report_ext_info)) {
            finderRedDotStruct.f54922u = finderRedDotStruct.b("ExtInfo", report_ext_info, true);
        }
        finderRedDotStruct.k();
        Dg(finderRedDotStruct);
    }

    public final void hc(int i16, int i17, al2 contextObj, int i18) {
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        FinderFeedTabSwitchStruct finderFeedTabSwitchStruct = new FinderFeedTabSwitchStruct();
        finderFeedTabSwitchStruct.f53993d = i16 > 0 ? i16 : 0L;
        finderFeedTabSwitchStruct.f53994e = i17 > 0 ? i17 : 0L;
        finderFeedTabSwitchStruct.f53995f = kc.c();
        finderFeedTabSwitchStruct.f53996g = finderFeedTabSwitchStruct.b("Sessionid", contextObj.getString(0), true);
        finderFeedTabSwitchStruct.f54000k = finderFeedTabSwitchStruct.b("ContextID", contextObj.getString(1), true);
        finderFeedTabSwitchStruct.f53997h = finderFeedTabSwitchStruct.b("ClickContextid", contextObj.getString(2), true);
        finderFeedTabSwitchStruct.f53999j = i18;
        if (i17 != 1) {
            if (i17 != 2) {
                if (i17 != 3) {
                    if (i17 == 4 && ((w6) bv4.n0.c(w6.class)).ke().G0("finder_tl_hot_tab") != null) {
                        finderFeedTabSwitchStruct.f53998i = 1L;
                    }
                } else if (((w6) bv4.n0.c(w6.class)).ke().G0("TLFollow") != null) {
                    finderFeedTabSwitchStruct.f53998i = 1L;
                }
            } else if (((w6) bv4.n0.c(w6.class)).ke().G0("finder_tl_nearby_tab") != null) {
                finderFeedTabSwitchStruct.f53998i = 1L;
            }
        } else if (((w6) bv4.n0.c(w6.class)).ke().G0("TLRecommendTab") != null) {
            finderFeedTabSwitchStruct.f53998i = 1L;
        }
        finderFeedTabSwitchStruct.k();
        Dg(finderFeedTabSwitchStruct);
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_ALL_CLICK_TAB_CONTEXT_ID_STRING, finderFeedTabSwitchStruct.f53997h);
        if (i17 != 2) {
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_TAB_CLICK_TAB_CONTEXT_ID_STRING, finderFeedTabSwitchStruct.f53997h);
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderReportLogic", "finderReportTabChange clickTabContextId [%s] toTab[%d]", finderFeedTabSwitchStruct.f53997h, Integer.valueOf(i17));
    }

    public void hg(long j16, int i16, long j17, boolean z16, boolean z17, int i17, lf0.g data, String bypassData, int i18, int i19, int i26, int i27, boolean z18) {
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(bypassData, "bypassData");
        int i28 = z17 ? 2 : 1;
        int i29 = z16 ? 1 : 0;
        try {
            lf0.g gVar = new lf0.g();
            gVar.o("report_type", i28);
            String strOptString = data.optString("apurl");
            String strOptString2 = data.optString("rl");
            if (z17) {
                strOptString = strOptString2;
            }
            gVar.h("report_link", strOptString);
            gVar.o("exposure_type", i29);
            gVar.h("pos_id", data.optString("ad_posid"));
            gVar.o("click_pos", i17);
            gVar.o("outer_duration", i18);
            gVar.o("play_count", i19);
            gVar.o("play_total_time", i26);
            gVar.o("video_total_time", i27);
            gVar.h("report_extra_data", data.opt("report_extra_data"));
            gVar.p("report_ts", kc.c());
            gVar.r("is_first_screen_exposed", z18);
            String string = gVar.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            rg0.j1.d().g(new g32.v4(j16, i16, string, bypassData));
        } catch (Exception unused) {
            ah0.z.a(np2.b.f313277b, "finderCommentAdReport", false, null, null, false, false, new e3(j17), 60, null);
        }
    }

    public final void ic(int i16, String str, String str2, String str3, int i17, int i18, int i19, int i26, int i27, al2 al2Var) {
        FinderSearchActionReportStruct finderSearchActionReportStruct = new FinderSearchActionReportStruct();
        finderSearchActionReportStruct.f54933f = i16;
        finderSearchActionReportStruct.f54934g = finderSearchActionReportStruct.b("searchSessionId", str, true);
        finderSearchActionReportStruct.f54935h = finderSearchActionReportStruct.b("requestId", str2, true);
        finderSearchActionReportStruct.f54936i = finderSearchActionReportStruct.b("query", str3, true);
        finderSearchActionReportStruct.f54937j = i17;
        finderSearchActionReportStruct.f54938k = i18;
        finderSearchActionReportStruct.f54940m = i19;
        finderSearchActionReportStruct.f54941n = i26;
        finderSearchActionReportStruct.f54942o = i27;
        if (al2Var != null) {
            finderSearchActionReportStruct.f54931d = finderSearchActionReportStruct.b("sessionId", al2Var.getString(0), true);
            finderSearchActionReportStruct.f54939l = al2Var.getInteger(5);
            finderSearchActionReportStruct.f54932e = finderSearchActionReportStruct.b("ClickTabContextId", al2Var.getString(2), true);
        }
        finderSearchActionReportStruct.k();
        Dg(finderSearchActionReportStruct);
    }

    public final void jd(long j16, int i16, String fromUser, int i17, int i18, String str, int i19, long j17, String str2) {
        kotlin.jvm.internal.o.g(fromUser, "fromUser");
        dd(j16, i16, 1L, fromUser, i17, i18, null, str, i19, j17, str2);
    }

    public final String je() {
        String string = UUID.randomUUID().toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public final void ke(boolean z16, long j16) {
        FinderCommentReportEvent finderCommentReportEvent = new FinderCommentReportEvent();
        int i16 = z16 ? 2 : 3;
        ya yaVar = finderCommentReportEvent.f51614g;
        yaVar.f214633a = i16;
        yaVar.f214634b = j16;
        finderCommentReportEvent.e();
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void lb(java.lang.String r19, int r20, int r21, int r22, java.lang.String r23, java.lang.String r24, long r25, java.lang.String r27, int r28, java.lang.String r29, int r30) {
        /*
            Method dump skipped, instructions count: 228
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fk2.f3.lb(java.lang.String, int, int, int, java.lang.String, java.lang.String, long, java.lang.String, int, java.lang.String, int):void");
    }

    public final void lc(String str, String str2, int i16, int i17, String str3, int i18, int i19, int i26, String str4, int i27, int i28, al2 al2Var) {
        FinderSearchClickStruct finderSearchClickStruct = new FinderSearchClickStruct();
        finderSearchClickStruct.f54943d = finderSearchClickStruct.b("RequestId", str, true);
        finderSearchClickStruct.f54944e = finderSearchClickStruct.b("Query", str2, true);
        finderSearchClickStruct.f54945f = i16;
        finderSearchClickStruct.f54946g = i17;
        finderSearchClickStruct.f54947h = finderSearchClickStruct.b("ItemId", str3, true);
        finderSearchClickStruct.f54948i = i18;
        finderSearchClickStruct.f54949j = i19;
        finderSearchClickStruct.f54950k = i26;
        if (al2Var != null) {
            finderSearchClickStruct.f54951l = finderSearchClickStruct.b("sessionid", al2Var.getString(0), true);
            finderSearchClickStruct.f54953n = al2Var.getInteger(5);
            finderSearchClickStruct.f54952m = finderSearchClickStruct.b("clicktabcontextid", al2Var.getString(2), true);
        }
        finderSearchClickStruct.f54954o = finderSearchClickStruct.b("searchSessionid", str4, true);
        finderSearchClickStruct.f54955p = i27;
        finderSearchClickStruct.f54956q = i28;
        finderSearchClickStruct.k();
        Dg(finderSearchClickStruct);
    }

    public final void le() {
        FinderCommentReportEvent finderCommentReportEvent = new FinderCommentReportEvent();
        ya yaVar = finderCommentReportEvent.f51614g;
        yaVar.f214633a = 1;
        yaVar.f214634b = 0L;
        finderCommentReportEvent.e();
    }

    public final void ma(Context context, long j16, String key, int i16) throws JSONException {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(key, "key");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        s5 s5VarRd = Rd(j16, jzVar != null ? jzVar.J3().getInteger(5) : 0, null);
        cd2 cd2Var = s5VarRd != null ? s5VarRd.f230623a : null;
        if (cd2Var != null) {
            try {
                String string = cd2Var.getString(5);
                if (string == null) {
                    string = "";
                }
                JSONObject jSONObject = string.length() == 0 ? new JSONObject() : new JSONObject(string);
                jSONObject.put(key, i16);
                cd2Var.set(5, jSONObject.toString());
            } catch (JSONException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderReportLogic", e16.getMessage(), null);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:156:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x046e  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x049d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void pe(long r8, int r10, java.lang.String r11, long r12, java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 1336
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fk2.f3.pe(long, int, java.lang.String, long, java.lang.String):void");
    }

    public final void qc(Context context, long j16, boolean z16, long j17, long j18, boolean z17, long j19, String redDotCountDetail, String finderUsername) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(redDotCountDetail, "redDotCountDetail");
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        FinderPersonalCenterEventStruct finderPersonalCenterEventStruct = new FinderPersonalCenterEventStruct();
        finderPersonalCenterEventStruct.f54639d = finderPersonalCenterEventStruct.b("sessionid", al2VarJ3 != null ? al2VarJ3.getString(0) : null, true);
        finderPersonalCenterEventStruct.f54640e = j16;
        finderPersonalCenterEventStruct.f54641f = z16 ? 1L : 0L;
        finderPersonalCenterEventStruct.f54642g = j17;
        finderPersonalCenterEventStruct.f54643h = j18;
        finderPersonalCenterEventStruct.f54644i = System.currentTimeMillis();
        finderPersonalCenterEventStruct.f54645j = z17 ? 1L : 0L;
        finderPersonalCenterEventStruct.f54646k = j19;
        finderPersonalCenterEventStruct.f54647l = finderPersonalCenterEventStruct.b("RedDotCountDetail", redDotCountDetail, true);
        if (finderUsername.length() > 0) {
            finderPersonalCenterEventStruct.f54648m = finderPersonalCenterEventStruct.b("finderusername", finderUsername, true);
        }
        finderPersonalCenterEventStruct.k();
    }

    public final void rf(al2 al2Var, boolean z16, int i16, String wordText, String referer) {
        kotlin.jvm.internal.o.g(wordText, "wordText");
        kotlin.jvm.internal.o.g(referer, "referer");
        int i17 = z16 ? 1 : 0;
        try {
            lf0.g gVar = new lf0.g();
            gVar.o(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 4);
            byte[] bArrDecode = Base64.decode(referer, 0);
            kotlin.jvm.internal.o.f(bArrDecode, "decode(...)");
            gVar.h("referer", new lf0.g(new String(bArrDecode, wk5.c.f393260a)));
            lf0.g gVar2 = new lf0.g();
            gVar2.h("jump_info", gVar);
            gVar2.o("position", i16 - 1);
            gVar2.h("word_text", wordText);
            p5.f230556a.b(al2Var, "feed_jumpicon", i17, gVar2, true);
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderReportLogic", e16.getMessage(), null);
        }
    }

    public final void rg(al2 contextObj, String poiText, String filterTextItems, int i16, int i17) {
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        kotlin.jvm.internal.o.g(poiText, "poiText");
        kotlin.jvm.internal.o.g(filterTextItems, "filterTextItems");
        FinderTopicFilterTextExposeStruct finderTopicFilterTextExposeStruct = new FinderTopicFilterTextExposeStruct();
        finderTopicFilterTextExposeStruct.f55088e = finderTopicFilterTextExposeStruct.b("Sessionid", contextObj.getString(0), true);
        finderTopicFilterTextExposeStruct.f55089f = finderTopicFilterTextExposeStruct.b("Contextid", contextObj.getString(1), true);
        finderTopicFilterTextExposeStruct.f55090g = finderTopicFilterTextExposeStruct.b("ClickTabContextid", contextObj.getString(2), true);
        finderTopicFilterTextExposeStruct.f55087d = contextObj.getInteger(7);
        finderTopicFilterTextExposeStruct.f55091h = finderTopicFilterTextExposeStruct.b("PoiText", poiText, true);
        finderTopicFilterTextExposeStruct.f55092i = finderTopicFilterTextExposeStruct.b("FilterTextItems", filterTextItems, true);
        finderTopicFilterTextExposeStruct.f55093j = i16;
        finderTopicFilterTextExposeStruct.f55094k = i17;
        int integer = contextObj.getInteger(5);
        if (integer == 22) {
            finderTopicFilterTextExposeStruct.f55095l = 1L;
        } else if (integer == 26) {
            finderTopicFilterTextExposeStruct.f55095l = 2L;
        }
        finderTopicFilterTextExposeStruct.f55096m = contextObj.getInteger(5);
        finderTopicFilterTextExposeStruct.k();
        Dg(finderTopicFilterTextExposeStruct);
    }

    public final String sa(long j16) {
        BigInteger bigIntegerValueOf = BigInteger.valueOf(j16);
        if (bigIntegerValueOf.signum() < 0) {
            bigIntegerValueOf = bigIntegerValueOf.add(this.f230320n);
        }
        String string = bigIntegerValueOf.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public final void sb(int i16, String tipsId, String revokeId, int i17) {
        kotlin.jvm.internal.o.g(tipsId, "tipsId");
        kotlin.jvm.internal.o.g(revokeId, "revokeId");
        FinderRedDotCancelStruct finderRedDotCancelStruct = new FinderRedDotCancelStruct();
        finderRedDotCancelStruct.f54848d = i16;
        finderRedDotCancelStruct.f54850f = kc.e();
        finderRedDotCancelStruct.f54849e = finderRedDotCancelStruct.b("TipsId", tipsId, true);
        finderRedDotCancelStruct.f54852h = finderRedDotCancelStruct.b("RevokeId", revokeId, true);
        finderRedDotCancelStruct.f54851g = ((Number) a20.f118939a.Z().p()).intValue() == 1 ? 2L : 1L;
        finderRedDotCancelStruct.f54853i = i17;
        finderRedDotCancelStruct.k();
        Dg(finderRedDotCancelStruct);
    }

    public void sd(um2 shareObj, int i16, long j16, String receiver, al2 al2Var, long j17) {
        String string;
        String string2;
        String string3;
        String string4;
        lf0.g gVar;
        String string5;
        String string6;
        String string7;
        kotlin.jvm.internal.o.g(shareObj, "shareObj");
        kotlin.jvm.internal.o.g(receiver, "receiver");
        FinderForwardStruct finderForwardStruct = new FinderForwardStruct();
        String str = "";
        if (al2Var == null || (string = al2Var.getString(0)) == null) {
            string = "";
        }
        finderForwardStruct.v(string);
        finderForwardStruct.f54075e = i16;
        finderForwardStruct.f54076f = j16;
        finderForwardStruct.f54078h = finderForwardStruct.b("FeedId", shareObj.getString(0), true);
        finderForwardStruct.f54079i = finderForwardStruct.b("FeedUsr", shareObj.getString(1), true);
        finderForwardStruct.u(receiver);
        finderForwardStruct.f54081k = 0L;
        finderForwardStruct.f54082l = 0L;
        finderForwardStruct.f54083m = 0L;
        finderForwardStruct.f54084n = finderForwardStruct.b("CurrentPageName", "", true);
        finderForwardStruct.f54085o = shareObj.getInteger(5);
        finderForwardStruct.f54086p = finderForwardStruct.b("Tag", "", true);
        finderForwardStruct.f54087q = finderForwardStruct.b("TagId", "", true);
        finderForwardStruct.f54088r = al2Var != null ? al2Var.getInteger(5) : 0L;
        if (al2Var == null || (string2 = al2Var.getString(2)) == null) {
            string2 = "";
        }
        finderForwardStruct.p(string2);
        if (al2Var == null || (string3 = al2Var.getString(1)) == null) {
            string3 = "";
        }
        finderForwardStruct.r(string3);
        finderForwardStruct.f54092v = j17;
        finderForwardStruct.D = ((com.tencent.mm.pluginsdk.forward.m) ((qo4.w1) bv4.n0.c(qo4.w1.class))).f178507e > 0 ? 1L : 0L;
        finderForwardStruct.t((al2Var == null || (string7 = al2Var.getString(11)) == null) ? "" : wk5.i0.r(string7, ",", ";", false));
        finderForwardStruct.s((al2Var == null || (string6 = al2Var.getString(12)) == null) ? "" : wk5.i0.r(string6, ",", ";", false));
        finderForwardStruct.f54096z = finderForwardStruct.b("GroupID", "", true);
        finderForwardStruct.A = 1L;
        s5 s5VarRd = Rd(x8.U(shareObj.getString(0), 0L), al2Var != null ? al2Var.getInteger(5) : 0, null);
        cd2 cd2Var = s5VarRd != null ? s5VarRd.f230623a : null;
        finderForwardStruct.f54091u = finderForwardStruct.b("SessionBuffer", cd2Var != null ? cd2Var.getString(1) : null, true);
        if (cd2Var == null || (string4 = cd2Var.getString(5)) == null) {
            string4 = al2Var != null ? al2Var.getString(11) : null;
            if (string4 == null) {
                string4 = "";
            }
        }
        lf0.g gVar2 = new lf0.g();
        try {
            gVar = new lf0.g(string4);
        } catch (Throwable unused) {
        }
        try {
            gVar.p("menu_exp_time", n3.f230499b);
            gVar.h("feed_columnid", al2Var != null ? Integer.valueOf(al2Var.getInteger(20)) : null);
        } catch (Throwable unused2) {
            gVar2 = gVar;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderReportLogic", "finderShareFeedReport json error", null);
            gVar = gVar2;
            String string8 = gVar.toString();
            kotlin.jvm.internal.o.f(string8, "toString(...)");
            finderForwardStruct.q(wk5.i0.r(string8, ",", ";", false));
            if (al2Var != null) {
                str = string5;
            }
            finderForwardStruct.E = finderForwardStruct.b("jump_id", str, true);
            finderForwardStruct.k();
            Dg(finderForwardStruct);
        }
        String string82 = gVar.toString();
        kotlin.jvm.internal.o.f(string82, "toString(...)");
        finderForwardStruct.q(wk5.i0.r(string82, ",", ";", false));
        if (al2Var != null && (string5 = al2Var.getString(16)) != null) {
            str = string5;
        }
        finderForwardStruct.E = finderForwardStruct.b("jump_id", str, true);
        finderForwardStruct.k();
        Dg(finderForwardStruct);
    }

    public final void se(FinderObject finderObject, int i16, String str) {
        kotlin.jvm.internal.o.g(finderObject, "finderObject");
        Fe(finderObject);
        long id6 = finderObject.getId();
        String sessionBuffer = finderObject.getSessionBuffer();
        ed2 client_local_buffer = finderObject.getClient_local_buffer();
        pe(id6, i16, sessionBuffer, client_local_buffer != null ? client_local_buffer.getLong(0) : 0L, str);
        ((ap.i) bv4.n0.c(ap.i.class)).sa(finderObject, i16);
    }

    public final void tg(Context context, boolean z16, long j16, int i16, String error, int i17, int i18, String str) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(error, "error");
        lf0.g gVar = new lf0.g();
        gVar.h("feedid", ah0.v.t(j16));
        gVar.o("click_result", i16);
        gVar.h("fail_reason", error);
        gVar.o("destination_type", i18);
        if (z16) {
            gVar.o("from_action", i17);
        }
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        String strR = wk5.i0.r(string, ",", ";", false);
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        Ka(z16 ? 1 : 0, "launch_promotion", strR, jzVar != null ? jzVar.J3() : null, str);
    }

    public final void xf(al2 al2Var, boolean z16, ft0 ft0Var, FinderObject feedObject, String str, Long l16) {
        String string;
        FinderJumpInfo finderJumpInfo;
        kotlin.jvm.internal.o.g(feedObject, "feedObject");
        int i16 = z16 ? 1 : 0;
        try {
            lf0.g gVar = new lf0.g();
            gVar.o(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 6);
            if (ft0Var == null || (string = ft0Var.getString(4)) == null) {
                string = "";
            }
            byte[] bArrDecode = Base64.decode(string, 0);
            kotlin.jvm.internal.o.f(bArrDecode, "decode(...)");
            lf0.g gVar2 = new lf0.g(new String(bArrDecode, wk5.c.f393260a));
            gVar2.o(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 1014);
            gVar.h("referer", gVar2);
            gVar.p("feedid", feedObject.getId());
            gVar.h("commenttext", ft0Var != null ? ft0Var.getString(1) : null);
            lf0.g gVar3 = new lf0.g();
            gVar3.h("entersessionid", str);
            gVar3.h("requestid", l16);
            gVar3.h("businessType", (ft0Var == null || (finderJumpInfo = (FinderJumpInfo) ft0Var.getCustom(2)) == null) ? null : Integer.valueOf(finderJumpInfo.getBusiness_type()));
            gVar3.h("jump_info", gVar);
            p5.f230556a.b(al2Var, "feed_jumpicon", i16, gVar3, true);
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderReportLogic", e16.getMessage(), null);
        }
    }

    public final void xg(String contextId, int i16) {
        kotlin.jvm.internal.o.g(contextId, "contextId");
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(21875, ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya(), contextId, 118, Integer.valueOf(i16), Long.valueOf(kc.c()), "finder_team_msg", "");
    }

    public final void ya(int i16, long j16, al2 al2Var, int i17, String str) {
        String strYa;
        FinderFeedAvatarClickStruct finderFeedAvatarClickStruct = new FinderFeedAvatarClickStruct();
        boolean z16 = false;
        if ((al2Var == null || (strYa = al2Var.getString(0)) == null) && (strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya()) == null) {
            strYa = "";
        }
        finderFeedAvatarClickStruct.f53925d = finderFeedAvatarClickStruct.b("SessionId", strYa, true);
        finderFeedAvatarClickStruct.f53932k = finderFeedAvatarClickStruct.b("FeedId", sa(j16), true);
        finderFeedAvatarClickStruct.f53934m = i16;
        finderFeedAvatarClickStruct.f53933l = al2Var != null ? al2Var.getInteger(5) : 0L;
        Integer numValueOf = al2Var != null ? Integer.valueOf(al2Var.getInteger(5)) : null;
        if ((numValueOf != null && numValueOf.intValue() == 8) || (numValueOf != null && numValueOf.intValue() == 7)) {
            z16 = true;
        }
        if (z16) {
            finderFeedAvatarClickStruct.f53929h = 1L;
        } else {
            finderFeedAvatarClickStruct.f53929h = 2L;
        }
        finderFeedAvatarClickStruct.f53927f = i17;
        if (str == null) {
            str = "";
        }
        finderFeedAvatarClickStruct.f53926e = finderFeedAvatarClickStruct.b("FinderUsername", str, true);
        finderFeedAvatarClickStruct.f53928g = finderFeedAvatarClickStruct.b("Username", np2.c.f(al2Var), true);
        if (Ld(j16) != null) {
            finderFeedAvatarClickStruct.f53930i = r9.getLikeCount();
            finderFeedAvatarClickStruct.f53931j = r9.getCommentCount();
        }
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        finderFeedAvatarClickStruct.f53935n = 1L;
        finderFeedAvatarClickStruct.k();
        Dg(finderFeedAvatarClickStruct);
    }

    public final void yg(Context context, y42.l0 finderJumpInfoEx, long j16, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(finderJumpInfoEx, "finderJumpInfoEx");
        FinderJumpInfo finderJumpInfo = finderJumpInfoEx.f429607a;
        if (3 == finderJumpInfo.getJumpinfo_type()) {
            NativeInfo native_info = finderJumpInfo.getNative_info();
            Integer numValueOf = native_info != null ? Integer.valueOf(native_info.getNative_type()) : null;
            if ((numValueOf != null && numValueOf.intValue() == 4) || (numValueOf != null && numValueOf.intValue() == 8)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("msgId", j16);
                String string = jSONObject.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                String strR = wk5.i0.r(string, ",", ";", false);
                jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
                Ma(this, z16 ? 1 : 0, "link_msg_topic", strR, jzVar != null ? jzVar.J3() : null, null, 16, null);
            }
        }
    }

    public final void zf(long j16, long j17, long j18, String paperWording, long j19, int i16) {
        kotlin.jvm.internal.o.g(paperWording, "paperWording");
        DailyPaperExpoClickStruct dailyPaperExpoClickStruct = new DailyPaperExpoClickStruct();
        dailyPaperExpoClickStruct.f53038d = dailyPaperExpoClickStruct.b("Feedid", sa(j16), true);
        dailyPaperExpoClickStruct.f53040f = j17;
        dailyPaperExpoClickStruct.f53041g = dailyPaperExpoClickStruct.b("DailyPaperId", sa(j18), true);
        dailyPaperExpoClickStruct.f53042h = dailyPaperExpoClickStruct.b("DailyPaperWording", paperWording, true);
        dailyPaperExpoClickStruct.f53044j = j19;
        dailyPaperExpoClickStruct.f53039e = kc.c();
        dailyPaperExpoClickStruct.f53043i = dailyPaperExpoClickStruct.b("SessionBuffer", Md(j16, i16), true);
        dailyPaperExpoClickStruct.k();
        Dg(dailyPaperExpoClickStruct);
    }
}

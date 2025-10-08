package js0;

import android.util.Base64;
import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import com.tencent.maas.instamovie.MJPublisherSessionMetrics;
import com.tencent.mm.autogen.mmdata.rpt.MJPublisherEventStruct;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.Map;
import org.json.JSONObject;
import wq4.e72;

@cv4.b
/* loaded from: classes6.dex */
public final class m7 extends bv4.w implements zj0.l0 {
    public volatile int A;
    public volatile boolean C;
    public volatile boolean D;
    public volatile String E;

    /* renamed from: g */
    public volatile MJPublisherSessionMetrics f283626g;

    /* renamed from: h */
    public volatile String f283627h;

    /* renamed from: i */
    public volatile String f283628i;

    /* renamed from: m */
    public volatile int f283629m;

    /* renamed from: n */
    public volatile int f283630n;

    /* renamed from: o */
    public volatile String f283631o;

    /* renamed from: p */
    public volatile String f283632p;

    /* renamed from: q */
    public volatile String f283633q;

    /* renamed from: r */
    public volatile String f283634r;

    /* renamed from: s */
    public volatile String f283635s;

    /* renamed from: t */
    public volatile int f283636t;

    /* renamed from: u */
    public volatile com.tencent.mm.protobuf.g f283637u;

    /* renamed from: v */
    public volatile int f283638v;

    /* renamed from: w */
    public volatile boolean f283639w;

    /* renamed from: x */
    public volatile boolean f283640x;

    /* renamed from: y */
    public volatile boolean f283641y;

    /* renamed from: z */
    public volatile int f283642z;

    /* renamed from: d */
    public final String f283623d = "MicroMsg.MJPublisherSessionMetricsFeatureService";

    /* renamed from: e */
    public final oh5.g f283624e = oh5.h.a(l7.f283601d);

    /* renamed from: f */
    public q0 f283625f = q0.f283685d;
    public volatile boolean B = true;

    public void Ba(String entryType, int i16, int i17, String postId, boolean z16, String sourceFeedID, String sourceSongID, String followFeedTemplateID) {
        kotlin.jvm.internal.o.g(entryType, "entryType");
        kotlin.jvm.internal.o.g(postId, "postId");
        kotlin.jvm.internal.o.g(sourceFeedID, "sourceFeedID");
        kotlin.jvm.internal.o.g(sourceSongID, "sourceSongID");
        kotlin.jvm.internal.o.g(followFeedTemplateID, "followFeedTemplateID");
        bv4.m mVarC = bv4.n0.c(zj0.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        if (zj0.h0.na((zj0.h0) mVarC, false, 1, null)) {
            if (((m0) ((zj0.h0) bv4.n0.c(zj0.h0.class))).Fa() || z16) {
                kotlinx.coroutines.l.d(ga(), null, null, new v0(this, entryType, i16, i17, z16, sourceFeedID, sourceSongID, followFeedTemplateID, postId, null), 3, null);
            }
        }
    }

    public boolean Ca() {
        boolean z16;
        com.tencent.mm.sdk.platformtools.m2.j(this.f283623d, "isInFinderPostPage=" + this.C, null);
        synchronized (m7.class) {
            z16 = this.C;
        }
        return z16;
    }

    public void Db(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f283623d, "setSelectedTemplateIsFavorite: " + z16, null);
        synchronized (m7.class) {
            this.f283639w = z16;
        }
    }

    public boolean Fa() {
        boolean z16;
        synchronized (m7.class) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f283623d, "isShootComposingFirstInit: " + this.D, null);
            z16 = this.D;
        }
        return z16;
    }

    public void Hb(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f283623d, "setSelectedTemplatePosition: " + i16, null);
        synchronized (m7.class) {
            this.f283636t = i16;
        }
    }

    public void Ia(String endReason) {
        kotlin.jvm.internal.o.g(endReason, "endReason");
        kotlinx.coroutines.l.d(ga(), null, null, new w0(this, endReason, null), 3, null);
    }

    public void Jb(com.tencent.mm.protobuf.g gVar) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f283623d, "setSelectedTemplateSessionBuffer: " + gVar, null);
        synchronized (m7.class) {
            this.f283637u = gVar;
        }
    }

    public void Ka(String endReason) {
        kotlin.jvm.internal.o.g(endReason, "endReason");
        kotlinx.coroutines.l.d(ga(), null, null, new x0(this, endReason, null), 3, null);
    }

    public void Ma(String endReason) {
        kotlin.jvm.internal.o.g(endReason, "endReason");
        kotlinx.coroutines.l.d(ga(), null, null, new y0(this, endReason, null), 3, null);
    }

    public void Mb(String str) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f283623d, "setSelectedTemplateTabID: " + str, null);
        synchronized (m7.class) {
            this.f283635s = str;
        }
    }

    public void Na(String endReason, String resultMediaFilePath) {
        kotlin.jvm.internal.o.g(endReason, "endReason");
        kotlin.jvm.internal.o.g(resultMediaFilePath, "resultMediaFilePath");
        kotlinx.coroutines.l.d(ga(), null, null, new a2(this, endReason, resultMediaFilePath, null), 3, null);
    }

    public void Pa() {
        kotlinx.coroutines.l.d(ga(), null, null, new p2(this, null), 3, null);
    }

    public void Qb(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f283623d, "setSelectedTemplateType: " + i16, null);
        synchronized (m7.class) {
            this.f283638v = i16;
        }
    }

    public void Ra() {
        bv4.m mVarC = bv4.n0.c(zj0.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        if (zj0.h0.na((zj0.h0) mVarC, false, 1, null)) {
            kotlinx.coroutines.l.d(ga(), null, null, new k7(this, null), 3, null);
        }
    }

    public void Rb(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f283623d, "setVideoSource: " + i16, null);
        synchronized (m7.class) {
            this.f283642z = i16;
        }
    }

    public void Sa(String endReason, boolean z16, boolean z17, long j16, String filePath) {
        kotlin.jvm.internal.o.g(endReason, "endReason");
        kotlin.jvm.internal.o.g(filePath, "filePath");
        e80.x0 x0VarAa = ((d80.f2) ((e80.y0) bv4.n0.c(e80.y0.class))).aa(filePath);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("endReason", endReason);
        jSONObject.put("isLongVideo", z16);
        jSONObject.put("isSkipped", z17);
        jSONObject.put("timeCost", j16);
        if (x0VarAa != null) {
            jSONObject.put("width", x0VarAa.f219710a);
            jSONObject.put("height", x0VarAa.f219711b);
            jSONObject.put(V2TXJSAdapterConstants.PUSHER_KEY_FPS, Float.valueOf(x0VarAa.f219712c));
            jSONObject.put("duration", x0VarAa.f219713d);
            jSONObject.put(FFmpegMetadataRetriever.METADATA_KEY_VARIANT_BITRATE, x0VarAa.f219714e);
            jSONObject.put(FFmpegMetadataRetriever.METADATA_KEY_VIDEO_ROTATION, x0VarAa.f219715f);
            jSONObject.put("isH265", x0VarAa.f219716g);
            jSONObject.put("audioBitrate", x0VarAa.f219717h);
            jSONObject.put("audioChannelCount", x0VarAa.f219718i);
            jSONObject.put("audioSampleRate", x0VarAa.f219719j);
            jSONObject.put("pixelFormat", x0VarAa.f219720k);
        }
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        Ta("PSMC_ExportEndEvent", wk5.i0.r(string, ",", ";", false));
    }

    public void Ta(String reportingEventName, String reportingEventDetails) {
        kotlin.jvm.internal.o.g(reportingEventName, "reportingEventName");
        kotlin.jvm.internal.o.g(reportingEventDetails, "reportingEventDetails");
        String strValueOf = String.valueOf(this.f283627h);
        String strValueOf2 = String.valueOf(this.f283628i);
        MJPublisherEventStruct mJPublisherEventStruct = new MJPublisherEventStruct();
        mJPublisherEventStruct.f55878d = mJPublisherEventStruct.b("PublisherSessionID", strValueOf, true);
        mJPublisherEventStruct.f55879e = mJPublisherEventStruct.b("EntryType", strValueOf2, true);
        mJPublisherEventStruct.f55880f = mJPublisherEventStruct.b("MaasSDKVersion", "", true);
        mJPublisherEventStruct.f55881g = mJPublisherEventStruct.b("EventName", reportingEventName, true);
        mJPublisherEventStruct.f55882h = mJPublisherEventStruct.b("Details", reportingEventDetails, true);
        mJPublisherEventStruct.f55884j = mJPublisherEventStruct.b("PostId", ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).Ka(), true);
        com.tencent.mm.sdk.platformtools.m2.j("PublisherSessionMetricsReport", "29694 MJPublisherEventStruct values:\npublisherSessionID = " + mJPublisherEventStruct.f55878d + "\nentryType = " + mJPublisherEventStruct.f55879e + "\nmaasSDKVersion = " + mJPublisherEventStruct.f55880f + "\neventName = " + mJPublisherEventStruct.f55881g + "\ndetails = " + mJPublisherEventStruct.f55882h + "\npostId = " + mJPublisherEventStruct.f55884j, null);
        mJPublisherEventStruct.k();
    }

    public e72 aa() {
        e72 e72Var;
        com.tencent.mm.sdk.platformtools.m2.j(this.f283623d, "generatePublisherInfo", null);
        synchronized (m7.class) {
            e72Var = new e72();
            e72Var.set(0, this.f283627h);
            e72Var.set(1, this.f283637u);
            e72Var.set(2, this.f283628i);
            e72Var.set(3, Boolean.FALSE);
            e72Var.set(4, Integer.valueOf(this.f283630n));
            e72Var.set(5, this.f283635s);
            e72Var.set(6, this.f283631o);
            e72Var.set(7, this.f283632p);
            e72Var.set(8, this.f283633q);
            e72Var.set(9, this.f283634r);
            e72Var.set(10, Integer.valueOf(this.f283636t));
            e72Var.set(11, Boolean.valueOf(this.f283641y));
            e72Var.set(12, Integer.valueOf(this.A));
            e72Var.set(15, Integer.valueOf(this.f283638v));
            e72Var.set(16, Boolean.valueOf(this.f283640x));
        }
        return e72Var;
    }

    public void cb(String mjPublisherSessionID, String mjPublisherEntryType, Map reportingParams) {
        kotlin.jvm.internal.o.g(mjPublisherSessionID, "mjPublisherSessionID");
        kotlin.jvm.internal.o.g(mjPublisherEntryType, "mjPublisherEntryType");
        kotlin.jvm.internal.o.g(reportingParams, "reportingParams");
        MJPublisherEventStruct mJPublisherEventStruct = new MJPublisherEventStruct();
        mJPublisherEventStruct.f55878d = mJPublisherEventStruct.b("PublisherSessionID", mjPublisherSessionID, true);
        mJPublisherEventStruct.f55879e = mJPublisherEventStruct.b("EntryType", mjPublisherEntryType, true);
        mJPublisherEventStruct.f55880f = mJPublisherEventStruct.b("MaasSDKVersion", "", true);
        mJPublisherEventStruct.f55881g = mJPublisherEventStruct.b("EventName", "PS_PostCompleted", true);
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : reportingParams.entrySet()) {
            jSONObject.put((String) entry.getKey(), (String) entry.getValue());
        }
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        mJPublisherEventStruct.f55882h = mJPublisherEventStruct.b("Details", wk5.i0.r(string, ",", ";", false), true);
        mJPublisherEventStruct.f55884j = mJPublisherEventStruct.b("PostId", ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).Ka(), true);
        com.tencent.mm.sdk.platformtools.m2.j("PublisherSessionMetricsReport", "29694 MJPublisherEventStruct values:\npublisherSessionID = " + mJPublisherEventStruct.f55878d + "\nentryType = " + mJPublisherEventStruct.f55879e + "\nmaasSDKVersion = " + mJPublisherEventStruct.f55880f + "\neventName = " + mJPublisherEventStruct.f55881g + "\ndetails = " + mJPublisherEventStruct.f55882h + "\npostId = " + mJPublisherEventStruct.f55884j, null);
        mJPublisherEventStruct.k();
    }

    public Map da() {
        Map mapC;
        com.tencent.mm.sdk.platformtools.m2.j(this.f283623d, "generateReportingParams", null);
        synchronized (m7.class) {
            String strEncodeToString = "";
            try {
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e(this.f283623d, "encodeToString mjPublisherSelectedTemplateSessionBuffer exception: " + e16, null);
                strEncodeToString = "";
            }
            if (this.f283637u == null) {
                mapC = kotlin.jvm.internal.m0.c(ph5.c1.j(new oh5.l("enter_scene", Integer.valueOf(this.f283629m)), new oh5.l("mj_publisher_session_id", this.f283627h), new oh5.l("source_feed_id", this.f283631o), new oh5.l("source_song_id", this.f283632p), new oh5.l("follow_feed_template_id", this.f283633q), new oh5.l("template_id", this.f283634r), new oh5.l("template_tab_id", this.f283635s), new oh5.l("template_position", Integer.valueOf(this.f283636t)), new oh5.l("template_session_buffer", strEncodeToString), new oh5.l("template_type", Integer.valueOf(this.f283638v)), new oh5.l("template_is_favorite", Boolean.valueOf(this.f283639w)), new oh5.l("template_is_aigc", Boolean.valueOf(this.f283640x)), new oh5.l("export_scene", Integer.valueOf(this.f283630n)), new oh5.l("is_sc_asset_generate", Boolean.valueOf(this.f283641y)), new oh5.l("video_source", Integer.valueOf(this.f283642z)), new oh5.l("creation_page_id", Integer.valueOf(this.A)), new oh5.l("post_id", this.E)));
            } else {
                com.tencent.mm.protobuf.g gVar = this.f283637u;
                strEncodeToString = Base64.encodeToString(gVar != null ? gVar.f181696a : null, 2);
                kotlin.jvm.internal.o.f(strEncodeToString, "encodeToString(...)");
                mapC = kotlin.jvm.internal.m0.c(ph5.c1.j(new oh5.l("enter_scene", Integer.valueOf(this.f283629m)), new oh5.l("mj_publisher_session_id", this.f283627h), new oh5.l("source_feed_id", this.f283631o), new oh5.l("source_song_id", this.f283632p), new oh5.l("follow_feed_template_id", this.f283633q), new oh5.l("template_id", this.f283634r), new oh5.l("template_tab_id", this.f283635s), new oh5.l("template_position", Integer.valueOf(this.f283636t)), new oh5.l("template_session_buffer", strEncodeToString), new oh5.l("template_type", Integer.valueOf(this.f283638v)), new oh5.l("template_is_favorite", Boolean.valueOf(this.f283639w)), new oh5.l("template_is_aigc", Boolean.valueOf(this.f283640x)), new oh5.l("export_scene", Integer.valueOf(this.f283630n)), new oh5.l("is_sc_asset_generate", Boolean.valueOf(this.f283641y)), new oh5.l("video_source", Integer.valueOf(this.f283642z)), new oh5.l("creation_page_id", Integer.valueOf(this.A)), new oh5.l("post_id", this.E)));
            }
        }
        return mapC;
    }

    public int fa() {
        int i16;
        synchronized (m7.class) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f283623d, "getEnterScene: " + this.f283629m, null);
            i16 = this.f283629m;
        }
        return i16;
    }

    public final kotlinx.coroutines.x0 ga() {
        return (kotlinx.coroutines.x0) ((oh5.n) this.f283624e).getValue();
    }

    public void hb(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f283623d, "setCreationPageID: " + i16, null);
        synchronized (m7.class) {
            this.A = i16;
        }
    }

    public void lb(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f283623d, "setExportScene: " + i16, null);
        synchronized (m7.class) {
            this.f283630n = i16;
        }
    }

    public String ma() {
        String str;
        synchronized (m7.class) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f283623d, "getSelectedTemplateID: " + this.f283634r, null);
            str = this.f283634r;
            if (str == null) {
                str = "";
            }
        }
        return str;
    }

    public void ob(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f283623d, "setIsAssetGenerate: " + z16, null);
        synchronized (m7.class) {
            this.f283641y = z16;
        }
    }

    public String sa() {
        String str;
        synchronized (m7.class) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f283623d, "getSessionID: " + this.f283627h, null);
            str = this.f283627h;
            if (str == null) {
                str = "";
            }
        }
        return str;
    }

    public void sb(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f283623d, "setIsShootComposingFirstInit: " + z16, null);
        synchronized (m7.class) {
            this.D = z16;
        }
    }

    public void vb(String str) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f283623d, "setSelectedTemplateID: " + str, null);
        synchronized (m7.class) {
            this.f283634r = str;
        }
    }

    public void ya(String entryType, int i16, int i17, String postId, boolean z16) {
        kotlin.jvm.internal.o.g(entryType, "entryType");
        kotlin.jvm.internal.o.g(postId, "postId");
        Ba(entryType, i16, i17, postId, z16, "", "", "");
    }
}

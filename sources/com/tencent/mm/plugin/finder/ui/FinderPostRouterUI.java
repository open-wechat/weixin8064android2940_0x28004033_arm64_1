package com.tencent.mm.plugin.finder.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Point;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.profile.uic.FinderProfileTabUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.jumper.RecordMediaReportInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import org.json.JSONException;
import wq4.e72;

@tw4.a(7)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/FinderPostRouterUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "Lgi3/c;", "<init>", "()V", "com/tencent/mm/plugin/finder/ui/jb", "plugin-finder-publish_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class FinderPostRouterUI extends MMFinderUI implements gi3.c {
    public static final jb M = new jb(null);
    public byte[] A;
    public int B;
    public String C;
    public String D;
    public String E;
    public boolean F;
    public boolean G;
    public boolean I;
    public long K;

    /* renamed from: r, reason: collision with root package name */
    public boolean f121000r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f121001s;

    /* renamed from: w, reason: collision with root package name */
    public String f121005w;

    /* renamed from: x, reason: collision with root package name */
    public String f121006x;

    /* renamed from: y, reason: collision with root package name */
    public String f121007y;

    /* renamed from: z, reason: collision with root package name */
    public String f121008z;

    /* renamed from: q, reason: collision with root package name */
    public int f120999q = -1;

    /* renamed from: t, reason: collision with root package name */
    public String f121002t = "";

    /* renamed from: u, reason: collision with root package name */
    public String f121003u = "";

    /* renamed from: v, reason: collision with root package name */
    public String f121004v = "";
    public String H = "";

    /* renamed from: J, reason: collision with root package name */
    public int f120998J = -1;
    public final oh5.g L = oh5.h.a(mb.f121822d);

    @Override // gi3.c
    public boolean F0(Context context, Bundle extData, gi3.b finishController) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(extData, "extData");
        kotlin.jvm.internal.o.g(finishController, "finishController");
        return false;
    }

    public final Intent T6() throws JSONException {
        Intent intent = new Intent();
        intent.putExtra("key_finder_context_id", this.f121003u);
        intent.putExtra("key_finder_session_id", this.f121004v);
        intent.putExtra("key_finder_post_id", this.f121002t);
        intent.putExtra("KEY_FINDER_POST_ORIGIN_MUSIC_ID", this.f121007y);
        intent.putExtra("KEY_FINDER_POST_MUSIC_FEEDID", this.f121008z);
        intent.putExtra("KEY_FINDER_POST_ORIGIN_MUSIC_PATH", this.f121005w);
        intent.putExtra("KEY_FINDER_POST_ORIGIN_MUSIC_NAME", this.f121006x);
        intent.putExtra("KEY_FINDER_POST_ORIGIN_MUSIC_INFO", this.A);
        intent.putExtra("KEY_FINDER_POST_ORIGIN_BGM_URL", this.E);
        intent.putExtra("KEY_FINDER_POST_BGM_IF_ORIGIN", this.F);
        intent.putExtra("KEY_FINDER_MEMBER_VIDEO", this.G);
        intent.putExtra("KEY_FINDER_POST_ORIGIN_MUSIC_COVER_URL", this.C);
        intent.putExtra("KEY_FINDER_POST_ORIGIN_MUSIC_PLAY_DURATION", this.B);
        intent.putExtra("KEY_FINDER_POST_ORIGIN_MUSIC_AUTHOR", this.D);
        intent.putExtra("key_maas_entrance", getIntent().getIntExtra("key_maas_entrance", 0));
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Ah(intent, getIntent());
        fz.e(jz.f126821y1, this, intent, 0L, null, 0, 0, false, 0, 252, null);
        return intent;
    }

    public final void U6() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPostRouterUI", "[enterFinderTimelineUI] routeFrom:" + this.f120998J + " localId:" + this.K, null);
        if (this.K == 0) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("key_finder_post_local_id", this.K);
        ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).Db(intent);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(getIntent().getStringExtra("key_context_id"))) {
            intent.putExtra("key_context_id", getIntent().getStringExtra("key_context_id"));
        }
        if (((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).Ta()) {
            pp2.b8 b8Var = (pp2.b8) bv4.n0.c(pp2.b8.class);
            kotlin.jvm.internal.o.f(getContext(), "getContext(...)");
            intent.putExtra("KEY_POST_FROM_NORMAL_TASK", !((com.tencent.mm.plugin.finder.service.l3) b8Var).ga(r1));
        }
        bv4.m mVarC = bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        dz0.na.s1((dz0.na) mVarC, this, intent, 0, false, 12, null);
    }

    public final long V6() {
        return (((dz0.a7) ((m00.k0) bv4.n0.c(m00.k0.class))).aa() == 1 ? ((Number) ((oh5.n) this.L).getValue()).intValue() : ((dz0.a7) ((m00.k0) bv4.n0.c(m00.k0.class))).Fa()) * 1000;
    }

    public final void W6(ArrayList arrayList, int i16) {
        int i17;
        int i18;
        if (arrayList.isEmpty()) {
            return;
        }
        ((f12.o2) ((jb0.v) bv4.n0.c(jb0.v.class))).getClass();
        RecordConfigProvider recordConfigProviderA = rl2.b.f346851a.a();
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("media_list", arrayList);
        Point pointH = com.tencent.mm.ui.oj.h(this);
        y00.v0 v0Var = (y00.v0) bv4.n0.c(y00.v0.class);
        Context baseContext = getBaseContext();
        kotlin.jvm.internal.o.f(baseContext, "getBaseContext(...)");
        oh5.o oVarDa = ((dz0.w8) v0Var).da(baseContext, pointH.x, pointH.y);
        Point point = new Point(((Number) oVarDa.f319916e).intValue(), ((Number) oVarDa.f319917f).intValue());
        bundle.putInt("KEY_PREVIEW_WIDTH", point.x);
        bundle.putInt("KEY_PREVIEW_HEIGHT", point.y);
        bundle.putLong("video_max_duration", V6());
        bundle.putLong("video_track_max_duration", V6());
        bundle.putString("output_dir", com.tencent.mm.plugin.finder.assist.j9.f96812m);
        recordConfigProviderA.M = bundle;
        if (21 == this.f120999q) {
            i17 = 0;
            i18 = 0;
        } else {
            i17 = R.anim.f34733ea;
            i18 = R.anim.f34736ed;
        }
        gi3.i.f247264a.f(getContext(), 292, i17, i18, recordConfigProviderA, i16, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x064a  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0655  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x065a  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0673  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x067e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x03db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void X6() {
        /*
            Method dump skipped, instructions count: 1711
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.ui.FinderPostRouterUI.X6():void");
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // gi3.c
    public void h3(Context context, CaptureDataManager$CaptureVideoNormalModel model, Bundle extData) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(model, "model");
        kotlin.jvm.internal.o.g(extData, "extData");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPostRouterUI", "onMediaGenerated soundTrackType=" + extData.getInt("SOUND_TRACK_TYPE", 0), null);
        this.f121001s = false;
        Intent intent = getIntent();
        ArrayList arrayList = (ArrayList) model.a().b("KEY_IMAGE_QUALITY_INT_ARRAY", new ArrayList());
        byte[] byteArray = extData.getByteArray("MEDIA_EXTRA_MUSIC");
        if (byteArray != null) {
            intent.putExtra("MEDIA_EXTRA_MUSIC", byteArray);
        }
        byte[] byteArray2 = extData.getByteArray("ORIGIN_MUSIC_INFO");
        if (byteArray2 != null) {
            intent.putExtra("ORIGIN_MUSIC_INFO", byteArray2);
        }
        ah0.v.l(intent, extData, "ORIGIN_MUSIC_ID");
        ah0.v.l(intent, extData, "ORIGIN_MUSIC_PATH");
        ah0.v.l(intent, extData, "ORIGIN_BGM_URL");
        ah0.v.e(intent, extData, "MEDIA_IS_MUTE", false, 4, null);
        ah0.v.e(intent, extData, "MUSIC_IS_MUTE", false, 4, null);
        ah0.v.h(intent, extData, "SOUND_TRACK_TYPE", 0, 4, null);
        ah0.v.l(intent, extData, "MUSIC_FEED_ID");
        if (!intent.hasExtra("key_topic_id")) {
            ah0.v.i(intent, extData, "key_topic_id", 0L, 4, null);
            ah0.v.h(intent, extData, "key_activity_type", 0, 4, null);
            ah0.v.l(intent, extData, "key_user_name");
            ah0.v.l(intent, extData, "key_nick_name");
            ah0.v.l(intent, extData, "key_avatar_url");
            ah0.v.l(intent, extData, "key_cover_url");
            ah0.v.i(intent, extData, "key_activity_display_mask", 0L, 4, null);
            ah0.v.l(intent, extData, "key_activity_name");
            ah0.v.l(intent, extData, "key_activity_desc");
            ah0.v.i(intent, extData, "key_activity_end_time", 0L, 4, null);
        }
        ArrayList parcelableArrayList = extData.getParcelableArrayList("KEY_POST_HALF_RECT_LIST");
        if (parcelableArrayList != null) {
            intent.putExtra("KEY_POST_HALF_RECT_LIST", parcelableArrayList);
        }
        byte[] byteArray3 = extData.getByteArray("KEY_POST_VIDEO_TEMPLATE");
        if (byteArray3 != null) {
            intent.putExtra("KEY_POST_VIDEO_TEMPLATE", byteArray3);
        }
        byte[] byteArray4 = extData.getByteArray("KEY_POST_VIDEO_CLIP_BUNDLE_TIMELIE");
        if (byteArray4 != null) {
            intent.putExtra("KEY_POST_VIDEO_CLIP_BUNDLE_TIMELIE", byteArray4);
        }
        byte[] byteArray5 = extData.getByteArray("KEY_POST_VIDEO_CLIP_BUNDLE_JSON");
        if (byteArray5 != null) {
            intent.putExtra("KEY_POST_VIDEO_CLIP_BUNDLE_JSON", byteArray5);
        }
        byte[] byteArray6 = extData.getByteArray("KEY_POST_ASSET_INFO");
        if (byteArray6 != null) {
            intent.putExtra("KEY_POST_ASSET_INFO", byteArray6);
        }
        intent.putExtra("KEY_POST_VIDEO_COVER_START_TIME", extData.getDouble("KEY_POST_VIDEO_COVER_START_TIME", 0.0d));
        intent.putExtra("key_ref_feed_id", extData.getLong("key_ref_feed_id", 0L));
        intent.putExtra("key_ref_enter_scene", extData.getInt("key_ref_enter_scene", 0));
        intent.putExtra("KEY_POST_VIDEO_TITLE", extData.getString("KEY_POST_VIDEO_TITLE", ""));
        List<String> list = model.f146452m;
        if (list == null || list.isEmpty()) {
            Boolean bool = model.f146450h;
            kotlin.jvm.internal.o.f(bool, "getPhoto(...)");
            if (bool.booleanValue()) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(model.f146448f);
                intent.putExtra("postType", 2);
                intent.putExtra("postMediaList", arrayList2);
                if (arrayList != null && arrayList.size() == 1) {
                    intent.putExtra("key_post_media_quality_list", arrayList);
                }
            } else {
                if (extData.getByteArray("video_composition") != null) {
                    intent.putExtra("video_composition", extData.getByteArray("video_composition"));
                    intent.putExtra("postThumbList", ph5.c0.d(model.f146448f));
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(model.f146447e);
                    intent.putExtra("postMediaList", arrayList3);
                }
                intent.putExtra("postType", 4);
            }
        } else {
            intent.putExtra("postType", 2);
            intent.putExtra("postMediaList", new ArrayList(list));
            kotlin.jvm.internal.o.f(list, "getMultiImagePath(...)");
            ArrayList arrayList4 = new ArrayList();
            for (String str : list) {
                arrayList4.add(2);
            }
            intent.putExtra("postTypeList", arrayList4);
            if (arrayList != null && arrayList.size() == list.size()) {
                intent.putExtra("key_post_media_quality_list", arrayList);
            }
            ah0.v.j(intent, extData, "KEY_POST_HALF_IMAGE_LIST");
        }
        intent.putExtra("KEY_POST_FROM_CAMERA", true);
        intent.putExtra("post_id", this.f121002t);
        intent.putExtra("edit_id", (String) model.a().b("KEY_MULTI_MEDIA_EDIT_ID_STRING", ""));
        getIntent().putExtra("KEY_MUSIC_ID", (String) model.a().b("KEY_MUSIC_ID_STRING", ""));
        getIntent().putExtra("KEY_MUSIC_LIKE_FINDER_FEED_ID", (String) model.a().b("KEY_MUSIC_LIKE_FINDER_FEED_ID_STRING", ""));
        Intent intent2 = getIntent();
        Object objB = model.a().b("KEY_MUSIC_TYPE_INT", 0);
        kotlin.jvm.internal.o.f(objB, "getReportValue(...)");
        intent2.putExtra("KEY_MUSIC_TYPE", ((Number) objB).intValue());
        getIntent().putExtra("KEY_MUSIC_SESSION_BUFFER", (String) model.a().b("KEY_MUSIC_SESSION_BUFFER", ""));
        e72 e72VarAa = ((js0.m7) ((zj0.l0) bv4.n0.c(zj0.l0.class))).aa();
        intent.putExtra("KEY_POST_MJ_PUBLISHER_INFO", e72VarAa.toByteArray());
        fk2.k2 k2Var = fk2.k2.f230402a;
        k2Var.X(e72VarAa);
        ((js0.o0) ((zj0.k0) bv4.n0.c(zj0.k0.class))).getClass();
        js0.m7 m7Var = (js0.m7) ((zj0.l0) bv4.n0.c(zj0.l0.class));
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new js0.a1(m7Var, null), 3, null);
        m7Var.Ka("Completed");
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new js0.c2(m7Var, null), 3, null);
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new js0.z1(m7Var, null), 3, null);
        m7Var.Ma("Completed");
        m7Var.Ia("Completed");
        m7Var.Ra();
        boolean z16 = extData.getBoolean("KEY_DELAY_ENTER_POST_UI", false);
        if (!z16) {
            ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).de(context, intent);
        }
        if (getIntent().getBooleanExtra("KEY_FINDER_POST_MUSIC_NEED_FINISH", false)) {
            setResult(-1);
            finish();
        }
        RecordMediaReportInfo recordMediaReportInfoA = model.a();
        kotlin.jvm.internal.o.f(recordMediaReportInfoA, "getReportInfo(...)");
        k2Var.g(recordMediaReportInfoA);
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            Intent intent3 = new Intent();
            intent3.putExtra("key_extra_data", extData);
            intent3.putExtra("KSEGMENTMEDIAINFO", model);
            if (z16) {
                intent3.putExtra("KEY_POST_INTENT", intent);
            }
            activity.setResult(-1, intent3);
            activity.finish();
        }
    }

    @Override // gi3.c
    public void n3(boolean z16, RecordMediaReportInfo reportInfo, Bundle extData) {
        kotlin.jvm.internal.o.g(reportInfo, "reportInfo");
        kotlin.jvm.internal.o.g(extData, "extData");
        fk2.k2.f230402a.f(reportInfo);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        RecordMediaReportInfo recordMediaReportInfo;
        byte[] byteArray;
        byte[] byteArray2;
        super.onActivityResult(i16, i17, intent);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPostRouterUI", "onActivityResult requestCode:" + i16 + " resultCode:" + i17, null);
        if (i16 == 233) {
            if (i17 == 0) {
                js0.m7 m7Var = (js0.m7) ((zj0.l0) bv4.n0.c(zj0.l0.class));
                if (!m7Var.Ca()) {
                    fk2.k2 k2Var = fk2.k2.f230402a;
                    k2Var.X(m7Var.aa());
                    ((js0.o0) ((zj0.k0) bv4.n0.c(zj0.k0.class))).ga();
                    k2Var.B(1, null);
                    bv4.m mVarC = bv4.n0.c(w00.e.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    w00.e.i4((w00.e) mVarC, "andr_MJ_Camera_Cancel", null, 2, null);
                }
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPostRouterUI", "record cancel", null);
                if (intent != null && (recordMediaReportInfo = (RecordMediaReportInfo) intent.getParcelableExtra("report")) != null) {
                    fk2.k2.f230402a.g(recordMediaReportInfo);
                }
                js0.g0 g0Var = (js0.g0) ((zj0.g0) bv4.n0.c(zj0.g0.class));
                synchronized (g0Var) {
                    di5.l lVar = g0Var.f283498d;
                    if (lVar != null) {
                        lVar.invoke(null);
                    }
                    g0Var.f283498d = null;
                }
                finish();
                overridePendingTransition(0, 0);
                return;
            }
            return;
        }
        if (i16 != 292) {
            if (i16 == 666 && i17 == -2) {
                js0.m7 m7Var2 = (js0.m7) ((zj0.l0) bv4.n0.c(zj0.l0.class));
                if (!m7Var2.Ca()) {
                    fk2.k2 k2Var2 = fk2.k2.f230402a;
                    k2Var2.X(m7Var2.aa());
                    ((js0.o0) ((zj0.k0) bv4.n0.c(zj0.k0.class))).ga();
                    k2Var2.B(3, null);
                }
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPostRouterUI", "movie composing cancel", null);
                return;
            }
            return;
        }
        if (i17 != -1) {
            finish();
            if (21 == this.f120999q) {
                overridePendingTransition(0, 0);
                return;
            } else {
                overridePendingTransition(com.tencent.mm.ui.nc.f196247c, com.tencent.mm.ui.nc.f196248d);
                return;
            }
        }
        kotlin.jvm.internal.o.d(intent);
        Parcelable parcelableExtra = intent.getParcelableExtra("KSEGMENTMEDIAINFO");
        kotlin.jvm.internal.o.d(parcelableExtra);
        CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel = (CaptureDataManager$CaptureVideoNormalModel) parcelableExtra;
        Intent intent2 = new Intent();
        Bundle bundle = gi3.e.f247261c.f247263b;
        if (bundle != null && (byteArray2 = bundle.getByteArray("MEDIA_EXTRA_MUSIC")) != null) {
            intent2.putExtra("MEDIA_EXTRA_MUSIC", byteArray2);
        }
        if (bundle != null && (byteArray = bundle.getByteArray("ORIGIN_MUSIC_INFO")) != null) {
            intent2.putExtra("ORIGIN_MUSIC_INFO", byteArray);
        }
        ah0.v.l(intent2, bundle, "ORIGIN_MUSIC_ID");
        ah0.v.l(intent2, bundle, "ORIGIN_MUSIC_PATH");
        ah0.v.l(intent2, bundle, "ORIGIN_BGM_URL");
        ah0.v.e(intent2, bundle, "MEDIA_IS_MUTE", false, 4, null);
        ah0.v.e(intent2, bundle, "MUSIC_IS_MUTE", false, 4, null);
        ah0.v.h(intent2, bundle, "SOUND_TRACK_TYPE", 0, 4, null);
        ah0.v.l(intent2, bundle, "MUSIC_FEED_ID");
        List list = captureDataManager$CaptureVideoNormalModel.f146452m;
        if (list == null || list.size() <= 0) {
            Bundle bundleExtra = intent.getBundleExtra("key_extra_data");
            kotlin.jvm.internal.o.d(bundleExtra);
            byte[] byteArray3 = bundleExtra.getByteArray("video_composition");
            if (byteArray3 != null) {
                intent2.putExtra("video_composition", byteArray3);
            }
            intent2.putExtra("postType", 4);
            intent2.putExtra("postMediaList", ph5.c0.d(captureDataManager$CaptureVideoNormalModel.f146447e));
            intent2.putExtra("postTypeList", ph5.c0.d(4));
            intent2.putExtra("postThumbList", ph5.c0.d(captureDataManager$CaptureVideoNormalModel.f146448f));
            intent2.putExtra("KEY_POST_HALF_RECT_LIST", intent.getParcelableArrayListExtra("KEY_POST_HALF_RECT_LIST"));
            if (this.f120999q != 21) {
                fk2.k2 k2Var3 = fk2.k2.f230402a;
                k2Var3.V(k2Var3.i(getContext(), 5, false));
            }
        } else {
            ArrayList arrayList = (ArrayList) captureDataManager$CaptureVideoNormalModel.a().b("KEY_IMAGE_QUALITY_INT_ARRAY", new ArrayList());
            intent2.putExtra("postType", 2);
            List<String> list2 = captureDataManager$CaptureVideoNormalModel.f146452m;
            kotlin.jvm.internal.o.f(list2, "getMultiImagePath(...)");
            ArrayList arrayList2 = new ArrayList();
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList2.add((String) it.next());
            }
            intent2.putExtra("postMediaList", arrayList2);
            ArrayList arrayList3 = new ArrayList();
            for (String str : list2) {
                arrayList3.add(2);
            }
            intent2.putExtra("postTypeList", arrayList3);
            intent2.putExtra("postThumbList", ph5.c0.d(captureDataManager$CaptureVideoNormalModel.f146448f));
            if (arrayList != null && arrayList.size() == list2.size()) {
                intent2.putExtra("key_post_media_quality_list", arrayList);
            }
            ah0.v.j(intent2, gi3.e.f247261c.f247263b, "KEY_POST_HALF_IMAGE_LIST");
        }
        intent2.putExtra("post_id", this.f121002t);
        intent2.putExtra("edit_id", (String) captureDataManager$CaptureVideoNormalModel.a().b("KEY_MULTI_MEDIA_EDIT_ID_STRING", ""));
        intent2.putExtra("KEY_MUSIC_ID", (String) captureDataManager$CaptureVideoNormalModel.a().b("KEY_MUSIC_ID_STRING", ""));
        intent2.putExtra("KEY_MUSIC_LIKE_FINDER_FEED_ID", (String) captureDataManager$CaptureVideoNormalModel.a().b("KEY_MUSIC_LIKE_FINDER_FEED_ID_STRING", ""));
        Object objB = captureDataManager$CaptureVideoNormalModel.a().b("KEY_MUSIC_TYPE_INT", 0);
        kotlin.jvm.internal.o.f(objB, "getReportValue(...)");
        intent2.putExtra("KEY_MUSIC_TYPE", ((Number) objB).intValue());
        intent2.putExtra("KEY_MUSIC_SESSION_BUFFER", (String) captureDataManager$CaptureVideoNormalModel.a().b("KEY_MUSIC_SESSION_BUFFER", ""));
        ah0.v.l(intent2, gi3.e.f247261c.f247263b, "KEY_POST_ORIGIN_FILE_PATH");
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Ah(intent2, getIntent());
        intent2.putExtra("key_context_id", getIntent().getStringExtra("key_context_id"));
        intent2.putExtra("saveDesc", getIntent().getStringExtra("saveDesc"));
        intent2.putExtra("KEY_SNS_SERVER_FEED_ID", getIntent().getLongExtra("KEY_SNS_SERVER_FEED_ID", 0L));
        intent2.putExtra("KEY_SNS_LOCAL_FEED_ID", getIntent().getLongExtra("KEY_SNS_LOCAL_FEED_ID", 0L));
        intent2.putExtra("saveLocation", getIntent().getBooleanExtra("saveLocation", false));
        intent2.putExtra("get_poi_name", getIntent().getStringExtra("get_poi_name"));
        intent2.putExtra("get_city", getIntent().getStringExtra("get_city"));
        intent2.putExtra("get_lat", getIntent().getFloatExtra("get_lat", 0.0f));
        intent2.putExtra("get_lng", getIntent().getFloatExtra("get_lng", 0.0f));
        intent2.putExtra("get_poi_address", getIntent().getStringExtra("get_poi_address"));
        intent2.putExtra("get_poi_classify_id", getIntent().getStringExtra("get_poi_classify_id"));
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).de(this, intent2);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPostRouterUI", "onConfigurationChanged: newConfig " + newConfig, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x0741  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0746  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0752  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0759  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x07ac  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x07c6  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x07d2 A[PHI: r7
  0x07d2: PHI (r7v14 java.lang.String) = (r7v11 java.lang.String), (r7v17 java.lang.String) binds: [B:154:0x07ce, B:150:0x07c4] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r38) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2280
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.ui.FinderPostRouterUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        gi3.e.f247261c.f247262a = null;
        jb0.v vVar = (jb0.v) bv4.n0.c(jb0.v.class);
        String key = String.valueOf(hashCode());
        ((f12.o2) vVar).getClass();
        kotlin.jvm.internal.o.g(key, "key");
        bm0.c.f16975b.c(key);
        super.onDestroy();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        String stringExtra;
        super.onNewIntent(intent);
        if (intent == null || (stringExtra = intent.getStringExtra("KEY_FINDER_USERNAME_SELF")) == null) {
            stringExtra = "";
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPostRouterUI", "[onNewIntent] intentUsername=" + stringExtra + " username=" + this.H, null);
        if ((stringExtra.length() > 0) && !kotlin.jvm.internal.o.b(stringExtra, this.H)) {
            this.H = stringExtra;
            k12.b bVar = k12.b.f285577e;
            AppCompatActivity context = getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            bVar.Z(context, stringExtra);
        }
        this.f120999q = intent != null ? intent.getIntExtra("key_finder_post_router", -1) : -1;
        this.f120998J = intent != null ? intent.getIntExtra("key_finder_post_from", -1) : -1;
        this.K = intent != null ? intent.getLongExtra("key_finder_post_local_id", 0L) : 0L;
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.o.g(permissions, "permissions");
        kotlin.jvm.internal.o.g(grantResults, "grantResults");
        if (grantResults.length == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPostRouterUI", "onRequestPermissionsResult grantResults length 0. requestCode[%d], tid[%d]", Integer.valueOf(i16), Long.valueOf(Thread.currentThread().getId()));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPostRouterUI", "onRequestPermissionsResult requestCode[%d],grantResults[%d] tid[%d]", Integer.valueOf(i16), Integer.valueOf(grantResults[0]), Long.valueOf(Thread.currentThread().getId()));
        if (i16 == 16) {
            if ((!(grantResults.length == 0)) && grantResults[0] == 0) {
                X6();
                return;
            } else {
                tw4.e1.B(getContext(), is4.a.r(getContext(), R.string.hh8), is4.a.r(getContext(), R.string.hht), is4.a.r(getContext(), R.string.g6z), is4.a.r(getContext(), R.string.hh9), false, new nb(this), new ob(this));
                return;
            }
        }
        if (i16 != 80) {
            return;
        }
        if ((!(grantResults.length == 0)) && grantResults[0] == 0) {
            X6();
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() throws JSONException {
        super.onResume();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPostRouterUI", "onResume router:" + this.f120999q + " routeFrom:" + this.f120998J + " hasStopped:" + this.f121000r, null);
        getIntent().getBooleanExtra("KEY_FINDER_POST_FROM_ADD_MEDIA", false);
        if (this.f121000r) {
            int i16 = this.f120999q;
            fz fzVar = jz.f126821y1;
            if (i16 == 1) {
                Intent intent = new Intent();
                intent.putExtra("finder_username", this.H);
                intent.addFlags(67108864);
                intent.putExtra("KEY_FINDER_SELF_FLAG", true);
                fz.e(fzVar, this, intent, 0L, null, 0, 0, false, 0, 252, null);
                ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).pe(this, intent);
                finish();
                return;
            }
            if (i16 == 5) {
                U6();
                finish();
                return;
            }
            if (i16 != 13) {
                finish();
                if (this.f121001s) {
                    overridePendingTransition(0, R.anim.f34724e1);
                }
                if (this.f120999q == 6) {
                    overridePendingTransition(com.tencent.mm.ui.nc.f196247c, com.tencent.mm.ui.nc.f196248d);
                }
                if (this.f120999q == 16) {
                    overridePendingTransition(0, R.anim.f34736ed);
                    return;
                }
                return;
            }
            if (this.f120998J == 1) {
                FinderProfileTabUIC.G = 4;
            } else {
                Intent intent2 = new Intent();
                intent2.putExtra("finder_username", this.H);
                intent2.addFlags(67108864);
                intent2.putExtra("KEY_FINDER_SELF_FLAG", true);
                intent2.putExtra("key_enter_profile_tab", 4);
                fz.e(fzVar, this, intent2, 0L, null, 0, 0, false, 0, 252, null);
                ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).pe(this, intent2);
            }
            finish();
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPostRouterUI", "onStop", null);
        this.f121000r = true;
    }
}

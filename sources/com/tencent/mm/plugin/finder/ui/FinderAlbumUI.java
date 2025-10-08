package com.tencent.mm.plugin.finder.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Point;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.FinderPostSelectPageActionStruct;
import com.tencent.mm.mj_publisher.finder.movie_composing.MovieComposingUI;
import com.tencent.mm.mj_template.album_template.multi_template.MaasAlbumMultiTemplatePreviewUI;
import com.tencent.mm.mj_template.album_template.single_template.MaasAlbumTemplatePreviewUI;
import com.tencent.mm.mj_template.api.MJTemplateSession;
import com.tencent.mm.mj_template.api.MaasAlbumMultiTemplateRequestParams;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.gallery.model.GalleryItem$VideoMediaItem;
import com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI;
import com.tencent.mm.plugin.gallery.ui.ImagePreviewUI;
import com.tencent.mm.plugin.recordvideo.activity.MMRecordUI;
import com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.jumper.RecordMediaReportInfo;
import com.tencent.mm.plugin.recordvideo.jumper.VideoCaptureReportInfo;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import com.tencent.mm.repairer.config.mjpublisher.RepairerConfigAlbumTemplateFollowMusicNewUI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;
import wq4.bb2;
import wq4.e72;
import wq4.gm6;
import wq4.pf3;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/FinderAlbumUI;", "Lcom/tencent/mm/plugin/gallery/ui/AlbumPreviewUI;", "Lgi3/c;", "<init>", "()V", "plugin-vlog-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class FinderAlbumUI extends AlbumPreviewUI implements gi3.c {

    /* renamed from: m2 */
    public static final /* synthetic */ int f120802m2 = 0;

    /* renamed from: d2 */
    public boolean f120804d2;

    /* renamed from: e2 */
    public long f120805e2;

    /* renamed from: f2 */
    public boolean f120806f2;

    /* renamed from: g2 */
    public boolean f120807g2;

    /* renamed from: h2 */
    public long f120808h2;

    /* renamed from: i2 */
    public JSONObject f120809i2;

    /* renamed from: j2 */
    public boolean f120810j2;

    /* renamed from: k2 */
    public ck f120811k2;

    /* renamed from: c2 */
    public String f120803c2 = "";

    /* renamed from: l2 */
    public final oh5.g f120812l2 = oh5.h.a(o0.f121870d);

    public static void N7(FinderAlbumUI finderAlbumUI, int i16, int i17, int i18, int i19, Object obj) throws ClassNotFoundException {
        if ((i19 & 4) != 0) {
            i18 = 3;
        }
        finderAlbumUI.getClass();
        Intent intent = new Intent(finderAlbumUI, (Class<?>) ImagePreviewUI.class);
        intent.putStringArrayListExtra("preview_image_list", finderAlbumUI.f130129m.G());
        intent.putParcelableArrayListExtra("preview_media_item_list", finderAlbumUI.f130129m.f339701g);
        intent.putExtra("preview_all", true);
        intent.putExtra("preview_position", i16);
        finderAlbumUI.k7(i16, true);
        intent.putExtra("send_raw_img", finderAlbumUI.D);
        if (ft2.p0.j().f233543f != 37) {
            intent.putExtra("key_force_hide_edit_image_button", true);
        }
        intent.putExtra("max_select_count", i17);
        intent.putExtra("GalleryUI_FromUser", finderAlbumUI.S);
        intent.putExtra("GalleryUI_ToUser", finderAlbumUI.T);
        intent.putExtra("album_business_tag", finderAlbumUI.Y);
        int i26 = finderAlbumUI.Z;
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_ultron_album_video_max_select_duration_android, 300);
        int iK7 = finderAlbumUI.K7() - 1;
        if (iSa < iK7) {
            iSa = iK7;
        }
        intent.putExtra("album_video_max_duration", Math.max(i26, iSa));
        intent.putExtra("album_video_min_duration", finderAlbumUI.f130133p0);
        intent.putExtra("media_type", i18);
        intent.putExtra("key_support_max_ratio", 3.0f);
        if (ft2.p0.j().f233543f == 14) {
            intent.putExtra("key_edit_video_max_time_length", 300500);
        }
        finderAlbumUI.startActivityForResult(intent, 288);
    }

    @Override // gi3.c
    public boolean F0(Context context, Bundle bundle, gi3.b bVar) {
        return false;
    }

    public final boolean G7() {
        if (getIntent().getByteArrayExtra("KEY_FINDER_POST_ORIGIN_MUSIC_INFO") != null) {
            return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ta(new RepairerConfigAlbumTemplateFollowMusicNewUI()) == 1;
        }
        return true;
    }

    public final void H7(ArrayList mediaList) throws JSONException {
        Object next;
        ((ps0.i) ((fs0.g) bv4.n0.c(fs0.g.class))).da(true);
        if (G7()) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.AlbumUI", "perform enter template preview ui", null);
            fs0.g gVar = (fs0.g) bv4.n0.c(fs0.g.class);
            Intent intent = getIntent();
            intent.putExtra("key_maas_entrance", 200);
            ((ps0.i) gVar).getClass();
            kotlin.jvm.internal.o.g(mediaList, "mediaList");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PluginMJTemplate", "enterFinderAlbumTemplatePreviewUI", null);
            MaasAlbumTemplatePreviewUI.f65650h.a(this, intent, 294, ds0.b.f215724e, mediaList, (MJTemplateSession) intent.getParcelableExtra("mj_template_session"));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.AlbumUI", "perform enter music template preview ui", null);
        Iterator it = mediaList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((GalleryItem$MediaItem) next).getType() == 2) {
                    break;
                }
            }
        }
        boolean z16 = next == null;
        RecordConfigProvider recordConfigProviderJ7 = J7(mediaList);
        int i16 = z16 ? 3 : 4;
        fs0.g gVar2 = (fs0.g) bv4.n0.c(fs0.g.class);
        Intent intent2 = getIntent();
        ((dz0.a8) ((pp2.i9) bv4.n0.c(pp2.i9.class))).getClass();
        kotlin.jvm.internal.o.g(intent2, "intent");
        fz.e(jz.f126821y1, this, intent2, 0L, null, 0, 0, false, 0, 252, null);
        intent2.putExtra("KEY_PARAMS_CONFIG", recordConfigProviderJ7);
        intent2.putExtra("KEY_PARAMS_TO_WHERE", i16);
        intent2.putExtra("KEY_PARAMS_EXIT_ANIM", 0);
        intent2.putExtra("KEY_PARAMS_SELECTED_BIZ_INT", 0);
        intent2.putExtra("key_maas_entrance", 200);
        ((ps0.i) gVar2).getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PluginMJTemplate", "enterMultiTemplatePreviewUI", null);
        intent2.setClass(this, MaasAlbumMultiTemplatePreviewUI.class);
        intent2.putExtra("request_params", new MaasAlbumMultiTemplateRequestParams(mediaList, false, false, false, null, 30, null));
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(294);
        arrayList.add(intent2);
        Collections.reverse(arrayList);
        ie0.a.k(this, arrayList.toArray(), "com/tencent/mm/mj_template/plugin/PluginMaasTemplate", "enterMultiTemplatePreviewUI", "(Landroid/app/Activity;ILjava/util/List;Landroid/content/Intent;)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
    }

    public final void I7(ArrayList arrayList) {
        String flowId;
        Object next;
        pp2.i9 i9Var = (pp2.i9) bv4.n0.c(pp2.i9.class);
        ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).getClass();
        FinderFeedReportObject finderFeedReportObject = fk2.k2.f230403b;
        if (finderFeedReportObject == null || (flowId = finderFeedReportObject.getFlowId()) == null) {
            flowId = "";
        }
        ((dz0.a8) i9Var).getClass();
        hk2.b.f262407a.b(flowId, hk2.c.f262410c);
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((GalleryItem$MediaItem) next).getType() == 2) {
                    break;
                }
            }
        }
        boolean z16 = next == null;
        RecordConfigProvider recordConfigProviderJ7 = J7(arrayList);
        int i16 = z16 ? 3 : 4;
        gi3.e.f247261c.f247262a = this;
        ((f60.v) bv4.n0.c(f60.v.class)).getClass();
        boolean z17 = z16 && arrayList.size() <= 9;
        boolean zFa = ((js0.m0) ((zj0.h0) bv4.n0.c(zj0.h0.class))).Fa();
        gi3.i iVar = gi3.i.f247264a;
        if (!zFa || z17) {
            iVar.f(getContext(), 292, 0, 0, recordConfigProviderJ7, i16, 0);
        } else {
            iVar.g(getContext(), 296, 0, 0, recordConfigProviderJ7, i16, 0, this.f120810j2, null, true, false);
        }
    }

    public final RecordConfigProvider J7(ArrayList arrayList) {
        arrayList.size();
        Bundle bundle = new Bundle();
        String stringExtra = getIntent().getStringExtra("key_finder_context_id");
        String stringExtra2 = getIntent().getStringExtra("key_click_tab_context_id");
        bundle.putParcelableArrayList("media_list", arrayList);
        bundle.putString("FINDER_CONTEXT_ID", stringExtra);
        bundle.putString("FINDER_SESSION_ID", getIntent().getStringExtra("key_finder_session_id"));
        bundle.putString("key_click_tab_context_id", stringExtra2);
        bundle.putInt("key_from_comment_scene", 101);
        bundle.putString("post_id", this.f120803c2);
        bundle.putString("KEY_ORIGIN_MUSIC_ID", getIntent().getStringExtra("KEY_FINDER_POST_ORIGIN_MUSIC_ID"));
        bundle.putString("KEY_ORIGIN_BGM_URL", getIntent().getStringExtra("KEY_FINDER_POST_ORIGIN_BGM_URL"));
        bundle.putString("KEY_ORIGIN_MUSIC_PATH", getIntent().getStringExtra("KEY_FINDER_POST_ORIGIN_MUSIC_PATH"));
        bundle.putString("KEY_ORIGIN_MUSIC_NAME", getIntent().getStringExtra("KEY_FINDER_POST_ORIGIN_MUSIC_NAME"));
        bundle.putString("KEY_ORIGIN_MUSIC_COVER_URL", getIntent().getStringExtra("KEY_FINDER_POST_ORIGIN_MUSIC_COVER_URL"));
        bundle.putInt("KEY_ORIGIN_MUSIC_PLAY_DURATION", getIntent().getIntExtra("KEY_FINDER_POST_ORIGIN_MUSIC_PLAY_DURATION", 0));
        bundle.putString("KEY_ORIGIN_MUSIC_AUTHOR", getIntent().getStringExtra("KEY_FINDER_POST_ORIGIN_MUSIC_AUTHOR"));
        bundle.putByteArray("KEY_ORIGIN_MUSIC_INFO", getIntent().getByteArrayExtra("KEY_FINDER_POST_ORIGIN_MUSIC_INFO"));
        bundle.putBoolean("KEY_BGM_IF_ORIGIN", getIntent().getBooleanExtra("KEY_FINDER_POST_BGM_IF_ORIGIN", false));
        bundle.putBoolean("KEY_FULLSCREEN", true);
        bundle.putInt("KEY_MEDIA_SOURCE_FROM", 1);
        Point pointH = com.tencent.mm.ui.oj.h(this);
        y00.v0 v0Var = (y00.v0) bv4.n0.c(y00.v0.class);
        Context baseContext = getBaseContext();
        kotlin.jvm.internal.o.f(baseContext, "getBaseContext(...)");
        oh5.o oVarDa = ((dz0.w8) v0Var).da(baseContext, pointH.x, pointH.y);
        Point point = new Point(((Number) oVarDa.f319916e).intValue(), ((Number) oVarDa.f319917f).intValue());
        bundle.putInt("KEY_PREVIEW_WIDTH", point.x);
        bundle.putInt("KEY_PREVIEW_HEIGHT", point.y);
        bundle.putLong("video_max_duration", L7());
        bundle.putLong("video_track_max_duration", L7());
        ((dz0.a7) ((m00.k0) bv4.n0.c(m00.k0.class))).getClass();
        a20 a20Var = a20.f118939a;
        bundle.putInt("image_max_height", a20Var.N0());
        ((dz0.a7) ((m00.k0) bv4.n0.c(m00.k0.class))).getClass();
        bundle.putInt("image_max_width", a20Var.M0());
        bundle.putInt("image_compress_quality", ((dz0.a7) ((m00.k0) bv4.n0.c(m00.k0.class))).Ba());
        ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).getClass();
        bundle.putString("output_dir", com.tencent.mm.plugin.finder.assist.j9.f96812m);
        rl2.b bVar = rl2.b.f346851a;
        int i16 = v55.c1.f378898a.i(v55.y.RepairerConfig_Media_MediaAudioPanelV2UI_Int, 0);
        boolean zNa = i16 != 1 ? i16 != 2 ? ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_finder_media_editor_music_panel_v2, true) : false : true;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderVideoEditorConfig", "enableUseMusicPanelV2: " + zNa, null);
        bundle.putBoolean("key_use_music_panel_v2", zNa);
        long longExtra = getIntent().getLongExtra("key_ref_feed_id", 0L);
        int intExtra = getIntent().getIntExtra("key_ref_comment_scene", 0);
        pp2.i9 i9Var = (pp2.i9) bv4.n0.c(pp2.i9.class);
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        al2 al2VarAa = ((dz0.a8) i9Var).aa(context);
        if (intExtra == 0) {
            intExtra = al2VarAa != null ? al2VarAa.getInteger(5) : 101;
        }
        ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).getClass();
        FinderFeedReportObject finderFeedReportObject = fk2.k2.f230403b;
        int enterScene = finderFeedReportObject != null ? finderFeedReportObject.getEnterScene() : 0;
        bundle.putLong("key_ref_feed_id", longExtra);
        bundle.putInt("key_ref_comment_scene", intExtra);
        bundle.putInt("key_ref_enter_scene", enterScene);
        bundle.putString("KEY_FINDER_POST_MUSIC_FEEDID", getIntent().getStringExtra("KEY_FINDER_POST_MUSIC_FEEDID"));
        RecordConfigProvider recordConfigProviderA = bVar.a();
        recordConfigProviderA.M = bundle;
        if (recordConfigProviderA.I == null) {
            recordConfigProviderA.I = new VideoCaptureReportInfo();
        }
        VideoCaptureReportInfo videoCaptureReportInfo = recordConfigProviderA.I;
        if (videoCaptureReportInfo != null) {
            videoCaptureReportInfo.f146480h = longExtra;
            videoCaptureReportInfo.f146479g = 101;
            videoCaptureReportInfo.f146481i = enterScene;
            videoCaptureReportInfo.f146485p = intExtra;
            videoCaptureReportInfo.f146482m = stringExtra;
            videoCaptureReportInfo.f146483n = stringExtra2;
        }
        if (this.f130144u1 == 40) {
            recordConfigProviderA.M.putInt("KEY_POST_ENTERSCENE", getIntent().getIntExtra("KEY_POST_ENTERSCENE", 0));
        }
        return recordConfigProviderA;
    }

    public final int K7() {
        return ((Number) ((oh5.n) this.f120812l2).getValue()).intValue();
    }

    public final long L7() {
        return (((dz0.a7) ((m00.k0) bv4.n0.c(m00.k0.class))).aa() == 1 ? K7() : ((dz0.a7) ((m00.k0) bv4.n0.c(m00.k0.class))).Fa()) * 1000;
    }

    public final String M7() throws Resources.NotFoundException {
        int size = this.f130129m.f339701g.size();
        if (size <= 0) {
            String string = getContext().getResources().getString(R.string.ww);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            return string;
        }
        return getContext().getResources().getString(R.string.ww) + '(' + size + '/' + this.N + ')';
    }

    public final void O7(String str, String str2, int i16, long j16, int i17) {
        FinderPostSelectPageActionStruct finderPostSelectPageActionStruct = new FinderPostSelectPageActionStruct();
        finderPostSelectPageActionStruct.f54711d = finderPostSelectPageActionStruct.b("ClickId", str, true);
        finderPostSelectPageActionStruct.f54712e = finderPostSelectPageActionStruct.b("PostId", str2, true);
        finderPostSelectPageActionStruct.f54713f = i16;
        finderPostSelectPageActionStruct.f54714g = j16;
        finderPostSelectPageActionStruct.f54715h = i17;
        finderPostSelectPageActionStruct.k();
        String strN = finderPostSelectPageActionStruct.n();
        kotlin.jvm.internal.o.f(strN, "toShowString(...)");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.AlbumUI", "report21149 ".concat(wk5.i0.r(strN, APLogFileUtil.SEPARATOR_LINE, " ", false)), null);
    }

    public final void P7(String str, String str2, String str3) {
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[3];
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
        g0Var.c(19441, objArr);
        g0Var.B(1253L, 33L, 1L);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0030  */
    @Override // com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean W6(com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.tencent.mm.plugin.gallery.model.GalleryItem$ImageMediaItem
            r1 = 0
            if (r0 == 0) goto L4b
            android.graphics.BitmapFactory$Options r0 = new android.graphics.BitmapFactory$Options
            r0.<init>()
            r2 = 1
            r0.inJustDecodeBounds = r2
            com.tencent.mm.plugin.gallery.model.GalleryItem$ImageMediaItem r9 = (com.tencent.mm.plugin.gallery.model.GalleryItem$ImageMediaItem) r9
            java.lang.String r9 = r9.f130043d
            com.tencent.mm.graphics.e.d(r9, r0)
            int r9 = r0.outWidth
            int r0 = r0.outHeight
            if (r9 == 0) goto L30
            if (r0 != 0) goto L1d
            goto L30
        L1d:
            float r9 = (float) r9
            float r0 = (float) r0
            float r9 = r9 / r0
            r0 = 1077936128(0x40400000, float:3.0)
            int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r0 > 0) goto L30
            r0 = 1051372203(0x3eaaaaab, float:0.33333334)
            int r9 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r9 >= 0) goto L2e
            goto L30
        L2e:
            r9 = r2
            goto L31
        L30:
            r9 = r1
        L31:
            if (r9 != 0) goto L4a
            r9 = 2131768910(0x7f10364e, float:1.916908E38)
            java.lang.String r3 = r8.getString(r9)
            java.lang.String r4 = ""
            r9 = 2131756154(0x7f10047a, float:1.9143208E38)
            java.lang.String r5 = r8.getString(r9)
            r6 = 0
            r7 = 0
            r2 = r8
            tw4.e1.D(r2, r3, r4, r5, r6, r7)
            return r1
        L4a:
            return r2
        L4b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.ui.FinderAlbumUI.W6(com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x009b  */
    @Override // com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean X6(com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof com.tencent.mm.plugin.gallery.model.GalleryItem$VideoMediaItem
            r1 = 0
            if (r0 == 0) goto Ld5
            android.content.Intent r0 = r10.getIntent()
            java.lang.String r2 = "key_filter_hdr_video"
            boolean r0 = r0.getBooleanExtra(r2, r1)
            java.lang.String r2 = "getOriginalPath(...)"
            if (r0 == 0) goto L2e
            st2.m r0 = st2.m.f358918a
            r3 = r11
            com.tencent.mm.plugin.gallery.model.GalleryItem$VideoMediaItem r3 = (com.tencent.mm.plugin.gallery.model.GalleryItem$VideoMediaItem) r3
            java.lang.String r3 = r3.f130043d
            kotlin.jvm.internal.o.f(r3, r2)
            boolean r0 = r0.b(r3)
            if (r0 != 0) goto L2e
            r11 = 2131768913(0x7f103651, float:1.9169086E38)
            java.lang.String r11 = r10.getString(r11)
            tw4.e1.V(r10, r11)
            return r1
        L2e:
            android.content.Intent r0 = r10.getIntent()
            java.lang.String r3 = "key_max_video_duration"
            int r0 = r0.getIntExtra(r3, r1)
            android.content.Intent r3 = r10.getIntent()
            java.lang.String r4 = "key_min_video_duration"
            int r3 = r3.getIntExtra(r4, r1)
            com.tencent.mm.plugin.gallery.model.GalleryItem$VideoMediaItem r11 = (com.tencent.mm.plugin.gallery.model.GalleryItem$VideoMediaItem) r11
            java.lang.String r4 = r11.f130043d
            int r4 = st2.a0.a(r4)
            if (r4 <= r0) goto L57
            r11 = 2131768917(0x7f103655, float:1.9169094E38)
            java.lang.String r11 = r10.getString(r11)
            tw4.e1.V(r10, r11)
            return r1
        L57:
            if (r4 >= r3) goto L64
            r11 = 2131768918(0x7f103656, float:1.9169096E38)
            java.lang.String r11 = r10.getString(r11)
            tw4.e1.V(r10, r11)
            return r1
        L64:
            int r0 = r11.f130061y
            int r3 = r11.f130060x
            r4 = 1
            if (r0 == 0) goto L81
            if (r3 != 0) goto L6e
            goto L81
        L6e:
            float r0 = (float) r0
            float r3 = (float) r3
            float r0 = r0 / r3
            r3 = 1077936128(0x40400000, float:3.0)
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r3 > 0) goto L81
            r3 = 1051372203(0x3eaaaaab, float:0.33333334)
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 >= 0) goto L7f
            goto L81
        L7f:
            r0 = r4
            goto L82
        L81:
            r0 = r1
        L82:
            r3 = 2131756154(0x7f10047a, float:1.9143208E38)
            if (r0 != 0) goto L9b
            r11 = 2131768915(0x7f103653, float:1.916909E38)
            java.lang.String r5 = r10.getString(r11)
            java.lang.String r6 = ""
            java.lang.String r7 = r10.getString(r3)
            r8 = 0
            r9 = 0
            r4 = r10
            tw4.e1.D(r4, r5, r6, r7, r8, r9)
            return r1
        L9b:
            java.lang.String r0 = r11.f130043d
            kotlin.jvm.internal.o.f(r0, r2)
            rd5.u0 r2 = rd5.t0.f344539d
            com.tencent.mm.plugin.finder.ui.n0 r5 = new com.tencent.mm.plugin.finder.ui.n0
            r5.<init>(r0)
            rd5.t0 r2 = (rd5.t0) r2
            r2.g(r5)
            st2.b r0 = st2.b.f358901a
            r2 = 25
            int r0 = r0.b(r2, r11)
            if (r0 != 0) goto Lb7
            r1 = r4
        Lb7:
            if (r1 != 0) goto Ld5
            java.lang.String r0 = r11.f130057u
            java.lang.String r2 = r11.f130058v
            java.lang.String r11 = r11.f130043d
            r10.P7(r0, r2, r11)
            r11 = 2131768887(0x7f103637, float:1.9169033E38)
            java.lang.String r5 = r10.getString(r11)
            java.lang.String r6 = ""
            java.lang.String r7 = r10.getString(r3)
            r8 = 0
            r9 = 0
            r4 = r10
            tw4.e1.D(r4, r5, r6, r7, r8, r9)
        Ld5:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.ui.FinderAlbumUI.X6(com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem):boolean");
    }

    @Override // gi3.c
    public void h3(Context context, CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel, Bundle bundle) {
        byte[] byteArray;
        byte[] byteArray2;
        byte[] byteArray3;
        byte[] byteArray4;
        ArrayList parcelableArrayList;
        byte[] byteArray5;
        byte[] byteArray6;
        w00.e eVar = (w00.e) bv4.n0.c(w00.e.class);
        RecordMediaReportInfo reportInfo = yi3.h.f437076a.l();
        ((rj2.p) eVar).getClass();
        kotlin.jvm.internal.o.g(reportInfo, "reportInfo");
        fk2.k2 k2Var = fk2.k2.f230402a;
        k2Var.f(reportInfo);
        if (captureDataManager$CaptureVideoNormalModel != null) {
            Intent intent = new Intent();
            if (this.f120807g2) {
                intent.putExtras(getIntent());
            }
            if (context != null && kotlin.jvm.internal.o.b(context.getClass().getName(), "com.tencent.mm.mj_template.album_template.single_template.MaasAlbumTemplatePreviewUI")) {
                intent.putExtras(getIntent());
            }
            e72 e72VarAa = ((js0.m7) ((zj0.l0) bv4.n0.c(zj0.l0.class))).aa();
            intent.putExtra("KEY_POST_MJ_PUBLISHER_INFO", e72VarAa.toByteArray());
            ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).getClass();
            k2Var.X(e72VarAa);
            ((js0.o0) ((zj0.k0) bv4.n0.c(zj0.k0.class))).getClass();
            js0.m7 m7Var = (js0.m7) ((zj0.l0) bv4.n0.c(zj0.l0.class));
            kotlinx.coroutines.l.d(m7Var.ga(), null, null, new js0.a1(m7Var, null), 3, null);
            m7Var.Ka("Completed");
            m7Var.Ia("Completed");
            m7Var.Ra();
            if (bundle != null && (byteArray6 = bundle.getByteArray("MEDIA_EXTRA_MUSIC")) != null) {
                intent.putExtra("MEDIA_EXTRA_MUSIC", byteArray6);
            }
            if (bundle != null && (byteArray5 = bundle.getByteArray("ORIGIN_MUSIC_INFO")) != null) {
                intent.putExtra("ORIGIN_MUSIC_INFO", byteArray5);
            }
            ah0.v.l(intent, bundle, "ORIGIN_MUSIC_ID");
            ah0.v.l(intent, bundle, "ORIGIN_MUSIC_PATH");
            ah0.v.l(intent, bundle, "ORIGIN_BGM_URL");
            ah0.v.e(intent, bundle, "MEDIA_IS_MUTE", false, 4, null);
            ah0.v.e(intent, bundle, "MUSIC_IS_MUTE", false, 4, null);
            ah0.v.h(intent, bundle, "SOUND_TRACK_TYPE", 0, 4, null);
            ah0.v.l(intent, bundle, "MUSIC_FEED_ID");
            if (bundle != null && (parcelableArrayList = bundle.getParcelableArrayList("KEY_POST_HALF_RECT_LIST")) != null) {
                intent.putExtra("KEY_POST_HALF_RECT_LIST", parcelableArrayList);
            }
            ah0.v.i(intent, bundle, "key_ref_feed_id", 0L, 4, null);
            ah0.v.h(intent, bundle, "key_ref_enter_scene", 0, 4, null);
            ah0.v.l(intent, bundle, "KEY_POST_VIDEO_TITLE");
            ah0.v.e(intent, bundle, "KEY_POST_ASSETS_IS_REAL_SHOOT", false, 4, null);
            ArrayList arrayList = (ArrayList) captureDataManager$CaptureVideoNormalModel.a().b("KEY_IMAGE_QUALITY_INT_ARRAY", new ArrayList());
            List<String> list = captureDataManager$CaptureVideoNormalModel.f146452m;
            if (list == null || list.size() <= 0) {
                if (bundle != null && (byteArray = bundle.getByteArray("video_composition")) != null) {
                    intent.putExtra("video_composition", byteArray);
                }
                intent.putExtra("postType", 4);
                intent.putExtra("postMediaList", ph5.c0.d(captureDataManager$CaptureVideoNormalModel.f146447e));
                boolean z16 = true;
                intent.putExtra("postTypeList", ph5.c0.d(4));
                intent.putExtra("postThumbList", ph5.c0.d(captureDataManager$CaptureVideoNormalModel.f146448f));
                if (arrayList != null && arrayList.size() == 1) {
                    intent.putExtra("key_post_media_quality_list", arrayList);
                }
                String string = bundle != null ? bundle.getString("KEY_POST_MIAOJIAN_TONGKUAN_META") : null;
                if (string != null && string.length() != 0) {
                    z16 = false;
                }
                if (!z16) {
                    intent.putExtra("KEY_POST_MIAOJIAN_TONGKUAN_META", string);
                    if (intent.getIntExtra("KEY_POST_FROM_APP_SOURCE", 0) == 0) {
                        intent.putExtra("KEY_POST_FROM_APP_SOURCE", 4);
                    }
                }
            } else {
                intent.putExtra("postType", 2);
                ArrayList arrayList2 = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList2.add((String) it.next());
                }
                intent.putExtra("postMediaList", arrayList2);
                ArrayList arrayList3 = new ArrayList();
                for (String str : list) {
                    arrayList3.add(2);
                }
                intent.putExtra("postTypeList", arrayList3);
                intent.putExtra("postThumbList", ph5.c0.d(captureDataManager$CaptureVideoNormalModel.f146448f));
                if (arrayList != null && arrayList.size() == list.size()) {
                    intent.putExtra("key_post_media_quality_list", arrayList);
                }
                ah0.v.j(intent, bundle, "KEY_POST_HALF_IMAGE_LIST");
            }
            intent.putExtra("post_id", this.f120803c2);
            intent.putExtra("edit_id", (String) captureDataManager$CaptureVideoNormalModel.a().b("KEY_MULTI_MEDIA_EDIT_ID_STRING", ""));
            intent.putExtra("KEY_MUSIC_ID", (String) captureDataManager$CaptureVideoNormalModel.a().b("KEY_MUSIC_ID_STRING", ""));
            intent.putExtra("KEY_MUSIC_LIKE_FINDER_FEED_ID", (String) captureDataManager$CaptureVideoNormalModel.a().b("KEY_MUSIC_LIKE_FINDER_FEED_ID_STRING", ""));
            Object objB = captureDataManager$CaptureVideoNormalModel.a().b("KEY_MUSIC_TYPE_INT", 0);
            kotlin.jvm.internal.o.f(objB, "getReportValue(...)");
            intent.putExtra("KEY_MUSIC_TYPE", ((Number) objB).intValue());
            intent.putExtra("KEY_MUSIC_SESSION_BUFFER", (String) captureDataManager$CaptureVideoNormalModel.a().b("KEY_MUSIC_SESSION_BUFFER", ""));
            ah0.v.l(intent, bundle, "KEY_POST_ORIGIN_FILE_PATH");
            ah0.v.e(intent, bundle, "isLongVideoPost", false, 4, null);
            intent.putExtra("KEY_POST_VIDEO_TEMPLATE", bundle != null ? bundle.getByteArray("KEY_POST_VIDEO_TEMPLATE") : null);
            intent.putExtra("KEY_POST_VIDEO_COVER_START_TIME", bundle != null ? Double.valueOf(bundle.getDouble("KEY_POST_VIDEO_COVER_START_TIME")) : null);
            if (bundle != null && (byteArray4 = bundle.getByteArray("KEY_POST_VIDEO_CLIP_BUNDLE_TIMELIE")) != null) {
                intent.putExtra("KEY_POST_VIDEO_CLIP_BUNDLE_TIMELIE", byteArray4);
            }
            if (bundle != null && (byteArray3 = bundle.getByteArray("KEY_POST_VIDEO_CLIP_BUNDLE_JSON")) != null) {
                intent.putExtra("KEY_POST_VIDEO_CLIP_BUNDLE_JSON", byteArray3);
            }
            if (bundle != null && (byteArray2 = bundle.getByteArray("KEY_POST_ASSET_INFO")) != null) {
                intent.putExtra("KEY_POST_ASSET_INFO", byteArray2);
            }
            ((w00.e) bv4.n0.c(w00.e.class)).getClass();
            Intent curIntent = getIntent();
            kotlin.jvm.internal.o.g(curIntent, "curIntent");
            ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Ah(intent, curIntent);
            int i16 = this.f130144u1;
            rj2.t tVar = rj2.t.f346601a;
            if (i16 == 32 && (context instanceof Activity)) {
                Activity activity = (Activity) context;
                activity.setResult(-1);
                activity.finish();
                activity.overridePendingTransition(0, 0);
                intent.removeExtra("KEY_FROM_SHOOT_COMPOSING");
                ((w00.e) bv4.n0.c(w00.e.class)).getClass();
                tVar.c(this, intent);
            } else if (this.f120810j2 && (context instanceof Activity) && ((context instanceof MovieComposingUI) || (context instanceof MMRecordUI) || (this.f120811k2 != null && kotlin.jvm.internal.o.b(context.getClass().getName(), "com.tencent.mm.mj_template.album_template.single_template.MaasAlbumTemplatePreviewUI")))) {
                Intent intent2 = new Intent();
                intent2.putExtra("KEY_POST_INTENT", intent);
                Activity activity2 = (Activity) context;
                activity2.setResult(-1, intent2);
                activity2.finish();
                activity2.overridePendingTransition(0, 0);
            } else {
                intent.removeExtra("KEY_FROM_SHOOT_COMPOSING");
                ((w00.e) bv4.n0.c(w00.e.class)).getClass();
                tVar.c(this, intent);
            }
            gi3.e.f247261c.f247262a = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x00c2  */
    @Override // com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI, com.tencent.mm.ui.MMActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void initView() throws java.lang.IllegalAccessException, android.content.res.Resources.NotFoundException, java.lang.InstantiationException {
        /*
            Method dump skipped, instructions count: 436
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.ui.FinderAlbumUI.initView():void");
    }

    @Override // com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI
    public void l7(List selectedMediaItems, GalleryItem$MediaItem galleryItem$MediaItem, int i16, int i17, boolean z16) {
        kotlin.jvm.internal.o.g(selectedMediaItems, "selectedMediaItems");
        super.l7(this.f130129m.f339701g, galleryItem$MediaItem, i16, i17, z16);
        ck ckVar = this.f120811k2;
        if (ckVar != null) {
            ckVar.d(this.f130129m.F());
        }
    }

    @Override // com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI
    public void m7() {
        ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).getClass();
        fk2.k2.f230402a.B(3, null);
        pb4.a.a(pb4.a.f326499a, 100, 1, System.currentTimeMillis() - this.f120808h2, 0, this.f120809i2, null, null, 96, null);
    }

    @Override // gi3.c
    public void n3(boolean z16, RecordMediaReportInfo recordMediaReportInfo, Bundle bundle) {
    }

    @Override // com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI
    public void n7() {
        bb2 bb2Var;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.AlbumUI", "onHeaderClicked: ", null);
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("KEY_FINDER_POST_ORIGIN_MUSIC_INFO");
        bb2 bb2Var2 = new bb2();
        if (byteArrayExtra == null) {
            bb2Var = null;
        } else {
            try {
                bb2Var2.parseFrom(byteArrayExtra);
                bb2Var = bb2Var2;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            }
        }
        if (bb2Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.AlbumUI", "onHeaderClicked: get music info pb error", null);
            return;
        }
        com.tencent.mm.ui.widget.dialog.r3 r3VarG = com.tencent.mm.ui.widget.dialog.r3.g(getContext(), getContext().getString(R.string.cxo), true, 2, null);
        ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).getClass();
        String strC = com.tencent.mm.plugin.finder.assist.j9.f96800a.c(bb2Var);
        ((d80.j2) ((e80.c1) bv4.n0.c(e80.c1.class))).getClass();
        AudioCacheInfo audioCacheInfo = new AudioCacheInfo();
        audioCacheInfo.f146496e = (int) System.currentTimeMillis();
        audioCacheInfo.f146497f = bb2Var.getString(5);
        audioCacheInfo.f146500i = strC;
        e80.c1 c1Var = (e80.c1) bv4.n0.c(e80.c1.class);
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ((d80.j2) c1Var).aa(context, audioCacheInfo, new q0(strC, this, bb2Var, audioCacheInfo, r3VarG));
    }

    @Override // com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) throws JSONException {
        qt2.a aVar;
        qt2.a aVar2;
        qt2.a aVar3;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.AlbumUI", "onActivityResult requestCode " + i16 + " resultCod " + i17, null);
        if (i16 == 1001 && i17 == -1) {
            setResult(-1, intent);
            finish();
            return;
        }
        if (i17 == 25 || i17 == 37 || i17 == 39) {
            ArrayList<String> stringArrayListExtra = intent != null ? intent.getStringArrayListExtra("preview_image_list") : null;
            if (stringArrayListExtra != null && (aVar = this.f130129m) != null) {
                ArrayList arrayListK = ft2.p0.k();
                if (arrayListK == null) {
                    arrayListK = this.f130129m.f339700f;
                }
                aVar.K(stringArrayListExtra, arrayListK);
                this.f130129m.notifyDataSetChanged();
                ck ckVar = this.f120811k2;
                if (ckVar != null) {
                    ckVar.d(stringArrayListExtra.size());
                }
                E7(stringArrayListExtra.size());
            }
            q7();
            return;
        }
        if (292 == i16) {
            if (!this.f120810j2 || i17 != -1) {
                h3(this, intent != null ? (CaptureDataManager$CaptureVideoNormalModel) intent.getParcelableExtra("KSEGMENTMEDIAINFO") : null, gi3.e.f247261c.f247263b);
                return;
            }
            setResult(-1, intent);
            finish();
            overridePendingTransition(0, 0);
            return;
        }
        if (296 == i16) {
            if (!this.f120810j2 || i17 != -1) {
                h3(this, intent != null ? (CaptureDataManager$CaptureVideoNormalModel) intent.getParcelableExtra("KSEGMENTMEDIAINFO") : null, gi3.e.f247261c.f247263b);
                return;
            }
            setResult(-1, intent);
            finish();
            overridePendingTransition(0, 0);
            return;
        }
        if (294 == i16 && i17 == -1) {
            ((ps0.i) ((fs0.g) bv4.n0.c(fs0.g.class))).getClass();
            ls0.g5.x(ls0.g5.f299614a, false, false, 3, null);
            setResult(-1, intent);
            finish();
            overridePendingTransition(0, 0);
            return;
        }
        if (4382 == i16) {
            ArrayList arrayList = new ArrayList();
            ArrayList<String> stringArrayListExtra2 = intent != null ? intent.getStringArrayListExtra("CropImage_OutputPath_List") : null;
            ArrayList<String> stringArrayListExtra3 = intent != null ? intent.getStringArrayListExtra("key_select_video_list") : null;
            if (stringArrayListExtra2 != null) {
                arrayList.addAll(stringArrayListExtra2);
            }
            if (stringArrayListExtra3 != null) {
                arrayList.addAll(stringArrayListExtra3);
            }
            if ((!arrayList.isEmpty()) && (aVar3 = this.f130129m) != null) {
                Uri uri = ft2.n2.f233458e;
                aVar3.K(arrayList, ft2.m2.f233455a.f233462d);
                this.f130129m.notifyDataSetChanged();
                E7(arrayList.size());
            }
            q7();
            return;
        }
        if (295 == i16 && i16 == -1) {
            setResult(-1);
            finish();
            return;
        }
        if (288 == i16) {
            ArrayList<String> stringArrayListExtra4 = intent != null ? intent.getStringArrayListExtra("preview_image_list") : null;
            if (stringArrayListExtra4 == null || (aVar2 = this.f130129m) == null) {
                return;
            }
            ArrayList arrayListK2 = ft2.p0.k();
            if (arrayListK2 == null) {
                arrayListK2 = this.f130129m.f339700f;
            }
            aVar2.K(stringArrayListExtra4, arrayListK2);
            this.f130129m.notifyDataSetChanged();
            E7(stringArrayListExtra4.size());
        }
    }

    @Override // com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        getContext().setResult(0);
        super.onBackPressed();
    }

    @Override // com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        String flowId;
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra("key_finder_post_id");
        if (stringExtra == null) {
            stringExtra = rg0.j1.b().j() + '_' + System.currentTimeMillis();
        }
        this.f120803c2 = stringExtra;
        this.f120807g2 = getIntent().getBooleanExtra("album_from_finder_add_media", false);
        this.f120810j2 = getIntent().getBooleanExtra("KEY_FROM_SHOOT_COMPOSING", false);
        bv4.m mVarC = bv4.n0.c(w00.e.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        String postId = this.f120803c2;
        kotlin.jvm.internal.o.g(postId, "postId");
        fk2.k2.f230402a.S(postId, null);
        st2.b bVar = st2.b.f358901a;
        HashMap map = st2.b.f358902b;
        JSONObject jSONObject = new JSONObject(String.valueOf(map.get(-1)));
        jSONObject.put("qt-file", true);
        map.put(25, jSONObject);
        ((js0.m0) ((zj0.h0) bv4.n0.c(zj0.h0.class))).Ra();
        bv4.m mVarC2 = bv4.n0.c(pp2.i9.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        ((dz0.a8) ((pp2.i9) mVarC2)).da(this, 100, 0);
        pp2.i9 i9Var = (pp2.i9) bv4.n0.c(pp2.i9.class);
        ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).getClass();
        FinderFeedReportObject finderFeedReportObject = fk2.k2.f230403b;
        if (finderFeedReportObject == null || (flowId = finderFeedReportObject.getFlowId()) == null) {
            flowId = "";
        }
        ((dz0.a8) i9Var).getClass();
        hk2.b.f262407a.b(flowId, hk2.c.f262410c);
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("KEY_FINDER_POST_ORIGIN_MUSIC_INFO");
        bb2 bb2Var = new bb2();
        if (byteArrayExtra == null) {
            bb2Var = null;
        } else {
            try {
                bb2Var.parseFrom(byteArrayExtra);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            }
        }
        if (bb2Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.AlbumUI", "onHeaderClicked: get music info pb error", null);
        } else {
            JSONObject jSONObject2 = new JSONObject();
            this.f120809i2 = jSONObject2;
            jSONObject2.put("songid", bb2Var.getString(12));
            int intExtra = getIntent().getIntExtra("key_template_square_chosen_pos", -1);
            if (intExtra != -1) {
                byte[] byteArrayExtra2 = getIntent().getByteArrayExtra("key_template_square_rsp_pb");
                if (byteArrayExtra2 == null) {
                    byteArrayExtra2 = new byte[0];
                }
                pf3 pf3Var = new pf3();
                try {
                    pf3Var.parseFrom(byteArrayExtra2);
                } catch (Exception e17) {
                    com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e17);
                    pf3Var = null;
                }
                LinkedList linkedList = pf3Var != null ? pf3Var.f407341d : null;
                if (linkedList == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("Finder.AlbumUI", "checkMusicTopicPost: template list parse error", null);
                } else if (linkedList.isEmpty()) {
                    com.tencent.mm.sdk.platformtools.m2.e("Finder.AlbumUI", "checkMusicTopicPost: template list is empty", null);
                } else {
                    JSONObject jSONObject3 = this.f120809i2;
                    if (jSONObject3 != null) {
                        jSONObject3.put("templateid", ((gm6) linkedList.get(intExtra)).f400051d);
                    }
                }
            }
        }
        String stringExtra2 = getIntent().getStringExtra("key_finder_context_id");
        String stringExtra3 = getIntent().getStringExtra("key_click_tab_context_id");
        kq1.a aVar = (kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.FinderNewAlbumUI);
        aVar.sd(this, qq1.a.Finder);
        aVar.xd(this, 12, 1, false);
        aVar.Xd(this, ph5.c1.j(new oh5.l("finder_context_id", stringExtra2), new oh5.l("finder_tab_context_id", stringExtra3), new oh5.l("comment_scene", 100)));
        TextView textViewD7 = d7();
        if (textViewD7 != null) {
            kq1.a aVar2 = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
            aVar2.pe(textViewD7, "album_next_step");
            aVar2.ae(textViewD7, 8, 25496);
            aVar2.xd(textViewD7, 8, 1, false);
            aVar2.Xd(textViewD7, ph5.c1.j(new oh5.l("finder_context_id", stringExtra2), new oh5.l("finder_tab_context_id", stringExtra3), new oh5.l("comment_scene", 100)));
        }
    }

    @Override // com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        int i16 = this.f130144u1;
        if (i16 != 38 && i16 != 39 && i16 != 40) {
            gi3.e.f247261c.f247262a = null;
        }
        super.onDestroy();
    }

    @Override // com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.f120808h2 = System.currentTimeMillis();
        pb4.a.a(pb4.a.f326499a, 100, 0, 0L, 0, this.f120809i2, null, null, 108, null);
    }

    @Override // com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI
    public void p7(int i16, View itemView, int i17) throws ClassNotFoundException {
        kotlin.jvm.internal.o.g(itemView, "itemView");
        GalleryItem$MediaItem galleryItem$MediaItemA = this.f130129m.A(i16);
        if (galleryItem$MediaItemA == null || com.tencent.mm.sdk.platformtools.x8.K0(galleryItem$MediaItemA.f130043d)) {
            Object[] objArr = new Object[1];
            objArr[0] = Boolean.valueOf(galleryItem$MediaItemA == null);
            com.tencent.mm.sdk.platformtools.m2.s("Finder.AlbumUI", "item is null %s, item original path is null", objArr);
            return;
        }
        int i18 = this.f130144u1;
        if (i18 == 25 || i18 == 37 || i18 == 39) {
            if (i18 == 37 && this.f130129m.F() != 0 && (galleryItem$MediaItemA instanceof GalleryItem$VideoMediaItem)) {
                tw4.e1.S(getContext(), is4.a.r(getContext(), R.string.fiq));
                return;
            }
            if (!(galleryItem$MediaItemA instanceof GalleryItem$VideoMediaItem)) {
                ArrayList arrayList = this.f130129m.f339700f;
                kotlin.jvm.internal.o.f(arrayList, "getAllMediaItems(...)");
                ft2.p0.o(arrayList);
                N7(this, arrayList.indexOf(galleryItem$MediaItemA), this.N, 0, 4, null);
                return;
            }
            iw1.e0 e0Var = (iw1.e0) bv4.n0.c(iw1.e0.class);
            iw1.d0 d0Var = iw1.d0.clicfg_ultron_album_video_max_select_duration_android;
            int iSa = ((oy1.e) e0Var).sa(d0Var, 300);
            int iK7 = K7();
            if (iSa < iK7) {
                iSa = iK7;
            }
            int iSa2 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(d0Var, 300);
            int iK72 = K7() - 1;
            if (iSa2 < iK72) {
                iSa2 = iK72;
            }
            GalleryItem$VideoMediaItem galleryItem$VideoMediaItem = (GalleryItem$VideoMediaItem) galleryItem$MediaItemA;
            kotlin.jvm.internal.o.f(galleryItem$VideoMediaItem.f130043d, "getOriginalPath(...)");
            if (galleryItem$VideoMediaItem.f130059w < mu0.r.Ka().Ma().f66758i * 1000) {
                tw4.e1.E(getContext(), getResources().getString(R.string.fk5, Integer.valueOf(mu0.r.Ka().Ma().f66758i)), "", false);
                return;
            }
            if (galleryItem$VideoMediaItem.f130059w > iSa * 1000) {
                tw4.e1.E(getContext(), getResources().getString(R.string.fk6, Integer.valueOf(iSa2)), "", false);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.AlbumUI", "onMediaClick, video mime:" + galleryItem$VideoMediaItem.f130057u + ", audio mime:" + galleryItem$VideoMediaItem.f130058v + ", path:" + galleryItem$MediaItemA.f130043d, null);
            String str = galleryItem$VideoMediaItem.f130043d;
            kotlin.jvm.internal.o.f(str, "getOriginalPath(...)");
            ((rd5.t0) rd5.t0.f344539d).g(new n0(str));
            if (st2.b.f358901a.b(25, galleryItem$VideoMediaItem) == 0) {
                new ArrayList(1).add(galleryItem$MediaItemA);
                ArrayList arrayList2 = this.f130129m.f339700f;
                kotlin.jvm.internal.o.f(arrayList2, "getAllMediaItems(...)");
                ft2.p0.o(arrayList2);
                N7(this, arrayList2.indexOf(galleryItem$MediaItemA), this.f130144u1 != 37 ? this.N : 1, 0, 4, null);
                return;
            }
            P7(galleryItem$VideoMediaItem.f130057u, galleryItem$VideoMediaItem.f130058v, galleryItem$MediaItemA.f130043d);
            com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(getContext());
            r1Var.t(is4.a.r(getContext(), R.string.fj5));
            r1Var.n(is4.a.r(getContext(), R.string.fil));
            r1Var.l(r0.f122034a);
            r1Var.o();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:169:0x0177  */
    @Override // com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean q7() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 704
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.ui.FinderAlbumUI.q7():boolean");
    }

    @Override // com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        super.superImportUIComponents(set);
        ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).getClass();
        set.add(jz.class);
        set.add(m0.class);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void updateOptionMenuText(int i16, String str) {
        super.updateOptionMenuText(i16, M7());
    }
}

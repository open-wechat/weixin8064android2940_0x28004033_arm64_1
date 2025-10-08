package com.tencent.mm.plugin.gallery.ui;

import android.app.ProgressDialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import at2.i;
import aw0.b3;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.GalleryTecReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.SnsTemplateReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.VideoAlbumErrorReportStruct;
import com.tencent.mm.cache.ArtistCacheManager;
import com.tencent.mm.component.api.jumper.UICustomParam;
import com.tencent.mm.hardcoder.WXHardCoderJNI;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.gallery.model.GalleryItem$AlbumItem;
import com.tencent.mm.plugin.gallery.model.GalleryItem$ImageMediaItem;
import com.tencent.mm.plugin.gallery.model.GalleryItem$LivePhotoMediaItem;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.gallery.model.GalleryItem$VideoMediaItem;
import com.tencent.mm.plugin.gallery.model.PrivateAlbumItem;
import com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI;
import com.tencent.mm.plugin.gallery.ui.uic.AlbumEventUIC;
import com.tencent.mm.plugin.mmsight.SightParams;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.jumper.VideoCaptureReportInfo;
import com.tencent.mm.plugin.sight.base.SightVideoJNI;
import com.tencent.mm.plugin.sns.ui.SnsTimeLineUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.tools.g7;
import com.tencent.mm.repairer.config.albumpicker.RepairerConfigAlbumMediaStoreNewCollect;
import com.tencent.mm.repairer.config.emoji.RepairerConfigEmojiEditorEnable;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sensitive.business.BusinessStackRecorder;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragment;
import com.tencent.mm.ui.base.DrawedCallBackFrameLayout;
import com.tencent.mm.ui.chatting.component.ug;
import com.tencent.mm.ui.gallery.BaseMediaTabActivity;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.qg;
import com.tencent.mm.ui.widget.dialog.r1;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.ui.xa;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import d05.v;
import d05.z;
import e00.j;
import eo.h;
import et2.n;
import et2.o;
import ft2.k1;
import ft2.l1;
import ft2.n2;
import ft2.o1;
import ft2.w1;
import ft2.y1;
import g70.f;
import gt2.f0;
import iw1.d0;
import iw1.e0;
import java.lang.ref.WeakReference;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import je0.c;
import kk3.c0;
import kp4.e;
import ls0.g5;
import m45.d;
import nt0.kc;
import oh5.l;
import org.json.JSONObject;
import pp4.u;
import q90.h4;
import q90.t4;
import qt2.a1;
import qt2.b0;
import qt2.b1;
import qt2.b2;
import qt2.c0$$c;
import qt2.c0$$e;
import qt2.c1;
import qt2.c2;
import qt2.d1;
import qt2.d3;
import qt2.e1;
import qt2.e2;
import qt2.f1;
import qt2.g1;
import qt2.h1;
import qt2.i0;
import qt2.i1;
import qt2.j1;
import qt2.k0;
import qt2.l0;
import qt2.m0;
import qt2.m1;
import qt2.n1;
import qt2.o0;
import qt2.p0;
import qt2.q1;
import qt2.r;
import qt2.s;
import qt2.t;
import qt2.t1;
import qt2.u0;
import qt2.v0;
import qt2.v1;
import qt2.w;
import qt2.w0;
import qt2.x0;
import r90.f4;
import r90.p4;
import rd5.t0;
import rt2.g;
import rt2.q;
import rt2.s0;
import rt2.y0;
import rt2.z0;
import st2.a0;
import st2.m;
import tw4.a;
import wn4.b;
import wq4.ky5;
import y10.j0;
import yt4.g0;
import yt4.h0;
import yt4.n0;

@a(19)
/* loaded from: classes10.dex */
public class AlbumPreviewUI extends BaseMediaTabActivity implements l1, c2 {

    /* renamed from: a2 */
    public static long f130121a2;

    /* renamed from: b2 */
    public static final /* synthetic */ int f130122b2 = 0;
    public String A;
    public boolean A1;
    public String B;
    public boolean C1;
    public boolean D1;
    public boolean E;
    public boolean E1;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;

    /* renamed from: J */
    public String f130123J;
    public v1 J1;
    public int N;
    public GalleryItem$AlbumItem N1;
    public r O1;
    public b2 P1;
    public volatile m1 Q1;
    public long R1;
    public String S;
    public String T;
    public boolean T1;
    public long V;
    public int X;
    public String Y;
    public int Z;

    /* renamed from: f */
    public RecyclerView f130124f;

    /* renamed from: g */
    public TextView f130125g;

    /* renamed from: h */
    public boolean f130126h;

    /* renamed from: i */
    public boolean f130127i;

    /* renamed from: l1 */
    public double f130128l1;

    /* renamed from: m */
    public qt2.a f130129m;

    /* renamed from: n */
    public ProgressDialog f130130n;

    /* renamed from: o */
    public TextView f130131o;

    /* renamed from: p */
    public TextView f130132p;

    /* renamed from: p0 */
    public int f130133p0;

    /* renamed from: p1 */
    public double f130134p1;

    /* renamed from: q */
    public TextView f130135q;

    /* renamed from: r */
    public ImageFolderMgrView f130137r;

    /* renamed from: r1 */
    public boolean f130138r1;

    /* renamed from: s */
    public RelativeLayout f130139s;

    /* renamed from: s1 */
    public boolean f130140s1;

    /* renamed from: t */
    public TextView f130141t;

    /* renamed from: t1 */
    public String f130142t1;

    /* renamed from: u */
    public TextView f130143u;

    /* renamed from: u1 */
    public int f130144u1;

    /* renamed from: v */
    public WeImageView f130145v;

    /* renamed from: v1 */
    public int f130146v1;

    /* renamed from: w */
    public LinearLayout f130147w;

    /* renamed from: x */
    public ImageButton f130149x;

    /* renamed from: x0 */
    public String f130150x0;

    /* renamed from: y */
    public TextView f130152y;

    /* renamed from: y0 */
    public k1 f130153y0;

    /* renamed from: z */
    public String f130155z;
    public boolean C = false;
    public boolean D = false;
    public b K = null;
    public boolean L = false;
    public boolean M = false;
    public boolean P = false;
    public int Q = 0;
    public int R = 0;
    public long U = 0;
    public long W = -1;

    /* renamed from: q1 */
    public boolean f130136q1 = true;

    /* renamed from: w1 */
    public boolean f130148w1 = false;

    /* renamed from: x1 */
    public boolean f130151x1 = false;

    /* renamed from: y1 */
    public final List f130154y1 = new ArrayList();

    /* renamed from: z1 */
    public int f130156z1 = 3;
    public g0 B1 = null;
    public boolean F1 = false;
    public boolean G1 = false;
    public boolean H1 = true;
    public final o I1 = new p0(this);
    public volatile long K1 = -1;
    public final MenuItem.OnMenuItemClickListener L1 = new d1(this);
    public final di5.a M1 = new e1(this);
    public final HashMap S1 = new HashMap();
    public final s U1 = new x0(this);
    public GalleryItem$MediaItem V1 = null;
    public o1 W1 = o1.f233469d;
    public int X1 = -1;
    public int Y1 = -1;
    public String Z1 = "";

    private void A7() {
        if (((yt4.e1) ((n0) bv4.n0.c(n0.class))).ma(h0.CAMERA, new o0(this))) {
            return;
        }
        if (g7.k(getContext(), vj0.b.L(), "microMsg." + System.currentTimeMillis() + ResourcesUtils.JPG, 4369)) {
            System.gc();
        } else {
            co.a.makeText(getContext(), getString(R.string.igw), 1).show();
        }
    }

    public void D7(boolean z16) {
        if (z16) {
            this.f130145v.setImageResource(R.raw.radio_checked);
            this.f130145v.setContentDescription(getResources().getString(R.string.fhk));
        } else {
            this.f130145v.setImageResource(R.raw.radio_off_white);
            this.f130145v.setContentDescription(getResources().getString(R.string.fhm));
        }
    }

    public static void O6(AlbumPreviewUI albumPreviewUI, GalleryItem$MediaItem galleryItem$MediaItem) {
        if (albumPreviewUI.f130144u1 == 3 && albumPreviewUI.D) {
            int iL = (int) w6.l(galleryItem$MediaItem.f130043d);
            if (((i) ((j0) bv4.n0.c(j0.class))).fa(albumPreviewUI.T) < iL) {
                m2.s("MicroMsg.AlbumPreviewUI", "[checkRawImageItem] item:%s file size:%s", galleryItem$MediaItem, Integer.valueOf(iL));
                if (b3.s()) {
                    albumPreviewUI.y7(albumPreviewUI.getString(R.string.fhp, a0.e(((i) ((j0) bv4.n0.c(j0.class))).fa(albumPreviewUI.T))));
                } else {
                    tw4.e1.V(albumPreviewUI, albumPreviewUI.getString(R.string.fjq));
                }
                VideoAlbumErrorReportStruct videoAlbumErrorReportStruct = new VideoAlbumErrorReportStruct();
                videoAlbumErrorReportStruct.p(albumPreviewUI.T);
                videoAlbumErrorReportStruct.f58629e = 3L;
                videoAlbumErrorReportStruct.f58630f = iL;
                videoAlbumErrorReportStruct.k();
            }
        }
    }

    public static void P6(AlbumPreviewUI albumPreviewUI) {
        if (albumPreviewUI.f130129m != null && b3.s() && albumPreviewUI.D && albumPreviewUI.f130144u1 == 3) {
            albumPreviewUI.E7(albumPreviewUI.f130129m.F());
            Iterator it = albumPreviewUI.f130129m.f339701g.iterator();
            while (it.hasNext()) {
                GalleryItem$MediaItem galleryItem$MediaItem = (GalleryItem$MediaItem) it.next();
                if (galleryItem$MediaItem != null) {
                    long jL = w6.l(galleryItem$MediaItem.f130043d);
                    if (galleryItem$MediaItem.getType() == 2) {
                        long j16 = albumPreviewUI.W;
                        if (jL > j16) {
                            albumPreviewUI.y7(albumPreviewUI.getString(R.string.fhq, a0.e(j16)));
                            ((e) ((j) bv4.n0.c(j.class))).da(w6.o(galleryItem$MediaItem.f130043d), w6.l(galleryItem$MediaItem.f130043d), 3, 2, albumPreviewUI.T, albumPreviewUI.f7(galleryItem$MediaItem));
                            return;
                        }
                    }
                    if (galleryItem$MediaItem.getType() == 1) {
                        if (jL > ((i) ((j0) bv4.n0.c(j0.class))).fa(albumPreviewUI.T)) {
                            albumPreviewUI.y7(albumPreviewUI.getString(R.string.fhp, a0.e(((i) ((j0) bv4.n0.c(j0.class))).fa(albumPreviewUI.T))));
                            ((e) ((j) bv4.n0.c(j.class))).aa(w6.o(galleryItem$MediaItem.f130043d), w6.l(galleryItem$MediaItem.f130043d), 4, 1, albumPreviewUI.T);
                            return;
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
    }

    public static void Q6(AlbumPreviewUI albumPreviewUI, int i16, View view, int i17) {
        int i18;
        if (albumPreviewUI.M) {
            m2.s("MicroMsg.AlbumPreviewUI", "click open camera, but camera is opening", null);
            return;
        }
        albumPreviewUI.Q++;
        albumPreviewUI.M = true;
        int i19 = albumPreviewUI.f130146v1;
        if (i19 != 2 && (i18 = albumPreviewUI.f130144u1) != 13) {
            if (i18 == 32) {
                albumPreviewUI.n7();
                return;
            }
            if (i19 == 1 || i19 == 3) {
                if (i18 != 4) {
                    h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
                    AppCompatActivity context = albumPreviewUI.getContext();
                    ((f) jVar).getClass();
                    boolean zA = u.a(context, "android.permission.CAMERA", 16, "", "");
                    Boolean boolValueOf = Boolean.valueOf(zA);
                    boolean z16 = x8.f182599a;
                    m2.j("MicroMsg.AlbumPreviewUI", "summerper checkPermission checkCamera[%b], stack[%s], activity[%s]", boolValueOf, new c4(), albumPreviewUI.getContext());
                    if (zA) {
                        albumPreviewUI.A7();
                        return;
                    }
                    return;
                }
                if (albumPreviewUI.f130129m.F() >= albumPreviewUI.N) {
                    albumPreviewUI.M = false;
                    Resources resources = albumPreviewUI.getResources();
                    int i26 = albumPreviewUI.N;
                    tw4.e1.S(albumPreviewUI, resources.getQuantityString(R.plurals.p, i26, Integer.valueOf(i26)));
                    return;
                }
                p4 p4Var = (p4) bv4.n0.c(p4.class);
                boolean z17 = albumPreviewUI.f130129m.F() <= 0 && 9 == albumPreviewUI.N;
                ((t4) p4Var).getClass();
                SnsMethodCalculate.markStartTimeMs("doCpatureMMSight", "com.tencent.mm.feature.sns.SnsFeatureService");
                SnsTimeLineUI.r7(albumPreviewUI, Boolean.valueOf(z17));
                SnsMethodCalculate.markEndTimeMs("doCpatureMMSight", "com.tencent.mm.feature.sns.SnsFeatureService");
                return;
            }
            return;
        }
        if (albumPreviewUI.getIntent().getBooleanExtra("record_video_force_sys_camera", false)) {
            g7.h(albumPreviewUI.getContext(), albumPreviewUI.getIntent().getStringExtra("video_full_path"), 4372, albumPreviewUI.getIntent().getIntExtra("record_video_time_limit", 0), 0, albumPreviewUI.getIntent().getIntExtra("record_video_quality", 0), false);
            return;
        }
        if (albumPreviewUI.getIntent().getBooleanExtra("record_video_is_sight_capture", false)) {
            if (((SightParams) albumPreviewUI.getIntent().getParcelableExtra("KEY_SIGHT_PARAMS")) == null) {
                m2.e("MicroMsg.AlbumPreviewUI", "takeMMSight, sightParams == null", null);
            }
            if (albumPreviewUI.f130144u1 != 13) {
                g7.i(albumPreviewUI.getContext(), 4375, albumPreviewUI.getIntent(), 3, 1);
                return;
            }
            RecordConfigProvider recordConfigProviderG = RecordConfigProvider.g(4);
            UICustomParam uICustomParam = new UICustomParam((go.a) null);
            Map map = uICustomParam.f61692h;
            Boolean bool = Boolean.TRUE;
            HashMap map2 = (HashMap) map;
            map2.put("plugin_filter", bool);
            map2.put("plugin_poi", bool);
            map2.put("plugin_tip", bool);
            map2.put("plugin_menu", bool);
            recordConfigProviderG.f146463o = uICustomParam;
            if (albumPreviewUI.f130136q1) {
                gi3.i.f247264a.d(albumPreviewUI.getContext(), 4378, R.anim.e0, R.anim.e1, recordConfigProviderG, 0);
                return;
            } else {
                g7.i(albumPreviewUI.getContext(), 4375, albumPreviewUI.getIntent(), 4, 1);
                return;
            }
        }
        if (vn.v1.f384945m.f384865k != 1 || gp.b.g(albumPreviewUI.getContext()) || gp.b.v(albumPreviewUI.getContext()) || gp.b.e(albumPreviewUI.getContext())) {
            m2.e("MicroMsg.AlbumPreviewUI", "Should not be here!?", null);
            return;
        }
        AppCompatActivity context2 = albumPreviewUI.getContext();
        Intent intent = new Intent("android.media.action.VIDEO_CAPTURE");
        intent.putExtra("android.intent.extra.videoQuality", 0);
        if (h.c(8)) {
            intent.putExtra("android.intent.extra.durationLimit", 30);
            intent.putExtra("android.intent.extra.sizeLimit", 10485760);
        }
        try {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(4372);
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.k(context2, arrayList.toArray(), "com/tencent/mm/compatible/video/TakeVideoUtil", "takeVideoFromSys", "(Landroid/app/Activity;I)Z", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
        } catch (ActivityNotFoundException e16) {
            m2.n("MicroMsg.TakeVideoUtil", e16, "", new Object[0]);
        }
    }

    public static void S6(AlbumPreviewUI albumPreviewUI) {
        if (albumPreviewUI.D) {
            Iterator it = albumPreviewUI.f130129m.f339701g.iterator();
            int i16 = 0;
            int i17 = 0;
            while (it.hasNext()) {
                GalleryItem$MediaItem galleryItem$MediaItem = (GalleryItem$MediaItem) it.next();
                if (galleryItem$MediaItem != null && galleryItem$MediaItem.getType() == 1) {
                    long jL = w6.l(galleryItem$MediaItem.f130043d);
                    if (((i) ((j0) bv4.n0.c(j0.class))).fa(albumPreviewUI.T) < jL) {
                        m2.s("MicroMsg.AlbumPreviewUI", "[onClick] item:%s file size:%s", galleryItem$MediaItem, Long.valueOf(jL));
                        i16++;
                        VideoAlbumErrorReportStruct videoAlbumErrorReportStruct = new VideoAlbumErrorReportStruct();
                        videoAlbumErrorReportStruct.p(albumPreviewUI.T);
                        videoAlbumErrorReportStruct.f58629e = 3L;
                        videoAlbumErrorReportStruct.f58630f = jL;
                        videoAlbumErrorReportStruct.k();
                    }
                    i17++;
                }
            }
            if (i16 > 0) {
                if (i17 == i16) {
                    if (!b3.s() || albumPreviewUI.f130144u1 != 3) {
                        tw4.e1.V(albumPreviewUI, albumPreviewUI.getString(R.string.fjq));
                        return;
                    }
                    albumPreviewUI.y7(albumPreviewUI.getString(R.string.fhp, a0.e(((i) ((j0) bv4.n0.c(j0.class))).fa(albumPreviewUI.T))));
                    return;
                }
                if (!b3.s() || albumPreviewUI.f130144u1 != 3) {
                    tw4.e1.V(albumPreviewUI, albumPreviewUI.getString(R.string.fji));
                    return;
                }
                albumPreviewUI.y7(albumPreviewUI.getString(R.string.fhp, a0.e(((i) ((j0) bv4.n0.c(j0.class))).fa(albumPreviewUI.T))));
            }
        }
    }

    public boolean i7() {
        if (this.F1) {
            return n.f223864u && n.f223850d.d();
        }
        dt2.c cVar = dt2.j.f215978b;
        if (cVar != null && cVar.f215962f) {
            return cVar != null && cVar.a();
        }
        return false;
    }

    private void y7(String str) {
        if (a7()) {
            r1 r1Var = new r1(this);
            r1Var.t(str);
            r1Var.n(getString(R.string.fil));
            r1Var.l(new c0$$c());
            r1Var.o();
        }
    }

    public final void B7() {
        ProgressDialog progressDialog = this.f130130n;
        if (progressDialog == null || progressDialog.isShowing()) {
            return;
        }
        this.f130130n.show();
        rt2.p0 p0Var = (rt2.p0) z.f207384a.a(this).a(rt2.p0.class);
        if (p0Var.f349515m == 0) {
            p0Var.f349515m = System.currentTimeMillis();
        }
    }

    public final void C7(int i16) {
        String strI;
        g gVar = (g) z.f207384a.a(this).a(g.class);
        AppCompatActivity context = getContext();
        int i17 = this.f130144u1;
        int i18 = this.N;
        String str = this.Y;
        boolean z16 = this.f130151x1;
        qt2.a aVar = this.f130129m;
        ArrayList arrayList = aVar == null ? null : aVar.f339701g;
        gVar.getClass();
        if (context == null) {
            strI = "";
        } else {
            strI = a0.i(context, i17, i16, i18, str, z16, arrayList, true, false);
            kotlin.jvm.internal.o.f(strI, "getSendOptionMenuText(...)");
        }
        gVar.q0(strI);
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void E7(int r10) {
        /*
            Method dump skipped, instructions count: 236
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI.E7(int):void");
    }

    public final void F7(GalleryItem$MediaItem galleryItem$MediaItem, int i16) {
        int i17;
        j jVar = (j) bv4.n0.c(j.class);
        String strO = w6.o(galleryItem$MediaItem.f130043d);
        long jL = w6.l(galleryItem$MediaItem.f130043d);
        String str = this.T;
        int iF7 = f7(galleryItem$MediaItem);
        ((e) jVar).getClass();
        if (i16 != 201 && i16 != 202) {
            switch (i16) {
                case 101:
                case 102:
                case 103:
                case 104:
                case 105:
                    i17 = 3;
                    break;
                default:
                    i17 = 0;
                    break;
            }
        } else {
            i17 = 2;
        }
        kp4.h.f293502a.a(strO, jL, 3, 2, str, i17, iF7);
    }

    public final boolean U6(GalleryItem$MediaItem galleryItem$MediaItem) {
        int i16;
        int i17;
        float floatExtra = getIntent().getFloatExtra("album_min_ratio_limit", -1.0f);
        float floatExtra2 = getIntent().getFloatExtra("album_max_ratio_limit", -1.0f);
        if (floatExtra < 0.0f && floatExtra2 < 0.0f) {
            return true;
        }
        if (galleryItem$MediaItem instanceof GalleryItem$ImageMediaItem) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            com.tencent.mm.graphics.e.d(galleryItem$MediaItem.f130043d, options);
            i16 = options.outWidth;
            i17 = options.outHeight;
        } else {
            i16 = 0;
            i17 = 0;
        }
        if (i16 == 0 || i17 == 0) {
            return false;
        }
        float f16 = i16 / i17;
        return (floatExtra < 0.0f || f16 >= floatExtra) && (floatExtra2 < 0.0f || f16 <= floatExtra2);
    }

    public boolean V6() {
        return true;
    }

    public boolean W6(GalleryItem$MediaItem galleryItem$MediaItem) {
        if (galleryItem$MediaItem == null) {
            m2.e("MicroMsg.AlbumPreviewUI", "[checkSelectedVideo] item is null!", null);
            return false;
        }
        if (this.f130144u1 != 3 || !this.D) {
            return true;
        }
        int iL = (int) w6.l(galleryItem$MediaItem.f130043d);
        if (((i) ((j0) bv4.n0.c(j0.class))).fa(this.T) >= iL) {
            return true;
        }
        m2.s("MicroMsg.AlbumPreviewUI", "[checkRawImageItem] item:%s file size:%s", galleryItem$MediaItem, Integer.valueOf(iL));
        if (b3.s()) {
            y7(getString(R.string.fhp, a0.e(((i) ((j0) bv4.n0.c(j0.class))).fa(this.T))));
        } else {
            tw4.e1.V(this, getString(R.string.fjq));
        }
        VideoAlbumErrorReportStruct videoAlbumErrorReportStruct = new VideoAlbumErrorReportStruct();
        videoAlbumErrorReportStruct.p(this.T);
        videoAlbumErrorReportStruct.f58629e = 3L;
        videoAlbumErrorReportStruct.f58630f = iL;
        videoAlbumErrorReportStruct.k();
        return false;
    }

    public boolean X6(GalleryItem$MediaItem galleryItem$MediaItem) {
        int iB;
        if (galleryItem$MediaItem == null) {
            m2.e("MicroMsg.AlbumPreviewUI", "[checkSelectedVideo] item is null!", null);
            return false;
        }
        int i16 = this.f130144u1;
        if (i16 == 3 && (iB = st2.b.f358901a.b(i16, galleryItem$MediaItem)) != 0) {
            if (iB == 202) {
                m2.j("MicroMsg.AlbumPreviewUI", "select video duration too long", null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(106L, 50L, 1L, false);
            }
            if (a7()) {
                st2.g.f358908a.a(this, iB, this.f130144u1);
            }
            F7(galleryItem$MediaItem, iB);
            return false;
        }
        z7 z7VarA = z7.a(galleryItem$MediaItem.f130043d);
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
            tw4.e1.V(this, getString(R.string.fjr));
            return false;
        }
        boolean z16 = ((oy1.e) ((e0) bv4.n0.c(e0.class))).sa(d0.clicfg_sns_video_enable_hdr_lut, 1) == 1 && this.f130144u1 == 4 && !i7();
        if (getIntent().getBooleanExtra("key_filter_hdr_video", false) && !z16 && !m.f358918a.b(galleryItem$MediaItem.f130043d)) {
            tw4.e1.V(this, getString(R.string.fjs));
            return false;
        }
        int i17 = this.f130144u1;
        ho.a aVar = ho.a.f263459a;
        if (i17 == 3) {
            int iF7 = f7(galleryItem$MediaItem);
            int iA = aVar.a();
            if (iF7 > iA) {
                m2.j("MicroMsg.AlbumPreviewUI", "select video duration too long", null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(106L, 50L, 1L, false);
                if (b3.s()) {
                    Object[] objArr = new Object[1];
                    String[] strArr = a0.f358895a;
                    objArr[0] = iA > 3600 ? String.format("%d\u5c0f\u65f6", Integer.valueOf((iA / 60) / 60)) : iA > 60 ? String.format("%d\u5206\u949f", Integer.valueOf(iA / 60)) : iA > 0 ? String.format("%d\u79d2", Integer.valueOf(iA)) : "";
                    y7(getString(R.string.fhr, objArr));
                    F7(galleryItem$MediaItem, 202);
                } else {
                    tw4.e1.V(this, getString(R.string.fjv));
                }
                VideoAlbumErrorReportStruct videoAlbumErrorReportStruct = new VideoAlbumErrorReportStruct();
                videoAlbumErrorReportStruct.f58629e = 2L;
                videoAlbumErrorReportStruct.p(this.T);
                videoAlbumErrorReportStruct.f58630f = iF7;
                videoAlbumErrorReportStruct.k();
                return false;
            }
            long jL = w6.l(galleryItem$MediaItem.f130043d);
            if (this.W <= 0) {
                this.W = a0.h();
            }
            if (this.W <= 0) {
                this.W = 26214400L;
            }
            if (jL > this.W && b3.s() && this.D) {
                m2.j("MicroMsg.AlbumPreviewUI", "select video file length to large", null);
                y7(getString(R.string.fhq, a0.e(this.W)));
                VideoAlbumErrorReportStruct videoAlbumErrorReportStruct2 = new VideoAlbumErrorReportStruct();
                videoAlbumErrorReportStruct2.f58629e = 1L;
                videoAlbumErrorReportStruct2.p(this.T);
                videoAlbumErrorReportStruct2.f58630f = jL;
                videoAlbumErrorReportStruct2.k();
                return false;
            }
        } else if (i17 == 4) {
            if (a0.a(galleryItem$MediaItem.f130043d) > aVar.b() / 1000) {
                tw4.e1.V(this, getString(R.string.fjv));
                return false;
            }
        } else if ((i17 == 14 || i17 == 22) && a0.a(galleryItem$MediaItem.f130043d) > 300) {
            tw4.e1.V(this, getString(R.string.fjv));
            return false;
        }
        int intExtra = getIntent().getIntExtra("key_max_video_duration", 0);
        int intExtra2 = getIntent().getIntExtra("key_min_video_duration", 0);
        if (intExtra > 0 || intExtra2 > 0) {
            int iA2 = a0.a(galleryItem$MediaItem.f130043d);
            if (intExtra > 0 && iA2 > intExtra) {
                tw4.e1.V(this, getString(R.string.fjv));
                return false;
            }
            if (intExtra2 > 0 && iA2 < intExtra2) {
                tw4.e1.V(this, getString(R.string.m1o));
                return false;
            }
        }
        return true;
    }

    public final void Y6(int i16, GalleryItem$MediaItem galleryItem$MediaItem) {
        if (!U6(galleryItem$MediaItem)) {
            m2.j("MicroMsg.AlbumPreviewUI", "not support ratio", null);
            String string = galleryItem$MediaItem instanceof GalleryItem$ImageMediaItem ? getResources().getString(R.string.fjp) : null;
            if (string != null) {
                tw4.e1.S(getContext(), string);
                return;
            }
            return;
        }
        Intent intent = new Intent();
        if (galleryItem$MediaItem.getType() == 2) {
            intent.putExtra("is_video", true);
            intent.putExtra("video_full_path", galleryItem$MediaItem.f130043d);
        }
        if (this.f130144u1 == 10) {
            intent.putExtra("CropImage_OutputPath", galleryItem$MediaItem.f130043d);
        }
        intent.setData(Uri.parse(Uri.encode(galleryItem$MediaItem.f130043d)));
        m2.j("MicroMsg.AlbumPreviewUI", "getItem ok", null);
        v7(-1, intent);
        at2.m.f9124a.c(galleryItem$MediaItem.f130043d, this.f130156z1, i16);
        finish();
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Z6() {
        /*
            r12 = this;
            android.content.Intent r0 = r12.getIntent()
            java.lang.String r1 = "liteAppUuid"
            boolean r0 = r0.hasExtra(r1)
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L1e
            android.content.Intent r0 = r12.getIntent()
            java.lang.String r0 = r0.getStringExtra(r1)
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L1e
            r0 = r2
            goto L1f
        L1e:
            r0 = r3
        L1f:
            if (r0 != 0) goto L3a
            rt2.z0 r0 = r12.c7()
            if (r0 != 0) goto L29
            r0 = r3
            goto L35
        L29:
            rt2.o r0 = (rt2.o) r0
            android.content.Intent r0 = r0.getIntent()
            java.lang.String r1 = "is_only_show_media_with_location"
            boolean r0 = r0.getBooleanExtra(r1, r3)
        L35:
            if (r0 == 0) goto L38
            goto L3a
        L38:
            r0 = r3
            goto L3b
        L3a:
            r0 = r2
        L3b:
            d05.z r1 = d05.z.f207384a
            d05.v r1 = r1.a(r12)
            java.lang.Class<rt2.q> r4 = rt2.q.class
            androidx.lifecycle.c1 r1 = r1.a(r4)
            rt2.q r1 = (rt2.q) r1
            r4 = 0
            if (r0 == 0) goto L53
            java.lang.String r0 = "android.permission.ACCESS_MEDIA_LOCATION"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            goto L54
        L53:
            r0 = r4
        L54:
            boolean r5 = r1.O3()
            if (r5 == 0) goto L5b
            goto Lc9
        L5b:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.lang.String r5 = "android.permission.WRITE_EXTERNAL_STORAGE"
            r2.add(r5)
            if (r0 == 0) goto L6a
            ph5.h0.v(r2, r0)
        L6a:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r5 = "request permissions: "
            r0.<init>(r5)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r5 = r1.f349516f
            com.tencent.mm.sdk.platformtools.m2.j(r5, r0, r4)
            java.lang.Class<h70.j> r0 = h70.j.class
            bv4.m r0 = bv4.n0.c(r0)
            h70.j r0 = (h70.j) r0
            androidx.appcompat.app.AppCompatActivity r7 = r1.getActivity()
            java.lang.String[] r3 = new java.lang.String[r3]
            java.lang.Object[] r2 = r2.toArray(r3)
            r8 = r2
            java.lang.String[] r8 = (java.lang.String[]) r8
            r9 = 145(0x91, float:2.03E-43)
            r2 = 2131773094(0x7f1046a6, float:1.9177566E38)
            java.lang.String r10 = r1.getString(r2)
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 33
            if (r2 >= r3) goto La9
            r2 = 2131768868(0x7f103624, float:1.9168995E38)
            java.lang.String r1 = r1.getString(r2)
            goto Lb0
        La9:
            r2 = 2131768869(0x7f103625, float:1.9168997E38)
            java.lang.String r1 = r1.getString(r2)
        Lb0:
            r11 = r1
            r6 = r0
            g70.f r6 = (g70.f) r6
            boolean r2 = r6.ga(r7, r8, r9, r10, r11)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "checkMediaStorageOnCreate: "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r5, r0, r4)
        Lc9:
            r12.A1 = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI.Z6():void");
    }

    public final boolean a7() {
        qt2.a aVar = this.f130129m;
        if (aVar == null || !aVar.A) {
            return false;
        }
        long j16 = this.R1;
        boolean z16 = x8.f182599a;
        if (System.currentTimeMillis() - j16 <= 1000) {
            this.R1 = System.currentTimeMillis();
            return false;
        }
        this.R1 = System.currentTimeMillis();
        qt2.a aVar2 = this.f130129m;
        if (aVar2 == null || !aVar2.A) {
            return true;
        }
        x3.i(new qt2.b(aVar2), 200L);
        return true;
    }

    public final void b7(List list) {
        System.currentTimeMillis();
        list.size();
        LinkedList linkedList = new LinkedList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            GalleryItem$MediaItem galleryItem$MediaItem = (GalleryItem$MediaItem) it.next();
            if (!w6.k(galleryItem$MediaItem.f130043d)) {
                m2.s("MicroMsg.AlbumPreviewUI", "filter non exist media: %s.", galleryItem$MediaItem.f130043d);
                linkedList.add(galleryItem$MediaItem);
            }
        }
        Iterator it5 = linkedList.iterator();
        while (it5.hasNext()) {
            list.remove((GalleryItem$MediaItem) it5.next());
        }
        System.currentTimeMillis();
    }

    public final z0 c7() {
        return (z0) z.f207384a.a(this).d(z0.class);
    }

    public TextView d7() {
        return (TextView) findViewById(R.id.kaq);
    }

    public void e7(List list, List list2, int[] iArr) {
        int i16;
        Iterator it = this.f130129m.f339701g.iterator();
        int i17 = 0;
        while (it.hasNext()) {
            GalleryItem$MediaItem galleryItem$MediaItem = (GalleryItem$MediaItem) it.next();
            f0 f0Var = f0.f255782a;
            Uri uriC = f0Var.c(galleryItem$MediaItem);
            String strB = f0Var.b(galleryItem$MediaItem);
            if (galleryItem$MediaItem.getType() == 1) {
                if (!galleryItem$MediaItem.f130051o.equals("edit") || x8.K0(galleryItem$MediaItem.f130045f)) {
                    if (list != null) {
                        list.add(c0.f290904a.d(this.f130124f.getContext(), null, galleryItem$MediaItem.f130043d, strB, uriC));
                    }
                } else if (list != null) {
                    list.add(galleryItem$MediaItem.f130045f);
                }
                i16 = i17 + 1;
                iArr[i17] = 1;
            } else if (galleryItem$MediaItem.getType() == 2) {
                if (list2 != null) {
                    list2.add(c0.f290904a.h(this.f130124f.getContext(), null, galleryItem$MediaItem.f130043d, strB, uriC));
                }
                i16 = i17 + 1;
                iArr[i17] = 2;
            }
            i17 = i16;
        }
    }

    public final int f7(GalleryItem$MediaItem galleryItem$MediaItem) {
        return galleryItem$MediaItem instanceof GalleryItem$VideoMediaItem ? x8.W1(((GalleryItem$VideoMediaItem) galleryItem$MediaItem).f130059w) : a0.a(galleryItem$MediaItem.f130043d);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        m2.n("MicroMsg.AlbumPreviewUI", new Exception(), "finish", new Object[0]);
        if (!x8.K0(this.f130123J)) {
            at2.b.f9109a.a(this.f130123J);
        }
        getIntent().putExtra("MMActivity.OverrideExitAnimation", R.anim.dd);
        getIntent().putExtra(MMFragment.FLAG_OVERRIDE_ENTER_ANIMATION, R.anim.p);
        super.finish();
        overridePendingTransition(R.anim.p, R.anim.dd);
        lp1.g.f299044a.j("SnsPublishProcess", "selectionPageStaytime_", Long.valueOf(getActivityBrowseTimeMs()), jp1.u.f281697e);
    }

    public boolean g7() {
        ((f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
        boolean zD = u.d(this, "android.permission.WRITE_EXTERNAL_STORAGE", true);
        this.A1 = zD;
        return zD;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity
    public int getCustomBounceId() {
        return R.id.jdw;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cid;
    }

    public void h7() {
        View viewFindViewById = findViewById(R.id.kcc);
        if (viewFindViewById == null || this.f130124f == null) {
            m2.j("MicroMsg.AlbumPreviewUI", "[hideNoPermissionView] view found null, return", null);
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/gallery/ui/AlbumPreviewUI", "hideNoPermissionView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/gallery/ui/AlbumPreviewUI", "hideNoPermissionView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        RecyclerView recyclerView = this.f130124f;
        if (recyclerView != null) {
            recyclerView.setVisibility(0);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws IllegalAccessException, Resources.NotFoundException, InstantiationException {
        int i16;
        int i17;
        int i18;
        String str;
        Class cls;
        TextView textView;
        ky5 ky5Var;
        int i19;
        View viewFindViewById;
        int i26;
        String str2;
        Class cls2;
        z zVar = z.f207384a;
        g gVar = (g) zVar.a(this).a(g.class);
        ViewStub viewStub = (ViewStub) findViewById(R.id.po);
        gVar.getClass();
        viewStub.setLayoutResource(R.layout.bdi);
        viewStub.inflate();
        ((q) zVar.a(this).a(q.class)).L3();
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            Iterator<String> it = extras.keySet().iterator();
            while (it.hasNext()) {
                extras.get(it.next());
            }
        } else {
            m2.e("MicroMsg.AlbumPreviewUI", "initView, oops! no extras data!", null);
        }
        this.Y = getIntent().getStringExtra("album_business_tag");
        this.Z = getIntent().getIntExtra("album_video_max_duration", 10);
        this.f130133p0 = getIntent().getIntExtra("album_video_min_duration", 0);
        this.S = getIntent().getStringExtra("GalleryUI_FromUser");
        this.T = getIntent().getStringExtra("GalleryUI_ToUser");
        this.N = getIntent().getIntExtra("max_select_count", 9);
        this.C = this.f130144u1 == 4;
        this.f130155z = getIntent().getStringExtra("folder_path");
        this.A = getIntent().getStringExtra("folder_name");
        this.I = getIntent().getBooleanExtra("is_from_emoji_ALBUM", false);
        if (x8.K0(this.f130155z)) {
            m2.s("MicroMsg.AlbumPreviewUI", "folder path invalid, assign folderName: %s.", this.A);
            this.f130155z = this.A;
        }
        this.D = getIntent().getBooleanExtra("key_send_raw_image", false) || getIntent().getBooleanExtra("send_raw_img", false);
        this.E = getIntent().getBooleanExtra("key_force_hide_edit_image_button", false);
        this.F = getIntent().getBooleanExtra("key_force_hide_edit_image_button_after_album_take_image", false);
        this.G = getIntent().getBooleanExtra("key_force_show_raw_image_button", false);
        this.H = getIntent().getBooleanExtra("key_is_raw_image_button_disable", false);
        this.L = getIntent().getBooleanExtra("key_can_select_video_and_pic", false);
        this.f130139s = (RelativeLayout) findViewById(R.id.kmg);
        TextView textView2 = (TextView) findViewById(R.id.km9);
        this.f130141t = textView2;
        textView2.setTextSize(0, is4.a.f(this, R.dimen.ia));
        TextView textView3 = (TextView) findViewById(R.id.km8);
        this.f130143u = textView3;
        textView3.setTextSize(0, is4.a.f(this, R.dimen.c9));
        WeImageView weImageView = (WeImageView) findViewById(R.id.km5);
        this.f130145v = weImageView;
        weImageView.setEnableColorFilter(false);
        this.f130141t.setOnClickListener(new f1(this));
        if (this.f130144u1 == 3 || this.G) {
            this.f130139s.setVisibility(0);
        } else {
            this.f130139s.setVisibility(8);
        }
        if (this.D) {
            D7(true);
        } else {
            D7(false);
        }
        if (this.H) {
            this.f130145v.setImageResource(R.raw.radio_default_on);
        }
        this.f130145v.setEnabled(!this.H);
        this.f130141t.setEnabled(!this.H);
        this.f130145v.setOnClickListener(new g1(this));
        this.f130124f = (RecyclerView) findViewById(R.id.jdw);
        View viewFindViewById2 = findViewById(R.id.jdx);
        this.f130131o = (TextView) findViewById(R.id.rq);
        this.f130132p = (TextView) findViewById(R.id.rr);
        this.f130135q = (TextView) findViewById(R.id.qt);
        TextView textView4 = (TextView) findViewById(R.id.je8);
        this.f130125g = textView4;
        textView4.setTextSize(0, is4.a.f(this, R.dimen.ia));
        this.f130149x = (ImageButton) findViewById(R.id.q0);
        this.f130152y = (TextView) findViewById(R.id.q1);
        this.f130147w = (LinearLayout) findViewById(R.id.qz);
        this.f130147w.setOnClickListener(new h1(this));
        this.f130152y.setOnClickListener(new i1(this));
        this.f130149x.setOnClickListener(new j1(this));
        int i27 = this.f130144u1;
        if (i27 == 0 || i27 == 5 || i27 == 10 || i27 == 24 || i27 == 27) {
            i16 = R.id.qt;
            i17 = 8;
            i18 = 3;
            View viewFindViewById3 = findViewById(R.id.pn);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById3, arrayList.toArray(), "com/tencent/mm/plugin/gallery/ui/AlbumPreviewUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/gallery/ui/AlbumPreviewUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewFindViewById2.getLayoutParams();
            layoutParams.bottomMargin = 0;
            viewFindViewById2.setLayoutParams(layoutParams);
            if (getBounceView() != null) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) getBounceView().getView().getLayoutParams();
                layoutParams2.bottomMargin = 0;
                getBounceView().getView().setLayoutParams(layoutParams2);
            }
            z zVar2 = z.f207384a;
            q qVar = (q) zVar2.a(this).a(q.class);
            qVar.f349518h = 0;
            View view = qVar.f349517g;
            if (view != null) {
                ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
                marginLayoutParams.bottomMargin = 0;
                view.setLayoutParams(marginLayoutParams);
            }
            AppCompatActivity context = getContext();
            str = EnvConsts.ACTIVITY_MANAGER_SRVNAME;
            kotlin.jvm.internal.o.g(context, str);
            v vVarA = zVar2.a(context);
            cls = y0.class;
            y0 y0Var = (y0) vVarA.e(cls);
            if (y0Var != null) {
                y0Var.f349549n = 0;
            }
        } else {
            if (this.f130148w1) {
                this.f130125g.setVisibility(8);
            } else {
                this.f130125g.setVisibility(0);
            }
            this.f130125g.setOnClickListener(new c1(this));
            int i28 = this.f130146v1;
            if ((i28 == 1 || i28 == 2 || i28 == 3) && this.N >= 1) {
                boolean zK0 = x8.K0(this.B);
                di5.a aVar = this.M1;
                if (zK0) {
                    int i29 = this.f130144u1;
                    int i36 = this.N;
                    String str3 = this.Y;
                    boolean z16 = this.f130151x1;
                    qt2.a aVar2 = this.f130129m;
                    ArrayList arrayList2 = aVar2 == null ? null : aVar2.f339701g;
                    i26 = R.id.qt;
                    i17 = 8;
                    i18 = 3;
                    str2 = EnvConsts.ACTIVITY_MANAGER_SRVNAME;
                    cls2 = y0.class;
                    String strI = a0.i(this, i29, 0, i36, str3, z16, arrayList2, true, false);
                    kotlin.jvm.internal.o.f(strI, "getSendOptionMenuText(...)");
                    int i37 = this.f130144u1;
                    if (i37 != 15) {
                        xa xaVar = xa.ORANGE;
                        if (i37 == 25) {
                            gVar.n(strI, aVar, xaVar);
                        } else if (i37 == 28) {
                            gVar.n(strI, aVar, xa.FINDER_LIVE);
                        } else if (i37 != 37) {
                            gVar.n(strI, aVar, xa.DARK_GREEN_MODE);
                        } else {
                            gVar.n(strI, aVar, xaVar);
                        }
                    } else {
                        gVar.n(strI, aVar, xa.YELLOW);
                    }
                    i16 = i26;
                    cls = cls2;
                    str = str2;
                } else {
                    gVar.n(this.B, aVar, xa.NORMAL);
                    i26 = R.id.qt;
                    i17 = 8;
                    i18 = 3;
                    str2 = EnvConsts.ACTIVITY_MANAGER_SRVNAME;
                    cls2 = y0.class;
                    i16 = i26;
                    cls = cls2;
                    str = str2;
                }
            } else {
                i26 = R.id.qt;
                i17 = 8;
                i18 = 3;
                str2 = EnvConsts.ACTIVITY_MANAGER_SRVNAME;
                cls2 = y0.class;
                i16 = i26;
                cls = cls2;
                str = str2;
            }
        }
        ImageFolderMgrView imageFolderMgrView = (ImageFolderMgrView) findViewById(R.id.h9a);
        this.f130137r = imageFolderMgrView;
        imageFolderMgrView.setupEnableCheckMediaCount(Boolean.valueOf(!this.E1));
        this.f130137r.setListener(new qt2.d0(this));
        this.f130137r.setOnFolderStateChanged(new qt2.e0(this));
        this.B = getIntent().getStringExtra("send_btn_string");
        String stringExtra = gVar.getActivity().getIntent().getStringExtra("album_footer_info_str");
        if (stringExtra == null) {
            stringExtra = "";
        }
        boolean booleanExtra = gVar.getActivity().getIntent().getBooleanExtra("is_hide_album_footer", false);
        m2.j(gVar.f349436f, "checkBottomLayoutByIntentData: " + gVar.f349437g, null);
        if (gVar.f349437g && (booleanExtra || !TextUtils.isEmpty(stringExtra))) {
            View viewFindViewById4 = gVar.findViewById(R.id.je8);
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = c.f279565a;
            arrayList3.add(Integer.valueOf(i17));
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById4, arrayList3.toArray(), "com/tencent/mm/plugin/gallery/ui/uic/AlbumConfirmButtonUIC", "checkBottomLayoutByIntentData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById4.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/gallery/ui/uic/AlbumConfirmButtonUIC", "checkBottomLayoutByIntentData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (!TextUtils.isEmpty(stringExtra) && (viewFindViewById = gVar.findViewById(R.id.pq)) != null) {
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(0);
                Collections.reverse(arrayList4);
                ie0.a.d(viewFindViewById, arrayList4.toArray(), "com/tencent/mm/plugin/gallery/ui/uic/AlbumConfirmButtonUIC", "checkBottomLayoutByIntentData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/gallery/ui/uic/AlbumConfirmButtonUIC", "checkBottomLayoutByIntentData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ViewGroup.LayoutParams layoutParams4 = viewFindViewById.getLayoutParams();
                layoutParams4.width = -2;
                viewFindViewById.setLayoutParams(layoutParams4);
                ((TextView) viewFindViewById.findViewById(R.id.pp)).setText(stringExtra);
            }
        }
        gVar.q3(false);
        m0 m0Var = new m0(this, getContext(), 4, containUIC(rt2.h.class) ? qg.a(this).f196355b / 2 : 0);
        m0Var.B = new qt2.n0(this);
        this.f130124f.setLayoutManager(m0Var);
        AppCompatActivity context2 = getContext();
        Resources resources = context2.getResources();
        ArrayList arrayList5 = new ArrayList();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.a1z);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.a1z);
        Object obj = u3.j.f369215a;
        int iA = u3.f.a(context2, R.color.rn);
        ArrayList arrayList6 = new ArrayList(Arrays.asList(2, Integer.valueOf(i18)));
        arrayList5.clear();
        arrayList5.addAll(arrayList6);
        AppCompatActivity context3 = getContext();
        kotlin.jvm.internal.o.g(context3, str);
        z zVar3 = z.f207384a;
        y0 y0Var2 = (y0) zVar3.a(context3).e(cls);
        int i38 = y0Var2 != null ? y0Var2.f349548m : 0;
        AppCompatActivity context4 = getContext();
        kotlin.jvm.internal.o.g(context4, str);
        y0 y0Var3 = (y0) zVar3.a(context4).e(cls);
        this.f130124f.N(new e2(dimensionPixelSize, dimensionPixelSize2, iA, false, arrayList5, i38, y0Var3 != null ? y0Var3.f349549n : 0, null));
        this.f130124f.f(new qt2.h0(this, m0Var));
        qt2.a aVar3 = new qt2.a(this.D1, getContext(), new i0(this));
        this.f130129m = aVar3;
        aVar3.f339708q = this.T;
        aVar3.I = this.U1;
        if (this.I) {
            fullScreenNoTitleBar(true, 0L);
            AppCompatActivity context5 = getContext();
            kotlin.jvm.internal.o.g(context5, str);
            y0 y0Var4 = (y0) zVar3.a(context5).e(cls);
            if (y0Var4 != null) {
                y0Var4.f349548m = 0;
            }
        }
        AppCompatActivity context6 = getContext();
        kotlin.jvm.internal.o.g(context6, str);
        y0 y0Var5 = (y0) zVar3.a(context6).e(cls);
        if (y0Var5 != null) {
            qt2.a aVar4 = this.f130129m;
            int i39 = y0Var5.f349548m;
            for (int i46 = 0; i46 < i39; i46++) {
                if (aVar4 != null) {
                    aVar4.w(new qt2.u(2));
                }
            }
            int i47 = y0Var5.f349549n;
            int i48 = 0;
            while (i48 < i47) {
                if (aVar4 != null) {
                    i19 = i18;
                    t tVar = new t(i19);
                    LinkedList linkedList = aVar4.f339710s;
                    linkedList.remove(tVar);
                    linkedList.add(tVar);
                } else {
                    i19 = i18;
                }
                i48++;
                i18 = i19;
            }
            if (y0Var5.f349548m > 0) {
                int iA2 = y0Var5.f349548m * (nk.a(y0Var5.getContext()) + nk.h(y0Var5.getContext()));
                View viewFindViewById5 = y0Var5.findViewById(R.id.h9a);
                viewFindViewById5.setPadding(viewFindViewById5.getPaddingLeft(), iA2, viewFindViewById5.getPaddingRight(), viewFindViewById5.getPaddingBottom());
                View viewFindViewById6 = y0Var5.findViewById(R.id.rr);
                ViewGroup.LayoutParams layoutParams5 = viewFindViewById6.getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams5, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) layoutParams5;
                layoutParams6.setMargins(layoutParams6.leftMargin, iA2, layoutParams6.rightMargin, layoutParams6.bottomMargin);
                viewFindViewById6.setLayoutParams(layoutParams6);
                View viewFindViewById7 = y0Var5.findViewById(i16);
                ViewGroup.LayoutParams layoutParams7 = viewFindViewById7.getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams7, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) layoutParams7;
                layoutParams8.setMargins(layoutParams8.leftMargin, iA2, layoutParams8.rightMargin, layoutParams8.bottomMargin);
                viewFindViewById7.setLayoutParams(layoutParams8);
                y0Var5.findViewById(R.id.pn).setClickable(true);
                AppCompatActivity activity = y0Var5.getActivity();
                kotlin.jvm.internal.o.g(activity, str);
                z zVar4 = z.f207384a;
                s0 s0Var = (s0) zVar4.a(activity).a(s0.class);
                s0Var.getClass();
                m2.j(s0Var.f349523f, "setTimeHeaderTextViewHeight: " + iA2, null);
                Object value = ((oh5.n) s0Var.f349526i).getValue();
                kotlin.jvm.internal.o.f(value, "getValue(...)");
                ((TextView) value).setHeight(iA2);
                AppCompatActivity activity2 = y0Var5.getActivity();
                kotlin.jvm.internal.o.g(activity2, str);
                rt2.h0 h0Var = (rt2.h0) zVar4.a(activity2).a(rt2.h0.class);
                ViewGroup.LayoutParams layoutParams9 = h0Var.P3().getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams9, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams10 = (FrameLayout.LayoutParams) layoutParams9;
                layoutParams10.topMargin = iA2;
                h0Var.P3().setLayoutParams(layoutParams10);
            }
            if (y0Var5.f349549n > 0) {
                String str4 = y0Var5.f349544f;
                m2.j(str4, "cancelGalleryMarginBottom: ", null);
                RecyclerView recyclerViewI3 = y0Var5.I3();
                ViewGroup.LayoutParams layoutParams11 = recyclerViewI3.getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams11, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams12 = (FrameLayout.LayoutParams) layoutParams11;
                layoutParams12.setMargins(layoutParams12.leftMargin, layoutParams12.topMargin, layoutParams12.rightMargin, 0);
                recyclerViewI3.setLayoutParams(layoutParams12);
                recyclerViewI3.setPadding(recyclerViewI3.getPaddingLeft(), 0, recyclerViewI3.getPaddingRight(), 0);
                m2.j(str4, "cancelBounceViewMarginBottom: ", null);
                AppCompatActivity activity3 = y0Var5.getActivity();
                MMActivity mMActivity = activity3 instanceof MMActivity ? (MMActivity) activity3 : null;
                if (mMActivity != null && mMActivity.getBounceView() != null) {
                    p55.j bounceView = mMActivity.getBounceView();
                    kotlin.jvm.internal.o.d(bounceView);
                    ViewGroup.LayoutParams layoutParams13 = bounceView.getView().getLayoutParams();
                    kotlin.jvm.internal.o.e(layoutParams13, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                    FrameLayout.LayoutParams layoutParams14 = (FrameLayout.LayoutParams) layoutParams13;
                    layoutParams14.bottomMargin = 0;
                    p55.j bounceView2 = mMActivity.getBounceView();
                    kotlin.jvm.internal.o.d(bounceView2);
                    bounceView2.getView().setLayoutParams(layoutParams14);
                }
            }
        }
        if (!x8.K0(this.Y)) {
            String str5 = this.Y;
            qt2.a aVar5 = this.f130129m;
            aVar5.f339705n = str5;
            aVar5.f339706o = this.Z;
            if (str5.equals("album_business_bubble_media_by_coordinate")) {
                this.f130129m.f339711t = false;
                ft2.f fVar = (ft2.f) ft2.p0.j().f233542e;
                fVar.f233399f = true;
                fVar.f233397d = 1000;
                this.f130150x0 = getIntent().getStringExtra("album_business_bubble_media_by_coordinate_posname");
                double doubleExtra = getIntent().getDoubleExtra("album_business_bubble_media_by_coordinate_distance", -1.0d);
                this.f130134p1 = getIntent().getDoubleExtra("album_business_bubble_media_by_coordinate_longitude", 181.0d);
                this.f130128l1 = getIntent().getDoubleExtra("album_business_bubble_media_by_coordinate_latitude", 91.0d);
                if (doubleExtra >= 0.0d && ru0.b.b(this.f130134p1) && ru0.b.a(this.f130128l1)) {
                    this.f130153y0 = new qt2.j0(this, doubleExtra);
                    w1 w1VarJ = ft2.p0.j();
                    k1 k1Var = this.f130153y0;
                    if (k1Var != null) {
                        w1VarJ.f233541d.add(k1Var);
                    } else {
                        w1VarJ.getClass();
                    }
                }
            }
        }
        if (this.L) {
            this.f130129m.f339711t = true;
        }
        this.f130129m.f339712u = getIntent().getBooleanExtra("key_sns_publish_template", false);
        this.O1 = new qt2.o(0);
        if (getIntent().getBooleanExtra("show_header_view", true)) {
            this.f130129m.w(this.O1);
        }
        if (((q) z.f207384a.a(this).a(q.class)).M3(this.f130146v1)) {
            w wVar = new w(4);
            Iterator it5 = this.f130129m.f339709r.iterator();
            while (it5.hasNext()) {
                if (((r) it5.next()).f339993a == 4) {
                    it5.remove();
                }
            }
            this.f130129m.w(wVar);
            m2.j("MicroMsg.AlbumPreviewUI", "initView: add selectSystemMediaHeader", null);
        }
        qt2.a aVar6 = this.f130129m;
        aVar6.f339704m = this.f130146v1;
        aVar6.f339698d = this.N;
        m2.j("MicroMsg.AlbumPreviewUI", "limit count = " + this.N, null);
        this.f130124f.setAdapter(this.f130129m);
        if (this.f130138r1) {
            setActionbarColor(getResources().getColor(R.color.rn));
            setMMTitle(getIntent().getStringExtra("title_from_smart_gallery"));
        } else {
            setActionbarColor(getResources().getColor(R.color.rn));
            initActionBarOperationArea();
            int i49 = this.f130146v1;
            if (i49 == 3) {
                initActionBarOperationAreaTxt(getString(R.string.fia));
            } else if (i49 == 1) {
                initActionBarOperationAreaTxt(getString(R.string.fi_));
            } else {
                initActionBarOperationAreaTxt(getString(R.string.fib));
            }
        }
        setNavigationbarColor(getResources().getColor(R.color.rn));
        setActionBarOperationAreaClickListener(new v0(this));
        this.f130137r.setFolderAlbumDialogDismiss(new w0(this));
        setBackBtn(new k0(this), this.f130138r1 ? R.drawable.b5 : R.raw.actionbar_icon_close_black);
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.m7g);
        if (viewGroup instanceof DrawedCallBackFrameLayout) {
            ((DrawedCallBackFrameLayout) viewGroup).setListener(new l0(this));
        }
        v1 v1Var = new v1(null);
        this.J1 = v1Var;
        v1Var.f340057d = new WeakReference(this.f130129m);
        this.J1.f340058e = new WeakReference(this.f130130n);
        this.J1.f340059f = new WeakReference(this.f130137r);
        v1 v1Var2 = this.J1;
        v1Var2.f340060g = this.f130154y1;
        v1Var2.f340062i = this.f130146v1;
        TextView textView5 = (TextView) findViewById(R.id.ou);
        if (com.tencent.mm.ui.f.a()) {
            com.tencent.mm.ui.f.b(textView5, R.dimen.r);
        } else if (textView5 != null && is4.a.D(getContext())) {
            textView5.setTextSize(0, is4.a.f(getContext(), R.dimen.r) * is4.a.m(getContext()));
        }
        if (this.C) {
            if (this.F1) {
                n nVar = n.f223850d;
                n.f223864u = getIntent().getBooleanExtra("key_sns_publish_template", false);
                n.f223867x = new WeakReference(this);
                byte[] byteArrayExtra = getIntent().getByteArrayExtra("album_template_info");
                if (byteArrayExtra != null) {
                    ky5Var = new ky5();
                    try {
                        ky5Var.parseFrom(byteArrayExtra);
                    } catch (Exception e16) {
                        m2.m("safeParser", "", e16);
                    }
                } else {
                    ky5Var = null;
                }
                n.f223854h = ky5Var;
                n.f223850d.a(this.I1);
                this.f130129m.f339714w = this.F1;
                AppCompatActivity context7 = getContext();
                kotlin.jvm.internal.o.g(context7, str);
                y0 y0Var6 = (y0) z.f207384a.a(context7).a(cls);
                et2.j jVar = new et2.j();
                y0Var6.getClass();
                ((ArrayList) y0Var6.f349546h).add(jVar);
            } else {
                dt2.j jVar2 = dt2.j.f215977a;
                lp1.f fVar2 = lp1.g.f299044a;
                String strD = kotlin.jvm.internal.i0.a(SnsTemplateReportStruct.class).d();
                kotlin.jvm.internal.o.d(strD);
                fVar2.h("SnsTemplate", strD);
                dt2.j.f215986j = false;
                m2.j("MicroMsg.MJTemplateHandle", "[" + jVar2.hashCode() + " init ui]", null);
                jVar2.a(this);
            }
        }
        int i56 = this.f130144u1;
        if ((i56 == 46 || i56 == 11) && (textView = this.f130125g) != null) {
            textView.setVisibility(i17);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public boolean isActionbarCenterLayoutMode() {
        return false;
    }

    public final Boolean j7(GalleryItem$AlbumItem galleryItem$AlbumItem) {
        z0 z0VarC7;
        String str;
        if (!this.E1 || (z0VarC7 = c7()) == null) {
            String str2 = this.A;
            boolean z16 = x8.f182599a;
            return Boolean.valueOf((str2 != null ? str2 : "").equals(galleryItem$AlbumItem.f130028d));
        }
        ht2.b bVar = ((rt2.o) z0VarC7).f349502p;
        if (bVar == null || (str = bVar.f264805c) == null) {
            str = "";
        }
        String str3 = this.A;
        boolean z17 = x8.f182599a;
        return Boolean.valueOf((str3 != null ? str3 : "").equals(galleryItem$AlbumItem.f130028d) && str.equals(galleryItem$AlbumItem.f130031g));
    }

    public void k7(int i16, boolean z16) {
        GalleryItem$MediaItem galleryItem$MediaItem = (GalleryItem$MediaItem) this.f130129m.f339700f.get(i16);
        int i17 = this.f130146v1;
        if (i17 == 1 || i17 == 3) {
            if (!x8.K0(this.S) && !"medianote".equals(this.T)) {
                if (SystemClock.elapsedRealtime() - this.U < 1000) {
                    m2.s("MicroMsg.AlbumPreviewUI", "sendImg btn event frequency limit", null);
                    return;
                } else {
                    m2.j("MicroMsg.AlbumPreviewUI", "notifyMM switch to SendImgProxyUI", null);
                    if (galleryItem$MediaItem.getType() != 2) {
                        try {
                            a0.k(galleryItem$MediaItem.f130047h, galleryItem$MediaItem.f130043d, this.T, this.C || !this.D, 0, z16, galleryItem$MediaItem);
                        } catch (Exception unused) {
                        }
                    }
                }
            }
            a0.p(this, galleryItem$MediaItem.f130047h, galleryItem$MediaItem.f130043d, this.T, this.C || !this.D, 0, z16);
        }
    }

    public void l7(List list, GalleryItem$MediaItem galleryItem$MediaItem, int i16, int i17, boolean z16) {
        at2.m.f9124a.c(galleryItem$MediaItem.f130043d, this.f130156z1, i16);
        E7(list.size());
        k7(i16, z16);
    }

    public void m7() {
    }

    public void n7() {
    }

    public final void o7(int i16, boolean z16) throws ClassNotFoundException {
        if (z16) {
            ft2.p0.o(this.f130129m.f339700f);
        } else {
            ft2.p0.o(this.f130129m.f339701g);
        }
        Intent intent = new Intent(this, (Class<?>) ImagePreviewUI.class);
        intent.putExtra("key_edit_video_max_time_length", getIntent().getIntExtra("key_edit_video_max_time_length", 10));
        intent.putExtra("query_source_type", this.f130144u1);
        intent.putStringArrayListExtra("preview_image_list", this.f130129m.G());
        intent.putExtra("key_filter_hdr_video", getIntent().getBooleanExtra("key_filter_hdr_video", false));
        intent.putParcelableArrayListExtra("preview_media_item_list", this.f130129m.f339701g);
        intent.putExtra("preview_all", z16);
        intent.putExtra("key_from_sns_post_album_multi_tab", this instanceof MediaTabAlbumUI);
        if (i16 > 0) {
            int iX = i16 - this.f130129m.x();
            intent.putExtra("preview_position", iX);
            k7(iX, true);
        }
        intent.putExtra("send_raw_img", this.D);
        intent.putExtra("isSelectAlbum", this.f130151x1);
        if (!i7()) {
            intent.putExtra("key_force_hide_edit_image_button", this.E);
        } else if (this.C1) {
            intent.putExtra("key_force_hide_edit_image_button", false);
            intent.putExtra("key_force_hide_edit_video_button", false);
        } else {
            intent.putExtra("key_force_hide_edit_image_button", true);
            intent.putExtra("key_force_hide_edit_video_button", true);
        }
        intent.putExtra("key_force_show_raw_image_button", this.G);
        intent.putExtra("key_is_raw_image_button_disable", this.H);
        intent.putExtra("max_select_count", this.N);
        intent.putExtra("GalleryUI_FromUser", this.S);
        intent.putExtra("GalleryUI_ToUser", this.T);
        intent.putExtra("album_business_tag", this.Y);
        intent.putExtra("album_video_max_duration", this.Z);
        intent.putExtra("album_video_min_duration", this.f130133p0);
        intent.putExtra("select_type_tag", this.f130156z1);
        b bVar = this.K;
        if (bVar != null) {
            d.b(intent, "key_quote_extcommon", bVar, new m45.h());
        }
        startActivityForResult(intent, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:758:0x088d  */
    /* JADX WARN: Removed duplicated region for block: B:760:0x0890  */
    /* JADX WARN: Removed duplicated region for block: B:763:0x08ac  */
    /* JADX WARN: Removed duplicated region for block: B:780:0x092f  */
    /* JADX WARN: Removed duplicated region for block: B:783:0x0933  */
    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onActivityResult(int r27, int r28, android.content.Intent r29) throws android.content.res.Resources.NotFoundException, java.lang.ClassNotFoundException {
        /*
            Method dump skipped, instructions count: 2465
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI.onActivityResult(int, int, android.content.Intent):void");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        m7();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void onBusinessPermissionDenied(String str) {
        if (h0.CAMERA.f439632d == str) {
            this.M = false;
        } else if (h0.STORAGE.f439632d == str) {
            w7(Boolean.FALSE);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void onBusinessPermissionGranted(String str) throws Throwable {
        if (h0.CAMERA.f439632d == str) {
            A7();
        } else if (h0.STORAGE.f439632d == str) {
            r7();
            h7();
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        super.onCreate(bundle);
        m2.j("MicroMsg.AlbumPreviewUI", "onCreate, %s.", this);
        String stringExtra = getIntent().getStringExtra("album_business_by_real_scene");
        if (stringExtra != null) {
            m2.j("MicroMsg.AlbumPreviewUI", "business scene:%s", stringExtra);
            g0 g0VarDa = ((yt4.e1) ((n0) bv4.n0.c(n0.class))).da(stringExtra);
            this.B1 = g0VarDa;
            if (g0VarDa != null) {
                m2.j("MicroMsg.AlbumPreviewUI", "business scene:%s", g0VarDa.f439616d);
                ((yt4.e1) ((n0) bv4.n0.c(n0.class))).Ta(this.B1);
            }
        }
        setRequestedOrientation(1);
        if (bundle != null) {
            m2.j("MicroMsg.AlbumPreviewUI", "savedInstanceState not null", null);
            this.f130144u1 = bundle.getInt("constants_key_query_source");
            this.f130146v1 = bundle.getInt("constants_key_query_type");
        } else {
            this.f130144u1 = getIntent().getIntExtra("query_source_type", 3);
            this.f130146v1 = getIntent().getIntExtra("query_media_type", 1);
        }
        ft2.p0.j().f233543f = this.f130144u1;
        ft2.p0.j().g(this.f130146v1);
        m2.j("MicroMsg.AlbumPreviewUI", "query source: " + this.f130144u1 + ", queryType: " + this.f130146v1, null);
        this.V = System.currentTimeMillis();
        f130121a2 = System.currentTimeMillis();
        this.f130130n = r3.d(this, getString(R.string.zq), false, 0, null);
        this.Q1 = m1.CREATE;
        this.f130156z1 = getIntent().getIntExtra("select_type_tag", 3);
        this.f130136q1 = ((oy1.e) ((e0) bv4.n0.c(e0.class))).Na(d0.clicfg_jump_to_record_media, true);
        this.C1 = ((oy1.e) ((e0) bv4.n0.c(e0.class))).Na(d0.clicfg_sns_template_video_edit_enable, true);
        this.D1 = ((oy1.e) ((e0) bv4.n0.c(e0.class))).Na(d0.clicfg_gallery_image_edit_icon_hide, false);
        this.G1 = getIntent().getBooleanExtra("Gallery_LivePhoto_Need_Query", false);
        this.H1 = getIntent().getBooleanExtra("Gallery_LivePhoto_Auto_Enable", true);
        this.f130138r1 = getIntent().getBooleanExtra("is_from_smart_gallery", false);
        this.f130148w1 = getIntent().getBooleanExtra("key_force_preview_on_confirm", false);
        this.f130123J = getIntent().getStringExtra("album_query_session_id");
        Object objA = d.a(getIntent(), "key_quote_extcommon");
        if (objA instanceof b) {
            this.K = (b) objA;
        } else {
            this.K = null;
        }
        this.f130140s1 = getIntent().getBooleanExtra("album_is_from_text_status", false);
        this.f130142t1 = getIntent().getStringExtra("edt_video_layout_from_text_status");
        n nVar = n.f223850d;
        this.F1 = ((oy1.e) ((e0) bv4.n0.c(e0.class))).Na(d0.clicfg_sns_mj_template_handle_refactor_update, true);
        f4.a aVar = new f4.a() { // from class: qt2.c0$$d
            @Override // f4.a
            public final void accept(Object obj) {
                rt2.z0 z0Var = (rt2.z0) obj;
                int i16 = AlbumPreviewUI.f130122b2;
                final AlbumPreviewUI albumPreviewUI = this.f339765a;
                albumPreviewUI.getClass();
                di5.a aVar2 = new di5.a() { // from class: qt2.c0$$g
                    @Override // di5.a
                    public final Object invoke() {
                        return albumPreviewUI.f130129m;
                    }
                };
                Comparator comparator = (Comparator) ((oh5.n) gt2.e0.f255763m).getValue();
                String str = (String) ((oh5.n) gt2.e0.f255764n).getValue();
                kotlin.jvm.internal.o.f(str, "access$getDEFAULT_ALL_MEDIA_FOLDER_NAME(...)");
                String str2 = (String) ((oh5.n) gt2.e0.f255765o).getValue();
                kotlin.jvm.internal.o.f(str2, "access$getDEFAULT_ALL_IMAGE_FOLDER_NAME(...)");
                String str3 = (String) ((oh5.n) gt2.e0.f255766p).getValue();
                kotlin.jvm.internal.o.f(str3, "access$getDEFAULT_ALL_VIDEO_FOLDER_NAME(...)");
                String str4 = (String) ((oh5.n) gt2.e0.f255767q).getValue();
                kotlin.jvm.internal.o.f(str4, "access$getDEFAULT_FAVORITE_FOLDER_NAME(...)");
                gt2.w wVar = (gt2.w) ((oh5.n) gt2.e0.f255768r).getValue();
                gt2.c0 c0Var = new gt2.c0();
                int i17 = albumPreviewUI.f130146v1;
                boolean z16 = albumPreviewUI.G1;
                boolean z17 = albumPreviewUI.H1;
                rt2.z0 z0VarC7 = albumPreviewUI.c7();
                gt2.e0 e0Var = new gt2.e0(i17, i17 != 3 ? -1 : 2, true, false, false, 10240L, comparator, str, str2, str3, str4, wVar, c0Var, z0VarC7 == null ? false : ((rt2.o) z0VarC7).getIntent().getBooleanExtra("is_only_show_media_with_location", false), z16, z17, null);
                di5.a aVar3 = new di5.a() { // from class: qt2.c0$$h
                    @Override // di5.a
                    public final Object invoke() {
                        return albumPreviewUI.f130137r;
                    }
                };
                di5.p pVar = new di5.p() { // from class: qt2.c0$$i
                    @Override // di5.p
                    public final Object invoke(Object obj2, Object obj3) {
                        AlbumPreviewUI albumPreviewUI2 = albumPreviewUI;
                        Collection collection = (Collection) obj2;
                        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                        if (!albumPreviewUI2.A1) {
                            boolean zG7 = albumPreviewUI2.g7();
                            albumPreviewUI2.A1 = zG7;
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AlbumPreviewUI", "doNotifyMediaItemsChangedJob: checkMediaStorage=%s", Boolean.valueOf(zG7));
                            if (albumPreviewUI2.A1) {
                                albumPreviewUI2.h7();
                            }
                        }
                        rt2.q qVar = (rt2.q) d05.z.f207384a.a(albumPreviewUI2).a(rt2.q.class);
                        int i18 = albumPreviewUI2.f130146v1;
                        a aVar4 = albumPreviewUI2.f130129m;
                        if (aVar4 != null) {
                            qVar.getClass();
                            Iterator it = aVar4.f339709r.iterator();
                            while (it.hasNext()) {
                                if (((r) it.next()).f339993a == 4) {
                                    it.remove();
                                }
                            }
                        }
                        if (qVar.M3(i18)) {
                            w wVar2 = new w(4);
                            if (aVar4 != null) {
                                aVar4.w(wVar2);
                            }
                            com.tencent.mm.sdk.platformtools.m2.j(qVar.f349516f, "checkAdapterPermissionHeader add", null);
                        }
                        q1 q1Var = new q1(null);
                        q1Var.f339971d = new WeakReference(albumPreviewUI2.f130129m);
                        q1Var.f339972e = new WeakReference(albumPreviewUI2.f130130n);
                        q1Var.f339973f = new WeakReference(albumPreviewUI2.f130132p);
                        q1Var.f339974g = new WeakReference(albumPreviewUI2.f130124f);
                        q1Var.f339975h = new LinkedList(collection);
                        q1Var.f339976i = albumPreviewUI2.f130150x0;
                        q1Var.f339978n = zBooleanValue;
                        if (m1.CREATE == albumPreviewUI2.Q1) {
                            albumPreviewUI2.Q1 = m1.SKIP;
                        }
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AlbumPreviewUI", "doNotifyMediaItemsChangedJob %s %s", albumPreviewUI2.A, Integer.valueOf(collection.size()));
                        q1Var.run();
                        return Boolean.TRUE;
                    }
                };
                rt2.o oVar = (rt2.o) z0Var;
                oVar.getClass();
                oVar.f349497h = i17;
                com.tencent.mm.sdk.platformtools.m2.j(oVar.f349495f, "setup: queryType=" + oVar.f349497h, null);
                oVar.f349496g = aVar2;
                oVar.f349503q = e0Var;
                oVar.f349498i = aVar3;
                oVar.f349499m = pVar;
            }
        };
        z0 z0VarC7 = c7();
        if (z0VarC7 != null) {
            aVar.accept(z0VarC7);
        }
        initView();
        if (V6()) {
            Z6();
        }
        m2.j("MicroMsg.AlbumPreviewUI", "onCreate checkMediaStorage[%b]", Boolean.valueOf(this.A1));
        boolean zX7 = x7();
        m2.j("MicroMsg.AlbumPreviewUI", "doAfterCheckMediaPermissionOnCreate, isFromSmartGallery: %s showSmartGallery: %s.", Boolean.valueOf(this.f130138r1), Boolean.valueOf(zX7));
        if (!this.f130138r1) {
            if (zX7) {
                addTextOptionMenu(1, null, this.L1, null, xa.SMART_GALLERY_SEARCH_ENTRY);
                if (this.A1) {
                    s7();
                }
            } else {
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            }
        }
        ImageFolderMgrView imageFolderMgrView = this.f130137r;
        if (imageFolderMgrView != null && !this.E1) {
            boolean z16 = this.A1;
            m2.j("MicroMsg.ImageFolderMgrView", "attach, %s.", imageFolderMgrView);
            ft2.p0.j().f233538a.remove(imageFolderMgrView);
            ft2.p0.j().f233538a.add(imageFolderMgrView);
            ft2.p0.j().f233539b.remove(imageFolderMgrView.f130169o);
            ft2.p0.j().f233539b.add(imageFolderMgrView.f130169o);
            if (z16) {
                ft2.p0.j().d();
            }
        }
        rt2.p0 p0Var = (rt2.p0) z.f207384a.a(this).a(rt2.p0.class);
        androidx.recyclerview.widget.c2 adapter = p0Var.I3().getAdapter();
        qt2.a aVar2 = adapter instanceof qt2.a ? (qt2.a) adapter : null;
        if (aVar2 != null) {
            aVar2.f339717z = new rt2.o0(p0Var);
        }
        if (this.A1) {
            r7();
        } else {
            this.f130124f.setVisibility(8);
        }
        ft2.p0.n();
        at2.n nVar2 = at2.m.f9124a;
        nVar2.f9140p = this.f130123J;
        nVar2.f9141q = kc.c();
        lp1.g.f299044a.j("SnsPublishProcess", "actionTrace_", 7, jp1.u.f281698f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        gt2.n nVar;
        int i16;
        m2.j("MicroMsg.AlbumPreviewUI", "onDestroy", null);
        super.onDestroy();
        int i17 = 0;
        if (this.C) {
            if (this.F1) {
                n.f223850d.j(this.I1, !this.f130138r1);
            } else {
                dt2.j jVar = dt2.j.f215977a;
                boolean z16 = !this.f130138r1;
                m2.j("MicroMsg.MJTemplateHandle", "unbind release maas: " + z16, null);
                dt2.j.f215980d = null;
                if (!dt2.j.f215986j) {
                    dt2.c cVar = dt2.j.f215978b;
                    if ((cVar != null && cVar.a()) != false) {
                        jVar.c();
                    }
                }
                dt2.c cVar2 = dt2.j.f215978b;
                if (cVar2 != null) {
                    cVar2.f215960d = null;
                }
                dt2.j.f215978b = null;
                if (z16) {
                    ((ps0.i) ((fs0.g) bv4.n0.c(fs0.g.class))).getClass();
                    g5.x(g5.f299614a, false, false, 3, null);
                }
                dt2.j.f215981e = null;
                dt2.j.f215982f = null;
            }
        }
        if (this.C || this.f130144u1 == 3) {
            ft2.p0.c();
        }
        m2.j("MicroMsg.AlbumPreviewUI", "onDestroy, %s.", this);
        ((ps0.i) ((fs0.g) bv4.n0.c(fs0.g.class))).getClass();
        ms0.j.f306493a.c(3);
        if (ft2.p0.j() != null) {
            ft2.p0.j().f(this);
            w1 w1VarJ = ft2.p0.j();
            k1 k1Var = this.f130153y0;
            if (k1Var != null) {
                w1VarJ.f233541d.remove(k1Var);
            } else {
                w1VarJ.getClass();
            }
        }
        if (this.Q > 0 || this.R > 0) {
            a0.o(11187, this.Q + "," + this.R);
        }
        int i18 = 7;
        if (this.U > 0 || this.f130127i) {
            String str = this.B;
            ArrayList arrayList = this.f130129m.f339701g;
            int[] iArr = new int[4];
            iArr[0] = arrayList.size();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                GalleryItem$MediaItem galleryItem$MediaItem = (GalleryItem$MediaItem) it.next();
                if (galleryItem$MediaItem != null) {
                    if (!x8.K0(galleryItem$MediaItem.f130051o) && galleryItem$MediaItem.f130051o.equalsIgnoreCase("image/gif")) {
                        iArr[2] = iArr[2] + 1;
                    } else if (galleryItem$MediaItem.getType() == 2) {
                        iArr[3] = iArr[3] + 1;
                    } else if (galleryItem$MediaItem.getType() == 1) {
                        iArr[1] = iArr[1] + 1;
                    }
                }
            }
            boolean z17 = this.D;
            boolean z18 = this.f130126h;
            int i19 = ft2.p0.j().f233543f;
            int i26 = i19 != 3 ? i19 != 4 ? (i19 == 7 || i19 == 8 || i19 == 15) ? 3 : 0 : (x8.K0(str) || !str.equals(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.c__))) ? 2 : 6 : 1;
            m2.j("MicroMsg.GalleryCore", "[handleSelectImagePreviewReport] source:%s", Integer.valueOf(i19));
            a0.o(14205, i26 + "," + i26 + "," + iArr[0] + "," + iArr[1] + "," + iArr[2] + "," + iArr[3] + "," + z17 + "," + z18 + "," + ft2.p0.f233475n + "," + ft2.p0.f233476o + "," + ft2.p0.f233477p + "," + ft2.p0.f233478q);
            ft2.p0.f233475n = false;
            ft2.p0.f233476o = false;
            ft2.p0.f233477p = false;
            ft2.p0.f233478q = false;
        }
        int iF = this.f130129m.F();
        boolean z19 = this.D;
        byte b16 = this.U > 0 || this.f130127i;
        m2.j("MicroMsg.GalleryCore", "[handlePhotoEditInfo] selectSize:%s isSendRaw:%s", Integer.valueOf(iF), Boolean.valueOf(z19));
        int i27 = ft2.p0.j().f233543f == 3 ? 1 : ft2.p0.j().f233543f == 4 ? 2 : 0;
        int size = ft2.p0.h() != null ? ft2.p0.h().size() : 0;
        m2.j("MicroMsg.GalleryCore", "[reportPhotoEdit] fromScene:%s,selectSize:%s,editSize:%s", Integer.valueOf(i27), Integer.valueOf(iF), Integer.valueOf(size));
        if (size > 0) {
            a0.o(13858, i27 + "," + iF + "," + size + ",0");
        }
        String[] strArr = a0.f358895a;
        rg0.j1.i();
        m2.j("MicroMsg.GalleryCore", "[handlePhotoEditInfo] imageState:%s", Boolean.valueOf(!rg0.j1.b().m() ? false : rg0.j1.u().d().o(y2.USERINFO_WEIXIN_CAMERASAVEIMAGE_STATE_BOOLEAN, true)));
        Iterator it5 = ft2.p0.i().f233488g.iterator();
        while (it5.hasNext()) {
            Bundle bundle = (Bundle) it5.next();
            String string = bundle.getString("after_photo_edit");
            if (b16 == false) {
                m2.j("MicroMsg.GalleryCore", "[handlePhotoEditInfo] delete file:%s", string);
                w6.h(string);
                mt4.c.f(string, com.tencent.mm.sdk.platformtools.a3.f181960a);
            }
            int i28 = bundle.getInt("report_info_emotion_count");
            int i29 = bundle.getInt("report_info_text_count");
            int i36 = bundle.getInt("report_info_mosaic_count");
            int i37 = bundle.getInt("report_info_doodle_count");
            boolean z26 = bundle.getBoolean("report_info_iscrop");
            int i38 = bundle.getInt("report_info_undo_count");
            Iterator it6 = it5;
            boolean z27 = bundle.getBoolean("report_info_is_rotation");
            Object[] objArr = new Object[i18];
            objArr[0] = Integer.valueOf(i28);
            objArr[1] = Integer.valueOf(i29);
            objArr[2] = Integer.valueOf(i36);
            objArr[3] = Integer.valueOf(i37);
            objArr[4] = Integer.valueOf(z26 ? 1 : 0);
            objArr[5] = Integer.valueOf(i38);
            objArr[6] = Integer.valueOf(z27 ? 1 : 0);
            m2.j("MicroMsg.GalleryCore", "[reportPhotoEdit] emojiCount:%s,textCount:%s,mosaicCount:%s,penCount:%s,isCrop:%s,undoCount:%s,isRotation:%s", objArr);
            if (size > 0) {
                a0.o(13857, i27 + "," + z19 + "," + i28 + "," + i29 + "," + i36 + "," + i37 + "," + (z26 ? 1 : 0) + "," + i38 + ",2" + (z27 ? 1 : 0));
            }
            i17 = 0;
            it5 = it6;
            i18 = 7;
        }
        int i39 = i17;
        ((k70.e) ((l70.e) bv4.n0.c(l70.e.class))).getClass();
        m2.j("MicroMsg.MMPhotoEditorImpl", "cleanAllCache: ", null);
        ArtistCacheManager.a().b();
        ft2.p0.h().clear();
        ft2.p0.i().f233488g.clear();
        ft2.p0.l().clear();
        if (this.f130138r1) {
            Uri uri = n2.f233458e;
            ft2.m2.f233455a.f233460b = true;
        } else {
            int iF2 = this.N >= this.f130129m.F() ? this.N : this.f130129m.F();
            at2.n nVar2 = at2.m.f9124a;
            Context context = this.f130124f.getContext();
            ArrayList arrayList2 = this.f130129m.f339701g;
            nVar2.getClass();
            int[] iArr2 = new int[iF2];
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            Iterator it7 = arrayList2.iterator();
            int i46 = i39;
            while (it7.hasNext()) {
                GalleryItem$MediaItem galleryItem$MediaItem2 = (GalleryItem$MediaItem) it7.next();
                f0 f0Var = f0.f255782a;
                Uri uriC = f0Var.c(galleryItem$MediaItem2);
                String strB = f0Var.b(galleryItem$MediaItem2);
                if (galleryItem$MediaItem2.getType() == 1) {
                    if (!galleryItem$MediaItem2.f130051o.equals("edit") || x8.K0(galleryItem$MediaItem2.f130045f)) {
                        arrayList3.add(c0.f290904a.d(context, null, galleryItem$MediaItem2.f130043d, strB, uriC));
                    } else {
                        arrayList3.add(galleryItem$MediaItem2.f130045f);
                    }
                    i16 = i46 + 1;
                    iArr2[i46] = 1;
                } else if (galleryItem$MediaItem2.getType() == 2) {
                    arrayList4.add(c0.f290904a.h(context, null, galleryItem$MediaItem2.f130043d, strB, uriC));
                    i16 = i46 + 1;
                    iArr2[i46] = 2;
                } else if (galleryItem$MediaItem2.getType() == 6) {
                    arrayList3.add(galleryItem$MediaItem2.f130043d);
                    i16 = i46 + 1;
                    iArr2[i46] = 1;
                }
                i46 = i16;
            }
            at2.n nVar3 = at2.m.f9124a;
            nVar3.f9134j = arrayList3.size();
            nVar3.f9135k = arrayList4.size();
            Iterator it8 = arrayList2.iterator();
            int i47 = i39;
            int i48 = i47;
            int i49 = i48;
            while (it8.hasNext()) {
                GalleryItem$MediaItem galleryItem$MediaItem3 = (GalleryItem$MediaItem) it8.next();
                if (galleryItem$MediaItem3 instanceof GalleryItem$ImageMediaItem) {
                    if (galleryItem$MediaItem3 instanceof GalleryItem$LivePhotoMediaItem) {
                        int i56 = ((GalleryItem$LivePhotoMediaItem) galleryItem$MediaItem3).f130039w;
                        if (i56 == 1) {
                            i47++;
                        } else if (i56 == 2) {
                            i48++;
                        }
                    } else {
                        i49++;
                    }
                }
            }
            nVar3.f9144t = "" + i47 + "#" + i48 + "#" + i49;
            at2.n nVar4 = at2.m.f9124a;
            Set set = nVar4.A;
            Iterator it9 = arrayList3.iterator();
            int i57 = i39;
            while (it9.hasNext()) {
                if (((HashSet) set).contains((String) it9.next())) {
                    i57++;
                }
            }
            Iterator it10 = arrayList4.iterator();
            int i58 = i39;
            while (it10.hasNext()) {
                if (((HashSet) set).contains((String) it10.next())) {
                    i58++;
                }
            }
            nVar4.f9136l = i57;
            nVar4.f9137m = i58;
            at2.n nVar5 = at2.m.f9124a;
            nVar5.f9138n = this.f130151x1 ? 1 : 0;
            nVar5.f9142r = this.D;
            nVar5.b();
            Uri uri2 = n2.f233458e;
            ft2.m2.f233455a.f233461c = true;
            ft2.m1 m1Var = ft2.p0.j().f233542e;
            if (m1Var != null) {
                ((ft2.f) m1Var).f233400g = true;
            }
            z0 z0VarC7 = c7();
            if (z0VarC7 != null && (nVar = ((rt2.o) z0VarC7).f349505s) != null) {
                nVar.a();
            }
        }
        if (ft2.p0.b()) {
            on0.i iVar = (on0.i) nn0.g.a(nn0.g.f312822d);
            on0.a aVar = iVar.f321081b;
            m2.j("MicroMsg.UsageLruMap", "resetSize %s", Integer.valueOf(aVar.f321070a));
            iVar.f321080a.s(aVar.f321070a);
            b0.f339733h.clear();
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4 || keyEvent.getRepeatCount() != 0) {
            if (i16 != 82) {
                return super.onKeyDown(i16, keyEvent);
            }
            this.R++;
            ImageFolderMgrView imageFolderMgrView = this.f130137r;
            if (imageFolderMgrView != null) {
                imageFolderMgrView.d();
            }
            return true;
        }
        m2.j("MicroMsg.AlbumPreviewUI", "onKeyDown", null);
        ImageFolderMgrView imageFolderMgrView2 = this.f130137r;
        if (imageFolderMgrView2 == null || !imageFolderMgrView2.f130167m) {
            v7(-2, null);
            onBackPressed();
            return true;
        }
        imageFolderMgrView2.d();
        playActionBarOperationAreaAnim();
        return true;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        ImageFolderMgrView imageFolderMgrView;
        boolean z16;
        super.onPause();
        m2.j("MicroMsg.AlbumPreviewUI", "on onPause, %s.", this);
        ji1.h0.b();
        this.M = true;
        if (!isFinishing() && !isDestroyed() && (imageFolderMgrView = this.f130137r) != null && (z16 = imageFolderMgrView.f130167m)) {
            if (!z16) {
                m2.s("MicroMsg.ImageFolderMgrView", "want to close, but it was closed", null);
            } else if (!imageFolderMgrView.f130168n) {
                imageFolderMgrView.f130162e.setVisibility(8);
                imageFolderMgrView.f130167m = false;
                d3 d3Var = imageFolderMgrView.f130172r;
                if (d3Var != null) {
                    ((qt2.e0) d3Var).a(false);
                }
            }
        }
        WXHardCoderJNI.getInstance().stopPerformance(WXHardCoderJNI.getInstance().getHcAlbumScrollEnable(), this.X);
        this.X = 0;
        if (this.f130138r1) {
            Uri uri = n2.f233458e;
            n2 n2Var = ft2.m2.f233455a;
            ArrayList arrayList = this.f130129m.f339701g;
            n2Var.getClass();
            m2.j("MicroMsg.SmartGalleryQueryUtil", "clearSelectedMediaPath", null);
            ArrayList arrayList2 = (ArrayList) n2Var.f233462d;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) throws Throwable {
        if (iArr == null || iArr.length <= 0) {
            m2.j("MicroMsg.AlbumPreviewUI", "onRequestPermissionsResult grantResults length 0. requestCode[%d], tid[%d]", Integer.valueOf(i16), Long.valueOf(Thread.currentThread().getId()));
            return;
        }
        m2.j("MicroMsg.AlbumPreviewUI", "onRequestPermissionsResult requestCode[%d],grantResults[%d] tid[%d]", Integer.valueOf(i16), Integer.valueOf(iArr[0]), Long.valueOf(Thread.currentThread().getId()));
        z zVar = z.f207384a;
        rt2.e eVar = (rt2.e) zVar.a(this).a(rt2.e.class);
        if (i16 == 16) {
            if (iArr[0] == 0) {
                A7();
                return;
            } else {
                tw4.e1.B(this, getString(R.string.hh8), getString(R.string.hht), getString(R.string.g6z), getString(R.string.fic), false, new qt2.s0(this, eVar), null);
                return;
            }
        }
        if (i16 != 145) {
            return;
        }
        if (iArr[0] == 0) {
            h7();
            s7();
            ft2.p0.j().d();
            if (((q) zVar.a(this).a(q.class)).O3()) {
                u7(this.f130137r.c(0));
            }
            r7();
        } else if (((q) zVar.a(this).a(q.class)).O3()) {
            m2.j("MicroMsg.AlbumPreviewUI", "onRequestPermissionsResult: still show part", null);
        } else {
            w7(Boolean.TRUE);
        }
        ((q) zVar.a(this).a(q.class)).L3();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m2.j("MicroMsg.AlbumPreviewUI", "onResume, %s.", this);
        ji1.h0.a(true, true, true);
        this.M = false;
        lp1.g.f299044a.j("SnsPublishProcess", "selectPagetimes", 1, jp1.u.f281697e);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        m2.j("MicroMsg.AlbumPreviewUI", "onSaveInstanceState, querySource=%d, queryType=%d, %s.", Integer.valueOf(this.f130144u1), Integer.valueOf(this.f130146v1), this);
        bundle.putInt("constants_key_query_source", this.f130144u1);
        bundle.putInt("constants_key_query_type", this.f130146v1);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        m2.j("MicroMsg.AlbumPreviewUI", "onStart, %s.", this);
        if (ft2.p0.j().f233543f != this.f130144u1) {
            ft2.p0.j().f233543f = this.f130144u1;
        }
        if (ft2.p0.j().f233544g != this.f130146v1) {
            ft2.p0.j().g(this.f130146v1);
        }
        if (!this.C || this.F1) {
            return;
        }
        dt2.j.f215977a.a(this);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        m2.j("MicroMsg.AlbumPreviewUI", "onStop, %s.", this);
        if (this.B1 != null) {
            ((yt4.e1) ((n0) bv4.n0.c(n0.class))).cb(this.B1);
            m2.j("MicroMsg.AlbumPreviewUI", "exit business scene:%s", this.B1.f439616d);
            this.B1 = null;
        }
        if (this.f130138r1) {
            return;
        }
        ft2.p0.g().c();
        ft2.p0.g().b();
    }

    @Override // ft2.l1
    public void p5(LinkedList linkedList, long j16, boolean z16) {
        if (b3.s() && this.W < 0) {
            this.W = a0.h();
        }
        if (j16 != this.K1) {
            m2.s("MicroMsg.AlbumPreviewUI", "%s %s, not my query, ignore.", Long.valueOf(j16), Long.valueOf(this.K1));
            m2.s("MicroMsg.AlbumPreviewUI", "If you saw too mush this log, maybe user had too many photos. This can be optimized.", null);
            return;
        }
        this.f130129m.C();
        linkedList.size();
        Thread.currentThread().getName();
        if (z16 || this.f130129m.C() > linkedList.size()) {
            b7(linkedList);
        } else {
            b7(linkedList.subList(this.f130129m.C(), linkedList.size()));
        }
        LinkedList linkedList2 = new LinkedList(linkedList);
        Object[] objArr = new Object[3];
        objArr[0] = Long.valueOf(j16);
        objArr[1] = Boolean.valueOf(this.f130129m == null);
        boolean z17 = x8.f182599a;
        objArr[2] = c4.b(true);
        m2.j("MicroMsg.AlbumPreviewUI", "[onQueryMediaFinished] ticket=%s, adapter is null?:%s %s", objArr);
        AppCompatActivity activity = getContext();
        kotlin.jvm.internal.o.g(activity, "activity");
        z zVar = z.f207384a;
        rt2.p0 p0Var = (rt2.p0) zVar.a(activity).a(rt2.p0.class);
        String ticket = String.valueOf(j16);
        int size = linkedList.size();
        p0Var.getClass();
        kotlin.jvm.internal.o.g(ticket, "ticket");
        rt2.j jVar = (rt2.j) ((LinkedHashMap) p0Var.f349514i).get(ticket);
        if (jVar != null) {
            jVar.f349471d = System.currentTimeMillis();
            jVar.f349472e = size;
        }
        if (z16) {
            AppCompatActivity activity2 = getContext();
            kotlin.jvm.internal.o.g(activity2, "activity");
            GalleryTecReportStruct galleryTecReportStruct = ((rt2.p0) zVar.a(activity2).a(rt2.p0.class)).f349512g;
            if (galleryTecReportStruct.f55472s <= 0) {
                galleryTecReportStruct.f55472s = System.currentTimeMillis();
            }
        }
        if (this.f130129m != null) {
            q1 q1Var = new q1(null);
            q1Var.f339971d = new WeakReference(this.f130129m);
            q1Var.f339972e = new WeakReference(this.f130130n);
            q1Var.f339973f = new WeakReference(this.f130132p);
            q1Var.f339974g = new WeakReference(this.f130124f);
            q1Var.f339975h = linkedList2;
            q1Var.f339976i = this.f130150x0;
            q1Var.f339978n = z16;
            if (m1.CREATE == this.Q1) {
                this.Q1 = m1.SKIP;
            }
            ft2.p0.m().c(q1Var);
            n1 n1Var = new n1(null);
            n1Var.f339948d = linkedList2.size();
            if (linkedList2.size() >= 1) {
                n1Var.f339950f = (GalleryItem$MediaItem) linkedList2.get(0);
            } else {
                n1Var.f339950f = null;
            }
            n1Var.f339949e = new WeakReference(this.f130137r);
            ft2.p0.m().c(n1Var);
        }
    }

    public void p7(int i16, View view, int i17) throws ClassNotFoundException {
        int i18;
        int i19;
        boolean z16;
        boolean z17;
        String str;
        int iB;
        int iB2;
        GalleryItem$MediaItem galleryItem$MediaItemA = this.f130129m.A(i16);
        Boolean bool = Boolean.TRUE;
        if (galleryItem$MediaItemA == null || x8.K0(galleryItem$MediaItemA.f130043d)) {
            Object[] objArr = new Object[1];
            objArr[0] = Boolean.valueOf(galleryItem$MediaItemA == null);
            m2.s("MicroMsg.AlbumPreviewUI", "item is null %s, item original path is null", objArr);
            return;
        }
        this.V1 = galleryItem$MediaItemA;
        if ((ft2.p0.j().f233543f == 5 || ft2.p0.j().f233543f == 31 || ft2.p0.j().f233543f == 33) && galleryItem$MediaItemA.f130051o.equalsIgnoreCase("image/gif")) {
            tw4.e1.S(getContext(), getString(R.string.fjl));
            return;
        }
        int i26 = this.f130146v1;
        if (1 == i26) {
            if (galleryItem$MediaItemA.f130051o.toLowerCase().contains("video")) {
                tw4.e1.S(getContext(), getString(R.string.fjn));
                return;
            }
        } else if (2 == i26 && galleryItem$MediaItemA.f130051o.toLowerCase().contains("image")) {
            tw4.e1.S(getContext(), getString(R.string.fjm));
            return;
        }
        int iX = i16 - this.f130129m.x();
        m2.j("MicroMsg.AlbumPreviewUI", "onMediaClick, querySource %s item %s.", Integer.valueOf(this.f130144u1), galleryItem$MediaItemA);
        int i27 = this.f130144u1;
        if (i27 == 0 || i27 == 5 || i27 == 10 || i27 == 11 || i27 == 46 || i27 == 27) {
            if (this.f130146v1 == 2) {
                tw4.e1.J(this, true, getString(R.string.fk1), "", getString(R.string.ya), getString(R.string.sg), new qt2.y0(this, galleryItem$MediaItemA, i16), null);
                return;
            }
            if (i27 == 11 || i27 == 46) {
                if (((oy1.e) ((e0) bv4.n0.c(e0.class))).Na(d0.clicfg_emoji_from_video_enabled_android, false) || v55.c1.f378898a.g(new RepairerConfigEmojiEditorEnable()) == 1) {
                    if (!U6(galleryItem$MediaItemA)) {
                        m2.j("MicroMsg.AlbumPreviewUI", "not support ratio", null);
                        String string = galleryItem$MediaItemA instanceof GalleryItem$ImageMediaItem ? getResources().getString(R.string.fjp) : null;
                        if (string != null) {
                            tw4.e1.S(getContext(), string);
                            return;
                        }
                        return;
                    }
                    Intent intent = new Intent();
                    if (galleryItem$MediaItemA.getType() == 2) {
                        intent.putExtra("is_video", true);
                    } else if (galleryItem$MediaItemA.f130051o.equals("image/gif")) {
                        intent.putExtra("is_gif", true);
                    }
                    intent.putExtra("media_path", galleryItem$MediaItemA.f130043d);
                    intent.putExtra("query_source_type", this.f130144u1);
                    intent.setClassName(this, "com.tencent.mm.plugin.emoji.ui.EmojiEditorActivity");
                    int i28 = this.f130144u1;
                    if (i28 == 11) {
                        startActivityForResult(intent, 4387);
                    } else if (i28 == 46) {
                        startActivityForResult(intent, 4389);
                    }
                    overridePendingTransition(R.anim.ea, R.anim.q);
                    at2.m.f9124a.c(galleryItem$MediaItemA.f130043d, this.f130156z1, i16);
                    return;
                }
            }
            Y6(i16, galleryItem$MediaItemA);
            return;
        }
        st2.g gVar = st2.g.f358908a;
        if (i27 == 31) {
            if (galleryItem$MediaItemA.getType() != 2 || (iB2 = st2.b.f358901a.b(this.f130144u1, galleryItem$MediaItemA)) == 0) {
                Y6(i16, galleryItem$MediaItemA);
                return;
            } else {
                gVar.a(this, iB2, this.f130144u1);
                return;
            }
        }
        if (i27 == 4) {
            if (this.F1) {
                z17 = n.f223864u;
                z16 = true;
            } else {
                dt2.c cVar = dt2.j.f215978b;
                if (cVar != null) {
                    z16 = true;
                    if (cVar.f215962f) {
                        z17 = true;
                    }
                } else {
                    z16 = true;
                }
                z17 = false;
            }
            if (z17) {
                o7(i16, z16);
                return;
            }
            boolean zL = a0.l();
            if (zL) {
                str = "preview_position";
            } else {
                str = "preview_position";
                if (galleryItem$MediaItemA.getType() == 2 && this.f130129m.F() != 0) {
                    tw4.e1.S(getContext(), is4.a.r(getContext(), R.string.fiq));
                    return;
                }
            }
            boolean z18 = zL && a0.j(this.f130129m.f339701g, true);
            m2.j("MicroMsg.AlbumPreviewUI", "enableSnsVLog:%s skipEditVideo:%s", Boolean.valueOf(zL), Boolean.valueOf(z18));
            if (galleryItem$MediaItemA.getType() == 2 && !z18) {
                if ((galleryItem$MediaItemA instanceof GalleryItem$VideoMediaItem) && (iB = st2.b.f358901a.b(this.f130144u1, galleryItem$MediaItemA)) != 0) {
                    gVar.a(this, iB, this.f130144u1);
                    return;
                }
                boolean booleanExtra = getIntent().getBooleanExtra("key_check_third_party_video", false);
                l lVarSa = ((t4) ((p4) bv4.n0.c(p4.class))).sa();
                m2.j("MicroMsg.AlbumPreviewUI", "edit video path:%s thumb path:%s", lVarSa.f319907d, lVarSa.f319908e);
                RecordConfigProvider recordConfigProviderAa = ((h4) ((f4) bv4.n0.c(f4.class))).aa(galleryItem$MediaItemA.f130043d, getIntent().getIntExtra("key_edit_video_max_time_length", 10) * 1000, (String) lVarSa.f319907d, (String) lVarSa.f319908e, 33, this.f130129m.G());
                VideoCaptureReportInfo videoCaptureReportInfo = new VideoCaptureReportInfo();
                videoCaptureReportInfo.f146476d = 1;
                recordConfigProviderAa.I = videoCaptureReportInfo;
                recordConfigProviderAa.T = booleanExtra;
                if (this instanceof MediaTabAlbumUI) {
                    recordConfigProviderAa.M.putInt("KEY_TEC_REPORTRemuxHevcEncode_SCENE", 65);
                }
                UICustomParam uICustomParam = new UICustomParam((go.a) null);
                Map map = uICustomParam.f61692h;
                ((HashMap) map).put("plugin_filter", bool);
                ((HashMap) map).put("plugin_poi", bool);
                ((HashMap) map).put("plugin_tip", bool);
                ((HashMap) map).put("plugin_menu", bool);
                recordConfigProviderAa.f146463o = uICustomParam;
                at2.m.f9124a.c(galleryItem$MediaItemA.f130043d, this.f130156z1, i16);
                this.Z1 = galleryItem$MediaItemA.f130043d;
                gi3.i.f247264a.f(getContext(), 4379, R.anim.e0, -1, recordConfigProviderAa, 2, 0);
                return;
            }
            SystemClock.elapsedRealtime();
            ArrayList arrayListH = zL ? this.f130129m.f339700f : this.f130129m.H(galleryItem$MediaItemA.getType());
            ft2.p0.o(arrayListH);
            Intent intent2 = new Intent(this, (Class<?>) ImagePreviewUI.class);
            intent2.putExtra("query_source_type", this.f130144u1);
            intent2.putExtra("key_filter_hdr_video", getIntent().getBooleanExtra("key_filter_hdr_video", false));
            intent2.putExtra("key_edit_video_max_time_length", getIntent().getIntExtra("key_edit_video_max_time_length", 10));
            intent2.putExtra("key_edit_text_color", getIntent().getStringExtra("key_edit_text_color"));
            intent2.putStringArrayListExtra("preview_image_list", this.f130129m.G());
            intent2.putParcelableArrayListExtra("preview_media_item_list", this.f130129m.f339701g);
            intent2.putExtra("preview_all", true);
            intent2.putExtra(str, arrayListH.indexOf(galleryItem$MediaItemA));
            k7(iX, true);
            intent2.putExtra("send_raw_img", this.D);
            intent2.putExtra("isSelectAlbum", this.f130151x1);
            intent2.putExtra("key_force_hide_edit_image_button", this.E);
            intent2.putExtra("key_force_show_raw_image_button", this.G);
            intent2.putExtra("key_is_raw_image_button_disable", this.H);
            intent2.putExtra("max_select_count", this.N);
            intent2.putExtra("GalleryUI_FromUser", this.S);
            intent2.putExtra("GalleryUI_ToUser", this.T);
            intent2.putExtra("select_type_tag", this.f130156z1);
            intent2.putExtra("key_from_sns_post_album_multi_tab", this instanceof MediaTabAlbumUI);
            b bVar = this.K;
            if (bVar != null) {
                d.b(intent2, "key_quote_extcommon", bVar, new m45.h());
            }
            startActivityForResult(intent2, 0);
            return;
        }
        if (i27 == 14) {
            if (galleryItem$MediaItemA.getType() == 2 && this.f130129m.F() != 0) {
                tw4.e1.S(getContext(), is4.a.r(getContext(), R.string.fiq));
                return;
            }
            if (galleryItem$MediaItemA.getType() == 1) {
                ArrayList arrayListH2 = this.f130129m.H(galleryItem$MediaItemA.getType());
                ft2.p0.o(arrayListH2);
                Intent intent3 = new Intent(this, (Class<?>) ImagePreviewUI.class);
                intent3.putExtra("key_edit_video_max_time_length", getIntent().getIntExtra("key_edit_video_max_time_length", 10));
                intent3.putExtra("key_edit_text_color", getIntent().getStringExtra("key_edit_text_color"));
                intent3.putStringArrayListExtra("preview_image_list", this.f130129m.G());
                intent3.putParcelableArrayListExtra("preview_media_item_list", this.f130129m.f339701g);
                intent3.putExtra("preview_all", true);
                intent3.putExtra("preview_position", arrayListH2.indexOf(galleryItem$MediaItemA));
                k7(iX, true);
                intent3.putExtra("send_raw_img", this.D);
                intent3.putExtra("key_force_hide_edit_image_button", this.E);
                intent3.putExtra("key_force_show_raw_image_button", this.G);
                intent3.putExtra("key_is_raw_image_button_disable", this.H);
                intent3.putExtra("max_select_count", this.N);
                intent3.putExtra("GalleryUI_FromUser", this.S);
                intent3.putExtra("GalleryUI_ToUser", this.T);
                intent3.putExtra("select_type_tag", this.f130156z1);
                intent3.putExtra("key_from_sns_post_album_multi_tab", this instanceof MediaTabAlbumUI);
                b bVar2 = this.K;
                if (bVar2 != null) {
                    d.b(intent3, "key_quote_extcommon", bVar2, new m45.h());
                }
                startActivityForResult(intent3, 0);
                return;
            }
            if (galleryItem$MediaItemA instanceof GalleryItem$VideoMediaItem) {
                GalleryItem$VideoMediaItem galleryItem$VideoMediaItem = (GalleryItem$VideoMediaItem) galleryItem$MediaItemA;
                int i29 = galleryItem$VideoMediaItem.f130059w;
                if (i29 <= 2000) {
                    m2.j("MicroMsg.AlbumPreviewUI", "select story video, duration too long, duration:%s", Integer.valueOf(i29));
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1005L, 53L, 1L);
                    tw4.e1.S(getContext(), is4.a.r(getContext(), R.string.fje));
                    return;
                }
                int i36 = galleryItem$VideoMediaItem.B;
                if (i36 <= 1 && i36 >= 0) {
                    m2.j("MicroMsg.AlbumPreviewUI", "select story video, videoFrameRate too small:%s, videoPath:%s", Integer.valueOf(i36), galleryItem$VideoMediaItem.f130043d);
                    if (galleryItem$VideoMediaItem.B <= 1) {
                        try {
                            String simpleMp4InfoVFS = SightVideoJNI.getSimpleMp4InfoVFS(galleryItem$VideoMediaItem.f130043d);
                            if (!x8.K0(simpleMp4InfoVFS)) {
                                double dOptDouble = new JSONObject(simpleMp4InfoVFS).optDouble("videoFPS");
                                m2.j("MicroMsg.AlbumPreviewUI", "update from getSimpleMp4Info videoFPS:%s", Double.valueOf(dOptDouble));
                                if (dOptDouble > 0.0d) {
                                    galleryItem$VideoMediaItem.B = (int) dOptDouble;
                                }
                            }
                        } catch (Exception unused) {
                        }
                    }
                    int i37 = galleryItem$VideoMediaItem.B;
                    if (i37 < 1) {
                        m2.j("MicroMsg.AlbumPreviewUI", "final videoFrameRate:%s, too small, videoPath:%s", Integer.valueOf(i37), galleryItem$VideoMediaItem.f130043d);
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1005L, 54L, 1L);
                        tw4.e1.S(getContext(), is4.a.r(getContext(), R.string.fj5));
                        return;
                    }
                }
                m2.j("MicroMsg.AlbumPreviewUI", "maxDuration=%s", Long.valueOf((getIntent().getIntExtra("key_edit_video_max_time_length", 10) * 1000) + 500));
                Intent intent4 = new Intent();
                intent4.putExtra("K_SEGMENTVIDEOPATH", galleryItem$VideoMediaItem.f130043d);
                intent4.putExtra("KSEGMENTVIDEOTHUMBPATH", galleryItem$VideoMediaItem.f130046g);
                v7(-1, intent4);
                at2.m.f9124a.c(galleryItem$MediaItemA.f130043d, this.f130156z1, i16);
                finish();
                return;
            }
            return;
        }
        if (i27 == 29) {
            if (galleryItem$MediaItemA.getType() == 1) {
                ArrayList arrayListH3 = this.f130129m.H(galleryItem$MediaItemA.getType());
                ft2.p0.o(arrayListH3);
                Intent intent5 = new Intent(this, (Class<?>) ImagePreviewUI.class);
                intent5.putExtra("key_edit_video_max_time_length", getIntent().getIntExtra("key_edit_video_max_time_length", 10));
                intent5.putExtra("key_edit_text_color", getIntent().getStringExtra("key_edit_text_color"));
                intent5.putStringArrayListExtra("preview_image_list", this.f130129m.G());
                intent5.putParcelableArrayListExtra("preview_media_item_list", this.f130129m.f339701g);
                intent5.putExtra("preview_all", true);
                intent5.putExtra("preview_position", arrayListH3.indexOf(galleryItem$MediaItemA));
                k7(iX, true);
                intent5.putExtra("send_raw_img", this.D);
                intent5.putExtra("isSelectAlbum", this.f130151x1);
                intent5.putExtra("key_force_hide_edit_image_button", this.E);
                intent5.putExtra("key_force_show_raw_image_button", this.G);
                intent5.putExtra("key_is_raw_image_button_disable", this.H);
                intent5.putExtra("max_select_count", this.N);
                intent5.putExtra("GalleryUI_FromUser", this.S);
                intent5.putExtra("GalleryUI_ToUser", this.T);
                intent5.putExtra("select_type_tag", this.f130156z1);
                intent5.putExtra("key_from_sns_post_album_multi_tab", this instanceof MediaTabAlbumUI);
                startActivityForResult(intent5, 0);
                return;
            }
            return;
        }
        if (i27 == 30) {
            if (galleryItem$MediaItemA.getType() == 1) {
                ArrayList arrayListH4 = this.f130129m.H(galleryItem$MediaItemA.getType());
                ft2.p0.o(arrayListH4);
                Intent intent6 = new Intent(this, (Class<?>) ImagePreviewUI.class);
                intent6.putExtra("key_edit_video_max_time_length", getIntent().getIntExtra("key_edit_video_max_time_length", 10));
                intent6.putExtra("key_edit_text_color", getIntent().getStringExtra("key_edit_text_color"));
                intent6.putStringArrayListExtra("preview_image_list", this.f130129m.G());
                intent6.putParcelableArrayListExtra("preview_media_item_list", this.f130129m.f339701g);
                intent6.putExtra("preview_all", true);
                intent6.putExtra("preview_position", arrayListH4.indexOf(galleryItem$MediaItemA));
                k7(iX, true);
                intent6.putExtra("send_raw_img", this.D);
                intent6.putExtra("isSelectAlbum", this.f130151x1);
                intent6.putExtra("key_force_hide_edit_image_button", this.E);
                intent6.putExtra("key_force_show_raw_image_button", this.G);
                intent6.putExtra("key_is_raw_image_button_disable", this.H);
                intent6.putExtra("max_select_count", this.N);
                intent6.putExtra("GalleryUI_FromUser", this.S);
                intent6.putExtra("GalleryUI_ToUser", this.T);
                intent6.putExtra("select_type_tag", this.f130156z1);
                intent6.putExtra("key_from_sns_post_album_multi_tab", this instanceof MediaTabAlbumUI);
                startActivityForResult(intent6, 0);
                return;
            }
            return;
        }
        if (this.L) {
            int i38 = galleryItem$MediaItemA.getType() == 2 ? 1 : this.N;
            int i39 = this.f130144u1;
            int i46 = i38;
            if ((i39 == 16 || i39 == 37) && ((i18 = this.f130146v1) == 2 || i18 == 3)) {
                if (this.f130129m.F() > 0 && ((GalleryItem$MediaItem) this.f130129m.f339701g.get(0)).getType() != galleryItem$MediaItemA.getType()) {
                    tw4.e1.S(getContext(), is4.a.r(getContext(), R.string.fiq));
                    return;
                }
                i19 = this.N;
            } else {
                if (galleryItem$MediaItemA.getType() == 2 && this.f130129m.F() != 0) {
                    tw4.e1.S(getContext(), is4.a.r(getContext(), R.string.fiq));
                    return;
                }
                i19 = i46;
            }
            int i47 = i19;
            if (this.f130144u1 == 15 && galleryItem$MediaItemA.getType() == 2) {
                return;
            }
            ArrayList arrayListH5 = this.f130129m.H(galleryItem$MediaItemA.getType());
            ft2.p0.o(arrayListH5);
            Intent intent7 = new Intent(this, (Class<?>) ImagePreviewUI.class);
            intent7.putStringArrayListExtra("preview_image_list", this.f130129m.G());
            intent7.putParcelableArrayListExtra("preview_media_item_list", this.f130129m.f339701g);
            intent7.putExtra("preview_all", true);
            intent7.putExtra("preview_position", arrayListH5.indexOf(galleryItem$MediaItemA));
            k7(iX, true);
            intent7.putExtra("send_raw_img", this.D);
            intent7.putExtra("isSelectAlbum", this.f130151x1);
            intent7.putExtra("key_force_hide_edit_image_button", this.E);
            intent7.putExtra("key_force_show_raw_image_button", this.G);
            intent7.putExtra("key_is_raw_image_button_disable", this.H);
            intent7.putExtra("max_select_count", i47);
            int i48 = this.f130144u1;
            if (i48 == 16) {
                intent7.putExtra("query_source_type", i48);
            }
            intent7.putExtra("GalleryUI_FromUser", this.S);
            intent7.putExtra("GalleryUI_ToUser", this.T);
            intent7.putExtra("select_type_tag", this.f130156z1);
            intent7.putExtra("album_business_tag", this.Y);
            intent7.putExtra("album_video_max_duration", this.Z);
            intent7.putExtra("album_video_min_duration", this.f130133p0);
            intent7.putExtra("key_from_sns_post_album_multi_tab", this instanceof MediaTabAlbumUI);
            b bVar3 = this.K;
            if (bVar3 != null) {
                d.b(intent7, "key_quote_extcommon", bVar3, new m45.h());
            }
            startActivityForResult(intent7, 0);
            return;
        }
        if (i27 != 22) {
            ft2.p0.o(this.f130129m.f339700f);
            Intent intent8 = new Intent(this, (Class<?>) ImagePreviewUI.class);
            intent8.putExtra("query_source_type", this.f130144u1);
            intent8.putExtra("isSelectAlbum", this.f130151x1);
            intent8.putStringArrayListExtra("preview_image_list", this.f130129m.G());
            intent8.putParcelableArrayListExtra("preview_media_item_list", this.f130129m.f339701g);
            intent8.putExtra("preview_all", true);
            intent8.putExtra("preview_position", iX);
            k7(iX, true);
            intent8.putExtra("send_raw_img", this.D);
            intent8.putExtra("key_force_hide_edit_image_button", this.E);
            intent8.putExtra("key_force_show_raw_image_button", this.G);
            intent8.putExtra("key_is_raw_image_button_disable", this.H);
            intent8.putExtra("max_select_count", this.N);
            intent8.putExtra("GalleryUI_FromUser", this.S);
            intent8.putExtra("GalleryUI_ToUser", this.T);
            intent8.putExtra("album_business_tag", this.Y);
            intent8.putExtra("album_video_max_duration", this.Z);
            intent8.putExtra("album_video_min_duration", this.f130133p0);
            if (ft2.p0.j().f233543f == 14) {
                intent8.putExtra("key_edit_video_max_time_length", 300500);
            }
            intent8.putExtra("select_type_tag", this.f130156z1);
            b bVar4 = this.K;
            if (bVar4 != null) {
                d.b(intent8, "key_quote_extcommon", bVar4, new m45.h());
            }
            startActivityForResult(intent8, 0);
            return;
        }
        if (galleryItem$MediaItemA.getType() == 1) {
            Intent intent9 = new Intent(this, (Class<?>) ImagePreviewUI.class);
            ArrayList<String> arrayList = new ArrayList<>();
            arrayList.add(galleryItem$MediaItemA.f130043d);
            intent9.putStringArrayListExtra("key_select_image_list", arrayList);
            v7(-1, intent9);
            finish();
            return;
        }
        if (galleryItem$MediaItemA.getType() == 2) {
            new ArrayList().add(galleryItem$MediaItemA.f130043d);
            RecordConfigProvider recordConfigProviderC = RecordConfigProvider.c(galleryItem$MediaItemA.f130043d, "", "");
            recordConfigProviderC.f146471w = ((oy1.e) ((e0) bv4.n0.c(e0.class))).sa(d0.clicfg_story_album_duration, 15) * 1000;
            recordConfigProviderC.F = 2;
            recordConfigProviderC.K = false;
            recordConfigProviderC.L = false;
            recordConfigProviderC.N = true;
            recordConfigProviderC.f146466r = bool;
            recordConfigProviderC.f146465q = 4;
            VideoTransPara videoTransParaRa = mu0.r.Ka().Ra();
            videoTransParaRa.f66766t = -1;
            recordConfigProviderC.f146462n = videoTransParaRa;
            recordConfigProviderC.M.putInt("KEY_TEC_REPORTRemuxHevcEncode_SCENE", 81);
            if (!TextUtils.isEmpty(this.f130142t1)) {
                recordConfigProviderC.a(2, this.f130142t1);
            }
            c0.f290904a.c(recordConfigProviderC);
            com.tencent.mm.plugin.sight.base.b bVarC = com.tencent.mm.plugin.sight.base.e.c(galleryItem$MediaItemA.f130043d, true);
            if (bVarC == null || bVarC.f152630a <= recordConfigProviderC.f146471w) {
                ((oc4.b0) ((k80.f) bv4.n0.c(k80.f.class))).da(this, 4374, recordConfigProviderC);
            } else {
                gi3.i.f247264a.f(getContext(), 4383, R.anim.e0, -1, recordConfigProviderC, 2, 0);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:443:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:735:0x0a35  */
    /* JADX WARN: Removed duplicated region for block: B:738:0x0a48  */
    /* JADX WARN: Removed duplicated region for block: B:751:0x0b58  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean q7() throws java.lang.ClassNotFoundException {
        /*
            Method dump skipped, instructions count: 3080
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI.q7():boolean");
    }

    public final void r7() throws Throwable {
        int intExtra = this.f130144u1;
        if (getIntent().hasExtra("gallery_report_tag")) {
            intExtra = getIntent().getIntExtra("gallery_report_tag", 3);
        }
        boolean z16 = this.f130138r1;
        st2.l lVar = st2.l.f358917a;
        if (z16) {
            qt2.a aVar = this.f130129m;
            Uri uri = n2.f233458e;
            List list = ft2.m2.f233455a.f233462d;
            ArrayList arrayList = aVar.f339701g;
            arrayList.clear();
            arrayList.addAll(list);
            ft2.p0.l().addAll(this.f130129m.f339701g);
            E7(this.f130129m.F());
            String stringExtra = getIntent().getStringExtra("album_id_from_smart_gallery");
            if (x8.K0(stringExtra)) {
                m2.e("MicroMsg.AlbumPreviewUI", "album id is invalid.", null);
            } else {
                ft2.x0 x0VarM = ft2.p0.m();
                qt2.a aVar2 = this.f130129m;
                ProgressDialog progressDialog = this.f130130n;
                RecyclerView recyclerView = this.f130124f;
                qt2.r1 r1Var = new qt2.r1(null);
                r1Var.f339996a = this.G1;
                r1Var.f339997b = this.H1;
                t1 t1Var = new t1(stringExtra, aVar2, progressDialog, recyclerView, r1Var);
                ExecutorService executorService = x0VarM.f233552f;
                if (executorService != null) {
                    ((rd5.f) executorService).execute(t1Var);
                }
            }
            B7();
        } else {
            ((on0.i) nn0.g.a(nn0.g.f312822d)).a(1.0d);
            ((i) ((j0) bv4.n0.c(j0.class))).getClass();
            at2.n nVar = at2.m.f9124a;
            nVar.getClass();
            nVar.f9125a = lVar.a(intExtra);
            m2.j("MicroMsg.AlbumPreviewUI", "start queryMediaInAlbums %s", this);
            ft2.p0.j().b(this);
            if (this.E1) {
                c0$$e c0__e = new c0$$e();
                z0 z0VarC7 = c7();
                if (z0VarC7 != null) {
                    c0__e.accept(z0VarC7);
                }
                if (b3.s()) {
                    ((t0) t0.f344539d).g(new Runnable() { // from class: qt2.c0$$f
                        @Override // java.lang.Runnable
                        public final void run() {
                            AlbumPreviewUI albumPreviewUI = this.f339766d;
                            if (albumPreviewUI.W < 0) {
                                long jH = st2.a0.h();
                                albumPreviewUI.W = jH;
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AlbumPreviewUI", "updateVideoSendMaxSizeAsync: %s", Long.valueOf(jH));
                            }
                        }
                    });
                }
            } else {
                z7(this.A, ft2.p0.j().f233544g);
            }
            getContentView().postDelayed(new b1(this), isFragmentMode() ? 600 : 300);
            y1 y1Var = y1.f233558d;
            y1Var.a(new ft2.r1());
            y1Var.a(new ft2.b2());
        }
        rt2.p0 p0Var = (rt2.p0) z.f207384a.a(this).a(rt2.p0.class);
        p0Var.getClass();
        long jA = lVar.a(intExtra);
        GalleryTecReportStruct galleryTecReportStruct = p0Var.f349512g;
        galleryTecReportStruct.f55458e = jA;
        boolean z17 = this.f130138r1;
        p0Var.f349511f = z17;
        galleryTecReportStruct.f55460g = z17 ? 1L : 0L;
        galleryTecReportStruct.f55478y = this.f130146v1;
        galleryTecReportStruct.f55476w = this.E1 ? 1 : 0;
        int i16 = this.f130144u1;
        if (i16 == 3 || i16 == 19 || i16 == 20 || i16 == 21 || i16 == 23 || i16 == 26) {
            com.tencent.mm.plugin.report.service.c1.e(3, 11);
            return;
        }
        if (i16 == 4 || i16 == 17 || i16 == 31 || i16 == 14 || i16 == 22) {
            com.tencent.mm.plugin.report.service.c1.e(12, 11);
            return;
        }
        if (i16 == 25 || i16 == 37 || i16 == 28 || i16 == 32 || i16 == 30) {
            com.tencent.mm.plugin.report.service.c1.e(5, 11);
        } else {
            com.tencent.mm.plugin.report.service.c1.e(22, 11);
        }
    }

    public final void s7() {
        ft2.x0 x0VarM = ft2.p0.m();
        qt2.l1 l1Var = new qt2.l1(this);
        if (x0VarM.f233549c == null && x0VarM.f233547a != null) {
            x0VarM.f233549c = new q3(x0VarM.f233547a.getLooper());
        }
        q3 q3Var = x0VarM.f233549c;
        if (q3Var != null) {
            q3Var.post(l1Var);
        } else {
            m2.s("MicroMsg.GalleryHandlerThread", "other handler is null.", null);
        }
    }

    @Override // com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(rt2.n0.class);
        hashSet.add(y0.class);
        hashSet.add(rt2.h0.class);
        hashSet.add(rt2.m0.class);
        hashSet.add(s0.class);
        hashSet.add(st2.a.class);
        hashSet.add(g.class);
        hashSet.add(rt2.p0.class);
        hashSet.add(q.class);
        hashSet.add(rt2.e.class);
        hashSet.add(AlbumEventUIC.class);
        int iG = v55.c1.f378898a.g(new RepairerConfigAlbumMediaStoreNewCollect());
        boolean z16 = iG == 2 || iG != 3;
        m2.j("MicroMsg.GalleryQueryConfig", "enableUseMediaItemNewFetcher: local:" + iG + ", result:" + z16, null);
        this.E1 = z16;
        if (z16) {
            d05.a0.b(rt2.o.class, z0.class);
            hashSet.add(rt2.o.class);
        }
    }

    public void t7() {
        ArrayList arrayList;
        qt2.a aVar = this.f130129m;
        if (aVar == null || (arrayList = aVar.f339701g) == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        if (b3.s()) {
            int i16 = this.f130144u1;
            if ((i16 == 3 || i16 == 16) && this.D) {
                ((t0) t0.f344539d).g(new u0(this, arrayList2));
            }
        }
    }

    public void u7(GalleryItem$AlbumItem galleryItem$AlbumItem) {
        if (galleryItem$AlbumItem == null) {
            return;
        }
        if (galleryItem$AlbumItem.f130034m) {
            this.f130156z1 = 3;
        } else {
            this.f130156z1 = 4;
        }
        if (j7(galleryItem$AlbumItem).booleanValue()) {
            m2.s("MicroMsg.AlbumPreviewUI", "want to reset folder, same folder, return", null);
            return;
        }
        ft2.p0.l().addAll(this.f130129m.f339701g);
        m2.j("MicroMsg.AlbumPreviewUI", "reset folder[%s], path[%s]", galleryItem$AlbumItem.f130028d, galleryItem$AlbumItem.m());
        String strM = galleryItem$AlbumItem.m();
        this.f130155z = strM;
        this.A = galleryItem$AlbumItem.f130028d;
        if (x8.K0(strM)) {
            m2.s("MicroMsg.AlbumPreviewUI", "reset folder path failed", null);
            this.f130155z = this.A;
        }
        if (!x8.K0(this.A)) {
            qt2.a aVar = this.f130129m;
            r rVar = this.O1;
            if (rVar == null) {
                aVar.getClass();
                m2.s("MicroMsg.AlbumAdapter", "removeHeader error, header is null", null);
            } else {
                aVar.f339709r.remove(rVar);
            }
        } else if (getIntent().getBooleanExtra("show_header_view", true)) {
            this.f130129m.w(this.O1);
        }
        if (containUIC(rt2.h0.class)) {
            rt2.h0 h0Var = (rt2.h0) z.f207384a.a(this).a(rt2.h0.class);
            if (h0Var.P3().getVisibility() == 0) {
                h0Var.M3();
                st2.z zVar = new st2.z(h0Var.P3(), null, 0L, 0L, null, null, 62, null);
                h0Var.f349457x = zVar;
                zVar.run();
                h0Var.f349457x = null;
                m2.j(h0Var.f349442f, "now hide scrollbar", null);
            }
        }
        String string = galleryItem$AlbumItem.f130029e;
        if (x8.K0(string)) {
            int i16 = this.f130146v1;
            string = i16 == 3 ? getString(R.string.fia) : i16 == 1 ? getString(R.string.fi_) : getString(R.string.fib);
        }
        updateActionBarOperationAreaTxt(string);
        E7(this.f130129m.F());
        B7();
        f130121a2 = System.currentTimeMillis();
        boolean z16 = galleryItem$AlbumItem instanceof PrivateAlbumItem;
        if (z16) {
            ft2.m1 m1Var = ft2.p0.j().f233542e;
            if (m1Var != null) {
                ((ft2.f) m1Var).f233400g = true;
            }
            this.K1 = System.currentTimeMillis();
            Uri uri = n2.f233458e;
            ft2.m2.f233455a.f233460b = true;
            String str = ((PrivateAlbumItem) galleryItem$AlbumItem).f130063p.f233391c;
            if (x8.K0(str)) {
                m2.e("MicroMsg.AlbumPreviewUI", "album id is invalid.", null);
            } else {
                ft2.x0 x0VarM = ft2.p0.m();
                qt2.a aVar2 = this.f130129m;
                ProgressDialog progressDialog = this.f130130n;
                RecyclerView recyclerView = this.f130124f;
                qt2.r1 r1Var = new qt2.r1(null);
                r1Var.f339996a = this.G1;
                r1Var.f339997b = this.H1;
                x0VarM.d(new t1(str, aVar2, progressDialog, recyclerView, r1Var));
            }
        } else {
            v1 v1Var = this.J1;
            if (v1Var != null) {
                v1Var.f340061h = true;
            }
            Uri uri2 = n2.f233458e;
            n2 n2Var = ft2.m2.f233455a;
            n2Var.f233461c = true;
            n2Var.f233460b = true;
            if (this.E1) {
                z0 z0VarC7 = c7();
                if (z0VarC7 != null) {
                    ((rt2.o) z0VarC7).N3(this.A, true, galleryItem$AlbumItem.f130031g);
                }
            } else {
                String str2 = this.A;
                int i17 = this.f130146v1;
                if (str2.equals(getString(R.string.fib))) {
                    str2 = "";
                    i17 = 2;
                }
                z7(str2, i17);
            }
        }
        try {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(18269, URLEncoder.encode(z16 ? "private" : "public", ProtocolPackage.ServerEncoding), URLEncoder.encode(galleryItem$AlbumItem.f130029e, ProtocolPackage.ServerEncoding));
        } catch (Exception unused) {
        }
    }

    public final void v7(int i16, Intent intent) {
        at2.a aVar;
        m2.j("MicroMsg.AlbumPreviewUI", "setResultInternal requestCode:%s, sessionId:%s", Integer.valueOf(i16), this.f130123J);
        if (x8.K0(this.f130123J)) {
            setResult(i16, intent);
            return;
        }
        at2.b bVar = at2.b.f9109a;
        String sessionId = this.f130123J;
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        StringBuilder sb6 = new StringBuilder("dispatch: count ");
        HashMap map = at2.b.f9110b;
        sb6.append(map.size());
        m2.j("MicroMsg.AlbumResultDispatcher", sb6.toString(), null);
        WeakReference weakReference = (WeakReference) map.get(sessionId);
        if (weakReference != null && (aVar = (at2.a) weakReference.get()) != null) {
            m2.j("MicroMsg.ChattingUI.SendImgComponent", "onResult %s, resultCode:%s", sessionId, Integer.valueOf(i16));
            ((ug) aVar).j0(217, i16, intent);
        }
        bVar.a(sessionId);
    }

    public void w7(Boolean bool) {
        String string;
        String str;
        String str2;
        View viewFindViewById = findViewById(R.id.kcc);
        if (viewFindViewById == null || this.f130124f == null) {
            m2.j("MicroMsg.AlbumPreviewUI", "[showNoPermissionView] view found null, return", null);
            return;
        }
        m2.j("MicroMsg.AlbumPreviewUI", "showNoPermissionView: from sys=%b", bool);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/gallery/ui/AlbumPreviewUI", "showNoPermissionView", "(Ljava/lang/Boolean;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/gallery/ui/AlbumPreviewUI", "showNoPermissionView", "(Ljava/lang/Boolean;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f130124f.setVisibility(8);
        TextView textView = (TextView) viewFindViewById.findViewById(R.id.qr);
        TextView textView2 = (TextView) viewFindViewById.findViewById(R.id.qs);
        oj.o0(textView2.getPaint(), 0.8f);
        rt2.e eVar = (rt2.e) z.f207384a.a(this).a(rt2.e.class);
        if (bool.booleanValue()) {
            textView.setText(Build.VERSION.SDK_INT < 33 ? R.string.hc : R.string.cx7);
            textView2.setOnClickListener(new qt2.z0(this, eVar));
            return;
        }
        String str3 = "";
        if (Build.VERSION.SDK_INT < 33) {
            ((yt4.e1) ((n0) bv4.n0.c(n0.class))).getClass();
            String strC = BusinessStackRecorder.f182699f.c();
            if (strC != null && (str2 = (String) zt4.i.f447427d.get(strC)) != null) {
                str3 = str2;
            }
            string = getString(R.string.ha, str3);
        } else {
            ((yt4.e1) ((n0) bv4.n0.c(n0.class))).getClass();
            String strC2 = BusinessStackRecorder.f182699f.c();
            if (strC2 != null && (str = (String) zt4.i.f447427d.get(strC2)) != null) {
                str3 = str;
            }
            string = getString(R.string.cx6, str3);
        }
        textView.setText(string);
        textView2.setOnClickListener(new a1(this));
    }

    public boolean x7() {
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        AppCompatActivity context = getContext();
        ((f) jVar).getClass();
        if (yn.e.b(context)) {
            m2.j("MicroMsg.AlbumPreviewUI", "showSmartGalleryEntry without FULL_MEDIA_PERMISSION.", null);
            return false;
        }
        String strFa = ((oy1.e) ((e0) bv4.n0.c(e0.class))).Fa(d0.clicfg_smart_gallery_black_list, "", true);
        String lowerCase = Build.MANUFACTURER.toLowerCase();
        String lowerCase2 = vn.w0.m().toLowerCase();
        m2.j("MicroMsg.AlbumPreviewUI", "pennqin, manufacturer: %s, model: %s, smartGalleryBlackList: %s.", lowerCase, lowerCase2, strFa);
        return (strFa.contains(lowerCase) || strFa.contains(lowerCase2) || "album_business_bubble_media_by_jsapi_chooseimage".equals(this.Y) || "album_business_bubble_media_by_jsapi_choosevideo".equals(this.Y)) ? false : true;
    }

    public void z7(String str, int i16) {
        this.K1 = System.currentTimeMillis();
        m2.j("MicroMsg.AlbumPreviewUI", "startQueryMediaInAlbum:ticket=%s, folderHash=%d, queryAlbumType=%d", Long.valueOf(this.K1), Integer.valueOf(str == null ? -1 : str.hashCode()), Integer.valueOf(i16));
        AppCompatActivity activity = getContext();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((rt2.p0) z.f207384a.a(activity).a(rt2.p0.class)).L3(String.valueOf(this.K1), str);
        ft2.p0.j().e(str, i16, this.K1);
    }
}

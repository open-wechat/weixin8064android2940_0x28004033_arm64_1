package com.tencent.mm.plugin.gallery.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import at2.m;
import aw0.b3;
import bt2.c;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.cache.ArtistCacheManager;
import com.tencent.mm.component.api.jumper.UICustomParam;
import com.tencent.mm.plugin.gallery.model.GalleryItem$ImageMediaItem;
import com.tencent.mm.plugin.gallery.model.GalleryItem$LivePhotoMediaItem;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.gallery.model.GalleryItem$VideoMediaItem;
import com.tencent.mm.plugin.gallery.ui.ImagePreviewUI;
import com.tencent.mm.plugin.gallery.ui.uic.ImagePreviewEventUIC;
import com.tencent.mm.plugin.gallery.view.ImagePreviewViewPager;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.jumper.VideoCaptureReportInfo;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.MMViewPager;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.dialog.r1;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.ui.xa;
import com.tencent.mm.vfs.w6;
import dt2.j;
import et2.n;
import et2.o;
import ft2.p0;
import ft2.q2;
import gt2.f0;
import iw1.c0;
import iw1.d0;
import iw1.e0;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import jp1.u;
import k80.f;
import lp1.g;
import mu0.r;
import oc4.b0;
import oh5.l;
import oy1.e;
import p55.d;
import ph5.z;
import q90.h4;
import q90.t4;
import qt2.b5;
import qt2.d4;
import qt2.g3;
import qt2.g4;
import qt2.i3;
import qt2.i4;
import qt2.k3$$f;
import qt2.k4;
import qt2.s2;
import qt2.w1;
import qt2.w3;
import r90.f4;
import r90.p4;
import rd5.t0;
import rg0.j1;
import rt2.d1;
import rt2.f1;
import rt2.i1;
import rt2.l1;
import rt2.m1;
import st2.a0;
import tt2.i;
import tw4.a;
import vh3.h;
import wn4.b;
import y10.j0;

@a(19)
@d(0)
/* loaded from: classes10.dex */
public class ImagePreviewUI extends MMActivity {
    public static final /* synthetic */ int S1 = 0;
    public e4 A;
    public int B;
    public boolean C;
    public f1 C1;
    public d1 D1;
    public WeImageView E;
    public i1 E1;
    public boolean F;
    public l1 F1;
    public TextView G;
    public ViewGroup H;
    public ViewGroup I;
    public String K1;
    public String L1;
    public String P1;
    public TextView Q;
    public TextView R;
    public String R1;
    public TextView S;
    public TextView T;
    public View U;
    public TextView V;
    public ProgressBar W;
    public String X;
    public int Y;
    public int Z;

    /* renamed from: e */
    public i f130175e;

    /* renamed from: f */
    public s2 f130176f;

    /* renamed from: g */
    public RecyclerView f130177g;

    /* renamed from: h */
    public ArrayList f130178h;

    /* renamed from: i */
    public ArrayList f130179i;

    /* renamed from: l1 */
    public String f130180l1;

    /* renamed from: n */
    public ArrayList f130182n;

    /* renamed from: o */
    public ArrayList f130183o;

    /* renamed from: p */
    public Integer f130184p;

    /* renamed from: p1 */
    public String f130186p1;

    /* renamed from: q */
    public boolean f130187q;

    /* renamed from: q1 */
    public boolean f130188q1;

    /* renamed from: r */
    public boolean f130189r;

    /* renamed from: r1 */
    public boolean f130190r1;

    /* renamed from: s */
    public boolean f130191s;

    /* renamed from: s1 */
    public boolean f130192s1;

    /* renamed from: t */
    public boolean f130193t;

    /* renamed from: t1 */
    public boolean f130194t1;

    /* renamed from: u */
    public boolean f130195u;

    /* renamed from: v */
    public View f130197v;

    /* renamed from: w */
    public WeImageView f130199w;

    /* renamed from: w1 */
    public boolean f130200w1;

    /* renamed from: x */
    public TextView f130201x;

    /* renamed from: y */
    public TextView f130204y;

    /* renamed from: z */
    public TextView f130207z;

    /* renamed from: m */
    public final Map f130181m = new HashMap();
    public float D = 0.0f;

    /* renamed from: J */
    public boolean f130174J = true;
    public boolean K = true;
    public boolean L = true;
    public int M = 0;
    public long N = 0;
    public int P = 10;

    /* renamed from: p0 */
    public boolean f130185p0 = false;

    /* renamed from: x0 */
    public int f130202x0 = 0;

    /* renamed from: y0 */
    public final SimpleDateFormat f130205y0 = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault());

    /* renamed from: u1 */
    public boolean f130196u1 = false;

    /* renamed from: v1 */
    public boolean f130198v1 = false;

    /* renamed from: x1 */
    public boolean f130203x1 = false;

    /* renamed from: y1 */
    public b f130206y1 = null;

    /* renamed from: z1 */
    public boolean f130208z1 = false;
    public boolean A1 = false;
    public boolean B1 = true;
    public final boolean G1 = ((e) ((e0) n0.c(e0.class))).Na(c0.clicfg_album_saveinstance_enable, false);
    public final o H1 = new w3(this);
    public boolean I1 = false;
    public ft2.n0 J1 = null;
    public String M1 = "";
    public final HashMap N1 = new HashMap();
    public int O1 = 300000;
    public int Q1 = 1000;

    public static GalleryItem$MediaItem K6(ImagePreviewUI imagePreviewUI) {
        String strI = imagePreviewUI.f130176f.i(imagePreviewUI.f130184p.intValue());
        m2.j("MicroMsg.ImagePreviewUI", "getCurrentMediaItem >> postion: %d path: %s", imagePreviewUI.f130184p, strI);
        if (TextUtils.isEmpty(strI)) {
            return null;
        }
        return p0.e(strI);
    }

    public final void L6(boolean z16) {
        if (this.f130183o == null || !b3.s() || this.M != 3 || !this.f130189r) {
            O6(true);
            return;
        }
        Iterator it = this.f130183o.iterator();
        while (it.hasNext()) {
            GalleryItem$MediaItem galleryItem$MediaItem = (GalleryItem$MediaItem) it.next();
            long jL = w6.l(galleryItem$MediaItem.f130043d);
            if (galleryItem$MediaItem.getType() == 2 && jL > a0.h()) {
                O6(false);
                if (z16) {
                    d7(getString(R.string.fhq, a0.e(a0.h())));
                    return;
                }
                return;
            }
            if (galleryItem$MediaItem.getType() == 1) {
                if (jL > ((at2.i) ((j0) n0.c(j0.class))).fa(getIntent().getStringExtra("GalleryUI_ToUser"))) {
                    O6(false);
                    if (z16) {
                        d7(getString(R.string.fhp, a0.e(((at2.i) ((j0) n0.c(j0.class))).fa(getIntent().getStringExtra("GalleryUI_ToUser")))));
                        return;
                    }
                    return;
                }
            }
        }
    }

    public final void M6(final Intent intent, final boolean z16, final boolean z17) throws ClassNotFoundException {
        f0 f0Var;
        int i16;
        final boolean z18;
        GalleryItem$MediaItem galleryItem$MediaItem;
        Boolean bool;
        Iterator it;
        c cVar;
        LinkedHashSet linkedHashSetL;
        Iterator it5;
        Boolean bool2 = Boolean.TRUE;
        intent.putExtra("CropImage_Compress_Img", z16 ? true : z17);
        ArrayList arrayListQ6 = Q6();
        if (z16 || this.f130192s1) {
            p0.d(arrayListQ6);
        }
        ArrayList<String> arrayList = new ArrayList<>();
        ArrayList<String> arrayList2 = new ArrayList<>();
        ArrayList<String> arrayList3 = new ArrayList<>();
        ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>();
        intent.putExtra("KSEGMENTMEDIAEDITID", this.M1);
        if (arrayListQ6 == null || arrayListQ6.size() <= 0) {
            m2.j("MicroMsg.ImagePreviewUI", "no img selected. keep current ui.", null);
            return;
        }
        Iterator it6 = arrayListQ6.iterator();
        while (true) {
            boolean zHasNext = it6.hasNext();
            f0Var = f0.f255782a;
            if (!zHasNext) {
                break;
            }
            String str = (String) it6.next();
            GalleryItem$MediaItem galleryItem$MediaItemE = p0.e(str);
            if (galleryItem$MediaItemE != null) {
                galleryItem$MediaItem = galleryItem$MediaItemE;
            } else if (str == null || (linkedHashSetL = p0.l()) == null || (it5 = linkedHashSetL.iterator()) == null) {
                galleryItem$MediaItem = null;
            } else {
                while (it5.hasNext()) {
                    galleryItem$MediaItem = (GalleryItem$MediaItem) it5.next();
                    if (str.equals(galleryItem$MediaItem.f130043d)) {
                        break;
                    }
                }
                galleryItem$MediaItem = null;
            }
            if (galleryItem$MediaItem != null) {
                it = it6;
                if (galleryItem$MediaItem.getType() == 6) {
                    GalleryItem$LivePhotoMediaItem galleryItem$LivePhotoMediaItem = (GalleryItem$LivePhotoMediaItem) galleryItem$MediaItem;
                    bool = bool2;
                    m2.j("MicroMsg.ImagePreviewUI", "select type is LivePhoto >> isValid: %d, state: %d, mediaId: %d", Integer.valueOf(galleryItem$LivePhotoMediaItem.D), Integer.valueOf(galleryItem$LivePhotoMediaItem.f130039w), Long.valueOf(galleryItem$LivePhotoMediaItem.f130047h));
                    AppCompatActivity context = getContext();
                    kotlin.jvm.internal.o.g(context, "context");
                    if (galleryItem$LivePhotoMediaItem.D == 1 && galleryItem$LivePhotoMediaItem.f130039w == 1) {
                        cVar = new c(true, "");
                    } else {
                        String strD = kk3.c0.f290904a.d(context, null, galleryItem$LivePhotoMediaItem.f130046g, f0Var.b(galleryItem$LivePhotoMediaItem), f0Var.c(galleryItem$LivePhotoMediaItem));
                        cVar = new c(false, strD != null ? strD : "");
                    }
                    if (cVar.f17769a) {
                        arrayList4.add(galleryItem$LivePhotoMediaItem);
                    } else {
                        String str2 = cVar.f17770b;
                        if (str2.isEmpty()) {
                            m2.e("MicroMsg.ImagePreviewUI", "getFinalPath isEmpty", null);
                        } else {
                            arrayList.add(str2);
                            arrayList3.add(str2);
                            GalleryItem$ImageMediaItem galleryItem$ImageMediaItem = (GalleryItem$ImageMediaItem) GalleryItem$MediaItem.b(1, galleryItem$MediaItem.f130047h, cVar.f17770b, "", "");
                            galleryItem$ImageMediaItem.f130037u = 1;
                            arrayList4.add(galleryItem$ImageMediaItem);
                        }
                    }
                    bool2 = bool;
                    it6 = it;
                } else {
                    bool = bool2;
                }
            } else {
                bool = bool2;
                it = it6;
            }
            if (galleryItem$MediaItem == null || galleryItem$MediaItem.getType() != 2) {
                if (galleryItem$MediaItem != null && galleryItem$MediaItem.getType() != 2 && galleryItem$MediaItem.f130051o.equals("edit") && !x8.K0(galleryItem$MediaItem.f130045f)) {
                    str = galleryItem$MediaItem.f130045f;
                }
                String strD2 = str;
                if (galleryItem$MediaItem != null) {
                    strD2 = kk3.c0.f290904a.d(getContext(), null, strD2, f0Var.b(galleryItem$MediaItem), f0Var.c(galleryItem$MediaItem));
                }
                String str3 = strD2;
                arrayList.add(str3);
                arrayList3.add(str3);
                arrayList4.add(GalleryItem$MediaItem.b(1, 0L, str3, "", ""));
            } else {
                Uri uriC = f0Var.c(galleryItem$MediaItem);
                String strB = f0Var.b(galleryItem$MediaItem);
                if (galleryItem$MediaItem.f130051o.equals("video_edit")) {
                    str = galleryItem$MediaItem.f130043d;
                }
                String strH = kk3.c0.f290904a.h(getContext(), null, str, strB, uriC);
                arrayList2.add(strH);
                arrayList3.add(strH);
            }
            bool2 = bool;
            it6 = it;
        }
        Boolean bool3 = bool2;
        m2.j("MicroMsg.ImagePreviewUI", "dealWithSend, enableVLog:%s, forTimeline:%s,mixMediaList size:%d", Boolean.valueOf(this.f130185p0), Boolean.valueOf(z16), Integer.valueOf(arrayList3.size()));
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        int[] iArr = new int[this.B];
        ArrayList arrayList7 = this.f130183o;
        if (arrayList7 != null) {
            Iterator it7 = arrayList7.iterator();
            int i17 = 0;
            while (it7.hasNext()) {
                Iterator it8 = it7;
                GalleryItem$MediaItem galleryItem$MediaItem2 = (GalleryItem$MediaItem) it7.next();
                Uri uriC2 = f0Var.c(galleryItem$MediaItem2);
                String strB2 = f0Var.b(galleryItem$MediaItem2);
                Boolean bool4 = bool3;
                ArrayList<? extends Parcelable> arrayList8 = arrayList4;
                if (galleryItem$MediaItem2.getType() == 1) {
                    if (!galleryItem$MediaItem2.f130051o.equals("edit") || x8.K0(galleryItem$MediaItem2.f130045f)) {
                        arrayList5.add(kk3.c0.f290904a.d(getContext(), null, galleryItem$MediaItem2.f130043d, strB2, uriC2));
                    } else {
                        arrayList5.add(galleryItem$MediaItem2.f130045f);
                    }
                    iArr[i17] = 1;
                    i17++;
                } else if (galleryItem$MediaItem2.getType() == 2) {
                    arrayList6.add(kk3.c0.f290904a.h(getContext(), null, galleryItem$MediaItem2.f130043d, strB2, uriC2));
                    iArr[i17] = 2;
                    i17++;
                } else if (galleryItem$MediaItem2.getType() == 6) {
                    arrayList5.add(kk3.c0.f290904a.d(getContext(), null, galleryItem$MediaItem2.n(), strB2, uriC2));
                    iArr[i17] = 1;
                    i17++;
                }
                bool3 = bool4;
                it7 = it8;
                arrayList4 = arrayList8;
            }
        }
        ArrayList<? extends Parcelable> arrayList9 = arrayList4;
        Boolean bool5 = bool3;
        if (this.f130185p0 && a0.j(this.f130183o, true)) {
            m2.j("MicroMsg.ImagePreviewUI", "try send vlog, videoList:%s, imageList:%s", Integer.valueOf(arrayList6.size()), Integer.valueOf(arrayList5.size()));
            if (h.f381799l.a(-1, arrayList5, arrayList6) == 4) {
                VLogPreloadUI.f130236e.a(this, arrayList6, arrayList5, iArr, null);
                return;
            }
        }
        ArrayList arrayList10 = new ArrayList();
        if (this.f130188q1) {
            ArrayList arrayList11 = this.f130183o;
            if (arrayList11 != null) {
                Iterator it9 = arrayList11.iterator();
                while (it9.hasNext()) {
                    GalleryItem$MediaItem galleryItem$MediaItem3 = (GalleryItem$MediaItem) it9.next();
                    if (galleryItem$MediaItem3 != null) {
                        GalleryItem$MediaItem galleryItem$MediaItemF = p0.f(galleryItem$MediaItem3.f130043d);
                        if (galleryItem$MediaItemF == null) {
                            arrayList10.add(galleryItem$MediaItem3);
                        } else {
                            arrayList10.add(galleryItem$MediaItemF);
                        }
                    }
                }
            }
        } else {
            arrayList10 = this.f130183o;
        }
        if (this.f130208z1) {
            if (z16) {
                z18 = z17;
                if (n.f223850d.e(arrayList10, new di5.a() { // from class: qt2.k3$$g
                    @Override // di5.a
                    public final Object invoke() throws ClassNotFoundException {
                        int i18 = ImagePreviewUI.S1;
                        this.f339896d.M6(intent, z16, z18);
                        return null;
                    }
                })) {
                    S6();
                    return;
                }
            } else {
                z18 = z17;
            }
            if (z16 && n.f223850d.e(arrayList10, new di5.a() { // from class: qt2.k3$$h
                @Override // di5.a
                public final Object invoke() throws ClassNotFoundException {
                    int i18 = ImagePreviewUI.S1;
                    this.f339900d.M6(intent, z16, z18);
                    return null;
                }
            })) {
                S6();
                return;
            }
        } else {
            j jVar = j.f215977a;
            if (z16 && jVar.b(arrayList10, new di5.a() { // from class: qt2.k3$$i
                @Override // di5.a
                public final Object invoke() throws ClassNotFoundException {
                    int i18 = ImagePreviewUI.S1;
                    this.f339904d.M6(intent, z16, z17);
                    return null;
                }
            })) {
                S6();
                return;
            } else if (z16 && jVar.b(arrayList10, new di5.a() { // from class: qt2.k3$$j
                @Override // di5.a
                public final Object invoke() throws ClassNotFoundException {
                    int i18 = ImagePreviewUI.S1;
                    this.f339908d.M6(intent, z16, z17);
                    return null;
                }
            })) {
                S6();
                return;
            }
        }
        boolean z19 = p0.j().f233543f == 14;
        if ((z16 || z19) && arrayList.size() == 0 && arrayList2.size() == 1) {
            int intExtra = (getIntent().getIntExtra("key_edit_video_max_time_length", 10) * 1000) + 500;
            m2.j("MicroMsg.ImagePreviewUI", "maxDuration=%s", Integer.valueOf(intExtra));
            GalleryItem$MediaItem galleryItem$MediaItemE2 = p0.e(arrayList2.get(0));
            if (galleryItem$MediaItemE2 != null && (galleryItem$MediaItemE2 instanceof GalleryItem$VideoMediaItem)) {
                GalleryItem$VideoMediaItem galleryItem$VideoMediaItem = (GalleryItem$VideoMediaItem) galleryItem$MediaItemE2;
                if (galleryItem$VideoMediaItem.f130059w != -1) {
                    Uri uriC3 = f0Var.c(galleryItem$MediaItemE2);
                    String strB3 = f0Var.b(galleryItem$MediaItemE2);
                    ArrayList arrayList12 = new ArrayList();
                    arrayList12.add(kk3.c0.f290904a.h(getContext(), null, galleryItem$MediaItemE2.f130043d, strB3, uriC3));
                    p0.d(arrayList12);
                    Intent intent2 = new Intent();
                    intent2.putExtra("K_SEGMENTVIDEOPATH", galleryItem$MediaItemE2.f130043d);
                    intent2.putExtra("KSEGMENTVIDEOTHUMBPATH", galleryItem$MediaItemE2.f130046g);
                    if (!z16) {
                        setResult(-1, intent2);
                        finish();
                        return;
                    }
                    m2.j("MicroMsg.ImagePreviewUI", "goto edit video path:%s", galleryItem$VideoMediaItem.f130043d);
                    l lVarSa = ((t4) ((p4) n0.c(p4.class))).sa();
                    Object obj = lVarSa.f319907d;
                    Object obj2 = lVarSa.f319908e;
                    m2.j("MicroMsg.ImagePreviewUI", "edit video path:%s thumb path:%s", obj, obj2);
                    RecordConfigProvider recordConfigProviderAa = ((h4) ((f4) n0.c(f4.class))).aa(galleryItem$VideoMediaItem.f130043d, intExtra, (String) obj, (String) obj2, 35, Q6());
                    recordConfigProviderAa.f146462n = r.Ka().Ra();
                    if (this.f130200w1) {
                        recordConfigProviderAa.M.putInt("KEY_TEC_REPORTRemuxHevcEncode_SCENE", 65);
                    }
                    UICustomParam uICustomParam = new UICustomParam((go.a) null);
                    HashMap map = (HashMap) uICustomParam.f61692h;
                    map.put("plugin_filter", Boolean.TRUE);
                    map.put("plugin_poi", bool5);
                    map.put("plugin_tip", bool5);
                    map.put("plugin_menu", bool5);
                    recordConfigProviderAa.f146463o = uICustomParam;
                    if (galleryItem$VideoMediaItem.f130059w >= (this.P * 1000) + 500) {
                        this.f130196u1 = true;
                        gi3.i.f247264a.f(getContext(), 4370, R.anim.e0, -1, recordConfigProviderAa, 2, 0);
                        return;
                    }
                    boolean zContains = ((ArrayList) p0.i().f233493l).contains(galleryItem$VideoMediaItem.f130043d);
                    m2.j("MicroMsg.ImagePreviewUI", "haveDoEdit = " + zContains, null);
                    if (zContains) {
                        setResult(-1, intent2);
                        finish();
                        return;
                    } else {
                        ((b0) ((f) n0.c(f.class))).da(this, 4370, recordConfigProviderAa);
                        this.f130198v1 = true;
                        return;
                    }
                }
            }
            m2.e("MicroMsg.ImagePreviewUI", "dealWithSend VideoMediaItem not found.", null);
        }
        if (this.f130206y1 != null) {
            Iterator<String> it10 = arrayList3.iterator();
            while (it10.hasNext()) {
                String next = it10.next();
                if (arrayList.contains(next)) {
                    i16 = 1;
                    break;
                } else if (arrayList2.contains(next)) {
                    i16 = 2;
                    break;
                }
            }
            i16 = 0;
        } else {
            i16 = 0;
        }
        m2.j("MicroMsg.ImagePreviewUI", "dealWithSend  quoteTarget:%d", Integer.valueOf(i16));
        b bVar = this.f130206y1;
        if (bVar != null) {
            m45.d.b(intent, "key_quote_extcommon", bVar, new m45.h());
        }
        intent.putExtra("key_quote_msg_target", i16);
        intent.putStringArrayListExtra("CropImage_OutputPath_List", arrayList);
        intent.putStringArrayListExtra("key_select_video_list", arrayList2);
        intent.putStringArrayListExtra("key_select_mix_media_list", arrayList3);
        intent.putParcelableArrayListExtra("key_select_multi_pic_item", arrayList9);
        boolean booleanExtra = getIntent().getBooleanExtra("isTakePhoto", false);
        at2.n nVar = m.f9124a;
        nVar.f9138n = this.A1 ? 1 : 0;
        nVar.f9134j = arrayList5.size();
        nVar.f9135k = arrayList6.size();
        nVar.f9139o = 1;
        p0.i().f233489h.size();
        a0.o(11610, (this.L ? 3 : 2) + "," + p0.i().f233489h.size());
        p0.i().f233489h.clear();
        intent.getBooleanExtra("isPreviewPhoto", false);
        intent.putExtra("isTakePhoto", booleanExtra);
        String stringExtra = getIntent().getStringExtra("GalleryUI_ToUser");
        if (x8.K0(getIntent().getStringExtra("GalleryUI_FromUser")) || "medianote".equals(stringExtra)) {
            setResult(-1, intent);
            finish();
            return;
        }
        if (SystemClock.elapsedRealtime() - this.N < 1000) {
            m2.s("MicroMsg.ImagePreviewUI", "sendimg btn event frequence limit", null);
            return;
        }
        this.N = SystemClock.elapsedRealtime();
        m2.j("MicroMsg.ImagePreviewUI", "switch to SendImgProxyUI", null);
        if (!this.A1) {
            intent.setClassName(this, "com.tencent.mm.ui.chatting.SendImgProxyUI");
            intent.putExtra("GalleryUI_FromUser", getIntent().getStringExtra("GalleryUI_FromUser"));
            intent.putExtra("GalleryUI_ToUser", getIntent().getStringExtra("GalleryUI_ToUser"));
            intent.putExtra("isSelectAlbum", getIntent().getBooleanExtra("isSelectAlbum", false));
            intent.putExtra("CropImage_limit_Img_Size", ((at2.i) ((j0) n0.c(j0.class))).fa(getIntent().getStringExtra("GalleryUI_ToUser")));
            startActivityForResult(intent, 4369);
            return;
        }
        intent.setClassName(this, "com.tencent.mm.ui.chatting.SendImgProxyUI");
        intent.putExtra("GalleryUI_FromUser", getIntent().getStringExtra("GalleryUI_FromUser"));
        intent.putExtra("GalleryUI_ToUser", getIntent().getStringExtra("GalleryUI_ToUser"));
        intent.putExtra("key_select_media_idex_list", iArr);
        intent.putExtra("isSelectAlbum", getIntent().getBooleanExtra("isSelectAlbum", false));
        intent.putExtra("CropImage_limit_Img_Size", ((at2.i) ((j0) n0.c(j0.class))).fa(getIntent().getStringExtra("GalleryUI_ToUser")));
        m2.j("MicroMsg.ImagePreviewUI", "QUERY_TYPE_IMAGE_AND_VIDEO switch to SendImgProxyUI, send img size: %d, video size: %d", Integer.valueOf(arrayList.size()), Integer.valueOf(arrayList2.size()));
        startActivityForResult(intent, 4382);
    }

    public final void N6() {
        e4 e4Var = this.A;
        if (e4Var != null && !e4Var.e()) {
            this.A.d();
            return;
        }
        e4 e4Var2 = new e4(new qt2.e4(this), false);
        this.A = e4Var2;
        e4Var2.c(350L, 350L);
    }

    public void O6(boolean z16) {
        f1 f1Var = this.C1;
        if (f1Var != null) {
            f1Var.q3(z16);
        }
    }

    public final int P6() {
        return p0.j().f233543f == 15 ? R.raw.checkbox_selected_game : p0.j().f233543f == 28 ? R.raw.checkbox_selected_finder_live : R.raw.checkbox_selected_small;
    }

    public final ArrayList Q6() {
        if (this.f130187q) {
            return this.f130182n;
        }
        if (this.f130182n == null) {
            return new ArrayList(1);
        }
        ArrayList arrayList = new ArrayList(this.f130182n.size());
        Iterator it = this.f130178h.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (this.f130182n.contains(str)) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    public final String R6() {
        return this.C1.I3(this, p0.j().f233543f, this.f130182n.size(), this.B, this.X, this.A1, this.f130183o);
    }

    public final void S6() {
        Intent intent = new Intent();
        intent.putExtra("CropImage_Compress_Img", this.L ? true : !this.f130189r);
        intent.putStringArrayListExtra("preview_image_list", Q6());
        intent.putExtra("show_photo_edit_tip", this.I1);
        setResult(0, intent);
        finish();
    }

    public final void T6() {
        if (this.C) {
            m2.j("MicroMsg.ImagePreviewUI", "hideVideoEditUI", null);
            this.R.setVisibility(8);
            this.V.setVisibility(8);
            this.S.setVisibility(8);
            this.f130207z.setVisibility(4);
            this.H.setVisibility(0);
            this.f130199w.setVisibility(4);
            this.f130201x.setVisibility(4);
            this.f130204y.setVisibility(4);
            return;
        }
        if (V6() && this.f130188q1) {
            V6();
            this.R.setVisibility(8);
            this.V.setVisibility(8);
            this.S.setVisibility(8);
            this.f130207z.setVisibility(0);
            this.H.setVisibility(0);
            this.f130199w.setVisibility(4);
            this.f130201x.setVisibility(4);
            this.f130204y.setVisibility(4);
        }
    }

    public final void U6(boolean z16) {
        RecordConfigProvider recordConfigProviderB = RecordConfigProvider.b(x8.K0(this.L1) ? this.K1 : this.L1, "");
        int iX6 = X6();
        recordConfigProviderB.F = iX6;
        VideoCaptureReportInfo videoCaptureReportInfo = new VideoCaptureReportInfo();
        ri3.e eVar = ri3.e.f346385a;
        if (iX6 == 2) {
            recordConfigProviderB.f146474z = false;
            videoCaptureReportInfo.f146476d = 1;
            if (V6() && this.f130188q1) {
                videoCaptureReportInfo.f146476d = 10;
            }
            eVar.a(recordConfigProviderB);
        } else if (iX6 == 1) {
            videoCaptureReportInfo.f146476d = 3;
            recordConfigProviderB.f146474z = false;
            eVar.a(recordConfigProviderB);
        }
        recordConfigProviderB.I = videoCaptureReportInfo;
        if (this.f130200w1) {
            recordConfigProviderB.M.putInt("KEY_TEC_REPORTRemuxHevcEncode_SCENE", 65);
        }
        UICustomParam uICustomParam = new UICustomParam((go.a) null);
        Map map = uICustomParam.f61692h;
        ((HashMap) map).put("plugin_filter", Boolean.TRUE);
        ((HashMap) map).put("plugin_poi", true);
        ((HashMap) map).put("plugin_tip", true);
        ((HashMap) map).put("plugin_menu", true);
        recordConfigProviderB.f146463o = uICustomParam;
        if (!this.f130194t1) {
            g.f299044a.j("SnsPublishProcess", "actionTrace_", 5, u.f281698f);
            this.f130194t1 = true;
        }
        gi3.i.f247264a.f(getContext(), 4372, R.anim.e0, -1, recordConfigProviderB, 1, 1);
    }

    public final boolean V6() {
        if (this.f130208z1) {
            return n.f223864u && n.f223850d.d();
        }
        dt2.c cVar = j.f215978b;
        if (cVar != null && cVar.f215962f) {
            return cVar != null && cVar.a();
        }
        return false;
    }

    public final void W6(int i16, int i17, String str, int i18) {
        int iIndexOf;
        boolean z16;
        m2.j("MicroMsg.ImagePreviewUI", "count:%s selectPosition:%s", Integer.valueOf(i16), Integer.valueOf(i17));
        if (-1 != i17 && !this.f130187q) {
            this.f130177g.getAdapter().notifyItemChanged(i17, Integer.valueOf(i17));
        } else if (-1 != i17) {
            if (i18 == 0 && i16 > 0) {
                ((b5) this.f130177g.getAdapter()).f339744h.add(str);
                b5 b5Var = (b5) this.f130177g.getAdapter();
                int i19 = i16 - 1;
                int iIntValue = this.f130184p.intValue();
                b5Var.f339752s = i19;
                b5Var.f339751r = iIntValue;
                this.f130177g.getAdapter().notifyItemInserted(i19);
                RecyclerView recyclerView = this.f130177g;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(i19));
                Collections.reverse(arrayList);
                ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/gallery/ui/ImagePreviewUI", "notifyRecycleViewWhenSelected", "(IILjava/lang/String;I)V", "Undefined", "smoothScrollToPosition", "(I)V");
                recyclerView.b1(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(recyclerView, "com/tencent/mm/plugin/gallery/ui/ImagePreviewUI", "notifyRecycleViewWhenSelected", "(IILjava/lang/String;I)V", "Undefined", "smoothScrollToPosition", "(I)V");
            } else if (i18 == 1 && -1 != (iIndexOf = ((b5) this.f130177g.getAdapter()).f339744h.indexOf(str))) {
                ((b5) this.f130177g.getAdapter()).f339744h.remove(iIndexOf);
                this.f130177g.getAdapter().notifyItemRemoved(iIndexOf);
            }
        }
        boolean z17 = p0.j().f233543f == 13;
        GalleryItem$MediaItem galleryItem$MediaItemK = this.f130176f.k(this.f130184p.intValue());
        boolean z18 = 26 == p0.j().f233543f || i16 == 0 || (((this.L && !this.f130185p0) || z17) && this.f130176f != null && galleryItem$MediaItemK != null && galleryItem$MediaItemK.getType() == 2);
        boolean z19 = this.f130208z1;
        if (z19) {
            z16 = n.f223864u;
        } else {
            dt2.c cVar = j.f215978b;
            z16 = cVar != null && cVar.f215962f;
        }
        if (z16) {
            if (z19) {
                n.f223850d.k(this.f130183o);
            } else {
                j.f215977a.d(this.f130183o);
            }
            z18 = false;
        }
        m2.j("MicroMsg.ImagePreviewUI", "gonePreview:%s", Boolean.valueOf(z18));
        if (z18) {
            boolean z26 = this.f130177g.getVisibility() == 0;
            this.f130177g.setVisibility(8);
            if (z26) {
                this.f130177g.post(new Runnable() { // from class: qt2.k3$$b
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f339892d.f130176f.l();
                    }
                });
            }
        } else {
            boolean z27 = this.f130177g.getVisibility() == 8;
            this.f130177g.setVisibility(0);
            if (z27) {
                this.f130177g.post(new Runnable() { // from class: qt2.k3$$c
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f339893d.f130176f.l();
                    }
                });
            }
        }
        if (galleryItem$MediaItemK == null || galleryItem$MediaItemK.getType() == 2) {
            return;
        }
        try {
            String stringExtra = getIntent().getStringExtra("GalleryUI_FromUser");
            a0.k(galleryItem$MediaItemK.f130047h, galleryItem$MediaItemK.f130043d, stringExtra, this.L || !this.f130189r, 0, i18 == 0, galleryItem$MediaItemK);
            a0.p(this, galleryItem$MediaItemK.f130047h, galleryItem$MediaItemK.f130043d, stringExtra, this.L || !this.f130189r, 0, i18 == 0);
        } catch (Exception unused) {
        }
    }

    public int X6() {
        int i16 = p0.j().f233543f;
        if (i16 == 3) {
            return 1;
        }
        if (i16 != 4) {
            return i16;
        }
        return 2;
    }

    public void Y6() {
        if (this.f130183o == null || this.f130179i == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.f130183o);
        ArrayList arrayList2 = new ArrayList(this.f130179i);
        if (b3.s()) {
            int i16 = this.M;
            if ((i16 == 3 || i16 == 16) && this.f130189r) {
                ((t0) t0.f344539d).g(new d4(this, arrayList2, arrayList));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0177 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0196  */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v78 */
    /* JADX WARN: Type inference failed for: r1v79 */
    /* JADX WARN: Type inference failed for: r1v80 */
    /* JADX WARN: Type inference failed for: r1v81 */
    /* JADX WARN: Type inference failed for: r1v82 */
    /* JADX WARN: Type inference failed for: r1v83 */
    /* JADX WARN: Type inference failed for: r1v85 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Z6(java.lang.String r12) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 986
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.gallery.ui.ImagePreviewUI.Z6(java.lang.String):void");
    }

    public final void a7(GalleryItem$MediaItem galleryItem$MediaItem) {
        String str;
        if (galleryItem$MediaItem == null) {
            return;
        }
        String str2 = this.f130205y0.format(new Date(galleryItem$MediaItem.f130048i));
        if (2 == galleryItem$MediaItem.getType()) {
            str = is4.a.r(this, R.string.fjt) + str2;
        } else if (6 == galleryItem$MediaItem.getType()) {
            str = is4.a.r(this, R.string.fjo) + str2;
        } else {
            str = is4.a.r(this, R.string.nvm) + str2;
        }
        i iVar = this.f130175e;
        if (iVar.a()) {
            MMViewPager mMViewPager = iVar.f366983b;
            if (mMViewPager == null) {
                return;
            }
            mMViewPager.setContentDescription(str);
            return;
        }
        ImagePreviewViewPager imagePreviewViewPager = iVar.f366984c;
        if (imagePreviewViewPager == null) {
            return;
        }
        imagePreviewViewPager.setContentDescription(str);
    }

    public void b7(boolean z16) {
        View viewFindViewById;
        if (this.f130174J) {
            viewFindViewById = findViewById(R.id.cng);
        } else {
            viewFindViewById = findViewById(R.id.ghw);
            if (p0.j().f233543f == 15) {
                return;
            }
        }
        if (viewFindViewById == null) {
            Object[] objArr = new Object[2];
            objArr[0] = this.f130174J ? "normal" : "edit_tips";
            objArr[1] = Boolean.valueOf(z16);
            m2.s("MicroMsg.ImagePreviewUI", "set footer[%s] visibility[%B], but footerbar null", objArr);
            return;
        }
        if (z16 && viewFindViewById.getVisibility() == 0) {
            return;
        }
        if (z16 || viewFindViewById.getVisibility() != 8) {
            if (this.C && !this.f130174J) {
                m2.j("MicroMsg.ImagePreviewUI", "setFooterVisibility hideVideoEditButton", null);
                z16 = false;
            }
            if (z16) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/gallery/ui/ImagePreviewUI", "setFooterVisibility", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/gallery/ui/ImagePreviewUI", "setFooterVisibility", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.startAnimation(AnimationUtils.loadAnimation(this, R.anim.bc));
            } else {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/gallery/ui/ImagePreviewUI", "setFooterVisibility", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/gallery/ui/ImagePreviewUI", "setFooterVisibility", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.startAnimation(AnimationUtils.loadAnimation(this, R.anim.bd));
            }
            if (z16 && this.f130177g.getVisibility() == 8 && this.f130182n.size() > 0 && 26 != p0.j().f233543f) {
                this.f130177g.setVisibility(0);
                this.f130177g.startAnimation(AnimationUtils.loadAnimation(this, R.anim.bc));
            } else {
                if (z16 || this.f130177g.getVisibility() != 0) {
                    return;
                }
                this.f130177g.setVisibility(8);
                this.f130177g.startAnimation(AnimationUtils.loadAnimation(this, R.anim.bd));
            }
        }
    }

    public final void c7(boolean z16) {
        if (p0.j().f233543f == 4) {
            return;
        }
        s2 s2Var = this.f130176f;
        if (s2Var == null) {
            m2.j("MicroMsg.ImagePreviewUI", "[setTopTipVisibility] adapter == null", null);
            return;
        }
        GalleryItem$MediaItem galleryItem$MediaItemK = s2Var.k(this.f130184p.intValue());
        if (z16 && galleryItem$MediaItemK != null) {
            this.U.postDelayed(new qt2.f4(this, galleryItem$MediaItemK), 400L);
            return;
        }
        View view = this.U;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/gallery/ui/ImagePreviewUI", "setTopTipVisibility", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/gallery/ui/ImagePreviewUI", "setTopTipVisibility", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void d7(String str) {
        r1 r1Var = new r1(this);
        r1Var.t(str);
        r1Var.n(getString(R.string.fil));
        r1Var.l(new k3$$f());
        r1Var.o();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void dealContentView(View view) {
        if (yn.e.e(this)) {
            setContentView(view);
            return;
        }
        oj.i0(oj.b(getWindow(), null), getBodyView());
        ((ViewGroup) getBodyView().getParent()).removeView(getBodyView());
        ((ViewGroup) getWindow().getDecorView()).addView(getBodyView(), 0);
    }

    public final void e7(String str, GalleryItem$MediaItem galleryItem$MediaItem) {
        boolean z16;
        if (galleryItem$MediaItem == null || galleryItem$MediaItem.getType() != 2 || (p0.j().f233543f != 4 && p0.j().f233543f != 14 && p0.j().f233543f != 13 && p0.j().f233543f != 37)) {
            this.f130174J = true;
            this.H.setVisibility(0);
            this.I.setVisibility(8);
            this.W.setVisibility(8);
            l7(str, galleryItem$MediaItem, false);
            j7(str);
            O6(true);
            this.f130207z.setVisibility(8);
            if (galleryItem$MediaItem != null && galleryItem$MediaItem.getType() == 2 && this.f130192s1) {
                q2 q2Var = new q2(str, this.f130184p.intValue(), (GalleryItem$VideoMediaItem) galleryItem$MediaItem, new i4(this));
                this.W.setTag(q2Var);
                ((t0) t0.f344539d).g(q2Var);
            }
            if (galleryItem$MediaItem == null || (!(galleryItem$MediaItem.getType() == 1 || galleryItem$MediaItem.getType() == 6) || galleryItem$MediaItem.f130051o.equalsIgnoreCase("image/gif"))) {
                m2.j("MicroMsg.ImagePreviewUI", "QuerySource:%s isPreViewImage:%s  path:%s", Integer.valueOf(p0.j().f233543f), Boolean.valueOf(getIntent().getBooleanExtra("preview_image", false)), str);
                if (galleryItem$MediaItem != null || x8.K0(str)) {
                    this.Q.setVisibility(4);
                } else {
                    this.Q.setVisibility(0);
                }
            } else {
                this.Q.setVisibility(0);
            }
            if (p0.j().f233543f == 15 || p0.j().f233543f == 28) {
                this.Q.setVisibility(4);
            }
            if (this.f130191s) {
                this.Q.setVisibility(4);
            }
            if (!j1.a()) {
                this.Q.setVisibility(4);
            }
            i7(str);
            return;
        }
        if (galleryItem$MediaItem.getType() != 1 || galleryItem$MediaItem.f130051o.equalsIgnoreCase("image/gif")) {
            this.Q.setVisibility(4);
        } else {
            this.Q.setVisibility(0);
        }
        if (z.D(w1.f340073a, p0.j().f233543f)) {
            this.Q.setVisibility(4);
        }
        i7(str);
        GalleryItem$VideoMediaItem galleryItem$VideoMediaItem = (GalleryItem$VideoMediaItem) galleryItem$MediaItem;
        O6(false);
        this.f130174J = false;
        this.H.setVisibility(8);
        this.I.setVisibility(0);
        this.V.setVisibility(8);
        if (w6.l(str) > 1073741824) {
            this.R.setText(getString(R.string.fj9));
            this.S.setText(getString(R.string.fj8));
            z16 = true;
        } else {
            z16 = false;
        }
        if (z16) {
            return;
        }
        if (!x8.K0(galleryItem$VideoMediaItem.f130057u)) {
            g7(this.f130185p0, h7(str, galleryItem$VideoMediaItem, this.f130185p0), galleryItem$VideoMediaItem);
            T6();
            return;
        }
        O6(false);
        this.f130174J = true;
        this.H.setVisibility(0);
        this.I.setVisibility(8);
        this.f130207z.setVisibility(8);
        l7(str, galleryItem$MediaItem, false);
        j7(str);
        q2 q2Var2 = new q2(str, this.f130184p.intValue(), galleryItem$VideoMediaItem, new g4(this, galleryItem$VideoMediaItem));
        if (q2Var2.equals(this.W.getTag())) {
            return;
        }
        this.W.setTag(q2Var2);
        ((t0) t0.f344539d).g(q2Var2);
        if (p0.j().f233543f == 15) {
            this.Q.setVisibility(4);
        }
        if (this.f130191s) {
            this.Q.setVisibility(4);
        }
        if (j1.a()) {
            return;
        }
        this.Q.setVisibility(4);
    }

    public final boolean f7(GalleryItem$VideoMediaItem galleryItem$VideoMediaItem, boolean z16) {
        if (galleryItem$VideoMediaItem != null) {
            if (st2.b.f358901a.b(p0.j().f233543f, galleryItem$VideoMediaItem) == 0) {
                return false;
            }
        }
        Object[] objArr = new Object[1];
        objArr[0] = galleryItem$VideoMediaItem == null ? null : galleryItem$VideoMediaItem.f130057u;
        m2.j("MicroMsg.ImagePreviewUI", "check video format failed, dst format [video/avc], video format [%s]", objArr);
        this.R.setText(getString(R.string.fj4));
        this.S.setText(getString(R.string.fj5));
        return true;
    }

    public final void g7(boolean z16, boolean z17, GalleryItem$MediaItem galleryItem$MediaItem) {
        if (z17 && z16 && a0.j(this.f130183o, true)) {
            this.V.setVisibility(8);
            this.f130207z.setVisibility(8);
            this.I.setVisibility(8);
            O6(true);
            l7(this.K1, galleryItem$MediaItem, z16);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bkf;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0187 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean h7(java.lang.String r16, com.tencent.mm.plugin.gallery.model.GalleryItem$VideoMediaItem r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 426
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.gallery.ui.ImagePreviewUI.h7(java.lang.String, com.tencent.mm.plugin.gallery.model.GalleryItem$VideoMediaItem, boolean):boolean");
    }

    public final void i7(String str) {
        if (this.f130182n.size() < 9 || this.f130182n.contains(str) || V6() || this.f130188q1) {
            this.Q.setEnabled(true);
            this.Q.setTextColor(getContext().getResources().getColor(R.color.ab0));
        } else {
            this.Q.setTextColor(getContext().getResources().getColor(R.color.ab1));
            this.Q.setEnabled(false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:433:0x0772  */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v4 */
    @Override // com.tencent.mm.ui.MMActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void initView() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2593
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.gallery.ui.ImagePreviewUI.initView():void");
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    public boolean isCallSuperOnSaveInstanceState() {
        return oj.Q() && this.G1;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void j7(java.lang.String r8) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.gallery.ui.ImagePreviewUI.j7(java.lang.String):void");
    }

    public final void k7(boolean z16) {
        if (z16) {
            this.f130199w.setImageResource(R.raw.radio_checked);
            this.f130199w.setContentDescription(getResources().getString(R.string.fhk));
        } else {
            this.f130199w.setImageResource(R.raw.radio_off_white);
            this.f130199w.setContentDescription(getResources().getString(R.string.fhm));
        }
    }

    public final void l7(String str, GalleryItem$MediaItem galleryItem$MediaItem, boolean z16) {
        int i16 = p0.j().f233544g;
        int i17 = p0.j().f233543f;
        boolean z17 = i17 != 16 && (i16 == 2 || i16 == 3);
        if (galleryItem$MediaItem != null && galleryItem$MediaItem.getType() == 2 && i17 == 4 && !z16 && !z17) {
            this.E.setVisibility(8);
            this.G.setVisibility(8);
            return;
        }
        if (this.B != 1 || this.f130208z1) {
            this.E.setVisibility(0);
            this.G.setVisibility(0);
        } else {
            this.E.setVisibility(8);
            this.G.setVisibility(8);
        }
        if (this.f130182n.contains(str)) {
            n7(true);
        } else {
            n7(false);
        }
    }

    public void m7(int i16) {
        if (i16 > 0) {
            this.B = i16;
            this.C1.q0(R6());
            if (!V6() || this.f130188q1) {
                return;
            }
            this.C = true;
            this.f130191s = true;
            this.Q.setVisibility(4);
            T6();
        }
    }

    public final void n7(boolean z16) {
        if (z16) {
            this.E.setImageResource(R.raw.radio_checked);
            this.E.setContentDescription(getResources().getString(R.string.fhj));
        } else {
            this.E.setImageResource(R.raw.radio_off_white);
            this.E.setContentDescription(getResources().getString(R.string.fhl));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:204:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x04db A[Catch: all -> 0x0523, TryCatch #0 {all -> 0x0523, blocks: (B:225:0x04b3, B:229:0x04d0, B:237:0x050b, B:231:0x04db, B:233:0x04e7, B:236:0x04f2), top: B:242:0x04b3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o7(com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem r28) {
        /*
            Method dump skipped, instructions count: 1432
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.gallery.ui.ImagePreviewUI.o7(com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:305:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x03db  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x05a9  */
    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onActivityResult(int r34, int r35, android.content.Intent r36) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1641
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.gallery.ui.ImagePreviewUI.onActivityResult(int, int, android.content.Intent):void");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        boolean z16;
        boolean z17 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.L = p0.j().f233543f == 4;
        n nVar = n.f223850d;
        this.f130208z1 = ((e) ((e0) n0.c(e0.class))).Na(d0.clicfg_sns_mj_template_handle_refactor_update, true) && this.L;
        super.onCreate(bundle);
        if (bundle != null) {
            if (bundle.containsKey("save_item_list_key")) {
                String string = bundle.getString("save_item_list_key");
                ArrayList arrayList = (ArrayList) p0.i().f233490i.get(string);
                if (arrayList != null && !arrayList.isEmpty()) {
                    p0.o(arrayList);
                    m2.j("MicroMsg.ImagePreviewUI", "onRestoreInstanceState item count:%s", Integer.valueOf(arrayList.size()));
                }
                p0.i().f233490i.remove(string);
            }
            if (bundle.containsKey("save_video_path")) {
                String string2 = bundle.getString("save_video_path");
                this.f130180l1 = string2;
                m2.j("MicroMsg.ImagePreviewUI", "onRestoreInstanceState videoPath:%s", string2);
            }
        }
        fullScreenNoTitleBar(true);
        oj.r0(this);
        d05.z zVar = d05.z.f207384a;
        this.C1 = (f1) zVar.a(this).a(f1.class);
        this.D1 = (d1) zVar.a(this).a(d1.class);
        this.E1 = (i1) zVar.a(this).a(i1.class);
        this.F1 = (l1) zVar.a(this).a(l1.class);
        d1 d1Var = this.D1;
        AppCompatActivity activity = d1Var.getActivity();
        MMActivity mMActivity = activity instanceof MMActivity ? (MMActivity) activity : null;
        if (mMActivity != null) {
            mMActivity.addTextOptionMenu(1, null, null, null, xa.SELECT);
            m2.j(d1Var.f349425d, "shouldShowConfirmBtnOnBottomBar checkSelectOptionMenu: ", null);
        }
        new q3().post(new k4(this, jElapsedRealtime));
        SystemClock.elapsedRealtime();
        j jVar = j.f215977a;
        this.f130188q1 = ((e) ((e0) n0.c(e0.class))).Na(d0.clicfg_sns_template_video_edit_enable, true);
        this.f130190r1 = ((e) ((e0) n0.c(e0.class))).Na(d0.clicfg_gallery_image_edit_icon_hide, false);
        this.f130192s1 = p0.j().f233543f == 3;
        initView();
        g.f299044a.j("SnsPublishProcess", "actionTrace_", 6, u.f281698f);
        boolean z18 = this.f130208z1;
        if (z18) {
            z16 = n.f223864u;
        } else {
            dt2.c cVar = j.f215978b;
            z16 = cVar != null && cVar.f215962f;
        }
        if (z16) {
            if (z18 && this.L) {
                View viewFindViewById = findViewById(R.id.o17);
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/gallery/ui/ImagePreviewUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/gallery/ui/ImagePreviewUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                nVar.a(this.H1);
                return;
            }
            m2.j("MicroMsg.MJTemplateHandle", "[" + jVar.hashCode() + " bindPreviewUI:" + Integer.valueOf(hashCode()) + ']', null);
            WeakReference weakReference = new WeakReference(this);
            j.f215981e = weakReference;
            j.f215979c = new dt2.n(weakReference);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m2.j("MicroMsg.ImagePreviewUI", "onDestroy, %s.", this);
        g.f299044a.j("SnsPublishProcess", "mediaEditPageStaytime_", Long.valueOf(getActivityBrowseTimeMs()), u.f281697e);
        if (p0.j().f233543f == 3 && getIntent().getBooleanExtra("preview_image", false) && getIntent().getIntExtra("max_select_count", 0) == 1) {
            m2.j("MicroMsg.ImagePreviewUI", "clear photo edit cache!", null);
            p0.h().clear();
        }
        s2 s2Var = this.f130176f;
        if (s2Var != null) {
            s2Var.p();
            s2Var.h();
            i3 i3Var = s2Var.A;
            i3Var.f339870j = null;
            i3Var.f339862b.clear();
            i3Var.f339865e.clear();
            i3Var.f339864d.clear();
            i3Var.f339863c.clear();
            ((on0.f) i3Var.f339867g).e(new g3(i3Var));
            s2Var.f340026y.clear();
            s2Var.f340015n.clear();
        }
        p0.o(null);
        ((k70.e) ((l70.e) n0.c(l70.e.class))).getClass();
        m2.j("MicroMsg.MMPhotoEditorImpl", "cleanAllCache: ", null);
        ArtistCacheManager.a().b();
        if (this.J1 != null) {
            p0.g().g(this.J1);
        }
        if (this.f130208z1) {
            n.f223850d.j(this.H1, false);
        } else {
            m2.j("MicroMsg.MJTemplateHandle", "unbindPreviewUI", null);
            j.f215981e = null;
            j.f215979c = null;
        }
        if (this.f130203x1) {
            m.f9124a.b();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4 || keyEvent.getRepeatCount() != 0) {
            return super.onKeyDown(i16, keyEvent);
        }
        S6();
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        e4 e4Var = this.A;
        if (e4Var != null) {
            e4Var.d();
        }
        this.f130176f.p();
        s2 s2Var = this.f130176f;
        s2Var.getClass();
        m2.j("MicroMsg.ImageAdapter", "onPause", null);
        zy0.c cVarJ = s2Var.j(s2Var.f340022u);
        if (cVarJ != null) {
            ((zy0.b) cVarJ).b();
        }
        super.onPause();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        g.f299044a.j("SnsPublishProcess", "mediaPreviewPagetimes", 1, u.f281697e);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        if (this.G1) {
            if (p0.k() != null) {
                String str = hashCode() + "";
                p0.i().f233490i.put(str, new ArrayList(p0.k()));
                m2.j("MicroMsg.GalleryCore", "saveCachePreviewItems size:%d", Integer.valueOf(p0.i().f233490i.size()));
                bundle.putString("save_item_list_key", str);
                m2.j("MicroMsg.ImagePreviewUI", "onSaveInstanceState item list count:%d", Integer.valueOf(p0.k().size()));
            }
            if (!TextUtils.isEmpty(this.f130180l1)) {
                bundle.putString("save_video_path", this.f130180l1);
                m2.j("MicroMsg.ImagePreviewUI", "onSaveInstanceState videoPath:%s", this.f130180l1);
            }
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(f1.class);
        hashSet.add(d1.class);
        hashSet.add(m1.class);
        hashSet.add(ImagePreviewEventUIC.class);
        hashSet.add(i1.class);
        hashSet.add(l1.class);
    }
}

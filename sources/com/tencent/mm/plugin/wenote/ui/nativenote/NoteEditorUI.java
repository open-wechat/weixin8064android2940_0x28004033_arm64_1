package com.tencent.mm.plugin.wenote.ui.nativenote;

import android.app.ProgressDialog;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import androidx.recyclerview.widget.l3;
import androidx.recyclerview.widget.t2;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FavNoteSaveEvent;
import com.tencent.mm.autogen.events.FavoriteOperationEvent;
import com.tencent.mm.autogen.mmdata.rpt.FavSpecificActionStruct;
import com.tencent.mm.autogen.mmdata.rpt.WeNoteMenuOperationStruct;
import com.tencent.mm.plugin.appbrand.utils.s4;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.fav.ui.detail.BaseFavDetailReportUI;
import com.tencent.mm.plugin.wenote.model.nativenote.manager.WXRTEditText;
import com.tencent.mm.plugin.wenote.ui.nativenote.NoteEditorUI;
import com.tencent.mm.plugin.wenote.ui.nativenote.adapter.NoteLinearLayoutManager;
import com.tencent.mm.pluginsdk.ui.chat.t9;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.d2;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.p2;
import com.tencent.mm.ui.uf;
import com.tencent.mm.ui.ui;
import com.tencent.mm.ui.w2;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.ui.widget.imageview.WeImageButton;
import com.tencent.mm.vfs.w6;
import dl.ba;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.WeakHashMap;
import java.util.regex.Pattern;
import nt0.n8;
import tl4.d$$j;
import tw4.g4;
import wq4.tl0;
import wq4.zk0;

/* loaded from: classes13.dex */
public class NoteEditorUI extends BaseFavDetailReportUI implements sl4.a, tl4.z, com.tencent.mm.modelbase.u0, x1, am4.j, ql4.a {
    public static final /* synthetic */ int X1 = 0;
    public t9 H1;
    public q3 K;
    public NoteLinearLayoutManager L;
    public zk0 Q;
    public String Z;

    /* renamed from: n */
    public tl4.n0 f177945n;

    /* renamed from: o */
    public RecyclerView f177946o;

    /* renamed from: p */
    public yl4.b f177947p;

    /* renamed from: q */
    public FrameLayout f177950q;

    /* renamed from: r */
    public am4.t f177952r;

    /* renamed from: r1 */
    public String f177953r1;

    /* renamed from: x0 */
    public int f177965x0;

    /* renamed from: y0 */
    public int f177968y0;

    /* renamed from: y1 */
    public nl4.f f177969y1;

    /* renamed from: z1 */
    public com.tencent.mm.plugin.wenote.multitask.e f177971z1;

    /* renamed from: s */
    public RelativeLayout f177954s = null;

    /* renamed from: t */
    public tl4.a0 f177956t = null;

    /* renamed from: u */
    public View f177958u = null;

    /* renamed from: v */
    public TextView f177960v = null;

    /* renamed from: w */
    public boolean f177962w = false;

    /* renamed from: x */
    public long f177964x = -1;

    /* renamed from: y */
    public String f177967y = "";

    /* renamed from: z */
    public int f177970z = 0;
    public String A = "";
    public long B = -1;
    public String C = "";
    public String D = "";
    public String E = "";
    public boolean F = false;
    public boolean G = false;
    public boolean H = false;
    public boolean I = false;

    /* renamed from: J */
    public String f177943J = "";
    public boolean M = false;
    public ProgressDialog N = null;
    public boolean P = false;
    public boolean R = false;
    public final Object S = new Object();
    public View T = null;
    public String U = "";
    public int V = 0;
    public int W = 0;
    public int X = 0;
    public int Y = 0;

    /* renamed from: p0 */
    public String[] f177948p0 = null;

    /* renamed from: l1 */
    public boolean f177944l1 = true;

    /* renamed from: p1 */
    public long f177949p1 = 0;

    /* renamed from: q1 */
    public boolean f177951q1 = false;

    /* renamed from: s1 */
    public boolean f177955s1 = false;

    /* renamed from: t1 */
    public boolean f177957t1 = false;

    /* renamed from: u1 */
    public boolean f177959u1 = false;

    /* renamed from: v1 */
    public final boolean f177961v1 = true;

    /* renamed from: w1 */
    public int f177963w1 = 0;

    /* renamed from: x1 */
    public t2 f177966x1 = null;
    public boolean A1 = false;
    public boolean B1 = false;
    public final tl4.d C1 = new tl4.d();
    public final ol4.s D1 = new ol4.s();
    public final bm4.d E1 = new bm4.d();
    public boolean F1 = false;
    public final boolean G1 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_fav_note_restore_note_open, true);
    public final ViewTreeObserver.OnGlobalLayoutListener I1 = new e(this);
    public final ViewTreeObserver.OnGlobalLayoutListener J1 = new f(this);
    public boolean K1 = false;
    public float L1 = 0.0f;
    public float M1 = 0.0f;
    public final View.OnTouchListener N1 = new k(this);
    public r3 O1 = null;
    public boolean P1 = false;
    public int Q1 = -1;
    public boolean R1 = false;
    public final com.tencent.mm.ui.widget.snackbar.g S1 = new h0(this);
    public final IListener T1 = new IListener<FavNoteSaveEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.wenote.ui.nativenote.NoteEditorUI.52
        public AnonymousClass52(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 998161952;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            NoteEditorUI noteEditorUI = NoteEditorUI.this;
            m2.j("MicroMsg.Note.NoteEditorUI", "FavNoteSaveEvent, isFinish:%s", Boolean.valueOf(noteEditorUI.U1));
            noteEditorUI.a7(1);
            return true;
        }
    };
    public boolean U1 = false;
    public de5.c V1 = null;
    public final boolean W1 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_fav_note_pre_minute_upload_open, false);

    /* renamed from: com.tencent.mm.plugin.wenote.ui.nativenote.NoteEditorUI$52 */
    /* loaded from: classes12.dex */
    public class AnonymousClass52 extends IListener<FavNoteSaveEvent> {
        public AnonymousClass52(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 998161952;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            NoteEditorUI noteEditorUI = NoteEditorUI.this;
            m2.j("MicroMsg.Note.NoteEditorUI", "FavNoteSaveEvent, isFinish:%s", Boolean.valueOf(noteEditorUI.U1));
            noteEditorUI.a7(1);
            return true;
        }
    }

    public static void O6(NoteEditorUI noteEditorUI, g4 g4Var) {
        noteEditorUI.getClass();
        if (noteEditorUI.c7(tl4.b0.b().a())) {
            g4Var.f(6, noteEditorUI.getString(R.string.l_f));
        } else {
            g4Var.f(5, noteEditorUI.getString(R.string.l_k));
        }
    }

    public static void P6(NoteEditorUI noteEditorUI, Intent intent) {
        tl0 tl0Var;
        noteEditorUI.getClass();
        if (((ol4.f) ol4.f.aa()).f320551d.f320565o == null || (tl0Var = ((ol4.f) ol4.f.aa()).f320551d.f320565o) == null) {
            return;
        }
        intent.putExtra("Retr_Msg_Type", 2);
        intent.putExtra("Retr_Msg_content", ((mh3.z) ((a80.k) bv4.n0.c(a80.k.class))).Ca(tl0Var.f410846q, tl0Var.f410848s, tl0Var));
        intent.putExtra("content_type_forward_to_wework", 13);
    }

    public static void Q6(NoteEditorUI noteEditorUI, String str) {
        noteEditorUI.getClass();
        Intent intent = new Intent();
        intent.putExtra("Ksnsupload_type", 15);
        intent.putExtra("need_result", true);
        String strR = noteEditorUI.C1.r(noteEditorUI.getString(R.string.l_l));
        intent.putExtra("fav_note_xml", str);
        intent.putExtra("Ksnsupload_title", strR);
        intent.putExtra("Ksnsupload_link", w2.f197795a);
        intent.putExtra("fav_note_link_description", "note description");
        intent.putExtra("Ksnsupload_imgbuf", w6.O(noteEditorUI.Z, 0, -1));
        oq4.l.n(noteEditorUI, "sns", ".ui.SnsUploadUI", intent, 4359);
        m2.j("MicroMsg.Note.NoteEditorUI", "startSnsActivity() called notelinktitle:%s", strR);
    }

    public static void W6() {
        m2.j("MicroMsg.Note.NoteEditorUI", "dealExpose()", null);
        if (qy1.d.g().l("clicfg_note_expose_config_switch_android", false, false, true)) {
            Bundle bundle = new Bundle();
            Bundle bundle2 = new Bundle();
            bundle.putString("appId", "wxalited4df4810a40b1d9ddc0cbea44d263fd9");
            bundle.putString("query", "{\"scene\":57}");
            bundle.putBundle(WxaLiteAppInfo.KEY_EXTRA_DATA, bundle2);
            m2.j("MicroMsg.Note.NoteEditorUI", "open liteapp:wxalited4df4810a40b1d9ddc0cbea44d263fd9,page:", null);
            ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).ae(a3.f181960a, bundle, true, false, new b1());
        } else {
            Intent intent = new Intent();
            intent.putExtra("showShare", false);
            intent.putExtra("rawUrl", String.format(p2.f196340a, 57));
            oq4.l.j(a3.f181960a, "webview", ".ui.tools.WebViewUI", intent, null);
        }
        ol4.h hVar = ((ol4.f) ol4.f.aa()).f320551d;
        if (hVar == null) {
            return;
        }
        String strH = hVar.h();
        ol4.i iVar = hVar.f320562i;
        String strA = iVar.a(strH);
        boolean zG = hVar.g();
        WeNoteMenuOperationStruct weNoteMenuOperationStruct = new WeNoteMenuOperationStruct();
        weNoteMenuOperationStruct.f60007d = weNoteMenuOperationStruct.b("sessionID", iVar.f320569a, true);
        weNoteMenuOperationStruct.f60008e = weNoteMenuOperationStruct.b("noteid", strA, true);
        weNoteMenuOperationStruct.f60009f = zG ? 1 : 0;
        weNoteMenuOperationStruct.f60010g = 7;
        weNoteMenuOperationStruct.k();
        wl4.a.f393480a.b(weNoteMenuOperationStruct);
    }

    public final void R6(ArrayList arrayList) {
        if (this.C1.f(0, arrayList.size())) {
            j7();
        } else {
            this.N = tw4.e1.P(getContext(), getString(R.string.yv), getString(R.string.zq), true, true, new c0(this));
            rg0.j1.e().j(new d0(this, arrayList));
        }
    }

    public final void S6(String str) {
        String str2 = str;
        tl4.d dVar = this.C1;
        if (dVar.f(0, 1)) {
            j7();
            return;
        }
        ((n90.e) ((com.tencent.mm.feature.sight.api.o) bv4.n0.c(com.tencent.mm.feature.sight.api.o.class))).getClass();
        com.tencent.mm.plugin.sight.base.b bVarC = com.tencent.mm.plugin.sight.base.e.c(str2, true);
        if (bVarC == null) {
            Object[] objArr = new Object[1];
            if (str2 == null) {
                str2 = "";
            }
            objArr[0] = str2;
            m2.e("MicroMsg.Note.NoteEditorUI", "mediaInfo is null, videoPath is %s", objArr);
            return;
        }
        int iA = bVarC.a();
        pl4.k kVar = new pl4.k();
        kVar.f328385q = true;
        kVar.f328369s = "";
        kVar.f328386r = "";
        kVar.f328370t = iA;
        kVar.f328384p = 6;
        kVar.f328383o = dVar.j();
        kVar.f328371u = w6.o(str);
        kVar.f328355a = ol4.k.b(kVar.toString(), 18);
        zk0 zk0Var = new zk0();
        this.Q = zk0Var;
        zk0Var.h0(kVar.f328355a);
        this.Q.l0(kVar.f328371u);
        String strE = ol4.k.e(this.Q);
        String strC = ol4.k.c(this.Q);
        if (x8.K0(str)) {
            m2.e("MicroMsg.Note.NoteEditorUI", "video is null", null);
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(str2);
        tl4.s sVar = new tl4.s(arrayList, strE, strC, kVar, new f0(this));
        this.N = tw4.e1.P(getContext(), getString(R.string.yv), getString(R.string.zq), true, true, new g0(this, sVar, kVar));
        ot4.d.b(sVar, "NoteEditor_importVideo");
    }

    public final boolean T6(String str) {
        String strA = xl4.b.a(Pattern.compile("<object[^>]*>", 2).matcher(str).replaceAll("#WNNoteNode#<ThisisNoteNodeObj>#WNNoteNode#"));
        if (!x8.K0(strA) && strA.length() != 0) {
            strA = Pattern.compile("\\s*|\t|\r|\n").matcher(strA).replaceAll("");
        }
        return x8.K0(strA);
    }

    public final void U6() {
        int iD = this.C1.D();
        int childCount = this.f177946o.getChildCount();
        if (iD == childCount) {
            float bottom = 0.0f;
            for (int i16 = childCount - 1; i16 >= 0; i16--) {
                View childAt = this.f177946o.getChildAt(i16);
                WeakHashMap weakHashMap = g4.o1.f235921a;
                float translationY = childAt.getTranslationY();
                if (bottom <= childAt.getBottom() + translationY) {
                    bottom = childAt.getBottom() + translationY;
                }
            }
            if (bottom >= d2.f(getApplicationContext())[1] || bottom <= 0.0f) {
                return;
            }
            this.B1 = true;
        }
    }

    public final void V6(float f16) {
        t9 t9Var = this.H1;
        if ((t9Var == null || t9Var.getVisibility() == 8) ? false : true) {
            this.H1.animate().cancel();
            this.H1.animate().translationY(f16).withEndAction(new e1(this)).start();
        }
    }

    public final void X6() {
        r3 r3Var = this.O1;
        if (r3Var != null) {
            r3Var.dismiss();
            this.O1 = null;
        }
    }

    public void Y6() {
        m2.j("MicroMsg.Note.NoteEditorUI", "finishWNNoteFavitem() called isDeleteAndFinish:%s isNeedSave:%s isEditStatus:%s isUpdateStatus:%s", Boolean.valueOf(this.A1), Boolean.valueOf(this.H), Boolean.valueOf(this.F), Boolean.valueOf(this.G));
        if (this.A1) {
            return;
        }
        q7(true);
        tl4.d dVar = this.C1;
        String strP = dVar.p(true);
        if (!T6(strP)) {
            if (this.H || this.F) {
                m2.j("MicroMsg.Note.NoteEditorUI", "leave noteeditorui, do savewnnotefavitem %s", Long.valueOf(this.B));
                tl4.n0 n0Var = this.f177945n;
                ot4.d.b(new h(this, strP, n0Var.f365680n, n0Var.f365681o, n0Var.f365682p, dVar.n(strP)), "AddFavNoteSync");
                return;
            } else {
                if (this.G) {
                    m2.j("MicroMsg.Note.NoteEditorUI", "leave noteeditorui, do updateWNNoteFavitem %s", Long.valueOf(this.B));
                    tl4.n0 n0Var2 = this.f177945n;
                    ot4.d.b(new i(this, strP, n0Var2.f365680n, n0Var2.f365681o, n0Var2.f365682p, dVar.n(strP)), "AddFavNoteSync");
                    return;
                }
                return;
            }
        }
        if (!this.G1) {
            FavoriteOperationEvent favoriteOperationEvent = new FavoriteOperationEvent();
            ba baVar = favoriteOperationEvent.f51591g;
            baVar.f212390a = 12;
            baVar.f212409t = 22;
            baVar.f212394e = this.B;
            favoriteOperationEvent.e();
            return;
        }
        if (!this.F1) {
            FavoriteOperationEvent favoriteOperationEvent2 = new FavoriteOperationEvent();
            ba baVar2 = favoriteOperationEvent2.f51591g;
            baVar2.f212390a = 12;
            baVar2.f212409t = 22;
            baVar2.f212394e = this.B;
            favoriteOperationEvent2.e();
            return;
        }
        vz1.d2 d2VarV = ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Ta().v(this.B);
        int i16 = d2VarV != null ? d2VarV.field_id : -1;
        FavSpecificActionStruct favSpecificActionStruct = new FavSpecificActionStruct();
        favSpecificActionStruct.f53473d = 1L;
        favSpecificActionStruct.f53476g = i16;
        favSpecificActionStruct.f53474e = 33L;
        favSpecificActionStruct.f53475f = 3L;
        favSpecificActionStruct.k();
    }

    public final boolean Z6(Class cls) {
        tl4.n0 n0Var = this.f177945n;
        if (n0Var != null) {
            return n0Var.c(n0Var.b(), cls);
        }
        return false;
    }

    public void a7(int i16) {
        tl4.d dVar = this.C1;
        bm4.d dVar2 = this.E1;
        boolean z16 = this.f177961v1;
        wl4.a aVar = wl4.a.f393480a;
        m2.j("MicroMsg.Note.NoteEditorUI", "goback %s, localid:%s, hasDoGoBack:%s isUpdateStatus:%s, isEditStatus:%s", Integer.valueOf(hashCode()), Long.valueOf(this.B), Boolean.valueOf(this.K1), Boolean.valueOf(this.G), Boolean.valueOf(this.F));
        if (i16 == 1 && this.K1) {
            return;
        }
        if (i16 == 1) {
            this.K1 = true;
        }
        try {
            if (this.f177968y0 == 2 && this.f177945n.f365684r) {
                if (!this.G && !this.F) {
                    FavoriteOperationEvent favoriteOperationEvent = new FavoriteOperationEvent();
                    ba baVar = favoriteOperationEvent.f51591g;
                    baVar.f212390a = 19;
                    baVar.f212394e = this.B;
                    baVar.f212402m = -1;
                    favoriteOperationEvent.e();
                    if (!favoriteOperationEvent.f51592h.f212480i) {
                        r7();
                        m2.j("MicroMsg.Note.NoteEditorUI", "directly return for nothing changed", null);
                        return;
                    } else {
                        m2.j("MicroMsg.Note.NoteEditorUI", "htmlData is null, try to save favitem", null);
                        this.G = true;
                        this.I = true;
                    }
                }
                Y6();
                r7();
                m2.j("MicroMsg.Note.NoteEditorUI", "goback %s finally", Integer.valueOf(hashCode()));
                aVar.a();
                if (z16) {
                    ul4.u.h().t();
                }
                tl4.n0 n0Var = this.f177945n;
                if (n0Var != null) {
                    n0Var.f();
                }
                dVar2.c();
                ol4.a0 a0Var = ol4.a0.f320524q;
                if (a0Var != null) {
                    a0Var.getClass();
                    ol4.a0.f320524q = null;
                }
                dVar.v();
                if (((ol4.f) ol4.f.aa()).f320551d != null) {
                    ((ol4.f) ol4.f.aa()).f320551d.o();
                }
                ml4.n0.f305841d = null;
                return;
            }
            r7();
            m2.j("MicroMsg.Note.NoteEditorUI", "goback %s finally", Integer.valueOf(hashCode()));
            aVar.a();
            if (z16) {
                ul4.u.h().t();
            }
            tl4.n0 n0Var2 = this.f177945n;
            if (n0Var2 != null) {
                n0Var2.f();
            }
            dVar2.c();
            ol4.a0 a0Var2 = ol4.a0.f320524q;
            if (a0Var2 != null) {
                a0Var2.getClass();
                ol4.a0.f320524q = null;
            }
            dVar.v();
            if (((ol4.f) ol4.f.aa()).f320551d != null) {
                ((ol4.f) ol4.f.aa()).f320551d.o();
            }
            ml4.n0.f305841d = null;
        } finally {
            m2.j("MicroMsg.Note.NoteEditorUI", "goback %s finally", Integer.valueOf(hashCode()));
            aVar.a();
            if (z16) {
                ul4.u.h().t();
            }
            tl4.n0 n0Var3 = this.f177945n;
            if (n0Var3 != null) {
                n0Var3.f();
            }
            dVar2.c();
            ol4.a0 a0Var3 = ol4.a0.f320524q;
            if (a0Var3 != null) {
                a0Var3.getClass();
                ol4.a0.f320524q = null;
            }
            dVar.v();
            if (((ol4.f) ol4.f.aa()).f320551d != null) {
                ((ol4.f) ol4.f.aa()).f320551d.o();
            }
            ml4.n0.f305841d = null;
        }
    }

    public void b7() {
        if (this.F || this.G) {
            return;
        }
        this.f177943J = this.C1.p(false);
        this.G = true;
    }

    public final boolean c7(pl4.r rVar) {
        if (rVar == null) {
            return false;
        }
        boolean z16 = rVar.f328390d;
        int i16 = this.f177968y0;
        if (z16 == (i16 == 1)) {
            return (i16 == 1 && rVar.f328392f == this.f177964x && rVar.f328393g == this.f177967y) || (i16 == 2 && rVar.f328391e == this.B);
        }
        return false;
    }

    public void d7(boolean z16) {
        pl4.w wVar;
        int i16;
        m2.j("MicroMsg.Note.NoteEditorUI", "notifyNoteDataListFresh,force:%B", Boolean.valueOf(z16));
        if (this.f177962w || ((ol4.f) ol4.f.aa()).f320551d == null) {
            Object[] objArr = new Object[2];
            objArr[0] = Boolean.valueOf(this.f177962w);
            objArr[1] = Boolean.valueOf(((ol4.f) ol4.f.aa()).f320551d == null);
            m2.e("MicroMsg.Note.NoteEditorUI", "notifyNoteDataListFresh,isInitDataList:%B,SubCoreWNNoteMsg.getCore().getWnNoteBase() == null :%B", objArr);
            return;
        }
        if (this.f177964x <= 0 || !((i16 = this.f177968y0) == 1 || i16 == 5)) {
            m2.j("MicroMsg.Note.NoteEditorUI", "notifyNoteDataListFresh,open from fav", null);
            if (((ol4.f) ol4.f.aa()).f320551d.f320558e == null) {
                m2.e("MicroMsg.Note.NoteEditorUI", "notifyNoteDataListFresh,SubCoreWNNoteMsg.getCore().getWnNoteBase().mClickedFavItemInfo == null ", null);
                return;
            }
            wVar = (pl4.w) ((ol4.f) ol4.f.aa()).f320551d.f320559f.get(Long.toString(((ol4.f) ol4.f.aa()).f320551d.f320558e.field_localId));
        } else {
            m2.j("MicroMsg.Note.NoteEditorUI", "notifyNoteDataListFresh,open from Session", null);
            if (((ol4.f) ol4.f.aa()).f320551d.f320557d == null) {
                m2.e("MicroMsg.Note.NoteEditorUI", "notifyNoteDataListFresh,SubCoreWNNoteMsg.getCore().getWnNoteBase().mWNNoteData == null ", null);
                return;
            }
            wVar = (pl4.w) ((ol4.f) ol4.f.aa()).f320551d.f320559f.get(Long.toString(((ol4.f) ol4.f.aa()).f320551d.f320557d.f328378d));
        }
        if (wVar == null || this.F) {
            return;
        }
        boolean z17 = wVar.f328418c;
        this.R = z17;
        if (z17) {
            p7(wVar.f328417b, false);
        } else {
            this.f177962w = true;
            p7(wVar.f328417b, true);
        }
    }

    public void e7() {
        int i16;
        if (this.f177968y0 == 2 && this.f177945n.f365684r) {
            tl4.d dVar = this.C1;
            synchronized (dVar) {
                if (dVar.f365597a != null) {
                    i16 = 0;
                    while (i16 < dVar.f365597a.size()) {
                        if (((pl4.c) dVar.f365597a.get(i16)).f328356b) {
                            break;
                        } else {
                            i16++;
                        }
                    }
                    i16 = -1;
                } else {
                    i16 = -1;
                }
            }
            pl4.c cVarL = this.C1.l(i16);
            if (cVarL != null) {
                cVarL.f328356b = false;
                cVarL.f328362h = false;
                f3(i16, 0L);
            }
            this.K.post(new j0(this));
            n7(false, 0L);
            m7(0, 0L);
        }
    }

    public void f3(int i16, long j16) {
        Handler handler = getWindow().getDecorView().getHandler();
        if (handler == null) {
            return;
        }
        handler.postDelayed(new l(this, i16), j16);
    }

    public void f7(WXRTEditText wXRTEditText, boolean z16, int i16) {
        if (this.f177968y0 == 2 && this.f177945n.f365684r) {
            ((NoteLinearLayoutManager) this.f177946o.getLayoutManager()).f177979y = z16;
            if (this.M) {
                ((NoteLinearLayoutManager) this.f177946o.getLayoutManager()).f177979y = false;
            }
            tl4.d dVar = this.C1;
            if (!z16) {
                dVar.B(-1, false, true);
                return;
            }
            b7();
            if (wXRTEditText == null || wXRTEditText.getEditTextType() != 1) {
                dVar.A(i16, false);
            } else {
                dVar.A(i16, true);
            }
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        m2.j("MicroMsg.Note.NoteEditorUI", "finish, %s, isFinish:%s", Integer.valueOf(hashCode()), Boolean.valueOf(this.U1));
        this.U1 = true;
        nl4.f fVar = this.f177969y1;
        if (fVar != null) {
            fVar.w1();
        }
        super.finish();
    }

    public void g7() {
        tw4.e1.B(this, getString(R.string.hhn), getString(R.string.hht), getString(R.string.g6z), getString(R.string.aq7), false, new t0(this), new u0(this));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.c88;
    }

    public void h7() {
        s4.b(new r(this));
    }

    public void i7(int i16, int i17) {
        s4.b(new q(this, i16, i17));
    }

    public void j7() {
        if (this.F || this.G) {
            e7();
            if (this.f177961v1) {
                ul4.u.h().c();
            }
            this.K.postDelayed(new r0(this), 100L);
        }
    }

    public void k7() {
        tw4.e1.r(getContext(), getString(R.string.h_x), null);
    }

    public void l7() {
        m2.j("MicroMsg.Note.NoteEditorUI", "onOperateWindowDelete %s", Long.valueOf(this.B));
        pl4.i iVar = new pl4.i();
        iVar.f328407s = "";
        iVar.f328356b = true;
        iVar.f328362h = false;
        iVar.f328357c = 0;
        tl4.d dVar = this.C1;
        dVar.getClass();
        s4.b(new d$$j(dVar, false));
        dVar.b(iVar, false);
        h7();
        n7(true, 50L);
        m7(1, 0L);
    }

    public void m7(int i16, long j16) {
        m2.j("MicroMsg.Note.NoteEditorUI", "onUpdateToolBarVisibility, style:%s, delay:%s", Integer.valueOf(i16), Long.valueOf(j16));
        if (this.f177968y0 == 2 && this.f177945n.f365684r) {
            if (i16 != 3) {
                V6(0.0f);
            }
            this.K.postDelayed(new n0(this, i16), j16);
        }
    }

    public void n7(boolean z16, long j16) {
        m2.j("MicroMsg.Note.NoteEditorUI", "onUpdateVKBVisibility setShow:%s, delay:%s", Boolean.valueOf(z16), Long.valueOf(j16));
        if (this.f177968y0 == 2 && this.f177945n.f365684r) {
            this.K.postDelayed(new m0(this, z16), j16);
        }
    }

    public void o7(String str, boolean z16, boolean z17, int i16, String str2, long j16, tl0 tl0Var) throws InterruptedException {
        m2.j("MicroMsg.Note.NoteEditorUI", "setEditorExportLogic, localId:%s, htmlLength: %s, isInsert:%s, htmlstr:%s", Long.valueOf(this.B), Integer.valueOf(str.length()), Boolean.valueOf(z16), str);
        if (!z16 && str.equals(this.f177943J)) {
            m2.j("MicroMsg.Note.NoteEditorUI", "not insert and same with last html", null);
            if (this.f177955s1 || i16 <= 0 || x8.K0(str2) || j16 <= 0) {
                return;
            }
            m2.j("MicroMsg.Note.NoteEditorUI", "try repair", null);
            FavoriteOperationEvent favoriteOperationEvent = new FavoriteOperationEvent();
            ba baVar = favoriteOperationEvent.f51591g;
            baVar.f212390a = 19;
            baVar.f212402m = -3;
            baVar.f212394e = this.B;
            Intent intent = new Intent();
            intent.putExtra("fav_note_item_status", i16);
            intent.putExtra("fav_note_xml", str2);
            intent.putExtra("fav_note_item_updatetime", j16);
            baVar.f212396g = intent;
            favoriteOperationEvent.e();
            return;
        }
        if (tl0Var == null) {
            m2.e("MicroMsg.Note.NoteEditorUI", "protoitem is null,return", null);
            return;
        }
        if (z16) {
            FavoriteOperationEvent favoriteOperationEvent2 = new FavoriteOperationEvent();
            ba baVar2 = favoriteOperationEvent2.f51591g;
            baVar2.f212390a = 19;
            baVar2.f212393d = tl0Var;
            baVar2.f212391b = str;
            baVar2.f212394e = this.B;
            baVar2.f212392c = "fav_add_new_note";
            favoriteOperationEvent2.e();
        } else {
            FavoriteOperationEvent favoriteOperationEvent3 = new FavoriteOperationEvent();
            ba baVar3 = favoriteOperationEvent3.f51591g;
            baVar3.f212390a = 19;
            baVar3.f212393d = tl0Var;
            baVar3.f212391b = str;
            baVar3.f212394e = this.B;
            baVar3.f212392c = "";
            if (this.I) {
                baVar3.f212402m = -2;
            }
            favoriteOperationEvent3.e();
        }
        m2.j("MicroMsg.Note.NoteEditorUI", "write html to file suc localId:%s", Long.valueOf(this.B));
        int i17 = 20;
        try {
            if (!z16) {
                while (true) {
                    vz1.d2 d2VarV = ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Ta().v(this.B);
                    if (!vz1.o1.g0(d2VarV)) {
                        Thread.sleep(1000L);
                        if (z17) {
                            int i18 = i17 - 1;
                            if (i17 > 0) {
                                i17 = i18;
                            }
                        }
                        break;
                        break;
                    }
                    m2.j("MicroMsg.Note.NoteEditorUI", "hasUploadToServer: update, %s", Integer.valueOf(d2VarV.field_itemStatus));
                    break;
                }
            }
            while (true) {
                FavoriteOperationEvent favoriteOperationEvent4 = new FavoriteOperationEvent();
                ba baVar4 = favoriteOperationEvent4.f51591g;
                baVar4.f212390a = 30;
                baVar4.f212402m = 6;
                baVar4.f212394e = this.B;
                favoriteOperationEvent4.e();
                if (!(favoriteOperationEvent4.f51592h.f212472a == 1)) {
                    Thread.sleep(1000L);
                    if (z17) {
                        int i19 = i17 - 1;
                        if (i17 > 0) {
                            i17 = i19;
                        }
                    }
                    break;
                }
                this.F = false;
                this.H = false;
                this.G = true;
                m2.j("MicroMsg.Note.NoteEditorUI", "hasUploadToServer: insert", null);
                break;
            }
        } catch (InterruptedException unused) {
        }
        this.f177943J = str;
        m2.j("MicroMsg.Note.NoteEditorUI", "setEditorExportLogic end", null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x05a6  */
    @Override // com.tencent.mm.plugin.fav.ui.detail.BaseFavDetailReportUI, com.tencent.mm.plugin.fav.ui.detail.BaseFavSearchReportUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onActivityResult(int r26, int r27, android.content.Intent r28) {
        /*
            Method dump skipped, instructions count: 1520
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wenote.ui.nativenote.NoteEditorUI.onActivityResult(int, int, android.content.Intent):void");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        boolean z16;
        am4.t tVar = this.f177952r;
        if (tVar == null || !tVar.f4521d) {
            z16 = true;
        } else {
            k7();
            z16 = false;
        }
        if (z16) {
            U6();
            com.tencent.mm.plugin.wenote.multitask.e eVar = this.f177971z1;
            if (eVar != null) {
                String title = this.C1.r(getString(R.string.l_l));
                boolean z17 = this.B1;
                kotlin.jvm.internal.o.g(title, "title");
                NoteEditorUI noteEditorUI = eVar.f177935x;
                if (noteEditorUI != null) {
                    noteEditorUI.hideVKB();
                }
                eVar.A = title;
                eVar.j();
                if (eVar.U(2, z17)) {
                    return;
                }
            }
            nl4.f fVar = this.f177969y1;
            if (fVar == null || !fVar.p2(2)) {
                a7(1);
                super.onBackPressed();
            }
        }
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, y45.u2
    public void onCancel() {
        super.onCancel();
        if (this.f177961v1) {
            ul4.u.h().A(false);
            ul4.u.h().C(false);
        }
    }

    @Override // com.tencent.mm.plugin.fav.ui.detail.BaseFavDetailReportUI, com.tencent.mm.plugin.fav.ui.detail.BaseFavSearchReportUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        View viewFindViewById;
        m2.j("MicroMsg.Note.NoteEditorUI", "onCreate %s", Integer.valueOf(hashCode()));
        customfixStatusbar(true);
        ml4.n0.f305841d = this.C1;
        this.f177965x0 = getIntent().getIntExtra("note_fav_scene", -1);
        this.f177968y0 = getIntent().getIntExtra("note_open_from_scene", 2);
        this.f177964x = getIntent().getLongExtra("note_msgid", -1L);
        this.f177967y = getIntent().getStringExtra("note_msgtalker");
        this.f177970z = getIntent().getIntExtra("SecurityPreviewType", 0);
        this.A = getIntent().getStringExtra("SecurityMsgUsername");
        this.f177957t1 = getIntent().getBooleanExtra("record_show_share", false);
        this.B = getIntent().getLongExtra("note_fav_localid", -1L);
        this.C = getIntent().getStringExtra("note_link_sns_localid");
        this.D = getIntent().getStringExtra("note_link_sns_serverid");
        this.E = getIntent().getStringExtra("note_link_sns_username");
        this.F = getIntent().getBooleanExtra("edit_status", false);
        boolean booleanExtra = getIntent().getBooleanExtra("need_save", false);
        this.H = booleanExtra;
        this.G = booleanExtra;
        this.U = getIntent().getStringExtra("fav_note_xml");
        this.X = getIntent().getIntExtra("fav_note_scroll_to_position", 0);
        this.Y = getIntent().getIntExtra("fav_note_scroll_to_offset", 0);
        this.Z = getIntent().getStringExtra("fav_note_thumbpath");
        this.f177944l1 = getIntent().getBooleanExtra("show_share", true);
        this.f177953r1 = getIntent().getStringExtra("fav_note_link_sns_xml");
        String stringExtra = getIntent().getStringExtra("fav_note_link_source_info");
        this.f177959u1 = getIntent().getBooleanExtra("fav_note_out_of_date", false);
        if (!x8.K0(stringExtra)) {
            this.f177948p0 = stringExtra.split(";");
        }
        if (getIntent().getIntExtra("note_fav_post_scene", 0) == 6) {
            this.f177951q1 = true;
        }
        ol4.h.f320556t = false;
        if (this.f177948p0 == null && this.B > 0) {
            FavoriteOperationEvent favoriteOperationEvent = new FavoriteOperationEvent();
            ba baVar = favoriteOperationEvent.f51591g;
            baVar.f212390a = 30;
            baVar.f212402m = 3;
            baVar.f212394e = this.B;
            favoriteOperationEvent.e();
            this.f177948p0 = x8.K0(favoriteOperationEvent.f51592h.f212474c) ? null : favoriteOperationEvent.f51592h.f212474c.split(";");
        }
        String[] strArr = this.f177948p0;
        if (strArr == null || strArr.length >= 3) {
            this.K = new q3();
            tl4.d dVar = this.C1;
            int i16 = this.f177968y0;
            long j16 = i16;
            long j17 = i16 == 1 ? this.f177964x : this.B;
            dVar.getClass();
            dVar.f365597a = Collections.synchronizedList(new tl4.k());
            m2.j("MicroMsg.Note.NoteDataManager", "onInit call, mDataList reset, size = 0", null);
            dVar.f365598b = this;
            dVar.f365599c = new zk0();
            dVar.f365600d = 0;
            dVar.f365601e = 0;
            dVar.f365602f = 0;
            dVar.f365603g = j16;
            dVar.f365604h = j17;
            m2.j("MicroMsg.Note.NoteEditorUI", "OnCreate MainActivity, before setContentView msgId:%s localId:%s mSnsLocalId:%s", Long.valueOf(this.f177964x), Long.valueOf(this.B), this.C);
            qo4.l1.f(this);
            super.onCreate(bundle);
            this.f177958u = getContentView();
            if (((ol4.f) ol4.f.aa()).f320551d != null && ((ol4.f) ol4.f.aa()).f320551d.f320566p != null) {
                this.f177969y1 = new nl4.f(new nl4.e(this));
                if (x8.K0(this.C)) {
                    this.f177969y1.x(3, "" + this.B + "_" + this.f177964x);
                } else {
                    this.f177969y1.x(3, "fav_" + this.C);
                }
                nl4.f fVar = this.f177969y1;
                fVar.A1().f87674g = "" + this.B;
                fVar.G0();
                this.f177969y1.e2("eventData", ((ol4.f) ol4.f.aa()).f320551d.f320566p);
                nl4.f fVar2 = this.f177969y1;
                int i17 = ((ol4.f) ol4.f.aa()).f320551d.f320567q;
                BallInfo ballInfo = fVar2.f87720d;
                if (ballInfo != null && (!ballInfo.i("eventType") || fVar2.f87720d.f("eventType", i17) != i17)) {
                    m2.j("MicroMsg.FloatBallHelper", "updateIntExtra, %s:%s", "eventType", Integer.valueOf(i17));
                    fVar2.f87720d.l("eventType", i17);
                    fVar2.G0();
                }
                this.f177971z1 = new com.tencent.mm.plugin.wenote.multitask.e(this, new com.tencent.mm.plugin.wenote.multitask.f(this));
                if (x8.K0(this.C)) {
                    this.f177971z1.y(3, "" + this.B + "_" + this.f177964x);
                } else {
                    this.f177971z1.y(3, "fav_" + this.C);
                }
            }
            vz1.d2 d2VarV = ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Ta().v(this.B);
            if (d2VarV != null) {
                N6(d2VarV);
            }
            m2.j("MicroMsg.Note.NoteEditorUI", "OnCreate MainActivity, after setContentView", null);
            pl4.i iVar = new pl4.i();
            iVar.f328407s = "";
            iVar.f328356b = true;
            iVar.f328362h = false;
            if (this.F) {
                this.C1.b(iVar, false);
                this.f177951q1 = true;
            }
            this.f177946o = (RecyclerView) findViewById(R.id.pll);
            FrameLayout frameLayout = (FrameLayout) this.f177958u.findViewById(R.id.d61);
            this.f177950q = frameLayout;
            frameLayout.setVisibility(8);
            this.T = this.f177950q.findViewById(R.id.qmk);
            RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.pla);
            this.f177954s = relativeLayout;
            relativeLayout.setOnClickListener(new n(this));
            tl4.a0 a0Var = new tl4.a0(this, this.f177954s);
            this.f177956t = a0Var;
            a0Var.f365590c = this;
            NoteLinearLayoutManager noteLinearLayoutManager = new NoteLinearLayoutManager(this);
            this.L = noteLinearLayoutManager;
            noteLinearLayoutManager.f177978x = d2.f(this)[1];
            this.f177946o.setLayoutManager(this.L);
            this.f177946o.setHasFixedSize(true);
            this.f177946o.f(new w1(this));
            tl4.n0 n0Var = new tl4.n0(this);
            this.f177945n = n0Var;
            long j18 = this.B;
            n0Var.f365677k = j18;
            n0Var.f365683q = this.f177968y0;
            n0Var.f365667a = this.f177957t1;
            n0Var.f365668b = this.f177964x;
            n0Var.f365669c = this.f177967y;
            n0Var.f365670d = this.A;
            n0Var.f365671e = this.D;
            n0Var.f365672f = this.E;
            n0Var.f365684r = this.f177951q1;
            if (this.H && n0Var.f365675i < 0 && j18 > 0) {
                n0Var.f365687u.c(60000L, 60000L);
                n0Var.f365675i = SystemClock.elapsedRealtime();
                n0Var.f365676j = "";
            }
            tl4.n0 n0Var2 = this.f177945n;
            if (n0Var2 != null) {
                n0Var2.f365685s = new z(this);
            }
            yl4.b bVar = new yl4.b(n0Var2, this.C1, this.E1);
            this.f177947p = bVar;
            this.f177946o.setAdapter(bVar);
            if (this.f177968y0 == 2) {
                this.f177946o.setOnTouchListener(this.N1);
            }
            this.f177946o.getItemAnimator().f7809c = 0L;
            this.f177946o.getItemAnimator().f7812f = 0L;
            this.f177946o.getItemAnimator().f7811e = 0L;
            this.f177946o.getItemAnimator().f7810d = 120L;
            ((l3) this.f177946o.getItemAnimator()).f7827g = false;
            int i18 = this.f177968y0;
            if (i18 == 1 || i18 == 4 || i18 == 5) {
                TextView textView = (TextView) findViewById(R.id.ked);
                this.f177960v = textView;
                textView.setOnClickListener(new l0(this));
            }
            this.f177963w1 = is4.a.b(this, 48);
            if (this.f177961v1) {
                m2.j("MicroMsg.Note.NoteEditorUI", "use multiselect", null);
                boolean z16 = this.f177968y0 == 2 && this.f177951q1;
                int color = getResources().getColor(R.color.a0f);
                ul4.u uVarH = ul4.u.h();
                uVarH.getClass();
                m2.j("NoteSelectManager", "onInit start", null);
                uVarH.f374104a = z16;
                uVarH.f374107d = 14;
                uVarH.f374108e = 32;
                uVarH.f374109f = is4.a.b(this, 21) - uVarH.f374108e;
                uVarH.f374110g = is4.a.b(this, 40) + (uVarH.f374108e * 2);
                uVarH.f374111h = is4.a.b(this, 240) + (uVarH.f374108e * 2);
                uVarH.f374105b = is4.a.b(this, 22);
                uVarH.f374106c = is4.a.b(this, 1);
                uVarH.f374113j = getResources().getDisplayMetrics().heightPixels;
                uVarH.f374114k = getResources().getDisplayMetrics().widthPixels;
                uVarH.f374117n = new int[]{-1, -1};
                uVarH.f374118o = new int[]{-1, -1};
                uVarH.f374119p = new int[]{-1, -1};
                uVarH.f374120q = new int[]{-1, -1};
                ul4.b bVar2 = new ul4.b(this, 2, uVarH.f374105b, uVarH.f374106c, color, uVarH);
                PopupWindow popupWindow = new PopupWindow((View) bVar2, bVar2.getViewWidth(), bVar2.getViewHeight(), false);
                uVarH.f374121r = popupWindow;
                popupWindow.setClippingEnabled(false);
                uVarH.f374121r.setAnimationStyle(R.style.wr);
                uVarH.f374115l = bVar2.getOffsetForCursorMid();
                uVarH.f374116m = is4.a.b(this, 6);
                ul4.b bVar3 = new ul4.b(this, 3, uVarH.f374105b, uVarH.f374106c, color, uVarH);
                PopupWindow popupWindow2 = new PopupWindow((View) bVar3, bVar3.getViewWidth(), bVar2.getViewHeight(), false);
                uVarH.f374122s = popupWindow2;
                popupWindow2.setClippingEnabled(false);
                uVarH.f374122s.setAnimationStyle(R.style.wq);
                ul4.b bVar4 = new ul4.b(this, 4, uVarH.f374105b, uVarH.f374106c, color, uVarH);
                PopupWindow popupWindow3 = new PopupWindow((View) bVar4, bVar4.getViewWidth(), bVar2.getViewHeight(), false);
                uVarH.f374123t = popupWindow3;
                popupWindow3.setClippingEnabled(false);
                uVarH.f374123t.setAnimationStyle(R.style.ws);
                View viewInflate = LayoutInflater.from(this).inflate(R.layout.c8d, (ViewGroup) null);
                viewInflate.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                PopupWindow popupWindow4 = new PopupWindow(viewInflate, -2, -2, false);
                uVarH.f374124u = popupWindow4;
                popupWindow4.setClippingEnabled(false);
                uVarH.f374124u.setAnimationStyle(R.style.wu);
                uVarH.B = (TextView) viewInflate.findViewById(R.id.ke7);
                uVarH.C = (TextView) viewInflate.findViewById(R.id.kf2);
                uVarH.D = (TextView) viewInflate.findViewById(R.id.kex);
                uVarH.E = (TextView) viewInflate.findViewById(R.id.kew);
                uVarH.F = (TextView) viewInflate.findViewById(R.id.keg);
                uVarH.G = (TextView) viewInflate.findViewById(R.id.kef);
                uVarH.H = (TextView) viewInflate.findViewById(R.id.kee);
                uVarH.I = (TextView) viewInflate.findViewById(R.id.kes);
                uVarH.f374103J = (TextView) viewInflate.findViewById(R.id.kez);
                uVarH.K = (TextView) viewInflate.findViewById(R.id.ke6);
                uVarH.z(uVarH.B, uVarH.f374107d);
                uVarH.z(uVarH.C, uVarH.f374107d);
                uVarH.z(uVarH.D, uVarH.f374107d);
                uVarH.z(uVarH.E, uVarH.f374107d);
                uVarH.z(uVarH.F, uVarH.f374107d);
                uVarH.z(uVarH.G, uVarH.f374107d);
                uVarH.z(uVarH.H, uVarH.f374107d);
                uVarH.z(uVarH.I, uVarH.f374107d);
                uVarH.z(uVarH.f374103J, uVarH.f374107d);
                uVarH.z(uVarH.K, uVarH.f374107d);
                uVarH.B.setOnClickListener(new ul4.q(uVarH));
                uVarH.C.setOnClickListener(new ul4.r(uVarH));
                uVarH.D.setOnClickListener(new ul4.s(uVarH));
                uVarH.E.setOnClickListener(new ul4.t(uVarH));
                uVarH.F.setOnClickListener(new ul4.f(uVarH));
                uVarH.G.setOnClickListener(new ul4.g(uVarH));
                uVarH.H.setOnClickListener(new ul4.h(uVarH));
                uVarH.I.setOnClickListener(new ul4.i(uVarH));
                uVarH.K.setOnClickListener(new ul4.j(uVarH));
                uVarH.f374103J.setOnClickListener(new ul4.k(uVarH));
                uVarH.f374112i = bVar2.getViewPadding();
                uVarH.f374125v = this;
                uVarH.f374126w = new ul4.e(this);
                uVarH.f374127x = new ul4.c();
                uVarH.A = new q3();
                ul4.u.M = true;
                m2.j("NoteSelectManager", "onInit end", null);
                g gVar = new g(this);
                this.f177966x1 = gVar;
                this.f177946o.f(gVar);
            }
            r3 r3Var = this.O1;
            if (r3Var != null) {
                r3Var.dismiss();
                this.O1 = null;
            }
            if (!this.F && !this.f177959u1) {
                this.O1 = tw4.e1.O(getContext(), "", 3, getString(R.string.laz), false, true, new v0(this));
            }
            if (this.f177959u1) {
                m2.j("MicroMsg.Note.NoteEditorUI", "open msg note,  out of date", null);
                tw4.e1.r(getContext(), getContext().getString(R.string.h_r), null);
            }
            if (this.f177944l1) {
                if (oj.s0() && (oj.y() || uf.d(getTaskId()))) {
                    oj.z(getTaskId());
                    if (oj.t0()) {
                        ui.b(this);
                    }
                    addIconOptionMenu(0, R.string.g7, R.raw.icons_outlined_multi_task, new j1(this));
                }
                addIconOptionMenu(1, R.string.jzq, R.raw.actionbar_icon_dark_more, new k1(this));
            }
            if (this.f177951q1) {
                setMMTitle(getString(R.string.ce2));
            } else {
                setMMTitle(getString(R.string.ce3));
            }
            setBackBtnVisible(true);
            setBackBtn(new t1(this), R.raw.actionbar_icon_dark_back);
            qo4.l1.c(this);
            if (this.F) {
                n7(true, 300L);
                m7(1, 0L);
            }
            if (this.f177968y0 == 2 && this.f177951q1) {
                am4.t tVar = new am4.t();
                this.f177952r = tVar;
                FrameLayout frameLayout2 = this.f177950q;
                tVar.f4518a = frameLayout2;
                tVar.f4522e = new WeakReference(this);
                tl4.n0.f365664v.f365678l = tVar;
                RecyclerView recyclerView = (RecyclerView) frameLayout2.findViewById(R.id.qov);
                am4.h hVar = new am4.h(this, this);
                tVar.f4520c = hVar;
                recyclerView.setAdapter(hVar);
                boolean z17 = tVar.f4520c.f4498m;
                if (z17 && (viewFindViewById = frameLayout2.findViewById(R.id.qox)) != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/wenote/ui/nativenote/toolview/WNToolViewHolder", "initFootPanel", "(Landroid/view/View;Landroid/content/Context;Lcom/tencent/mm/plugin/wenote/ui/nativenote/toolview/WNToolViewDelegate;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/wenote/ui/nativenote/toolview/WNToolViewHolder", "initFootPanel", "(Landroid/view/View;Landroid/content/Context;Lcom/tencent/mm/plugin/wenote/ui/nativenote/toolview/WNToolViewDelegate;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                recyclerView.setLayoutManager(new am4.k(tVar, this, 0, false, z17));
                View viewFindViewById2 = frameLayout2.findViewById(R.id.qow);
                if (tVar.f4520c.f4497i) {
                    ViewGroup.LayoutParams layoutParams = viewFindViewById2.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.width = tVar.f4520c.f4496h;
                        viewFindViewById2.setLayoutParams(layoutParams);
                        View viewFindViewById3 = frameLayout2.findViewById(R.id.qmd);
                        if (viewFindViewById3 != null && viewFindViewById3.getLayoutParams() != null && (viewFindViewById3.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                            int iH = (tVar.f4520c.f4496h - is4.a.h(this, R.dimen.dj)) / 2;
                            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewFindViewById3.getLayoutParams();
                            marginLayoutParams.setMarginStart(iH);
                            marginLayoutParams.setMarginEnd(iH);
                            viewFindViewById3.setLayoutParams(marginLayoutParams);
                        }
                    }
                    ViewGroup.LayoutParams layoutParams2 = recyclerView.getLayoutParams();
                    if (layoutParams2 != null && (layoutParams2 instanceof ViewGroup.MarginLayoutParams)) {
                        ((ViewGroup.MarginLayoutParams) layoutParams2).setMargins(0, 0, tVar.f4520c.f4496h, 0);
                        recyclerView.setLayoutParams(layoutParams2);
                    }
                }
                ImageButton imageButton = (ImageButton) frameLayout2.findViewById(R.id.qmd).findViewById(R.id.qme);
                imageButton.setImageResource(R.raw.icons_outlined_note_extend);
                imageButton.setContentDescription(imageButton.getContext().getString(R.string.lyn));
                imageButton.setOnClickListener(new am4.l(tVar, this));
                LinearLayout linearLayout = (LinearLayout) frameLayout2.findViewById(R.id.qmk);
                tVar.f4519b = linearLayout;
                tVar.f4523f = (WeImageButton) linearLayout.findViewById(R.id.qkz);
                tVar.f4524g = (WeImageButton) tVar.f4519b.findViewById(R.id.ql0);
                tVar.f4525h = (WeImageButton) tVar.f4519b.findViewById(R.id.qkx);
                tVar.f4526i = (WeImageButton) tVar.f4519b.findViewById(R.id.qkw);
                tVar.f4527j = (WeImageButton) tVar.f4519b.findViewById(R.id.qky);
                String strD = k2.d();
                if (strD.equals("zh_CN") || strD.equals("zh_TW") || strD.equals("zh_HK") || strD.equals("en")) {
                    tVar.f4528k = (WeImageButton) tVar.f4519b.findViewById(R.id.ql1);
                } else {
                    LinearLayout linearLayout2 = (LinearLayout) tVar.f4519b.findViewById(R.id.qml);
                    ViewGroup viewGroup = (ViewGroup) linearLayout2.getParent();
                    int iIndexOfChild = viewGroup.indexOfChild(linearLayout2);
                    View view = (LinearLayout) tVar.f4519b.findViewById(R.id.qmf);
                    ViewGroup viewGroup2 = (ViewGroup) view.getParent();
                    int iIndexOfChild2 = viewGroup2.indexOfChild(view);
                    LinearLayout linearLayout3 = (LinearLayout) tVar.f4519b.findViewById(R.id.qmh);
                    ViewGroup viewGroup3 = (ViewGroup) linearLayout3.getParent();
                    int iIndexOfChild3 = viewGroup3.indexOfChild(linearLayout3);
                    if (iIndexOfChild >= 0 && iIndexOfChild2 >= 0 && iIndexOfChild3 >= 0) {
                        viewGroup.removeView(linearLayout2);
                        viewGroup2.removeView(view);
                        viewGroup3.removeView(linearLayout3);
                        view.setPadding(0, 0, 0, 0);
                        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) view.getLayoutParams();
                        if (layoutParams3 != null) {
                            layoutParams3.weight = 1.0f;
                            layoutParams3.width = 0;
                            view.setLayoutParams(layoutParams3);
                        }
                        viewGroup.addView(view, iIndexOfChild);
                        viewGroup2.addView(linearLayout3, iIndexOfChild3);
                    }
                    tVar.f4528k = null;
                }
                tVar.f4523f.setOnClickListener(new am4.m(tVar));
                tVar.f4524g.setOnClickListener(new am4.n(tVar));
                WeImageButton weImageButton = tVar.f4525h;
                weImageButton.setIconColor(is4.a.d(weImageButton.getContext(), R.color.FG_0));
                tVar.f4525h.setOnClickListener(new am4.o(tVar));
                WeImageButton weImageButton2 = tVar.f4528k;
                if (weImageButton2 != null) {
                    weImageButton2.setIconColor(is4.a.d(tVar.f4525h.getContext(), R.color.FG_0));
                    tVar.f4528k.setOnClickListener(new am4.p(tVar));
                }
                tVar.f4526i.setOnClickListener(new am4.q(tVar));
                tVar.f4527j.setOnClickListener(new am4.r(tVar));
                getWindow().setSoftInputMode(18);
            } else {
                this.f177950q.setVisibility(8);
            }
            this.f177946o.getViewTreeObserver().addOnGlobalLayoutListener(this.I1);
            if (this.f177960v != null) {
                this.f177946o.getViewTreeObserver().addOnGlobalLayoutListener(this.J1);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f177949p1 = jCurrentTimeMillis;
            m2.j("MicroMsg.Note.NoteEditorUI", "startnoteeditorui, oncreate , currenttime is %d", Long.valueOf(jCurrentTimeMillis));
            n8.e().a(921, this);
            androidx.appcompat.app.b bVar5 = this.mController.F;
            if (bVar5 != null && bVar5.j() != null) {
                this.mController.F.j().postDelayed(new u1(this), 100L);
            }
            m2.j("MicroMsg.Note.NoteEditorUI", "startPreMinuteUpload upload = " + this.W1, null);
            if (this.W1 && this.V1 == null) {
                m2.j("MicroMsg.Note.NoteEditorUI", "startPreMinuteUpload", null);
                this.V1 = ((rd5.t0) rd5.t0.f344539d).d(new d1(this), 60000L, 60000L);
            }
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, androidx.activity.ComponentActivity, android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        boolean zOnCreateOptionsMenu = super.onCreateOptionsMenu(menu);
        View viewFindViewById = findViewById(R.id.fr);
        if (viewFindViewById != null) {
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(viewFindViewById, "split_view_icon");
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(viewFindViewById, 40, 26430);
        }
        return zOnCreateOptionsMenu;
    }

    @Override // com.tencent.mm.plugin.fav.ui.detail.BaseFavDetailReportUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        RecyclerView recyclerView;
        super.onDestroy();
        m2.j("MicroMsg.Note.NoteEditorUI", "cancelPreMinuteUpload upload = " + this.W1, null);
        if (this.V1 != null) {
            m2.j("MicroMsg.Note.NoteEditorUI", "cancelPreMinuteUpload", null);
            this.V1.cancel(false);
            this.V1 = null;
        }
        if (!oj.y() && !uf.d(getTaskId())) {
            a7(1);
        }
        m2.j("MicroMsg.Note.NoteEditorUI", "onDestroy %s %s", Integer.valueOf(hashCode()), Long.valueOf(this.B));
        this.U1 = true;
        nl4.f fVar = this.f177969y1;
        if (fVar != null) {
            fVar.r2();
        }
        com.tencent.mm.plugin.wenote.multitask.e eVar = this.f177971z1;
        if (eVar != null) {
            eVar.getClass();
        }
        if (this.f177961v1 && (recyclerView = this.f177946o) != null) {
            recyclerView.U0(this.f177966x1);
            this.f177946o.getViewTreeObserver().removeOnGlobalLayoutListener(this.J1);
        }
        n8.e().s(921, this);
        this.f177947p.getClass();
        t9 t9Var = this.H1;
        if (t9Var != null) {
            t9Var.f();
            this.H1.setVisibility(8);
        }
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, y45.u2
    public void onDrag() {
        super.onDrag();
        if (this.f177961v1) {
            ul4.u.h().n();
            ul4.u.h().p();
        }
        if (this.P) {
            m2.j("MicroMsg.Note.NoteEditorUI", "onSwipeBack close vkb", null);
            hideVKB();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void onKeyboardStateChanged() {
        super.onKeyboardStateChanged();
        boolean z16 = false;
        boolean z17 = keyboardState() == 1;
        this.P = z17;
        if (z17) {
            t9 t9Var = this.H1;
            if (t9Var != null && t9Var.getVisibility() != 8) {
                z16 = true;
            }
            if (!z16) {
                m7(1, 0L);
            }
        }
        if (this.f177961v1) {
            s7();
        }
    }

    @Override // com.tencent.mm.plugin.fav.ui.detail.BaseFavDetailReportUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        tl4.n0 n0Var = this.f177945n;
        if (n0Var != null) {
            n0Var.a();
        }
        nl4.f fVar = this.f177969y1;
        if (fVar != null) {
            fVar.F1();
        }
        com.tencent.mm.plugin.wenote.multitask.e eVar = this.f177971z1;
        if (eVar != null) {
            eVar.A();
        }
        q7(true);
        bm4.d dVar = this.E1;
        if (dVar.e()) {
            dVar.g();
        }
        this.R1 = this.P;
        n7(false, 0L);
        pl4.r rVarA = tl4.b0.b().a();
        if (c7(rVarA)) {
            rVarA.f328395i = this.C1.r(getString(R.string.l_l));
            rVarA.f328397n = this.V;
            rVarA.f328398o = this.W;
            tl4.b0.b().c(rVarA);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i16, strArr, iArr);
        if (iArr == null || iArr.length <= 0) {
            m2.j("MicroMsg.Note.NoteEditorUI", "onRequestPermissionsResult grantResults length 0. requestCode[%d], tid[%d]", Integer.valueOf(i16), Long.valueOf(Thread.currentThread().getId()));
            return;
        }
        m2.j("MicroMsg.Note.NoteEditorUI", "onRequestPermissionsResult requestCode[%d],grantResults[%d] tid[%d]", Integer.valueOf(i16), Integer.valueOf(iArr[0]), Long.valueOf(Thread.currentThread().getId()));
        if (i16 != 64) {
            if (i16 == 80 && iArr[0] != 0) {
                g7();
                return;
            }
            return;
        }
        if (!cv0.c.f((String) rg0.j1.u().d().l(274436, null)) || iArr[0] == 0) {
            return;
        }
        tw4.e1.B(getContext(), getString(R.string.hhm), getString(R.string.hht), getString(R.string.g6z), getString(R.string.aq7), false, new s0(this), null);
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity
    public void onRestoreInstanceState(Bundle bundle) {
        boolean zK0;
        tl0 tl0Var;
        m2.j("MicroMsg.Note.NoteEditorUI", "onRestoreInstanceState() called with: savedInstanceState = [" + bundle + "]", null);
        try {
            vz1.d2 d2VarV = ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Ta().v(this.B);
            if (d2VarV == null || (tl0Var = d2VarV.field_favProto) == null || tl0Var.f410838f.size() <= 1) {
                zK0 = false;
            } else {
                zk0 zk0Var = (zk0) d2VarV.field_favProto.f410838f.get(0);
                m2.j("MicroMsg.Note.NoteEditorUI", "CheckHtmlCdnUrlNull:%s", Boolean.valueOf(x8.K0(zk0Var.f416107s)));
                zK0 = x8.K0(zk0Var.f416107s);
            }
            ql3.f fVar = ql3.f.INSTANCE;
            fVar.idkeyStat(1945L, 0L, 1L, false);
            if (zK0) {
                fVar.idkeyStat(1945L, 1L, 1L, false);
            }
            m2.j("MicroMsg.Note.NoteEditorUI", "onRestoreInstanceState inMagicWindowMode:%s", Boolean.valueOf(oj.y()));
        } catch (Throwable th6) {
            m2.n("MicroMsg.Note.NoteEditorUI", th6, "report err", new Object[0]);
        }
        this.F1 = true;
        super.onRestoreInstanceState(bundle);
    }

    @Override // com.tencent.mm.plugin.fav.ui.detail.BaseFavDetailReportUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m2.j("MicroMsg.Note.NoteEditorUI", "onResume %s", Integer.valueOf(hashCode()));
        nl4.f fVar = this.f177969y1;
        if (fVar != null) {
            fVar.E1();
        }
        com.tencent.mm.plugin.wenote.multitask.e eVar = this.f177971z1;
        if (eVar != null) {
            eVar.z();
        }
        if (this.f177968y0 == 2) {
            int i16 = this.Q1;
            if (i16 != -1) {
                if (i16 != 4097) {
                    if (i16 == 4099 || i16 == 4100) {
                        n7(true, 100L);
                        m7(1, 0L);
                    }
                } else if (!this.P1) {
                    n7(true, 100L);
                    m7(1, 0L);
                }
            } else if (this.R1) {
                n7(true, 100L);
                m7(1, 0L);
            }
        }
        this.Q1 = -1;
        this.P1 = false;
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public synchronized void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        Bitmap bitmapCreateBitmap;
        if (n1Var.getType() != 921) {
            return;
        }
        if (n1Var instanceof ol4.e) {
            ol4.e eVar = (ol4.e) n1Var;
            int i18 = 1;
            if (eVar.f320546f != 1) {
                return;
            }
            if (i17 == 0) {
                m2.j("MicroMsg.Note.NoteEditorUI", "genlong pic , allow", null);
                c2 adapter = this.f177946o.getAdapter();
                if (adapter != null) {
                    int itemCount = adapter.getItemCount();
                    if (itemCount <= 0) {
                        X6();
                        co.a.makeText(getContext(), getContext().getString(R.string.h_w), 1).show();
                        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                        Object[] objArr = new Object[5];
                        objArr[0] = 0;
                        objArr[1] = 0;
                        objArr[2] = 0;
                        objArr[3] = 1;
                        if (!this.f177951q1) {
                            i18 = 0;
                        }
                        objArr[4] = Integer.valueOf(i18);
                        g0Var.c(14811, objArr);
                        return;
                    }
                    try {
                        try {
                            mn0.h hVar = new mn0.h(((int) (Runtime.getRuntime().maxMemory() / 1024)) / 8, getClass());
                            int measuredHeight = 0;
                            for (int i19 = 0; i19 < itemCount; i19++) {
                                h3 h3VarCreateViewHolder = adapter.createViewHolder(this.f177946o, adapter.getItemViewType(i19));
                                adapter.onBindViewHolder(h3VarCreateViewHolder, i19);
                                h3VarCreateViewHolder.itemView.measure(View.MeasureSpec.makeMeasureSpec(this.f177946o.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
                                View view = h3VarCreateViewHolder.itemView;
                                view.layout(0, 0, view.getMeasuredWidth(), h3VarCreateViewHolder.itemView.getMeasuredHeight());
                                int width = h3VarCreateViewHolder.itemView.getWidth();
                                int height = h3VarCreateViewHolder.itemView.getHeight();
                                if (width > 0 && height > 0) {
                                    try {
                                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                                        ArrayList arrayList = new ArrayList();
                                        arrayList.add(config);
                                        ThreadLocal threadLocal = je0.c.f279565a;
                                        arrayList.add(Integer.valueOf(height));
                                        arrayList.add(Integer.valueOf(width));
                                        Object obj = new Object();
                                        Collections.reverse(arrayList);
                                        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/wenote/ui/nativenote/NoteEditorUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                                        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
                                        ie0.a.e(obj, bitmapCreateBitmap2, "com/tencent/mm/plugin/wenote/ui/nativenote/NoteEditorUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                                        try {
                                            h3VarCreateViewHolder.itemView.draw(new Canvas(bitmapCreateBitmap2));
                                        } catch (Exception unused) {
                                            X6();
                                            co.a.makeText(getContext(), getContext().getString(R.string.h_w), 1).show();
                                            com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                                            Object[] objArr2 = new Object[5];
                                            objArr2[0] = 0;
                                            objArr2[1] = 0;
                                            objArr2[2] = 0;
                                            objArr2[3] = 1;
                                            objArr2[4] = Integer.valueOf(this.f177951q1 ? 1 : 0);
                                            g0Var2.c(14811, objArr2);
                                        }
                                        hVar.put(String.valueOf(i19), bitmapCreateBitmap2);
                                        measuredHeight += h3VarCreateViewHolder.itemView.getMeasuredHeight();
                                    } catch (Throwable unused2) {
                                        for (int i26 = 0; i26 < i19; i26++) {
                                            Bitmap bitmap = (Bitmap) hVar.get(String.valueOf(i26));
                                            if (bitmap != null && !bitmap.isRecycled()) {
                                                bitmap.recycle();
                                            }
                                        }
                                        X6();
                                        co.a.makeText(getContext(), getContext().getString(R.string.h_w), 1).show();
                                        return;
                                    }
                                }
                            }
                            try {
                                int iB = is4.a.b(getContext(), 14);
                                try {
                                    int measuredWidth = this.f177946o.getMeasuredWidth() + 0;
                                    Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
                                    ArrayList arrayList2 = new ArrayList();
                                    arrayList2.add(config2);
                                    ThreadLocal threadLocal2 = je0.c.f279565a;
                                    arrayList2.add(Integer.valueOf(measuredHeight + iB));
                                    arrayList2.add(Integer.valueOf(measuredWidth));
                                    Object obj2 = new Object();
                                    Collections.reverse(arrayList2);
                                    ie0.a.d(obj2, arrayList2.toArray(), "com/tencent/mm/plugin/wenote/ui/nativenote/NoteEditorUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                                    bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList2.get(0)).intValue(), ((Integer) arrayList2.get(1)).intValue(), (Bitmap.Config) arrayList2.get(2));
                                    ie0.a.e(obj2, bitmapCreateBitmap, "com/tencent/mm/plugin/wenote/ui/nativenote/NoteEditorUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                                } catch (Throwable unused3) {
                                    m2.e("MicroMsg.Note.NoteEditorUI", "favorite, note, gen long pic ,rgb 888  error,errormsg ", null);
                                    try {
                                        int measuredWidth2 = this.f177946o.getMeasuredWidth() + 0;
                                        int i27 = measuredHeight + iB;
                                        Bitmap.Config config3 = Bitmap.Config.RGB_565;
                                        ArrayList arrayList3 = new ArrayList();
                                        arrayList3.add(config3);
                                        ThreadLocal threadLocal3 = je0.c.f279565a;
                                        arrayList3.add(Integer.valueOf(i27));
                                        arrayList3.add(Integer.valueOf(measuredWidth2));
                                        Object obj3 = new Object();
                                        Collections.reverse(arrayList3);
                                        ie0.a.d(obj3, arrayList3.toArray(), "com/tencent/mm/plugin/wenote/ui/nativenote/NoteEditorUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                                        bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList3.get(0)).intValue(), ((Integer) arrayList3.get(1)).intValue(), (Bitmap.Config) arrayList3.get(2));
                                        ie0.a.e(obj3, bitmapCreateBitmap, "com/tencent/mm/plugin/wenote/ui/nativenote/NoteEditorUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                                    } catch (Throwable unused4) {
                                        com.tencent.mm.plugin.report.service.g0 g0Var3 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                                        Object[] objArr3 = new Object[5];
                                        objArr3[0] = 0;
                                        objArr3[1] = 0;
                                        objArr3[2] = 0;
                                        objArr3[3] = 2;
                                        objArr3[4] = Integer.valueOf(this.f177951q1 ? 1 : 0);
                                        g0Var3.c(14811, objArr3);
                                        m2.e("MicroMsg.Note.NoteEditorUI", "favorite, note, gen long pic , 565 error,errormsg is er:", null);
                                        X6();
                                        co.a.makeText(getContext(), getContext().getString(R.string.h_w), 1).show();
                                        for (int i28 = 0; i28 < itemCount; i28++) {
                                            Bitmap bitmap2 = (Bitmap) hVar.get(String.valueOf(i28));
                                            if (bitmap2 != null && !bitmap2.isRecycled()) {
                                                bitmap2.recycle();
                                            }
                                        }
                                        return;
                                    }
                                }
                                Canvas canvas = new Canvas(bitmapCreateBitmap);
                                canvas.drawColor(-1);
                                int iB2 = is4.a.b(getContext(), 8);
                                for (int i29 = 0; i29 < itemCount; i29++) {
                                    Bitmap bitmap3 = (Bitmap) hVar.get(String.valueOf(i29));
                                    if (bitmap3 != null) {
                                        canvas.drawBitmap(bitmap3, 0, iB2, (Paint) null);
                                        iB2 += bitmap3.getHeight();
                                        if (!bitmap3.isRecycled()) {
                                            bitmap3.recycle();
                                        }
                                    }
                                }
                                r3 r3Var = this.O1;
                                if (r3Var != null && r3Var.isShowing()) {
                                    X6();
                                    rg0.j1.e().j(new a1(this, bitmapCreateBitmap));
                                } else if (bitmapCreateBitmap != null && !bitmapCreateBitmap.isRecycled()) {
                                    bitmapCreateBitmap.recycle();
                                }
                            } catch (Exception e16) {
                                m2.e("MicroMsg.Note.NoteEditorUI", "genlongpic fail,error msg Exception", null);
                                m2.n("MicroMsg.Note.NoteEditorUI", e16, "", new Object[0]);
                                X6();
                                co.a.makeText(getContext(), getContext().getString(R.string.h_w), 1).show();
                                com.tencent.mm.plugin.report.service.g0 g0Var4 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                                Object[] objArr4 = new Object[5];
                                objArr4[0] = 0;
                                objArr4[1] = 0;
                                objArr4[2] = 0;
                                objArr4[3] = 1;
                                objArr4[4] = Integer.valueOf(this.f177951q1 ? 1 : 0);
                                g0Var4.c(14811, objArr4);
                                return;
                            }
                        } catch (Throwable unused5) {
                            m2.e("MicroMsg.Note.NoteEditorUI", "genlongpic fail,Throwable error msg throw", null);
                            X6();
                            co.a.makeText(getContext(), getContext().getString(R.string.h_w), 1).show();
                            com.tencent.mm.plugin.report.service.g0 g0Var5 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                            Object[] objArr5 = new Object[5];
                            objArr5[0] = 0;
                            objArr5[1] = 0;
                            objArr5[2] = 0;
                            objArr5[3] = 2;
                            objArr5[4] = Integer.valueOf(this.f177951q1 ? 1 : 0);
                            g0Var5.c(14811, objArr5);
                        }
                    } catch (Exception unused6) {
                        m2.e("MicroMsg.Note.NoteEditorUI", "genlongpic fail,Exception error msg a", null);
                        X6();
                        co.a.makeText(getContext(), getContext().getString(R.string.h_w), 1).show();
                        com.tencent.mm.plugin.report.service.g0 g0Var6 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                        Object[] objArr6 = new Object[5];
                        objArr6[0] = 0;
                        objArr6[1] = 0;
                        objArr6[2] = 0;
                        objArr6[3] = 2;
                        objArr6[4] = Integer.valueOf(this.f177951q1 ? 1 : 0);
                        g0Var6.c(14811, objArr6);
                    }
                } else {
                    com.tencent.mm.plugin.report.service.g0 g0Var7 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                    Object[] objArr7 = new Object[5];
                    objArr7[0] = 0;
                    objArr7[1] = 0;
                    objArr7[2] = 0;
                    objArr7[3] = 1;
                    objArr7[4] = Integer.valueOf(this.f177951q1 ? 1 : 0);
                    g0Var7.c(14811, objArr7);
                    X6();
                    co.a.makeText(getContext(), getContext().getString(R.string.h_w), 1).show();
                }
            } else {
                com.tencent.mm.plugin.report.service.g0 g0Var8 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                Object[] objArr8 = new Object[5];
                objArr8[0] = 0;
                objArr8[1] = 0;
                objArr8[2] = 0;
                objArr8[3] = 4;
                objArr8[4] = Integer.valueOf(this.f177951q1 ? 1 : 0);
                g0Var8.c(14811, objArr8);
                m2.e("MicroMsg.Note.NoteEditorUI", "genlong pic , not allow", null);
                X6();
                co.a.makeText(getContext(), getContext().getString(R.string.h_w), 1).show();
            }
            this.f177945n.f365683q = eVar.f320550m;
            tl4.d dVar = this.C1;
            dVar.z(dVar.D() - 1, false, null);
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        m2.j("MicroMsg.Note.NoteEditorUI", "onStart %s", Integer.valueOf(hashCode()));
        this.T1.alive();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        m2.j("MicroMsg.Note.NoteEditorUI", "onStop %s", Integer.valueOf(hashCode()));
        this.T1.dead();
    }

    /* JADX WARN: Removed duplicated region for block: B:231:0x0167 A[Catch: all -> 0x01f2, TryCatch #0 {, blocks: (B:159:0x0015, B:161:0x0028, B:164:0x002b, B:166:0x003b, B:168:0x003f, B:170:0x004b, B:173:0x004e, B:177:0x0063, B:179:0x0069, B:181:0x0075, B:183:0x007b, B:185:0x007f, B:186:0x00af, B:187:0x00b2, B:188:0x00b7, B:190:0x00bd, B:192:0x00d0, B:195:0x00dc, B:201:0x00e8, B:202:0x00eb, B:233:0x017b, B:203:0x00ef, B:204:0x00f7, B:205:0x00ff, B:206:0x0107, B:207:0x010f, B:209:0x0119, B:210:0x011d, B:212:0x012d, B:232:0x0174, B:213:0x0133, B:215:0x013c, B:219:0x0144, B:221:0x014a, B:224:0x0153, B:231:0x0167, B:235:0x018a, B:234:0x0182, B:236:0x0193, B:237:0x019c, B:238:0x019e, B:241:0x01a2, B:243:0x01a6, B:244:0x01b3, B:264:0x01f1, B:239:0x019f, B:240:0x01a1), top: B:271:0x0015, outer: #1, inners: #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void p7(java.lang.Object r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 520
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wenote.ui.nativenote.NoteEditorUI.p7(java.lang.Object, boolean):void");
    }

    public void q7(boolean z16) {
        final int i16;
        am4.t tVar = this.f177952r;
        if (tVar != null && tVar.f4521d) {
            tVar.f4521d = false;
            tVar.a(am4.s.Recording, false);
            ol4.a0 a0VarA = ol4.a0.a();
            if (a0VarA.f320525a && !a0VarA.f320528d) {
                a0VarA.b();
            }
            ol4.a0 a0VarA2 = ol4.a0.a();
            String str = w6.k(a0VarA2.f320535k) ? a0VarA2.f320535k : "";
            int i17 = (int) ol4.a0.a().f320527c;
            int iA = (int) kw0.a.a(i17);
            tl4.d dVar = this.C1;
            synchronized (dVar) {
                if (dVar.f365597a != null) {
                    i16 = 0;
                    while (i16 < dVar.f365597a.size()) {
                        if (((pl4.c) dVar.f365597a.get(i16)).c() == 4 && ((pl4.l) dVar.f365597a.get(i16)).f328373x.booleanValue()) {
                            break;
                        } else {
                            i16++;
                        }
                    }
                    i16 = -1;
                } else {
                    i16 = -1;
                }
            }
            pl4.c cVarL = this.C1.l(i16);
            if (!w6.k(str)) {
                m2.e("MicroMsg.Note.NoteEditorUI", "voicePath not exist, remove data from datalist and ui", null);
                this.C1.z(i16, false, null);
                if (z16) {
                    y1(i16);
                }
                pl4.i iVar = new pl4.i();
                iVar.f328407s = "";
                iVar.f328356b = true;
                iVar.f328362h = false;
                this.C1.a(i16, iVar, true);
                this.C1.e(i16 - 1, i16 + 1, true);
                return;
            }
            if (i16 == -1 || cVarL == null || cVarL.c() != 4) {
                return;
            }
            pl4.l lVar = (pl4.l) cVarL;
            lVar.f328373x = Boolean.FALSE;
            lVar.f328384p = 4;
            lVar.f328385q = true;
            lVar.f328413u = ((String) kw0.a.b(a3.f181960a, iA)).toString();
            lVar.f328386r = str;
            lVar.f328415w = i17;
            final tl4.d dVar2 = this.C1;
            dVar2.getClass();
            s4.b(new Runnable() { // from class: tl4.d$$e
                @Override // java.lang.Runnable
                public final void run() {
                    sl4.a aVar = dVar2.f365598b;
                    if (aVar != null) {
                        ((NoteEditorUI) aVar).f3(i16, 0L);
                    }
                }
            });
        }
    }

    public final void r7() {
        nl4.f fVar = this.f177969y1;
        if (fVar != null) {
            fVar.b2(this.C1.r(getString(R.string.l_l)));
        }
    }

    public final void s7() {
        this.K.postDelayed(new k0(this), 200L);
    }

    @Override // com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(q02.o.class);
        hashSet.add(e45.t0.class);
    }

    public void y1(int i16) {
        s4.b(new m(this, i16));
    }
}

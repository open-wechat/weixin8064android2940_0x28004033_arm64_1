package com.tencent.mm.ui.chatting;

import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.CheckResUpdateCacheFileEvent;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.autogen.events.LocalCheckResUpdateCacheFileEvent;
import com.tencent.mm.autogen.events.PauseAutoGetBigImgEvent;
import com.tencent.mm.autogen.events.QBReaderLoadEndEvent;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialCollection;
import com.tencent.mm.plugin.appbrand.openmaterial.model.MaterialModel;
import com.tencent.mm.plugin.handoff.model.AbsHandOffFile;
import com.tencent.mm.plugin.msgquote.model.MsgQuoteItem;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.pluginsdk.ui.otherway.OtherOpenWayAdapterBuilder$buildAdapter$2;
import com.tencent.mm.repairer.config.global.RepairerConfigGlobalApplyResource;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMImageView;
import com.tencent.mm.ui.chatting.gallery.ImageGalleryUI;
import com.tencent.mm.ui.tools.ShowImageUI;
import com.tencent.mm.ui.widget.progress.RoundProgressBtn;
import com.tencent.thumbplayer.api.TPOptionalID;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dl.co;
import dl.ej;
import gf5.vz;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import wq4.r30;

/* loaded from: classes13.dex */
public class AppAttachNewDownloadUI extends MMSecDataActivity implements ht4.o0, com.tencent.mm.modelbase.u0, oh3.q0, s53.z, com.tencent.mm.pluginsdk.ui.tools.n3 {
    public static final /* synthetic */ int S1 = 0;
    public String A;
    public rn0.q B;
    public boolean B1;
    public String C;
    public boolean C1;
    public String D;
    public boolean D1;
    public final boolean E1;
    public String F;
    public final IListener F1;
    public long G;
    public String G1;
    public String H;
    public AppBrandOpenMaterialCollection H1;
    public String I;
    public ra1.v0 I1;

    /* renamed from: J */
    public String f186467J;
    public ra1.z0 J1;
    public String K;
    public com.tencent.mm.ui.widget.dialog.i1 K1;
    public String L;
    public final View.OnClickListener L1;
    public String M;
    public o55.r M1;
    public int N1;
    public int O1;
    public final tw4.t4 P1;
    public final View.OnTouchListener Q1;
    public final View.OnLongClickListener R1;
    public int V;
    public LinearLayout W;
    public TextView X;
    public TextView Y;
    public TextView Z;

    /* renamed from: e */
    public int f186468e;

    /* renamed from: f */
    public MMImageView f186469f;

    /* renamed from: g */
    public RoundProgressBtn f186470g;

    /* renamed from: h */
    public i0 f186471h;

    /* renamed from: i */
    public Button f186472i;

    /* renamed from: l1 */
    public Button f186473l1;

    /* renamed from: m */
    public Button f186474m;

    /* renamed from: n */
    public TextView f186475n;

    /* renamed from: o */
    public TextView f186476o;

    /* renamed from: p */
    public TextView f186477p;

    /* renamed from: p0 */
    public ProgressBar f186478p0;

    /* renamed from: q */
    public RecyclerView f186480q;

    /* renamed from: q1 */
    public AbsHandOffFile f186481q1;

    /* renamed from: r */
    public oh3.l0 f186482r;

    /* renamed from: r1 */
    public b93.v f186483r1;

    /* renamed from: s */
    public String f186484s;

    /* renamed from: s1 */
    public vx4.c f186485s1;

    /* renamed from: t */
    public int f186486t;

    /* renamed from: t1 */
    public LinearLayout f186487t1;

    /* renamed from: u */
    public long f186488u;

    /* renamed from: u1 */
    public ImageView f186489u1;

    /* renamed from: v */
    public String f186490v;

    /* renamed from: v1 */
    public com.tencent.mm.pluginsdk.ui.tools.p3 f186491v1;

    /* renamed from: w */
    public com.tencent.mm.storage.i8 f186492w;

    /* renamed from: w1 */
    public com.tencent.mm.pluginsdk.model.l2 f186493w1;

    /* renamed from: x */
    public boolean f186494x;

    /* renamed from: x0 */
    public TextView f186495x0;

    /* renamed from: y */
    public com.tencent.mm.modelbase.v0 f186497y;

    /* renamed from: y0 */
    public TextView f186498y0;

    /* renamed from: y1 */
    public Drawable f186499y1;

    /* renamed from: z */
    public boolean f186500z;
    public int E = 0;
    public boolean N = false;
    public boolean P = false;
    public boolean Q = true;
    public boolean R = true;
    public boolean S = false;
    public boolean T = false;
    public boolean U = false;

    /* renamed from: p1 */
    public boolean f186479p1 = false;

    /* renamed from: x1 */
    public String f186496x1 = "";

    /* renamed from: z1 */
    public String f186501z1 = "";
    public boolean A1 = false;

    /* renamed from: com.tencent.mm.ui.chatting.AppAttachNewDownloadUI$1 */
    public class AnonymousClass1 extends IListener<QBReaderLoadEndEvent> {
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1362078743;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            AppAttachNewDownloadUI appAttachNewDownloadUI = AppAttachNewDownloadUI.this;
            if (!appAttachNewDownloadUI.B1) {
                return false;
            }
            appAttachNewDownloadUI.finish();
            return false;
        }
    }

    public AppAttachNewDownloadUI() {
        com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.m7h);
        this.B1 = false;
        this.C1 = true;
        this.D1 = false;
        this.E1 = ((x60.g) ((bs.x) bv4.n0.c(bs.x.class))).da(3);
        this.F1 = new IListener<QBReaderLoadEndEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.ui.chatting.AppAttachNewDownloadUI.1
            public AnonymousClass1(androidx.lifecycle.y yVar) {
                super(yVar);
                this.__eventId = -1362078743;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                AppAttachNewDownloadUI appAttachNewDownloadUI = AppAttachNewDownloadUI.this;
                if (!appAttachNewDownloadUI.B1) {
                    return false;
                }
                appAttachNewDownloadUI.finish();
                return false;
            }
        };
        this.G1 = null;
        this.H1 = null;
        this.I1 = null;
        this.J1 = null;
        this.K1 = null;
        this.L1 = new t(this);
        this.M1 = null;
        this.P1 = new u(this);
        this.Q1 = new v(this);
        this.R1 = new w(this);
    }

    public static void L6(AppAttachNewDownloadUI appAttachNewDownloadUI) {
        com.tencent.mm.pluginsdk.model.app.d dVarT6;
        appAttachNewDownloadUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppAttachNewDownloadUI", "start receive file", null);
        if (appAttachNewDownloadUI.f186468e == 74) {
            appAttachNewDownloadUI.p7(12, -1);
            ((gs.e) ((hs.y) bv4.n0.c(hs.y.class))).Ma(appAttachNewDownloadUI.f186492w, null, 1, true);
        } else {
            appAttachNewDownloadUI.p7(13, -1);
            ((gs.e) ((hs.y) bv4.n0.c(hs.y.class))).Ma(appAttachNewDownloadUI.f186492w, null, 0, true);
        }
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().sb(appAttachNewDownloadUI.f186488u, appAttachNewDownloadUI.f186492w);
        if (appAttachNewDownloadUI.f186468e == 74) {
            appAttachNewDownloadUI.v7(true);
        } else {
            if (((gs.g) ((hs.z) bv4.n0.c(hs.z.class))).Fa() && (dVarT6 = appAttachNewDownloadUI.T6()) != null) {
                dVarT6.field_status = 101L;
                dVarT6.field_lastModifyTime = nt0.kc.e();
                com.tencent.mm.pluginsdk.model.app.l5.aa().update(dVarT6, new String[0]);
            }
            appAttachNewDownloadUI.y7();
        }
        ep4.h.f223017a.d(appAttachNewDownloadUI.f186492w, appAttachNewDownloadUI.B);
    }

    public static com.tencent.mm.pluginsdk.model.app.d U6(int i16, long j16, String str, String str2, String str3) {
        com.tencent.mm.pluginsdk.model.app.d dVarR0 = com.tencent.mm.pluginsdk.model.app.l5.aa().R0(j16, str);
        if (dVarR0 != null) {
            Long lValueOf = Long.valueOf(j16);
            int i17 = yy0.t1.f440489a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppAttachNewDownloadUI", "summerapp getAppAttachInfo by msgId [%d] stack[%s]", lValueOf, new yy0.s1());
            return dVarR0;
        }
        if (i16 == 74) {
            return null;
        }
        com.tencent.mm.pluginsdk.model.app.d dVarG = com.tencent.mm.pluginsdk.model.app.t0.g(str2);
        if (dVarG == null) {
            int i18 = yy0.t1.f440489a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppAttachNewDownloadUI", "summerapp getAppAttachInfo by msgId and mediaId is null stack[%s]", new yy0.s1());
            return dVarG;
        }
        if (dVarG.field_msgInfoId != j16 && !com.tencent.mm.vfs.w6.k(dVarG.field_fileFullPath)) {
            int i19 = yy0.t1.f440489a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppAttachNewDownloadUI", "summerapp getAppAttachInfo by mediaId but not match stack[%s]", new yy0.s1());
            com.tencent.mm.pluginsdk.model.app.t0.s(j16, str, str3, null);
            com.tencent.mm.pluginsdk.model.app.d dVarR02 = com.tencent.mm.pluginsdk.model.app.l5.aa().R0(j16, str);
            if (dVarR02 == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppAttachNewDownloadUI", "summerapp getAppAttachInfo create new info from local but failed stack[%s]", new yy0.s1());
                return dVarG;
            }
            ((rd5.t0) rd5.t0.f344539d).h(new y(dVarG, dVarR02), "copyAttachFromLocal");
        }
        return dVarG;
    }

    public static boolean e7(com.tencent.mm.pluginsdk.model.app.d dVar) {
        if (dVar == null) {
            return false;
        }
        com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(dVar.field_fileFullPath);
        return r6Var.m() && r6Var.z() == dVar.field_totalLen;
    }

    public final void A7() {
        Iterator it = Arrays.asList(this.f186470g, this.f186471h.f189598a).iterator();
        while (it.hasNext()) {
            if (((View) it.next()).getVisibility() == 0) {
                r7(8);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x00d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void B7() {
        /*
            Method dump skipped, instructions count: 301
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.AppAttachNewDownloadUI.B7():void");
    }

    public final void M6(List list, List list2) {
        if (v55.c1.f378898a.g(new RepairerConfigGlobalApplyResource()) == 1) {
            if (this.D.startsWith("fts_template") && (this.D.endsWith(".zip") || this.D.endsWith(".7z"))) {
                list.add(getString(R.string.bqr));
                list2.add(25);
            } else if (this.D.startsWith("was_template") && this.D.endsWith(".zip")) {
                list.add(getString(R.string.br6));
                list2.add(26);
            }
            if (this.D.startsWith("fts_feature") && this.D.endsWith(".zip")) {
                list.add(getString(R.string.bqq));
                list2.add(27);
            }
            if (this.D.startsWith("wrd_template") && this.D.endsWith(".zip")) {
                list.add(getString(R.string.bqo));
                list2.add(28);
            }
            if (this.D.startsWith("pardus") && this.D.endsWith(".zip")) {
                list.add(getString(R.string.bqy));
                list2.add(212);
            }
            if (this.D.startsWith("box_template") && this.D.endsWith(".zip")) {
                list.add(getString(R.string.bqm));
                list2.add(210);
            }
            if (this.D.startsWith("box_flight_number") && this.D.endsWith(".txt")) {
                list.add(getString(R.string.bqn));
                list2.add(211);
            }
            if (this.D.startsWith("popup_scan") && this.D.endsWith(".zip")) {
                list.add(getString(R.string.bqz));
                list2.add(213);
            }
            if ((this.D.startsWith("fs_kw_main") && this.D.endsWith(".zip")) || this.D.startsWith("73.1.data")) {
                list.add(getString(R.string.bqt));
                list2.add(215);
            }
            if (this.D.startsWith("tsc") && this.D.endsWith(".zip")) {
                list.add(getString(R.string.br1));
                list2.add(216);
            }
            if (this.D.startsWith("ocr") && this.D.endsWith(".zip")) {
                list.add(getString(R.string.bqu));
                list2.add(218);
            }
            if (this.D.startsWith("mv_default_video") && this.D.endsWith(".zip")) {
                list.add(getString(R.string.bqv));
                list2.add(219);
            }
            if (this.D.startsWith("mv_transition") && this.D.endsWith(".zip")) {
                list.add(getString(R.string.bqx));
                list2.add(Integer.valueOf(TPOptionalID.OPTION_ID_BEFORE_BOOL_VIDEO_ENABLE_MEDIA_CODEC_RELEASE_OUTPUT_BUFFER_WITH_TIMESTAMP));
            }
            if (this.D.startsWith("mv_app_icon") && this.D.endsWith(".zip")) {
                list.add(getString(R.string.bqw));
                list2.add(222);
            }
            if (this.D.startsWith("TextState") && this.D.endsWith(".zip")) {
                list.add(getString(R.string.br4));
                list2.add(220);
            }
            if (this.D.startsWith("ftshotsearch") && this.D.endsWith(".zip")) {
                list.add(getString(R.string.bqs));
                list2.add(223);
            }
            if (this.D.startsWith("webcompt") && this.D.endsWith(".wcpkg")) {
                list.add(getString(R.string.br5));
                list2.add(Integer.valueOf(x61.a1.CTRL_INDEX));
            }
            if (this.D.startsWith("esc") && this.D.endsWith(".zip")) {
                list.add(getString(R.string.bqp));
                list2.add(Integer.valueOf(com.tencent.mm.plugin.appbrand.jsapi.la.CTRL_INDEX));
            }
            if (this.D.startsWith("biztestcase") && this.D.endsWith(".zip")) {
                list.add(getString(R.string.bql));
                list2.add(233);
            }
            if (this.D.startsWith("selecttext") && this.D.endsWith(".zip")) {
                list.add(getString(R.string.br0));
                list2.add(234);
            }
            if ((this.D.startsWith("runtime_package") || this.D.startsWith("pinusruntime") || this.D.startsWith("xwebruntime")) && this.D.endsWith(".zip")) {
                list.add(getString(R.string.br7));
                list2.add(239);
            }
        }
        if (!vs4.c.a()) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            return;
        }
        if (this.D.startsWith("webtimeline") && this.D.endsWith(".wspkg")) {
            list.add(getString(R.string.bqj));
            list2.add(224);
        }
        if (this.D.startsWith(oa.b.INDEX) && this.D.endsWith(".wspkg")) {
            list.add(getString(R.string.bqk));
            list2.add(225);
        }
        if (this.D.startsWith("basic") && this.D.endsWith(".wspkg")) {
            list.add(getString(R.string.bqj));
            list2.add(Integer.valueOf(com.tencent.mm.plugin.appbrand.jsapi.contact.j.CTRL_INDEX));
        }
        if (this.D.startsWith("wx9e221f7828fa7482") && this.D.endsWith(".wspkg")) {
            list.add(getString(R.string.bqk));
            list2.add(227);
        }
        if (this.D.startsWith("wx2f3fb5db9f226462") && this.D.endsWith(".wspkg")) {
            list.add(getString(R.string.bqj));
            list2.add(Integer.valueOf(x61.z0.CTRL_INDEX));
        }
        if (this.D.startsWith("wxe208ce76dfa39515") && this.D.endsWith(".wspkg")) {
            list.add(getString(R.string.bqk));
            list2.add(Integer.valueOf(x61.b0.CTRL_INDEX));
        }
        if (this.D.startsWith("wxf337cbaa27790mb2") && this.D.endsWith(".wspkg")) {
            list.add(getString(R.string.br3));
            list2.add(235);
        }
        String str2 = this.D;
        Locale locale = Locale.ROOT;
        if (str2.toLowerCase(locale).startsWith("MagicBrandService".toLowerCase(locale)) && this.D.endsWith(".wspkg")) {
            list.add(getString(R.string.bqk));
            list2.add(237);
        }
        if (this.D.toLowerCase(locale).startsWith("MagicEcsTimelineSubscribe".toLowerCase(locale)) && this.D.endsWith(".wspkg")) {
            list.add(getString(R.string.nby));
            list2.add(252);
        }
        if (this.D.toLowerCase(locale).startsWith("MagicEcsTimeline".toLowerCase(locale)) && this.D.endsWith(".wspkg")) {
            list.add(getString(R.string.nbx));
            list2.add(248);
        }
        if (this.D.toLowerCase(locale).startsWith("MagicAdPublicService".toLowerCase(locale)) && this.D.endsWith(".wspkg")) {
            list.add(getString(R.string.br2));
            list2.add(Integer.valueOf(com.tencent.mm.plugin.appbrand.jsapi.i6.CTRL_INDEX));
        }
        if (this.D.toLowerCase(locale).startsWith("MagicEcsPublicService".toLowerCase(locale)) && this.D.endsWith(".wspkg")) {
            list.add(getString(R.string.nbw));
            list2.add(Integer.valueOf(com.tencent.mm.plugin.appbrand.jsapi.mc.CTRL_INDEX));
        }
        if (this.D.toLowerCase(locale).startsWith("MagicAdBrandService".toLowerCase(locale)) && this.D.endsWith(".wspkg")) {
            list.add(getString(R.string.bqk));
            list2.add(238);
        }
        if (this.D.toLowerCase(locale).startsWith("MagicFinderCard".toLowerCase(locale)) && this.D.endsWith(".wspkg")) {
            list.add(getString(R.string.bqk));
            list2.add(240);
        }
        if (this.D.toLowerCase(locale).startsWith("MagicEmojiCocos".toLowerCase(locale)) && this.D.endsWith(".wspkg")) {
            list.add(getString(R.string.bqk));
            list2.add(245);
        }
        if (this.D.toLowerCase(locale).startsWith("MagicSclNativeDemo".toLowerCase(locale)) && this.D.endsWith(".wspkg")) {
            list.add(getString(R.string.ldf));
            list2.add(241);
        }
        if (this.D.toLowerCase(locale).startsWith("MagicAdPlayableBasic".toLowerCase(locale)) && this.D.endsWith(".wspkg")) {
            list.add(getString(R.string.lde));
            list2.add(242);
        }
        if (this.D.toLowerCase(locale).startsWith("MagicNewAdPlayableBasic".toLowerCase(locale)) && this.D.endsWith(".wspkg")) {
            list.add(getString(R.string.mft));
            list2.add(246);
        }
        if (this.D.toLowerCase(locale).startsWith("MagicGameLoading".toLowerCase(locale)) && this.D.endsWith(".wspkg")) {
            list.add(getString(R.string.ldd));
            list2.add(243);
        }
        if (this.D.toLowerCase(locale).startsWith("MagicBrushDemo".toLowerCase(locale)) && this.D.endsWith(".wspkg")) {
            list.add(getString(R.string.nbz));
            list2.add(250);
        }
        Map map = v33.q.f378041a;
        for (String str3 : v33.q.f378041a.keySet()) {
            String str4 = this.D;
            Locale locale2 = Locale.ROOT;
            if (str4.toLowerCase(locale2).startsWith(str3.toLowerCase(locale2)) && this.D.endsWith(".wspkg")) {
                list.add(getString(R.string.lpv));
                list2.add(244);
            }
        }
        if (this.D.endsWith(".wspkg")) {
            if (((w33.e) ((x33.i) bv4.n0.c(x33.i.class))).cb(this.D.split("\\.")[0])) {
                list.add(getString(R.string.nbe));
                list2.add(251);
            }
        }
    }

    public final void N6(boolean z16) {
        if (T6() != null) {
            String str = T6().field_fileFullPath;
            String str2 = vj0.b.D() + "jsengine/pkg/";
            if (!com.tencent.mm.vfs.w6.k(str2)) {
                com.tencent.mm.vfs.w6.v(str2);
            }
            StringBuilder sb6 = new StringBuilder();
            sb6.append(str2);
            sb6.append(z16 ? "webtimeline.wspkg" : "index.wspkg");
            String string = sb6.toString();
            com.tencent.mm.vfs.w6.h(string);
            long jD = com.tencent.mm.vfs.w6.d(str, string, false);
            tw4.u7.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, "Done, ret=" + jD, 1).show();
        }
    }

    public final void O6(int i16, int i17) {
        if (T6() != null) {
            LocalCheckResUpdateCacheFileEvent localCheckResUpdateCacheFileEvent = new LocalCheckResUpdateCacheFileEvent();
            ej ejVar = localCheckResUpdateCacheFileEvent.f51827g;
            ejVar.f212721a = i16;
            ejVar.f212722b = i17;
            if (T6() != null) {
                ejVar.f212723c = T6().field_fileFullPath;
            }
            localCheckResUpdateCacheFileEvent.e();
            tw4.u7.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, String.format("apply to mv", new Object[0]), 1).show();
        }
    }

    public final void P6(String str) throws Throwable {
        String strConcat;
        if (T6() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppAttachNewDownloadUI", "getAppAttachInfo is null", null);
            return;
        }
        String str2 = T6().field_fileFullPath;
        String strConcat2 = ((com.tencent.mm.plugin.magicbrush.t6) ((com.tencent.mm.plugin.magicbrush.j4) bv4.n0.c(com.tencent.mm.plugin.magicbrush.j4.class))).ga().concat("mbpkgs/");
        if (!com.tencent.mm.vfs.w6.k(strConcat2)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppAttachNewDownloadUI", "mkdir %s ret:%b", strConcat2, Boolean.valueOf(com.tencent.mm.vfs.w6.v(strConcat2)));
        }
        com.tencent.mm.vfs.w6.u(strConcat2);
        if (str == null || str.length() <= 0) {
            String strReplaceAll = str2.replaceAll(".*/", "").replaceAll(".*_", "");
            strConcat = strReplaceAll;
            str = strReplaceAll.replaceAll("\\.wspkg.*$", "");
        } else {
            strConcat = str.concat(".wspkg");
        }
        String str3 = strConcat2 + strConcat;
        com.tencent.mm.vfs.w6.h(str3);
        long jD = com.tencent.mm.vfs.w6.d(str2, str3, false);
        tw4.u7.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, "Done, ret=" + jD, 1).show();
        ((w33.e) ((x33.i) bv4.n0.c(x33.i.class))).Sa(str);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppAttachNewDownloadUI", "appId: %s, baseFileName: %s, filePath: %s, toPath: %s", str, strConcat, str2, str3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:84:0x00a9, code lost:
    
        if (r5.isEmpty() != false) goto L111;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Q6() {
        /*
            Method dump skipped, instructions count: 462
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.AppAttachNewDownloadUI.Q6():void");
    }

    public final void R6() {
        com.tencent.mm.pluginsdk.model.app.d dVarO;
        if (!this.N && this.f186492w.n2()) {
            rn0.q qVarU = rn0.q.u(this.f186492w.j());
            if (qVarU.f347435i == 6 && !com.tencent.mm.sdk.platformtools.x8.K0(qVarU.f347503z) && (dVarO = com.tencent.mm.pluginsdk.model.app.t0.o(this.f186492w, qVarU.f347459o)) != null && (!com.tencent.mm.vfs.w6.k(dVarO.field_fileFullPath) || com.tencent.mm.vfs.w6.l(dVarO.field_fileFullPath) != dVarO.field_totalLen)) {
                this.f186479p1 = true;
                W6(false);
                dVarO.field_status = 101;
                dVarO.field_lastModifyTime = nt0.kc.e();
                com.tencent.mm.pluginsdk.model.app.l5.aa().update(dVarO, new String[0]);
                y7();
                return;
            }
        }
        DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
        com.tencent.mm.pluginsdk.model.x1.k(doFavoriteEvent, this.f186492w);
        dl.d4 d4Var = doFavoriteEvent.f51437g;
        d4Var.f212565i = this;
        d4Var.f212569m = 39;
        doFavoriteEvent.e();
    }

    public final void S6() throws PackageManager.NameNotFoundException {
        bs.v vVar = (bs.v) bv4.n0.c(bs.v.class);
        bs.v vVar2 = (bs.v) bv4.n0.c(bs.v.class);
        String str = this.F;
        ((as.a) vVar2).getClass();
        String strG = com.tencent.mm.pluginsdk.ui.tools.f.g(str);
        ((as.a) vVar).getClass();
        String strF = com.tencent.mm.pluginsdk.ui.tools.f.f(strG, 0);
        this.f186496x1 = strF;
        if (strF.isEmpty()) {
            this.f186501z1 = "";
            return;
        }
        try {
            ApplicationInfo applicationInfo = getPackageManager().getApplicationInfo(this.f186496x1, 0);
            this.f186499y1 = applicationInfo.loadIcon(getPackageManager());
            this.f186501z1 = applicationInfo.loadLabel(getPackageManager()).toString();
        } catch (PackageManager.NameNotFoundException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppAttachNewDownloadUI", e16, "fetchDefaultInfo:%s", this.f186496x1);
            bs.v vVar3 = (bs.v) bv4.n0.c(bs.v.class);
            String strX6 = X6();
            ((as.a) vVar3).getClass();
            com.tencent.mm.pluginsdk.ui.tools.f.a(strX6, 0);
        }
    }

    @Override // s53.z
    public void T0(s53.e0 e0Var, s53.d0 d0Var) {
        if (e0Var == null || d0Var == null) {
            return;
        }
        int i16 = this.f186468e;
        ArrayList arrayList = d0Var.f351946c;
        if (i16 != 74) {
            if (i16 == 6) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    com.tencent.mm.storage.i8 i8Var = (com.tencent.mm.storage.i8) it.next();
                    if (this.f186488u == i8Var.getMsgId() && i8Var.j() != null) {
                        this.f186492w = i8Var;
                        this.A = i8Var.j();
                        v7(false);
                    }
                }
                return;
            }
            return;
        }
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            com.tencent.mm.storage.i8 i8Var2 = (com.tencent.mm.storage.i8) it5.next();
            if (this.f186488u == i8Var2.getMsgId()) {
                String strJ = i8Var2.j();
                if (this.f186500z && i8Var2.J0() == 0) {
                    strJ = i8Var2.j();
                    if (this.f186500z && strJ != null) {
                        strJ = nt0.g9.u(strJ);
                    }
                }
                rn0.q qVarU = rn0.q.u(strJ);
                if (qVarU != null) {
                    int iFa = ((gs.e) ((hs.y) bv4.n0.c(hs.y.class))).Fa(i8Var2, T6());
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppAttachNewDownloadUI", "update msgId:%s newType:%s newFileStatus:%s", Long.valueOf(this.f186488u), Integer.valueOf(qVarU.f347435i), Integer.valueOf(iFa));
                    int i17 = qVarU.f347435i;
                    if (i17 == 6 && iFa == 1) {
                        if (d7() && Z6()) {
                            v7(true);
                            return;
                        } else {
                            finish();
                            return;
                        }
                    }
                    if (i17 == 6) {
                        if (d7() && Z6()) {
                            return;
                        }
                        finish();
                        return;
                    }
                    return;
                }
                return;
            }
        }
    }

    public final com.tencent.mm.pluginsdk.model.app.d T6() {
        return U6(this.f186468e, this.f186488u, this.f186490v, this.f186484s, this.A);
    }

    @Override // com.tencent.mm.ui.MMActivity
    /* renamed from: V6 */
    public MMActivity getContext() {
        return (MMActivity) super.getContext();
    }

    public final int W6(boolean z16) {
        StringBuilder sb6 = new StringBuilder("getFileSendStatus: isSend = ");
        sb6.append(false);
        sb6.append(", stack = ");
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        sb6.append(new com.tencent.mm.sdk.platformtools.c4());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FilePreviewUtil", sb6.toString(), null);
        return 101;
    }

    public final String X6() {
        rn0.q qVarU = rn0.q.u(this.A);
        if (qVarU == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppAttachNewDownloadUI", "parse content error?? content:%s", this.A);
            return "";
        }
        bs.v vVar = (bs.v) bv4.n0.c(bs.v.class);
        String str = qVarU.f347455n;
        ((as.a) vVar).getClass();
        return com.tencent.mm.pluginsdk.ui.tools.f.g(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:199:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x04aa  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x04d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Y6() throws android.content.res.Resources.NotFoundException, android.content.pm.PackageManager.NameNotFoundException {
        /*
            Method dump skipped, instructions count: 1489
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.AppAttachNewDownloadUI.Y6():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:305:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0310  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean Z6() {
        /*
            Method dump skipped, instructions count: 1097
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.AppAttachNewDownloadUI.Z6():boolean");
    }

    public final void a7() {
        lw.d0 d0Var = (lw.d0) bv4.n0.c(lw.d0.class);
        s83.i iVar = new s83.i(getContext());
        ((kw.m) d0Var).getClass();
        ly4.b bVar = new ly4.b(iVar);
        this.f186483r1 = bVar;
        bVar.c0(this.C, this.F, this.E, true);
        ((ly4.b) ((ly4.c) this.f186483r1)).d0(this.F, this.D);
        this.f186481q1.saveToMultiTaskInfo(this.f186483r1.f13397a);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.n3
    public lw.g0 b5() {
        return new lw.g0(false, this.f186474m.getText().toString(), this.f186472i.getText().toString(), ((as.a) ((bs.v) bv4.n0.c(bs.v.class))).aa(X6(), 0) ? this.f186501z1 : "", this.f186474m.getVisibility() == 0, this.f186472i.getVisibility() == 0);
    }

    public final void b7() {
        com.tencent.mm.pluginsdk.model.d2 d2Var = new com.tencent.mm.pluginsdk.model.d2(X6(), this.C);
        d2Var.f178981d = this.f186488u;
        d2Var.f178982e = this.f186490v;
        d2Var.f178980c = this.F;
        d2Var.f178984g = 3;
        ((as.a) ((bs.v) bv4.n0.c(bs.v.class))).getClass();
        this.f186493w1 = new com.tencent.mm.pluginsdk.ui.otherway.s0(this, d2Var);
    }

    public final void c7() {
        if (!yy0.t1.b(this.C) && this.f186493w1 == null) {
            b7();
            RecyclerView recyclerView = this.f186480q;
            com.tencent.mm.pluginsdk.ui.otherway.s0 s0Var = (com.tencent.mm.pluginsdk.ui.otherway.s0) this.f186493w1;
            if (s0Var.f180562o == null) {
                com.tencent.mm.pluginsdk.ui.otherway.p0 p0Var = new com.tencent.mm.pluginsdk.ui.otherway.p0(new OtherOpenWayAdapterBuilder$buildAdapter$2(), s0Var.f());
                s0Var.f180562o = p0Var;
                p0Var.A = s0Var.f180564q;
            }
            recyclerView.setAdapter(s0Var.f180562o);
            ((com.tencent.mm.pluginsdk.ui.otherway.s0) this.f186493w1).f180563p = new g(this);
        }
        com.tencent.mm.pluginsdk.model.l2 l2Var = this.f186493w1;
        if (l2Var != null) {
            ((com.tencent.mm.pluginsdk.ui.otherway.s0) l2Var).l();
            ArrayList arrayList = ((com.tencent.mm.pluginsdk.ui.otherway.s0) this.f186493w1).f180570f;
            boolean z16 = arrayList == null || arrayList.isEmpty();
            this.C1 = z16;
            if (z16) {
                s7(0);
                this.f186480q.setVisibility(8);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f186472i.getLayoutParams();
                marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, is4.a.f(getContext(), R.dimen.dr));
                j7();
                this.f186475n.setText(R.string.nc3);
            } else {
                this.f186472i.setVisibility(8);
                this.f186480q.setVisibility(0);
                this.f186480q.setLayoutManager(new LinearLayoutManager(this, 0, false));
                this.f186475n.setText(R.string.brw);
                if (this.f186480q.getItemDecorationCount() == 0) {
                    this.f186480q.N(new h(this));
                }
            }
            v7(false);
        }
    }

    @Override // oh3.q0
    public void d0(oh3.l0 l0Var) {
        ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.ui.chatting.AppAttachNewDownloadUI$$e
            @Override // java.lang.Runnable
            public final void run() {
                int i16 = AppAttachNewDownloadUI.S1;
                AppAttachNewDownloadUI appAttachNewDownloadUI = this.f186508d;
                appAttachNewDownloadUI.getClass();
                co.a.makeText(appAttachNewDownloadUI, R.string.brz, 0).show();
                appAttachNewDownloadUI.v7(false);
            }
        });
    }

    public final boolean d7() {
        MsgQuoteItem msgQuoteItem;
        this.f186486t = getIntent().getIntExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
        this.f186488u = getIntent().getLongExtra("app_msg_id", -1L);
        this.f186490v = getIntent().getStringExtra("msg_talker");
        this.S = getIntent().getBooleanExtra("choose_way", false);
        this.V = getIntent().getIntExtra("msg_type", 0);
        if (this.f186488u == -1) {
            return false;
        }
        this.f186494x = getIntent().getBooleanExtra("app_show_share", true);
        com.tencent.mm.storage.i8 i8VarS1 = sn0.g0.S1(this.f186490v, this.f186488u);
        this.f186492w = i8VarS1;
        if (i8VarS1 == null || i8VarS1.getMsgId() == 0 || this.f186492w.j() == null) {
            if (!(this.V == 1) || (msgQuoteItem = (MsgQuoteItem) getIntent().getParcelableExtra("key_quoted_msg")) == null) {
                return false;
            }
            com.tencent.mm.storage.i8 i8Var = new com.tencent.mm.storage.i8();
            this.f186492w = i8Var;
            i8Var.setType(msgQuoteItem.f140681d);
            this.f186492w.v1(msgQuoteItem.f140682e);
            this.f186492w.G1(msgQuoteItem.f140683f);
            this.f186492w.r3(msgQuoteItem.f140686i);
            this.f186492w.g1(msgQuoteItem.f140687m);
            if (com.tencent.mm.sdk.platformtools.x8.D0(msgQuoteItem.f140684g, nt0.w1.s())) {
                this.f186492w.p1(1);
            }
        }
        this.f186500z = com.tencent.mm.storage.d3.E4(this.f186492w.V0());
        return true;
    }

    public final boolean f7() {
        com.tencent.mm.pluginsdk.model.app.d dVarT6 = T6();
        if (dVarT6 == null) {
            return true;
        }
        if (com.tencent.mm.vfs.w6.k(dVarT6.field_fileFullPath)) {
            this.f186471h.a(8);
            return true;
        }
        g7();
        if (this.f186486t != 3) {
            return false;
        }
        Intent intent = new Intent();
        intent.putExtra("resLoadFailed", true);
        setResult(-1, intent);
        finish();
        return false;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        Object obj = this.f186485s1;
        if (obj != null) {
            ((com.tencent.mm.plugin.ball.service.d) obj).w1();
        }
        super.finish();
    }

    public final void g7() {
        this.W.setVisibility(0);
        this.f186471h.b(false);
        this.Z.setVisibility(8);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a4p;
    }

    public final void h7(int i16) throws Throwable {
        if (i16 == 215) {
            LocalCheckResUpdateCacheFileEvent localCheckResUpdateCacheFileEvent = new LocalCheckResUpdateCacheFileEvent();
            ej ejVar = localCheckResUpdateCacheFileEvent.f51827g;
            ejVar.f212721a = 73;
            ejVar.f212722b = 1;
            if (T6() != null) {
                ejVar.f212723c = T6().field_fileFullPath;
            }
            localCheckResUpdateCacheFileEvent.e();
            tw4.u7.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, String.format("apply success", new Object[0]), 1).show();
            return;
        }
        if (i16 != 216) {
            switch (i16) {
                case 25:
                    if (T6() != null) {
                        LocalCheckResUpdateCacheFileEvent localCheckResUpdateCacheFileEvent2 = new LocalCheckResUpdateCacheFileEvent();
                        ej ejVar2 = localCheckResUpdateCacheFileEvent2.f51827g;
                        ejVar2.f212721a = 27;
                        ejVar2.f212722b = 1;
                        if (T6() != null) {
                            ejVar2.f212723c = T6().field_fileFullPath;
                        }
                        localCheckResUpdateCacheFileEvent2.e();
                        tw4.u7.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, String.format("current template is %d", Integer.valueOf(com.tencent.mm.plugin.websearch.o1.a(0))), 1).show();
                        com.tencent.mm.xwebutil.r0.b("com.tencent.mm.intent.ACTION_KILL_TOOLS_PROCESS");
                        return;
                    }
                    return;
                case 26:
                    LocalCheckResUpdateCacheFileEvent localCheckResUpdateCacheFileEvent3 = new LocalCheckResUpdateCacheFileEvent();
                    ej ejVar3 = localCheckResUpdateCacheFileEvent3.f51827g;
                    ejVar3.f212721a = 40;
                    ejVar3.f212722b = 1;
                    if (T6() != null) {
                        ejVar3.f212723c = T6().field_fileFullPath;
                        ejVar3.f212723c = T6().field_fileFullPath;
                    }
                    localCheckResUpdateCacheFileEvent3.e();
                    tw4.u7.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, String.format("current wxa template is %d", Integer.valueOf(com.tencent.mm.plugin.websearch.o1.a(3))), 1).show();
                    return;
                case 27:
                    CheckResUpdateCacheFileEvent checkResUpdateCacheFileEvent = new CheckResUpdateCacheFileEvent();
                    dl.s2 s2Var = checkResUpdateCacheFileEvent.f51400g;
                    s2Var.f214046a = 35;
                    s2Var.f214047b = 1;
                    if (T6() != null) {
                        s2Var.f214048c = T6().field_fileFullPath;
                    }
                    checkResUpdateCacheFileEvent.e();
                    tw4.u7.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, String.format("apply success", new Object[0]), 1).show();
                    return;
                case 28:
                    LocalCheckResUpdateCacheFileEvent localCheckResUpdateCacheFileEvent4 = new LocalCheckResUpdateCacheFileEvent();
                    ej ejVar4 = localCheckResUpdateCacheFileEvent4.f51827g;
                    ejVar4.f212721a = 27;
                    ejVar4.f212722b = 2;
                    if (T6() != null) {
                        ejVar4.f212723c = T6().field_fileFullPath;
                    }
                    localCheckResUpdateCacheFileEvent4.e();
                    tw4.u7.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, String.format("current browse template is %d", Integer.valueOf(com.tencent.mm.plugin.websearch.o1.a(1))), 1).show();
                    return;
                default:
                    switch (i16) {
                        case 210:
                            CheckResUpdateCacheFileEvent checkResUpdateCacheFileEvent2 = new CheckResUpdateCacheFileEvent();
                            dl.s2 s2Var2 = checkResUpdateCacheFileEvent2.f51400g;
                            s2Var2.f214046a = 62;
                            s2Var2.f214047b = 1;
                            if (T6() != null) {
                                s2Var2.f214048c = T6().field_fileFullPath;
                            }
                            checkResUpdateCacheFileEvent2.e();
                            tw4.u7.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, String.format("apply success", new Object[0]), 1).show();
                            return;
                        case 211:
                            CheckResUpdateCacheFileEvent checkResUpdateCacheFileEvent3 = new CheckResUpdateCacheFileEvent();
                            dl.s2 s2Var3 = checkResUpdateCacheFileEvent3.f51400g;
                            s2Var3.f214046a = 62;
                            s2Var3.f214047b = 2;
                            if (T6() != null) {
                                s2Var3.f214048c = T6().field_fileFullPath;
                            }
                            checkResUpdateCacheFileEvent3.e();
                            tw4.u7.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, String.format("apply success", new Object[0]), 1).show();
                            return;
                        case 212:
                            LocalCheckResUpdateCacheFileEvent localCheckResUpdateCacheFileEvent5 = new LocalCheckResUpdateCacheFileEvent();
                            ej ejVar5 = localCheckResUpdateCacheFileEvent5.f51827g;
                            ejVar5.f212721a = 66;
                            ejVar5.f212722b = 1;
                            if (T6() != null) {
                                ejVar5.f212723c = T6().field_fileFullPath;
                            }
                            localCheckResUpdateCacheFileEvent5.e();
                            tw4.u7.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, String.format("current pardus template is %d", Integer.valueOf(com.tencent.mm.plugin.websearch.o1.a(5))), 1).show();
                            return;
                        case 213:
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppAttachNewDownloadUI", "applyToScanGoods", null);
                            CheckResUpdateCacheFileEvent checkResUpdateCacheFileEvent4 = new CheckResUpdateCacheFileEvent();
                            dl.s2 s2Var4 = checkResUpdateCacheFileEvent4.f51400g;
                            s2Var4.f214046a = 64;
                            s2Var4.f214047b = 1;
                            if (T6() != null) {
                                s2Var4.f214048c = T6().field_fileFullPath;
                            }
                            checkResUpdateCacheFileEvent4.e();
                            tw4.u7.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, String.format("apply success", new Object[0]), 1).show();
                            return;
                        default:
                            switch (i16) {
                                case 218:
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppAttachNewDownloadUI", "applyToImageOcr", null);
                                    CheckResUpdateCacheFileEvent checkResUpdateCacheFileEvent5 = new CheckResUpdateCacheFileEvent();
                                    dl.s2 s2Var5 = checkResUpdateCacheFileEvent5.f51400g;
                                    s2Var5.f214046a = 84;
                                    s2Var5.f214047b = 1;
                                    if (T6() != null) {
                                        s2Var5.f214048c = T6().field_fileFullPath;
                                    }
                                    checkResUpdateCacheFileEvent5.e();
                                    tw4.u7.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, String.format("apply success", new Object[0]), 1).show();
                                    return;
                                case 219:
                                    O6(87, 1);
                                    return;
                                case 220:
                                    if (T6() != null) {
                                        LocalCheckResUpdateCacheFileEvent localCheckResUpdateCacheFileEvent6 = new LocalCheckResUpdateCacheFileEvent();
                                        ej ejVar6 = localCheckResUpdateCacheFileEvent6.f51827g;
                                        ejVar6.f212721a = 86;
                                        ejVar6.f212722b = 2;
                                        if (T6() != null) {
                                            ejVar6.f212723c = T6().field_fileFullPath;
                                        }
                                        localCheckResUpdateCacheFileEvent6.e();
                                        tw4.u7.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, String.format("apply to TextStatus", new Object[0]), 1).show();
                                        return;
                                    }
                                    return;
                                case TPOptionalID.OPTION_ID_BEFORE_BOOL_VIDEO_ENABLE_MEDIA_CODEC_RELEASE_OUTPUT_BUFFER_WITH_TIMESTAMP /* 221 */:
                                    O6(92, 1);
                                    return;
                                case 222:
                                    O6(92, 2);
                                    return;
                                case 223:
                                    LocalCheckResUpdateCacheFileEvent localCheckResUpdateCacheFileEvent7 = new LocalCheckResUpdateCacheFileEvent();
                                    ej ejVar7 = localCheckResUpdateCacheFileEvent7.f51827g;
                                    ejVar7.f212721a = 95;
                                    ejVar7.f212722b = 1;
                                    if (T6() != null) {
                                        ejVar7.f212723c = T6().field_fileFullPath;
                                    }
                                    localCheckResUpdateCacheFileEvent7.e();
                                    tw4.u7.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, String.format("current ftshotsearch template is %d", Integer.valueOf(com.tencent.mm.plugin.websearch.o1.a(9))), 1).show();
                                    return;
                                case 224:
                                    N6(true);
                                    return;
                                case 225:
                                    N6(false);
                                    return;
                                case com.tencent.mm.plugin.appbrand.jsapi.contact.j.CTRL_INDEX /* 226 */:
                                    P6("");
                                    return;
                                case 227:
                                    P6("wx9e221f7828fa7482");
                                    return;
                                case com.tencent.mm.plugin.appbrand.jsapi.la.CTRL_INDEX /* 228 */:
                                    LocalCheckResUpdateCacheFileEvent localCheckResUpdateCacheFileEvent8 = new LocalCheckResUpdateCacheFileEvent();
                                    ej ejVar8 = localCheckResUpdateCacheFileEvent8.f51827g;
                                    ejVar8.f212721a = 79;
                                    ejVar8.f212722b = 2;
                                    if (T6() != null) {
                                        ejVar8.f212723c = T6().field_fileFullPath;
                                    }
                                    localCheckResUpdateCacheFileEvent8.e();
                                    tw4.u7.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, String.format("current emojisearch template is %d", Integer.valueOf(com.tencent.mm.plugin.websearch.o1.a(10))), 1).show();
                                    return;
                                default:
                                    switch (i16) {
                                        case x61.a1.CTRL_INDEX /* 230 */:
                                            break;
                                        case x61.z0.CTRL_INDEX /* 231 */:
                                            P6("wx2f3fb5db9f226462");
                                            return;
                                        case x61.b0.CTRL_INDEX /* 232 */:
                                            P6("wxe208ce76dfa39515");
                                            return;
                                        case 233:
                                            break;
                                        case 234:
                                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppAttachNewDownloadUI", "applyToSelectText", null);
                                            CheckResUpdateCacheFileEvent checkResUpdateCacheFileEvent6 = new CheckResUpdateCacheFileEvent();
                                            dl.s2 s2Var6 = checkResUpdateCacheFileEvent6.f51400g;
                                            s2Var6.f214046a = 84;
                                            s2Var6.f214047b = 2;
                                            if (T6() != null) {
                                                s2Var6.f214048c = T6().field_fileFullPath;
                                            }
                                            checkResUpdateCacheFileEvent6.e();
                                            tw4.u7.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, String.format("apply success", new Object[0]), 1).show();
                                            return;
                                        case 235:
                                            P6("wxf337cbaa27790mb2");
                                            return;
                                        case com.tencent.mm.plugin.appbrand.jsapi.i6.CTRL_INDEX /* 236 */:
                                            P6("MagicAdPublicService");
                                            return;
                                        case 237:
                                            P6("MagicBrandService");
                                            return;
                                        case 238:
                                            P6("MagicAdBrandService");
                                            return;
                                        case 239:
                                            if (T6() == null) {
                                                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppAttachNewDownloadUI", "applyToXWebRuntime, no attach info", null);
                                                return;
                                            }
                                            String str = T6().field_fileFullPath;
                                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppAttachNewDownloadUI", "applyToXWebRuntime, attach filePath: " + str, null);
                                            String strD = vj0.b.D();
                                            if (com.tencent.mm.vfs.w6.k(strD)) {
                                                com.tencent.mm.vfs.w6.f(strD);
                                            }
                                            com.tencent.mm.vfs.w6.v(strD);
                                            String str2 = strD + "runtime_package.zip";
                                            com.tencent.mm.vfs.w6.h(str2);
                                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppAttachNewDownloadUI", "applyToXWebRuntime, toPath: " + str2 + ", result:" + com.tencent.mm.vfs.w6.d(str, str2, false), null);
                                            com.tencent.xweb.z2.o(getContext(), str2);
                                            com.tencent.mm.vfs.w6.h(str2);
                                            return;
                                        case 240:
                                            P6("MagicFinderCard");
                                            return;
                                        case 241:
                                            P6("MagicSclNativeDemo");
                                            return;
                                        case 242:
                                            P6("MagicAdPlayableBasic");
                                            return;
                                        case 243:
                                            P6("MagicGameLoading");
                                            return;
                                        case 244:
                                            P6(null);
                                            break;
                                        case 245:
                                            P6("MagicEmojiCocos");
                                            return;
                                        case 246:
                                            P6("MagicNewAdPlayableBasic");
                                            return;
                                        case 247:
                                            P6("MagicEcsKFDynamicCard");
                                            return;
                                        case 248:
                                            P6("MagicEcsTimeline");
                                            return;
                                        case com.tencent.mm.plugin.appbrand.jsapi.mc.CTRL_INDEX /* 249 */:
                                            P6("MagicEcsPublicService");
                                            return;
                                        case 250:
                                            P6("MagicBrushDemo");
                                            return;
                                        case 251:
                                            if (!com.tencent.mm.vfs.w6.h(((com.tencent.mm.plugin.magicbrush.t6) ((com.tencent.mm.plugin.magicbrush.j4) bv4.n0.c(com.tencent.mm.plugin.magicbrush.j4.class))).ga() + "mbpkgs/" + this.D)) {
                                                tw4.u7.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, "No debug pkg found", 1).show();
                                                return;
                                            }
                                            ((w33.e) ((x33.i) bv4.n0.c(x33.i.class))).aa(this.D.toLowerCase(Locale.ROOT).split("\\.")[0]);
                                            tw4.u7.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, "Done", 1).show();
                                            return;
                                        case 252:
                                            P6("MagicEcsTimelineSubscribe");
                                            return;
                                        default:
                                            return;
                                    }
                                    if (T6() != null) {
                                        String str3 = T6().field_fileFullPath;
                                        String str4 = vj0.b.D() + "webcompt_debug/jsapi/";
                                        if (!com.tencent.mm.vfs.w6.k(str4)) {
                                            com.tencent.mm.vfs.w6.v(str4);
                                        }
                                        String str5 = str4 + "webcompt.wcpkg";
                                        com.tencent.mm.vfs.w6.h(str5);
                                        long jD = com.tencent.mm.vfs.w6.d(str3, str5, false);
                                        tw4.u7.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, "Done, ret=" + jD, 1).show();
                                        return;
                                    }
                                    return;
                            }
                    }
            }
        }
        LocalCheckResUpdateCacheFileEvent localCheckResUpdateCacheFileEvent9 = new LocalCheckResUpdateCacheFileEvent();
        ej ejVar9 = localCheckResUpdateCacheFileEvent9.f51827g;
        ejVar9.f212721a = 79;
        ejVar9.f212722b = 1;
        if (T6() != null) {
            ejVar9.f212723c = T6().field_fileFullPath;
        }
        localCheckResUpdateCacheFileEvent9.e();
        tw4.u7.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, String.format("apply success", new Object[0]), 1).show();
        if (T6() != null) {
            String str6 = T6().field_fileFullPath;
            String str7 = vj0.b.D() + "biztest/";
            if (com.tencent.mm.vfs.w6.k(str7)) {
                com.tencent.mm.vfs.w6.f(str7);
            }
            com.tencent.mm.vfs.w6.v(str7);
            long jR = com.tencent.mm.vfs.w6.R(str6, str7);
            tw4.u7.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, "Done, ret=" + jR, 1).show();
        }
    }

    public final void i7() {
        int i16 = this.f186468e;
        if (i16 != 0) {
            if (i16 != 2) {
                if (i16 == 74 || i16 == 6) {
                    if (f7()) {
                        if (com.tencent.mm.sdk.platformtools.x8.G0(this.F)) {
                            u7();
                            o7(true);
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppAttachNewDownloadUI", "onDownLoadImpl", null);
                            v7(false);
                        }
                    }
                } else if (i16 != 7) {
                    s7(0);
                    x7();
                    t7(8);
                } else {
                    Intent intent = new Intent();
                    intent.putExtra("App_MsgId", this.f186488u);
                    intent.putExtra("App_MsgTalker", this.f186492w.V0());
                    setResult(-1, intent);
                    finish();
                }
            } else if (f7()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppAttachNewDownloadUI", "[ImageGalleryUI] showImage", null);
                Intent intent2 = new Intent(this, (Class<?>) ImageGalleryUI.class);
                intent2.putExtra("img_gallery_msg_id", this.f186492w.getMsgId());
                intent2.putExtra("img_gallery_talker", this.f186492w.V0());
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent2);
                Collections.reverse(arrayList);
                ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/ui/chatting/AppAttachNewDownloadUI", "showImage", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                startActivity((Intent) arrayList.get(0));
                ie0.a.f(this, "com/tencent/mm/ui/chatting/AppAttachNewDownloadUI", "showImage", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                finish();
                overridePendingTransition(0, 0);
                o7(true);
            }
        } else if (f7()) {
            if (com.tencent.mm.sdk.platformtools.x8.G0(this.F)) {
                u7();
                o7(true);
            } else {
                t7(8);
                this.f186471h.a(8);
                if (yy0.t1.b(X6())) {
                    this.f186474m.setVisibility(8);
                    s7(8);
                } else {
                    s7(0);
                    x7();
                }
                w7();
            }
        }
        if (this.f186481q1.getFileStatus() != 1) {
            this.f186481q1.setFileStatus(1);
            com.tencent.mm.pluginsdk.model.app.d dVarT6 = T6();
            if (dVarT6 != null) {
                AbsHandOffFile absHandOffFile = this.f186481q1;
                String str = dVarT6.field_fileFullPath;
                int i17 = yy0.t1.f440489a;
                if (str == null) {
                    str = "";
                }
                absHandOffFile.setFullPath(str);
            }
            ((mx2.i) bv4.n0.c(mx2.i.class)).B9(this.f186481q1);
            ((mx2.i) bv4.n0.c(mx2.i.class)).qb(this.f186481q1);
        }
        bs.a0 a0Var = (bs.a0) bv4.n0.c(bs.a0.class);
        String str2 = this.F;
        String strX6 = X6();
        ((as.s) a0Var).getClass();
        if (com.tencent.mm.pluginsdk.model.g3.k(str2, strX6)) {
            return;
        }
        if (yy0.t1.b(this.C)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppAttachNewDownloadUI", "loadOpenMaterials, filePath is empty", null);
            return;
        }
        if (this.C.equals(this.G1) && this.H1 != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppAttachNewDownloadUI", "loadOpenMaterials, already load", null);
            return;
        }
        MaterialModel materialModelB = MaterialModel.b(this.C, this.F);
        com.tencent.mm.plugin.appbrand.service.m4 m4Var = (com.tencent.mm.plugin.appbrand.service.m4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.m4.class);
        if (m4Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppAttachNewDownloadUI", "loadOpenMaterials, openMaterialService is null", null);
            return;
        }
        ra1.p pVar = (ra1.p) m4Var;
        if (pVar.Ba(ta1.g.ATTACH)) {
            pVar.ma(materialModelB, new j0(this, materialModelB, pVar));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppAttachNewDownloadUI", "loadOpenMaterials, openMaterialService is not enabled", null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x01c5  */
    @Override // com.tencent.mm.ui.MMActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void initView() {
        /*
            Method dump skipped, instructions count: 1013
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.AppAttachNewDownloadUI.initView():void");
    }

    public final void j7() {
        this.f186472i.setBackgroundColor(getColor(R.color.abt));
        this.f186472i.setTextColor(getColor(R.color.abu));
    }

    public final boolean k7() {
        return l7(this.C, this.F, this.D, this.H);
    }

    public final boolean l7(String str, String str2, String str3, String str4) {
        if (!((pa0.f2) ((vj.j8) bv4.n0.c(vj.j8.class))).da(str2)) {
            return true;
        }
        vz vzVarAa = ((pa0.f2) ((vj.j8) bv4.n0.c(vj.j8.class))).aa(str, str2, str3, str4);
        x74.e eVar = new x74.e();
        eVar.f421297c = 1300;
        eVar.f421298d = false;
        com.tencent.mm.storage.i8 i8Var = this.f186492w;
        if (i8Var != null) {
            x74.f fVar = eVar.f421313s;
            Map map = fVar.f421321d;
            String strV0 = i8Var.V0();
            int i16 = yy0.t1.f440489a;
            if (strV0 == null) {
                strV0 = "";
            }
            map.put("chat", strV0);
            com.tencent.mm.storage.i8 i8Var2 = this.f186492w;
            String strR = com.tencent.mm.ui.chatting.viewitems.a0.r(i8Var2, com.tencent.mm.storage.d3.E4(i8Var2.V0()), false);
            fVar.f421321d.put("sourceuser", strR != null ? strR : "");
        }
        if (!((pa0.f2) ((vj.j8) bv4.n0.c(vj.j8.class))).sa(vzVarAa, eVar)) {
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppAttachNewDownloadUI", "openByTing", null);
        return false;
    }

    public final boolean m7(boolean z16) {
        boolean z17;
        r30 r30Var = new r30();
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("key_multi_task_common_info");
        if (byteArrayExtra != null) {
            try {
                r30Var.parseFrom(byteArrayExtra);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppAttachNewDownloadUI", e16, "", new Object[0]);
            }
        }
        com.tencent.mm.storage.i8 i8Var = this.f186492w;
        if (i8Var != null) {
            boolean z18 = nt0.s9.z(i8Var);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppAttachNewDownloadUI", "shareForbidden: %s", Boolean.valueOf(z18));
            z17 = z18;
        } else {
            z17 = false;
        }
        bs.v vVar = (bs.v) bv4.n0.c(bs.v.class);
        long j16 = this.f186488u;
        String strV0 = this.f186492w.V0();
        String str = this.C;
        String str2 = this.F;
        String str3 = this.D;
        int i16 = this.E;
        ((as.a) vVar).getClass();
        return com.tencent.mm.pluginsdk.ui.tools.f.l(j16, strV0, z17, str, str2, str3, i16, r30Var, z16);
    }

    public final void n7() {
        com.tencent.mm.pluginsdk.model.app.d dVarT6 = T6();
        if (dVarT6 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppAttachNewDownloadUI", "open fail, info is null", null);
            return;
        }
        String str = dVarT6.field_fileFullPath;
        if (str == null || str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppAttachNewDownloadUI", "open fail, field fileFullPath is null", null);
            return;
        }
        String str2 = dVarT6.field_fileFullPath;
        if (this.f186486t == 1) {
            bs.v vVar = (bs.v) bv4.n0.c(bs.v.class);
            long j16 = this.f186488u;
            String strV0 = this.f186492w.V0();
            String str3 = this.F;
            String str4 = this.D;
            ((as.a) vVar).getClass();
            com.tencent.mm.pluginsdk.ui.tools.f.k(this, j16, strV0, str2, str3, str4, 7);
        } else {
            bs.v vVar2 = (bs.v) bv4.n0.c(bs.v.class);
            long j17 = this.f186488u;
            String strV02 = this.f186492w.V0();
            String str5 = this.F;
            String str6 = this.D;
            ((as.a) vVar2).getClass();
            com.tencent.mm.pluginsdk.ui.tools.f.k(this, j17, strV02, str2, str5, str6, 1);
        }
        Button button = this.f186472i;
        if (button != null) {
            button.setEnabled(false);
        }
        Button button2 = this.f186474m;
        if (button2 != null) {
            button2.setEnabled(false);
        }
        this.B1 = true;
    }

    public final void o7(boolean z16) {
        String str;
        if (this.T) {
            return;
        }
        boolean booleanExtra = getIntent().getBooleanExtra("download_file", false);
        com.tencent.mm.storage.i8 i8Var = this.f186492w;
        if (i8Var == null || (str = this.F) == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppAttachNewDownloadUI", "reportFilePreviewAutoOpen msgInfo or fileExt is null", null);
            return;
        }
        this.T = true;
        com.tencent.mm.ui.report.k kVar = new com.tencent.mm.ui.report.k(i8Var, str, "");
        kVar.f196532h = com.tencent.mm.ui.report.e.f196491g;
        if (z16 && booleanExtra) {
            kVar.f196531g = com.tencent.mm.ui.report.j.f196517g;
        } else {
            kVar.f196531g = com.tencent.mm.ui.report.j.f196516f;
        }
        com.tencent.mm.ui.report.y.f196550a.c(com.tencent.mm.ui.report.l.f196545o, kVar);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppAttachNewDownloadUI", "reportFilePreviewAutoOpen isOpened[%b]", Boolean.valueOf(z16));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        bs.v vVar = (bs.v) bv4.n0.c(bs.v.class);
        boolean z16 = this.R;
        ((as.a) vVar).getClass();
        com.tencent.mm.pluginsdk.ui.tools.f.h(this, i16, i17, intent, z16, R.string.brq, R.string.brr, 1);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException, PackageManager.NameNotFoundException {
        super.onCreate(bundle);
        Y6();
        this.F1.alive();
    }

    @Override // android.app.Activity, android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        super.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        contextMenu.add(0, 0, 0, getString(R.string.sr));
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        oh3.l0 l0Var = this.f186482r;
        if (l0Var != null) {
            l0Var.f319737f = null;
        }
        com.tencent.mm.pluginsdk.model.app.l5.aa().remove(this);
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().cb(this);
        super.onDestroy();
        b93.v vVar = this.f186483r1;
        if (vVar != null) {
            vVar.getClass();
        }
        Object obj = this.f186485s1;
        if (obj != null) {
            ((com.tencent.mm.plugin.ball.service.m4) obj).r2();
        }
        if (this.f186481q1 != null) {
            ((mx2.i) bv4.n0.c(mx2.i.class)).j8(this.f186481q1);
        }
        this.F1.dead();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        b93.v vVar;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppAttachNewDownloadUI", "onKeyDown keyCode %d", Integer.valueOf(i16));
        if (i16 == 4 && (vVar = this.f186483r1) != null && vVar.U(2, false)) {
            return true;
        }
        return super.onKeyDown(i16, keyEvent);
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) throws Resources.NotFoundException, PackageManager.NameNotFoundException {
        super.onNewIntent(intent);
        setIntent(intent);
        b93.v vVar = this.f186483r1;
        if (vVar != null) {
            vVar.A();
            this.f186483r1.getClass();
        }
        Y6();
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
        B7();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (this.D1) {
            return;
        }
        nt0.n8.e().s(TPOptionalID.OPTION_ID_BEFORE_BOOL_VIDEO_ENABLE_MEDIA_CODEC_RELEASE_OUTPUT_BUFFER_WITH_TIMESTAMP, this);
        nt0.n8.e().s(728, this);
        b93.v vVar = this.f186483r1;
        if (vVar != null) {
            vVar.A();
        }
        Object obj = this.f186485s1;
        if (obj != null) {
            ((com.tencent.mm.plugin.ball.service.m4) obj).F1();
        }
        PauseAutoGetBigImgEvent pauseAutoGetBigImgEvent = new PauseAutoGetBigImgEvent();
        co coVar = pauseAutoGetBigImgEvent.f51955g;
        coVar.f212506a = false;
        com.tencent.mm.storage.i8 i8Var = this.f186492w;
        coVar.f212507b = i8Var == null ? "" : i8Var.V0();
        pauseAutoGetBigImgEvent.b(getMainLooper());
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() throws PackageManager.NameNotFoundException {
        super.onResume();
        if (this.D1) {
            return;
        }
        nt0.n8.e().a(TPOptionalID.OPTION_ID_BEFORE_BOOL_VIDEO_ENABLE_MEDIA_CODEC_RELEASE_OUTPUT_BUFFER_WITH_TIMESTAMP, this);
        nt0.n8.e().a(728, this);
        PauseAutoGetBigImgEvent pauseAutoGetBigImgEvent = new PauseAutoGetBigImgEvent();
        co coVar = pauseAutoGetBigImgEvent.f51955g;
        coVar.f212506a = true;
        coVar.f212507b = this.f186492w.V0();
        pauseAutoGetBigImgEvent.b(getMainLooper());
        this.B1 = false;
        this.f186472i.setEnabled(true);
        this.f186474m.setEnabled(true);
        b93.v vVar = this.f186483r1;
        if (vVar != null) {
            vVar.z();
        }
        Object obj = this.f186485s1;
        if (obj != null) {
            ((com.tencent.mm.plugin.ball.service.m4) obj).E1();
        }
        S6();
        x7();
        ((kw.m) ((lw.h0) bv4.n0.c(lw.h0.class))).aa(Integer.toString(hashCode()), this.F, com.tencent.mm.sdk.platformtools.z2.a(this.D), 9L, X6(), b5());
        if (this.E1) {
            c7();
        }
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.storage.i8 i8VarCh;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppAttachNewDownloadUI", "summerapp onSceneEnd type[%d], [%d, %d, %s]", Integer.valueOf(n1Var.getType()), Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (n1Var.getType() == 221 || n1Var.getType() == 728) {
            if (n1Var.getType() == 728 && i16 == 0 && i17 == 0) {
                com.tencent.mm.pluginsdk.model.app.d dVarT6 = T6();
                if (dVarT6 == null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppAttachNewDownloadUI", "summerapp onSceneEnd getAppAttachInfo is null", null);
                } else {
                    Object[] objArr = new Object[1];
                    String str2 = dVarT6.field_signature;
                    objArr[0] = Integer.valueOf(str2 != null ? str2.length() : -1);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppAttachNewDownloadUI", "summerapp onSceneEnd CheckBigFileDownload ok signature len[%d] start NetSceneDownloadAppAttach", objArr);
                }
                if (dVarT6 != null) {
                    W6(false);
                    dVarT6.field_status = 101;
                    dVarT6.field_lastModifyTime = nt0.kc.e();
                    com.tencent.mm.pluginsdk.model.app.l5.aa().update(dVarT6, new String[0]);
                }
                if (this.f186482r != null) {
                    nt0.n8.e().d(this.f186482r);
                }
                this.f186482r = new oh3.l0(this.f186488u, this.f186492w.V0(), this.f186484s, this.f186497y);
                nt0.n8.e().g(this.f186482r);
                return;
            }
            if (this.f186482r == null && (n1Var instanceof oh3.l0)) {
                oh3.l0 l0Var = (oh3.l0) n1Var;
                com.tencent.mm.pluginsdk.model.app.d dVarT62 = T6();
                if (dVarT62 != null && !yy0.t1.b(dVarT62.field_mediaSvrId) && dVarT62.field_mediaSvrId.equals(l0Var.O())) {
                    this.f186482r = l0Var;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppAttachNewDownloadUI", "summerapp onSceneEnd reset downloadAppAttachScene[%s] by mediaSvrId[%s]", l0Var, dVarT62.field_mediaSvrId);
                }
            }
            if (i16 == 0 && i17 == 0) {
                if (this.B.f347435i == 6) {
                    p7(0, 2);
                    com.tencent.mm.pluginsdk.model.app.d dVarT63 = T6();
                    if (dVarT63 != null) {
                        ql3.f.INSTANCE.idkeyStat(1203L, 5L, dVarT63.field_totalLen, false);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i17 != 0 && vs4.c.a()) {
                co.a.makeText(this, "errCode[" + i17 + "]", 0).show();
            }
            if ((i17 == -5103087 || i17 == -5103017 || i17 == -5103059) && (i8VarCh = sn0.g0.ch(this.f186490v, this.f186488u)) != null) {
                ((gs.e) ((hs.y) bv4.n0.c(hs.y.class))).Ma(this.f186492w, T6(), 4, true);
                ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().vb(i8VarCh.getMsgId(), i8VarCh, true);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppAttachNewDownloadUI", "msgId:%s fail, errCode:%s", Long.valueOf(this.f186488u), Integer.valueOf(i17));
            }
            if (i17 != -5103059) {
                v7(false);
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppAttachNewDownloadUI", "summerapp onSceneEnd, download fail, type = " + n1Var.getType() + " errType = " + i16 + ", errCode = " + i17, null);
                return;
            }
            g7();
            t7(8);
            p7(1, 3);
            if (this.f186486t == 3) {
                Intent intent = new Intent();
                intent.putExtra("resLoadFailed", true);
                setResult(-1, intent);
                finish();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void p7(int r11, int r12) {
        /*
            r10 = this;
            int r0 = r10.f186468e
            r1 = 6
            if (r1 == r0) goto L9
            r1 = 74
            if (r1 != r0) goto L40
        L9:
            r0 = -1
            if (r12 == r0) goto L17
            ql3.f r1 = ql3.f.INSTANCE
            r2 = 1203(0x4b3, double:5.944E-321)
            long r4 = (long) r12
            r6 = 1
            r8 = 0
            r1.idkeyStat(r2, r4, r6, r8)
        L17:
            com.tencent.mm.storage.i8 r12 = r10.f186492w
            long r0 = r12.P0()
            rn0.q r12 = r10.B
            if (r12 == 0) goto L35
            java.lang.Class<tn0.b> r2 = tn0.b.class
            rn0.h r12 = r12.x(r2)
            tn0.b r12 = (tn0.b) r12
            if (r12 == 0) goto L35
            long r2 = r12.f365970b
            r4 = 0
            int r12 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r12 == 0) goto L35
            r8 = r2
            goto L36
        L35:
            r8 = r0
        L36:
            ph3.a r4 = ph3.a.f327337a
            com.tencent.mm.storage.i8 r5 = r10.f186492w
            rn0.q r6 = r10.B
            r7 = r11
            r4.a(r5, r6, r7, r8)
        L40:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.AppAttachNewDownloadUI.p7(int, int):void");
    }

    public final void q7(boolean z16) {
        String str;
        if (this.U && z16) {
            return;
        }
        com.tencent.mm.storage.i8 i8Var = this.f186492w;
        if (i8Var == null || (str = this.F) == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppAttachNewDownloadUI", "reportFilePreviewAutoOpen msgInfo or fileExt is null", null);
            return;
        }
        if (z16) {
            this.U = true;
        }
        com.tencent.mm.ui.report.k kVar = new com.tencent.mm.ui.report.k(i8Var, str, "");
        kVar.f196534j = z16;
        com.tencent.mm.ui.report.y.f196550a.c(com.tencent.mm.ui.report.l.f196544n, kVar);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppAttachNewDownloadUI", "reportOpenByOtherAppBtn isViewExp[%b]", Boolean.valueOf(z16));
    }

    public final void r7(int i16) {
        if (this.E1) {
            return;
        }
        this.f186487t1.setVisibility(i16);
    }

    public final void s7(int i16) {
        if (!this.E1 || this.C1) {
            this.f186472i.setVisibility(i16);
        } else {
            this.f186480q.setVisibility(i16);
        }
    }

    @Override // com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(nz4.k.class);
    }

    public final void t7(int i16) {
        if (i16 == 8 && this.f186487t1.getVisibility() == 8) {
            r7(4);
        } else if (i16 == 0 && this.f186487t1.getVisibility() == 4) {
            r7(8);
        }
        if (i16 != this.f186470g.getVisibility()) {
            Integer numValueOf = Integer.valueOf(i16);
            int i17 = yy0.t1.f440489a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppAttachNewDownloadUI", "setRoundProgressBar %s %s", numValueOf, new yy0.s1());
            this.f186470g.setVisibility(i16);
            if (i16 == 0) {
                B7();
            }
        }
        A7();
    }

    public final void u7() {
        com.tencent.mm.pluginsdk.model.app.d dVarT6 = T6();
        if (dVarT6 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppAttachNewDownloadUI", "info == null", null);
            return;
        }
        Intent intent = new Intent(this, (Class<?>) ShowImageUI.class);
        intent.putExtra("key_message_id", this.f186492w.getMsgId());
        intent.putExtra("key_message_talker", this.f186492w.V0());
        intent.putExtra("key_image_path", dVarT6.field_fileFullPath);
        intent.putExtra("key_favorite", true);
        if (getIntent().hasExtra("jumpChat")) {
            intent.putExtra("jumpChat", getIntent().getBundleExtra("jumpChat"));
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/ui/chatting/AppAttachNewDownloadUI", "showFileImage", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/ui/chatting/AppAttachNewDownloadUI", "showFileImage", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        finish();
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void v7(boolean r15) {
        /*
            Method dump skipped, instructions count: 658
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.AppAttachNewDownloadUI.v7(boolean):void");
    }

    public final void w7() {
        this.f186476o.setVisibility(0);
        if (this.D.equals("")) {
            this.f186476o.setText(getString(R.string.hf5));
        } else {
            this.f186476o.setText(this.D);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x01a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void x7() {
        /*
            Method dump skipped, instructions count: 607
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.AppAttachNewDownloadUI.x7():void");
    }

    public final void y7() {
        v7(true);
        if (z7()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppAttachNewDownloadUI", "startToDownloadFile", null);
            if (this.f186482r != null) {
                nt0.n8.e().d(this.f186482r);
            }
            ((bf3.e) ((jp1.s) bv4.n0.c(jp1.s.class))).da(this.f186492w.P0(), this.f186492w.G0(), false, this.f186492w.getCreateTime());
            this.f186482r = new oh3.l0(this.f186488u, this.f186492w.V0(), this.f186484s, this.f186497y);
            nt0.n8.e().g(this.f186482r);
            p90.j jVar = (p90.j) bv4.n0.c(p90.j.class);
            com.tencent.mm.storage.i8 i8Var = this.f186492w;
            ((o90.e) jVar).getClass();
            com.tencent.mm.modelsimple.h1.P(i8Var);
            p7(7, 1);
        }
    }

    public final boolean z7() {
        com.tencent.mm.vfs.z2 z2VarO;
        com.tencent.mm.pluginsdk.model.app.d dVarT6 = T6();
        boolean z16 = false;
        boolean zB = true;
        if (dVarT6 == null) {
            com.tencent.mm.pluginsdk.model.app.t0.s(this.f186488u, this.f186490v, this.A, null);
            dVarT6 = T6();
            if (dVarT6 != null) {
                Object[] objArr = new Object[8];
                objArr[0] = Long.valueOf(dVarT6.systemRowid);
                objArr[1] = Long.valueOf(dVarT6.field_totalLen);
                objArr[2] = dVarT6.field_fileFullPath;
                objArr[3] = Long.valueOf(dVarT6.field_type);
                objArr[4] = dVarT6.field_mediaId;
                objArr[5] = Long.valueOf(dVarT6.field_msgInfoId);
                objArr[6] = Boolean.valueOf(dVarT6.field_isUpload);
                String str = dVarT6.field_signature;
                objArr[7] = Integer.valueOf(str == null ? -1 : str.length());
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppAttachNewDownloadUI", "summerapp tryInitAttachInfo newInfo systemRowid [%d], totalLen[%d], field_fileFullPath[%s], type[%d], mediaId[%s], msgid[%d], upload[%b], signature len[%d]", objArr);
                rn0.q qVar = this.B;
                if (qVar.f347479t != 0 || qVar.f347447l > 26214400) {
                    zB = true ^ yy0.t1.b(dVarT6.field_signature);
                }
            }
        } else {
            com.tencent.mm.vfs.z7 z7VarA = com.tencent.mm.vfs.z7.a(dVarT6.field_fileFullPath);
            String str2 = z7VarA.f199965f;
            if (str2 != null) {
                String strK = com.tencent.mm.vfs.e8.k(str2, false, false);
                if (!str2.equals(strK)) {
                    z7VarA = new com.tencent.mm.vfs.z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            if (dVarT6.field_status == 199) {
                z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
                if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppAttachNewDownloadUI", "summerapp tryInitAttachInfo info exist but file not!", null);
                    com.tencent.mm.pluginsdk.model.app.t0.s(this.f186488u, this.f186490v, this.A, null);
                }
            } else {
                z2VarO = null;
            }
            Object[] objArr2 = new Object[10];
            objArr2[0] = Long.valueOf(dVarT6.systemRowid);
            objArr2[1] = Long.valueOf(dVarT6.field_totalLen);
            objArr2[2] = dVarT6.field_fileFullPath;
            objArr2[3] = Long.valueOf(dVarT6.field_type);
            objArr2[4] = dVarT6.field_mediaId;
            objArr2[5] = Long.valueOf(dVarT6.field_msgInfoId);
            objArr2[6] = Boolean.valueOf(dVarT6.field_isUpload);
            com.tencent.mm.vfs.z2 z2VarO2 = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, z2VarO);
            objArr2[7] = Boolean.valueOf(!z2VarO2.a() ? false : z2VarO2.f199952a.B(z2VarO2.f199953b));
            objArr2[8] = Long.valueOf(dVarT6.field_status);
            String str3 = dVarT6.field_signature;
            objArr2[9] = Integer.valueOf(str3 == null ? -1 : str3.length());
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppAttachNewDownloadUI", "summerapp tryInitAttachInfo info exist systemRowid [%d], totalLen[%d], field_fileFullPath[%s], type[%d], mediaId[%s], msgid[%d], upload[%b], file.exists[%b], status[%d], signature len[%d]", objArr2);
        }
        rn0.q qVar2 = this.B;
        if (qVar2 == null) {
            z16 = zB;
        } else {
            if (dVarT6 != null && ((int) dVarT6.field_status) == 102) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppAttachNewDownloadUI", "tryInitAttachInfo file is pause!", null);
            } else if (qVar2.f347479t == 0 && qVar2.f347447l <= 26214400) {
            }
            z16 = zB;
        }
        if (!z16) {
            nt0.n8.e().g(new oh3.i0(dVarT6, this.L, this.H, this.D, this.F, this.I));
        }
        if (dVarT6 != null) {
            this.C = dVarT6.field_fileFullPath;
            a7();
        }
        return z16;
    }
}

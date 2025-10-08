package mk4;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Parcel;
import android.text.TextUtils;
import android.util.Base64;
import b93.v;
import bv4.n0;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.multitask.l0;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.plugin.multitask.p1;
import com.tencent.mm.plugin.multitask.s0;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import com.tencent.mm.plugin.webview.ui.tools.cd;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.ui.x2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import iw1.d0;
import iw1.e0;
import java.util.HashSet;
import oy1.e;
import rg0.j1;
import rj1.f0;
import sj1.u;
import v83.f;
import vi4.v0;
import vj.l9;
import wq4.dg4;
import wq4.gx6;

/* loaded from: classes6.dex */
public class d extends v {
    public static final /* synthetic */ int D = 0;
    public boolean A;
    public boolean B;
    public final gx6 C;

    /* renamed from: x */
    public final WebViewUI f305694x;

    /* renamed from: y */
    public boolean f305695y;

    /* renamed from: z */
    public boolean f305696z;

    static {
        HashSet hashSet = new HashSet();
        hashSet.add(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        hashSet.add("webpageTitle");
        hashSet.add("hide_option_menu");
        hashSet.add("translate_webview");
        hashSet.add("srcUsername");
        hashSet.add("srcDisplayname");
        hashSet.add("mode");
        hashSet.add("KTemplateId");
        hashSet.add("KPublisherId");
        hashSet.add("KOpenArticleSceneFromScene");
        hashSet.add(x2.f199138g);
        hashSet.add("pay_channel");
        hashSet.add("key_download_restrict");
        hashSet.add("key_wallet_region");
        hashSet.add("key_function_id");
        hashSet.add(x2.f199141j);
        hashSet.add("geta8key_scene");
        hashSet.add("ad_ux_info_for_jsapi_pay");
        hashSet.add("key_menu_hide_expose");
        hashSet.add("webviewCurrentProcess");
    }

    public d(s83.c cVar, WebViewUI webViewUI) {
        super(cVar);
        this.f305695y = true;
        this.f305696z = false;
        this.A = false;
        this.f305694x = webViewUI;
        gx6 gx6Var = new gx6();
        this.C = gx6Var;
        if (cVar.getIntent() != null) {
            ((p1) ((l0) n0.c(l0.class))).ya(cVar.getIntent().getExtras(), gx6Var);
        }
        m2.j("MicroMsg.WebMultiTaskHelper", "createWebMultiTaskHelper, WebViewUI:%s", Integer.valueOf(webViewUI.hashCode()));
    }

    @Override // b93.b
    public void A() {
        super.A();
        this.A = false;
    }

    @Override // b93.b
    public void B(boolean z16) {
        j();
        super.B(z16);
    }

    @Override // b93.v, b93.b
    public void C(boolean z16, int i16) {
        j();
        super.C(z16, i16);
    }

    @Override // b93.b
    public boolean G() {
        boolean z16 = ((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_multitask_taskbar_disable_webview_capture_on_close, 0) != 0;
        m2.j("MicroMsg.WebMultiTaskHelper", "shouldCaptureOnClose:%b", Boolean.valueOf(!z16));
        return !z16;
    }

    @Override // b93.v
    public boolean U(int i16, boolean z16) {
        j();
        if (!this.f305696z) {
            this.f305695y = false;
        }
        return super.U(i16, this.f305695y);
    }

    public void c0() {
        f fVar = this.f13435h;
        if (fVar != null) {
            v83.e eVar = (v83.e) fVar;
            m2.j("MicroMsg.FloatMultiTaskIndicatorController", "stop FloatIndicatorController", null);
            x3.h(new v83.b(eVar));
            eVar.f380225b.h(null);
        }
    }

    @Override // b93.b, b93.e
    public void g(Bitmap bitmap) {
        if (this.B) {
            super.g(bitmap);
        }
    }

    @Override // b93.b, b93.e
    public Boolean i() {
        return Boolean.FALSE;
    }

    @Override // b93.b, b93.e
    public void j() {
        gx6 gx6Var = this.C;
        try {
            dg4 dg4Var = this.f13399c;
            WebViewUI webViewUI = this.f305694x;
            if (dg4Var != null) {
                dg4Var.set(4, webViewUI.t7());
            }
            gx6Var.set(1, webViewUI.t7());
            cd cdVarK7 = webViewUI.k7();
            if (cdVarK7 != null) {
                this.f13397a.E0().set(1, cdVarK7.f174004d);
                this.f13397a.E0().set(5, cdVarK7.f174003c);
                this.f13397a.E0().set(10, cdVarK7.f174001a);
                String string = this.f13397a.E0().getString(0);
                if (TextUtils.isEmpty(string)) {
                    string = cdVarK7.f174002b;
                }
                this.f13397a.E0().set(0, string);
                gx6Var.set(28, cdVarK7.f174005e);
                int i16 = cdVarK7.f174007g;
                if (i16 == 16) {
                    gx6Var.set(19, Integer.valueOf(i16));
                    Uri uri = Uri.parse(gx6Var.getString(1));
                    Uri.Builder builderBuildUpon = uri.buildUpon();
                    if (x8.K0(uri.getQueryParameter("item_show_type"))) {
                        builderBuildUpon.appendQueryParameter("item_show_type", "16");
                    }
                    if (x8.K0(uri.getQueryParameter(TPReportKeys.Common.COMMON_VID))) {
                        builderBuildUpon.appendQueryParameter(TPReportKeys.Common.COMMON_VID, cdVarK7.f174009i);
                    }
                    m2.s("MicroMsg.WebMultiTaskHelper", "fillMultiTaskInfo  rawUrl:%s,  vid:%s", webViewUI.t7(), cdVarK7.f174009i);
                    gx6Var.set(1, builderBuildUpon.build().toString());
                }
                m2.j("MicroMsg.WebMultiTaskHelper", "fillMultiTaskInfo  webMultiTaskData.rawUrl:" + gx6Var.getString(1) + "   itemShowType:" + cdVarK7.f174007g, null);
            }
            String string2 = this.f13397a.E0().getString(1);
            if (TextUtils.isEmpty(string2)) {
                string2 = webViewUI.getIntent().getStringExtra("webpageTitle");
            }
            if (TextUtils.isEmpty(string2)) {
                string2 = webViewUI.f173760g.getTitle();
            }
            this.f13397a.E0().set(1, string2);
            this.f13397a.field_data = gx6Var.toByteArray();
        } catch (Exception e16) {
            m2.n("MicroMsg.WebMultiTaskHelper", e16, "onMenuMultiTaskSelected", new Object[0]);
        }
    }

    @Override // b93.b
    public void m(Bitmap bitmap) {
        if (this.B) {
            super.m(bitmap);
        }
    }

    @Override // b93.b
    public MultiTaskInfo o() {
        MultiTaskInfo multiTaskInfo = this.f13397a;
        if (multiTaskInfo == null || multiTaskInfo.field_data == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.setDataPosition(0);
        this.f13397a.writeToParcel(parcelObtain, 0);
        parcelObtain.setDataPosition(0);
        MultiTaskInfo multiTaskInfoCreateFromParcel = MultiTaskInfo.CREATOR.createFromParcel(parcelObtain);
        multiTaskInfoCreateFromParcel.field_id = s0.d(((v0) ((l9) n0.c(l9.class))).aa(this.f305694x.t7()));
        return multiTaskInfoCreateFromParcel;
    }

    @Override // b93.b
    public void r(Bitmap bitmap, boolean z16) {
        if (this.f305694x.k7() == null) {
            m2.j("MicroMsg.WebMultiTaskHelper", "not MP page", null);
        } else if (z16) {
            m2.j("MicroMsg.WebMultiTaskHelper", "ended, remove historyTaskInfo", null);
            D();
        } else {
            m2.j("MicroMsg.WebMultiTaskHelper", "not ended update historyTaskInfo", null);
            H(bitmap, true);
        }
    }

    @Override // b93.b
    public boolean w() {
        return true;
    }

    @Override // b93.b
    public boolean x() {
        return this.f305694x.Y7() && this.f13431d.g();
    }

    @Override // b93.v, b93.b
    public void y(int i16, String str) {
        String strA;
        this.B = true;
        super.y(i16, str);
        if (a()) {
            return;
        }
        u uVar = (u) j1.s(u.class);
        WebViewUI webViewUI = this.f305694x;
        if (((f0) uVar).n(webViewUI.t7())) {
            MultiTaskInfo multiTaskInfo = this.f13397a;
            try {
                Uri uri = Uri.parse(webViewUI.t7());
                long jU = x8.U(uri.getQueryParameter("mid"), 0L);
                int iO = x8.O(uri.getQueryParameter("idx"), 0);
                strA = z2.a("" + x8.U(new String(Base64.decode(uri.getQueryParameter("__biz"), 2)), 0L) + jU + iO);
            } catch (Exception e16) {
                m2.e("MicroMsg.WebMultiTaskHelper", "getUrlKey e:" + e16, null);
                strA = z2.a(webViewUI.t7());
            }
            multiTaskInfo.field_id = strA;
            m2.j("MicroMsg.WebMultiTaskHelper", "isMpArticle, url: %s", webViewUI.t7());
        }
    }

    @Override // b93.b
    public void z() {
        super.z();
        if (this.A) {
            return;
        }
        this.A = true;
    }
}

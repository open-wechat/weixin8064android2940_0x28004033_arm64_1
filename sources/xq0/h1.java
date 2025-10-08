package xq0;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import com.tencent.mm.protocal.GeneralControlWrapper;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import java.util.Map;

/* loaded from: classes6.dex */
public final class h1 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f426393d;

    /* renamed from: e */
    public final /* synthetic */ l1 f426394e;

    public h1(com.tencent.mm.ui.widget.dialog.i1 i1Var, l1 l1Var) {
        this.f426393d = i1Var;
        this.f426394e = l1Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        this.f426393d.t();
        int itemId = menuItem.getItemId();
        l1 l1Var = this.f426394e;
        switch (itemId) {
            case 1000:
                l1Var.a();
                ShootComposingPluginLayout shootComposingPluginLayout = (ShootComposingPluginLayout) l1Var.f426508e;
                shootComposingPluginLayout.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingPluginLayout", "reportJump2VideoEditPageForMaterialImportPreview", null);
                bv4.m mVarC = bv4.n0.c(w00.e.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                w00.e.t2((w00.e) mVarC, "SCAssetGenerateToMC", "MJShootComposing", ((js0.m7) ((zj0.l0) bv4.n0.c(zj0.l0.class))).ma(), 0, 8, null);
                shootComposingPluginLayout.v0(true, new g6(shootComposingPluginLayout, null));
                break;
            case 1001:
                ShootComposingPluginLayout shootComposingPluginLayout2 = (ShootComposingPluginLayout) l1Var.f426508e;
                shootComposingPluginLayout2.getClass();
                ((js0.o0) ((zj0.k0) bv4.n0.c(zj0.k0.class))).getClass();
                js0.m7 m7Var = (js0.m7) ((zj0.l0) bv4.n0.c(zj0.l0.class));
                kotlinx.coroutines.l.d(m7Var.ga(), null, null, new js0.u5(m7Var, null), 3, null);
                lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
                Map mapDa = m7Var.da();
                mapDa.put("view_id", "sc_asset_generate_save_video");
                ((kq1.a) vVar).Qb("sc_asset_generate_save_video", null, mapDa, 6, false);
                shootComposingPluginLayout2.v0(false, new v8(shootComposingPluginLayout2, null));
                break;
            case 1002:
                l1Var.getClass();
                ((js0.o0) ((zj0.k0) bv4.n0.c(zj0.k0.class))).getClass();
                js0.m7 m7Var2 = (js0.m7) ((zj0.l0) bv4.n0.c(zj0.l0.class));
                kotlinx.coroutines.l.d(m7Var2.ga(), null, null, new js0.t5(m7Var2, null), 3, null);
                lq1.v vVar2 = (lq1.v) bv4.n0.c(lq1.v.class);
                Map mapDa2 = m7Var2.da();
                mapDa2.put("view_id", "sc_asset_generate_feedback");
                ((kq1.a) vVar2).Qb("sc_asset_generate_feedback", null, mapDa2, 6, false);
                Intent intent = new Intent();
                intent.putExtra("rawUrl", "https://support.weixin.qq.com/cgi-bin/mmsupport-bin/newreadtemplate?t=autoreplyfeedback/index&wechat_feedback_source=5#/form/14296");
                intent.putExtra("showShare", false);
                intent.putExtra("show_bottom", false);
                intent.putExtra("needRedirect", false);
                intent.putExtra("neverGetA8Key", false);
                intent.putExtra("hardcode_jspermission", JsapiPermissionWrapper.f181713h);
                intent.putExtra("hardcode_general_ctrl", GeneralControlWrapper.f181710e);
                oq4.l.n(l1Var.f426507d.getContext(), "webview", ".ui.tools.WebViewUI", intent, 206);
                break;
        }
    }
}

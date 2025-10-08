package c81;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.webview.stub.WebviewScanImageActivity;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.tools.m5;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Collections;
import w80.i2;
import yr.r3;

/* loaded from: classes6.dex */
public class k implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f20718d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f20719e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m f20720f;

    public k(m mVar, String str, String str2) {
        this.f20720f = mVar;
        this.f20718d = str;
        this.f20719e = str2;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/jsapi/webview/bwc/HTMLViewScanHelper$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m mVar = this.f20720f;
        m5 m5Var = mVar.f20728h;
        if (m5Var != null && m5Var.f197254e.i()) {
            com.tencent.mm.ui.widget.dialog.i1 i1Var = mVar.f20728h.f197254e;
            if (i1Var.i()) {
                i1Var.t();
            }
        }
        long j16 = mVar.f20729i;
        String url = mVar.b();
        kotlin.jvm.internal.o.g(url, "url");
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(23040, Long.valueOf(j16), 1, 1, 5, url);
        String strB = mVar.b();
        int i16 = mVar.f20732o;
        int i17 = mVar.f20733p;
        com.tencent.mm.plugin.appbrand.jsapi.webview.o oVar = mVar.f20650d;
        String str = this.f20718d;
        if (str != null) {
            Intent intent = new Intent();
            intent.setClass(mVar.a(), WebviewScanImageActivity.class);
            intent.putExtra("key_string_for_scan", str);
            intent.putExtra("key_string_for_url", strB);
            intent.putExtra("key_string_for_image_url", this.f20719e);
            intent.putExtra("key_codetype_for_scan", i16);
            intent.putExtra("key_codeversion_for_scan", i17);
            if (mVar.f20734q != null) {
                String strMa = ((v80.d2) ((i2) bv4.n0.c(i2.class))).ma(String.valueOf(System.currentTimeMillis()));
                w6.S(strMa, mVar.f20734q);
                intent.putExtra("key_file_path_for_scan", strMa);
                intent.putExtra("key_delete_file_after_deal", true);
                mVar.f20734q = null;
            }
            if (oVar != null && !x8.K0(oVar.getAppId())) {
                intent.putExtra("key_string_for_wxapp_id", oVar.getAppId());
            }
            if (oVar != null) {
                intent.putExtra("key_int_for_wxapp_open_scene", oVar.getEnterScene());
            }
            intent.putExtra("geta8key_scene", 44);
            if (oVar != null && oVar.getPageView() != null) {
                intent.putExtra("wxappPathWithQuery", oVar.getPageView().f1());
            }
            Context contextA = mVar.a();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(contextA, arrayList2.toArray(), "com/tencent/mm/plugin/appbrand/jsapi/webview/bwc/HTMLViewScanHelper", "reqDealQBarResult", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            contextA.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(contextA, "com/tencent/mm/plugin/appbrand/jsapi/webview/bwc/HTMLViewScanHelper", "reqDealQBarResult", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        ((xr.o) ((r3) bv4.n0.c(r3.class))).aa(oVar.getPageView(), true, mVar.f20732o, mVar.f20730m, true, true, mVar.b());
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/jsapi/webview/bwc/HTMLViewScanHelper$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class MMFTSSearchTabWebViewUI extends FTSSearchTabWebViewUI {
    public Boolean L4 = Boolean.FALSE;

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI
    public void F9(int i16, String str, Map map) {
        if (this.L4.booleanValue()) {
            AppCompatActivity activity = getContext();
            kotlin.jvm.internal.o.g(activity, "activity");
            ((jk4.i0) d05.z.f207384a.a(activity).a(jk4.i0.class)).f280713g = i16;
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.FTSBaseWebViewUI
    public void Q9(int i16) throws UnsupportedEncodingException {
        if (!this.L4.booleanValue() || !x8.K0(N9())) {
            super.Q9(i16);
            return;
        }
        AppCompatActivity activity = getContext();
        kotlin.jvm.internal.o.g(activity, "activity");
        jk4.i0 i0Var = (jk4.i0) d05.z.f207384a.a(activity).a(jk4.i0.class);
        LinkedHashMap linkedHashMap = (LinkedHashMap) i0Var.f280723t;
        String str = (String) linkedHashMap.get("placeholder");
        String str2 = (String) linkedHashMap.get(oa.b.SOURCE);
        String str3 = (String) linkedHashMap.get("mixerCommonContext");
        if (str != null) {
            i0Var.K3();
            String strB = eo.r0.b(str, ProtocolPackage.ServerEncoding);
            i0Var.P3(67, str, str3, ph5.q0.f327432d);
            i0Var.O3(3004, "0|50|" + eo.r0.b("\u5e95\u7eb9\u8bcd", ProtocolPackage.ServerEncoding), "1|1|" + strB + '|' + strB + "|1||0||placeholder|" + str2, false, ph5.c1.j(new oh5.l("items", i0Var.f280721r), new oh5.l("clickId", i0Var.f280727x)));
            ((sb0.w1) ((mh4.v0) bv4.n0.c(mh4.v0.class))).Ia(i0Var.f280712f, 14, new JSONObject(ph5.b1.d(new oh5.l("teachData", ph5.c1.j(new oh5.l("type", 50), new oh5.l("item", ph5.c1.j(new oh5.l("placeholder", str), new oh5.l(oa.b.SOURCE, str2), new oh5.l("mixerCommonContext", str3))))))));
        }
        if (this.f173805x != null) {
            hideVKB();
            this.f173805x.e(-2);
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.FTSBaseWebViewUI, com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI
    public void n9(int i16, String str, Map map) {
        super.n9(i16, str, map);
        if (this.L4.booleanValue()) {
            AppCompatActivity activity = getContext();
            kotlin.jvm.internal.o.g(activity, "activity");
            ((jk4.i0) d05.z.f207384a.a(activity).a(jk4.i0.class)).f280713g = i16;
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.FTSSearchTabWebViewUI, com.tencent.mm.plugin.webview.ui.tools.fts.FTSBaseWebViewUI, q35.l
    public void p2(String str, String str2, List list, q35.n nVar) {
        super.p2(str, str2, list, nVar);
        if (this.D4 && this.J4 != x8.K0(str)) {
            boolean zK0 = x8.K0(str);
            this.J4 = zK0;
            View view = this.E4;
            if (view != null) {
                int i16 = (zK0 && this.f173762g3 == -3) ? 0 : 8;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(i16));
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/MMFTSSearchTabWebViewUI", "onEditTextChange", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/tencent/mm/ui/search/FTSEditTextView$TextChangeStatus;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/webview/ui/tools/fts/MMFTSSearchTabWebViewUI", "onEditTextChange", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/tencent/mm/ui/search/FTSEditTextView$TextChangeStatus;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        if (this.L4.booleanValue()) {
            this.F2.post(new i4(this));
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.PreLoadWebViewUI, com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        Boolean boolValueOf = Boolean.valueOf(getIntent().getBooleanExtra("KNativeTeach", false));
        this.L4 = boolValueOf;
        if (boolValueOf.booleanValue()) {
            hashSet.add(jk4.i0.class);
            hashSet.add(jk4.n.class);
            hashSet.add(jk4.w.class);
            hashSet.add(jk4.r.class);
        }
    }
}

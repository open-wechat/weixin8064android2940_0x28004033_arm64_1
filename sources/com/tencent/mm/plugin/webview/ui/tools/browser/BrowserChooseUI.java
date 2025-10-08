package com.tencent.mm.plugin.webview.ui.tools.browser;

import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.gk;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import rd5.t0;
import rd5.u0;
import rg0.j1;
import tw4.a;
import wk5.i0;
import zj4.p;
import zj4.r;
import zj4.t;
import zj4.x;

@a(7)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/browser/BrowserChooseUI;", "Lcom/tencent/mm/ui/MMActivity;", "Lbk4/a;", "<init>", "()V", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class BrowserChooseUI extends MMActivity implements bk4.a {

    /* renamed from: e */
    public final p f173951e = new p(this);

    /* renamed from: f */
    public boolean f173952f;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        Resources resources;
        ActivityInfo activityInfo;
        super.onCreate(bundle);
        p pVar = this.f173951e;
        pVar.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        pVar.f445338b = jCurrentTimeMillis;
        Long lValueOf = Long.valueOf(jCurrentTimeMillis);
        bk4.a aVar = pVar.f445337a;
        m2.j("MicroMsg.BrowserChooseController", "onCreate uiModel: %s, sessionId: %s", aVar, lValueOf);
        ArrayList arrayList = (ArrayList) pVar.f445339c;
        arrayList.clear();
        String str = "";
        try {
            Object objL = j1.u().d().l(274528, "");
            if (objL instanceof String) {
                str = (String) objL;
            }
        } catch (Exception unused) {
        }
        BrowserChooseUI browserChooseUI = (BrowserChooseUI) aVar;
        AppCompatActivity context = browserChooseUI.getContext();
        o.d(context);
        ArrayList arrayList2 = (ArrayList) r.c(context, (Intent) browserChooseUI.getIntent().getParcelableExtra("targetintent"));
        Iterator it = arrayList2.iterator();
        int i16 = 0;
        while (true) {
            String str2 = null;
            if (!it.hasNext()) {
                break;
            }
            ResolveInfo resolveInfo = (ResolveInfo) it.next();
            if (resolveInfo != null) {
                x xVar = new x(1);
                xVar.f445355b = resolveInfo;
                AppCompatActivity context2 = browserChooseUI.getContext();
                o.d(context2);
                String strB = r.b(context2, xVar.f445355b);
                o.g(strB, "<set-?>");
                xVar.f445357d = strB;
                ResolveInfo resolveInfo2 = xVar.f445355b;
                if (resolveInfo2 != null && (activityInfo = resolveInfo2.activityInfo) != null) {
                    str2 = activityInfo.packageName;
                }
                if (i0.n(str, str2, false)) {
                    pVar.f445341e = i16;
                }
                arrayList.add(xVar);
                i16++;
            }
        }
        pVar.f445340d = arrayList.size();
        arrayList2.size();
        arrayList.size();
        if (arrayList.isEmpty()) {
            AppCompatActivity context3 = browserChooseUI.getContext();
            AppCompatActivity context4 = browserChooseUI.getContext();
            co.a.makeText(context3, (context4 == null || (resources = context4.getResources()) == null) ? null : resources.getString(R.string.l5e), 0).show();
            pVar.b(1, null);
        }
        getController().H0(gk.a(getResources().getColor(R.color.aaw), 0));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.f173952f) {
            return;
        }
        this.f173952f = true;
        u0 u0Var = t0.f344539d;
        t tVar = new t(this);
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        t0Var.z(tVar, 50L, false);
    }
}

package com.tencent.mm.plugin.finder.feed.ui;

import android.content.DialogInterface;
import android.view.View;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import java.nio.charset.Charset;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.vr5;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderSharePostUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "<init>", "()V", "plugin-finder-publish_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderSharePostUI extends MMFinderUI {

    /* renamed from: y, reason: collision with root package name */
    public static final /* synthetic */ int f103799y = 0;

    /* renamed from: q, reason: collision with root package name */
    public final String f103800q = "Finder.FinderSharePostUI";

    /* renamed from: r, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f103801r;

    /* renamed from: s, reason: collision with root package name */
    public final String f103802s;

    /* renamed from: t, reason: collision with root package name */
    public DialogInterface.OnCancelListener f103803t;

    /* renamed from: u, reason: collision with root package name */
    public View f103804u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f103805v;

    /* renamed from: w, reason: collision with root package name */
    public final oh5.g f103806w;

    /* renamed from: x, reason: collision with root package name */
    public vr5 f103807x;

    public FinderSharePostUI() {
        String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f46576zq);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        this.f103802s = string;
        this.f103806w = oh5.h.a(gj.f104337d);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: O6, reason: from getter */
    public String getF103800q() {
        return this.f103800q;
    }

    public final void T6() {
        ah0.v.V(new ui(this));
    }

    public final boolean U6(String str, e80.x0 x0Var, String str2, String str3) {
        if (x0Var == null) {
            return true;
        }
        long j16 = x0Var.f219713d;
        String str4 = this.f103800q;
        if (j16 < 3000) {
            com.tencent.mm.sdk.platformtools.m2.j(str4, "failed 3s", null);
            ah0.v.V(new xi(this, str2, str3));
            return false;
        }
        if (j16 > 60000) {
            com.tencent.mm.sdk.platformtools.m2.j(str4, "failed 60s", null);
            ah0.v.V(new zi(this, str2, str3));
            return false;
        }
        if (com.tencent.mm.vfs.w6.l(str) <= 524288000) {
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j(str4, "failed 500M", null);
        ah0.v.V(new bj(this, str2, str3));
        return false;
    }

    public final void V6(int i16, String errMsg, String str, String str2) throws JSONException {
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        com.tencent.mm.sdk.platformtools.m2.j(this.f103800q, "fallback errcode:" + i16 + ", " + errMsg + ", " + str2, null);
        if (this.f103805v) {
            return;
        }
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errCode", i16);
        jSONObject.put("errmsg", errMsg);
        kotlin.jvm.internal.o.f(jSONObject.toString(), "toString(...)");
        String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
        ((cs.s0) ((ds.r0) bv4.n0.c(ds.r0.class))).da(str == null ? "" : str, jSONObject.toString(), str2 == null ? "" : str2, -1, "");
    }

    public final void W6(String str, di5.l lVar) {
        String str2;
        String str3 = this.f103800q;
        try {
            byte[] bArrA = pd1.b.a(str, 16);
            if (bArrA != null) {
                Charset charsetForName = Charset.forName(rv.f32703b);
                kotlin.jvm.internal.o.f(charsetForName, "forName(...)");
                str2 = new String(bArrA, charsetForName);
            } else {
                str2 = null;
            }
            boolean z16 = true;
            if (str2 == null || str2.length() == 0) {
                com.tencent.mm.sdk.platformtools.m2.j(str3, "decoderStr empty", null);
                lVar.invoke(null);
                return;
            }
            JSONObject jSONObjectOptJSONObject = new JSONObject(str2).optJSONObject("eventConfig");
            String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("finderNickname") : null;
            String strOptString2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("eventName") : null;
            kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
            if (!(strOptString == null || strOptString.length() == 0)) {
                if (strOptString2 != null && strOptString2.length() != 0) {
                    z16 = false;
                }
                if (!z16) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1253L, 70L, 1L);
                    new g32.m2(strOptString, strOptString2, null, null, null, 28, null).j().K(new ij(h0Var, this, lVar));
                    return;
                }
            }
            lVar.invoke(null);
            com.tencent.mm.sdk.platformtools.m2.j(str3, "nickName or eventName is Empty", null);
        } catch (Throwable th6) {
            lVar.invoke(null);
            com.tencent.mm.sdk.platformtools.m2.j(str3, "exception", null);
            com.tencent.mm.sdk.platformtools.m2.n(str3, th6, "", new Object[0]);
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f45152b92;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r11) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.ui.FinderSharePostUI.onCreate(android.os.Bundle):void");
    }
}

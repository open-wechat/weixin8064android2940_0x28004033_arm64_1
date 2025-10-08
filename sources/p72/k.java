package p72;

import b45.u5;
import bv4.n0;
import com.tencent.mm.plugin.finder.live.controller.screenshotshare.view.ShellView;
import com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONException;
import org.json.JSONObject;
import p53.s1;
import yc2.p0;
import yc2.q3;

/* loaded from: classes.dex */
public final class k implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f325618a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ShellView f325619b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f325620c;

    public k(String str, ShellView shellView, String str2) {
        this.f325618a = str;
        this.f325619b = shellView;
        this.f325620c = str2;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public final void a(boolean z16, String str, int i16) throws JSONException {
        if (z16) {
            String str2 = this.f325618a;
            if (x8.K0(str2)) {
                return;
            }
            lq4.b.f299301a.a(str2 == null ? "" : str2, str, 0);
            ((u5) s1.a()).ya(this.f325619b.getContext(), this.f325618a, this.f325620c, 0, "", "", null);
            ((PluginMessengerFoundation) n0.c(PluginMessengerFoundation.class)).da().g(str2);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("share_username", str2);
            jSONObject.put("type", 6);
            jSONObject.put("share_type", 1);
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            bv4.m mVarC = n0.c(p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            p0.Ma((p0) mVarC, q3.H1, string, 0L, null, null, null, null, null, 252, null);
        }
    }
}

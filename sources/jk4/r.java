package jk4;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class r extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public int f280762d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f280763e;

    /* renamed from: f, reason: collision with root package name */
    public d f280764f;

    /* renamed from: g, reason: collision with root package name */
    public final List f280765g;

    /* renamed from: h, reason: collision with root package name */
    public final Map f280766h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        float f16 = activity.getResources().getDisplayMetrics().density;
        this.f280765g = new ArrayList();
        this.f280766h = new LinkedHashMap();
    }

    public final void I3(JSONArray jSONArray, boolean z16) {
        Object obj;
        oh5.f0 f0Var = null;
        if (jSONArray != null) {
            int i16 = 0;
            while (true) {
                boolean z17 = true;
                if (!(i16 < jSONArray.length())) {
                    obj = null;
                    break;
                }
                obj = jSONArray.get(i16);
                i16++;
                kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type org.json.JSONObject");
                if (((JSONObject) obj).optInt("type") != 42) {
                    z17 = false;
                }
                if (z17) {
                    break;
                }
            }
            if (obj != null) {
                this.f280763e = z16;
                this.f280764f = new d((JSONObject) obj);
                ah0.v.V(new q(this));
                f0Var = oh5.f0.f319900a;
            }
        }
        if (f0Var == null) {
            ah0.v.V(new o(this));
        }
    }

    public final void J3(int i16, e item, int i17) {
        String str;
        kotlin.jvm.internal.o.g(item, "item");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f280762d);
        sb6.append("|42|");
        d dVar = this.f280764f;
        if (dVar == null || (str = dVar.f280688b) == null) {
            str = "";
        }
        sb6.append(eo.r0.b(str, ProtocolPackage.ServerEncoding));
        String itemInfo = sb6.toString();
        StringBuilder sb7 = new StringBuilder();
        int i18 = i17 + 1;
        sb7.append(i18);
        sb7.append('|');
        sb7.append(i18);
        String strE0 = ph5.n0.e0(ph5.c0.i(sb7.toString(), item.f280696c, "", "1", eo.r0.b(item.f280695b, ProtocolPackage.ServerEncoding), "", "", "finder_hot_video", ""), "|", null, null, 0, null, null, 62, null);
        boolean z16 = this.f280763e;
        ph5.q0 extInfo = (16 & 16) != 0 ? ph5.q0.f327432d : null;
        kotlin.jvm.internal.o.g(itemInfo, "itemInfo");
        kotlin.jvm.internal.o.g(extInfo, "extInfo");
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        c1 c1VarA = zVar.a((AppCompatActivity) context).a(i0.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        i0 i0Var = (i0) c1VarA;
        i0Var.K3();
        i0Var.O3(i16, itemInfo, strE0, z16, ph5.c1.k(new oh5.l("clickId", i0Var.f280727x)));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        ah0.v.V(new q(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
    }
}

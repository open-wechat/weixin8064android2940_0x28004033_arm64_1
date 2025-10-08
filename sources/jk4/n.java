package jk4;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import mh4.z0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import sb0.g2;

/* loaded from: classes9.dex */
public final class n extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public int f280744d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f280745e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f280746f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f280747g;

    /* renamed from: h, reason: collision with root package name */
    public b f280748h;

    /* renamed from: i, reason: collision with root package name */
    public final float f280749i;

    /* renamed from: m, reason: collision with root package name */
    public final List f280750m;

    /* renamed from: n, reason: collision with root package name */
    public final Map f280751n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f280749i = activity.getResources().getDisplayMetrics().density;
        this.f280750m = new ArrayList();
        this.f280751n = new LinkedHashMap();
    }

    public static /* synthetic */ void L3(n nVar, int i16, c cVar, Integer num, int i17, Object obj) {
        if ((i17 & 2) != 0) {
            cVar = null;
        }
        if ((i17 & 4) != 0) {
            num = null;
        }
        nVar.K3(i16, cVar, num);
    }

    public static void M3(n nVar, boolean z16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            z16 = false;
        }
        nVar.getClass();
        ah0.v.V(new m(nVar, z16));
    }

    public final void I3(c historyItem, int i16) {
        List list;
        boolean z16;
        kotlin.jvm.internal.o.g(historyItem, "historyItem");
        try {
            JSONArray jSONArray = new JSONArray(((g2) ((z0) bv4.n0.c(z0.class))).aa().t("websearch:history14", ""));
            ys4.b bVar = new ys4.b(jSONArray);
            int i17 = 0;
            while (bVar.hasNext()) {
                Object next = bVar.next();
                kotlin.jvm.internal.o.e(next, "null cannot be cast to non-null type org.json.JSONObject");
                if (((JSONObject) next).optString("hotword").equals(historyItem.f280682b)) {
                    jSONArray.remove(i17);
                    z16 = true;
                } else {
                    i17++;
                    z16 = false;
                }
                if (z16) {
                    break;
                }
            }
            ((g2) ((z0) bv4.n0.c(z0.class))).aa().A("websearch:history14", jSONArray.toString());
            b bVar2 = this.f280748h;
            if (bVar2 == null || (list = bVar2.f280679c) == null) {
                return;
            }
        } catch (JSONException unused) {
        }
    }

    public final void J3(JSONArray jSONArray, boolean z16) {
        Object obj;
        oh5.f0 f0Var = null;
        if (jSONArray != null) {
            int i16 = 0;
            while (true) {
                if (!(i16 < jSONArray.length())) {
                    obj = null;
                    break;
                }
                obj = jSONArray.get(i16);
                i16++;
                kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type org.json.JSONObject");
                if (((JSONObject) obj).optInt("type") == 1001) {
                    break;
                }
            }
            if (obj != null) {
                if (z16) {
                    this.f280745e = false;
                    this.f280746f = false;
                }
                this.f280747g = z16;
                this.f280748h = new b((JSONObject) obj);
                ah0.v.V(new m(this, true));
                f0Var = oh5.f0.f319900a;
            }
        }
        if (f0Var == null) {
            ah0.v.V(new f(this));
        }
    }

    public final void K3(int i16, c cVar, Integer num) {
        String str;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f280744d);
        sb6.append("|1001|");
        b bVar = this.f280748h;
        String strE0 = "";
        if (bVar == null || (str = bVar.f280678b) == null) {
            str = "";
        }
        sb6.append(eo.r0.b(str, ProtocolPackage.ServerEncoding));
        String itemInfo = sb6.toString();
        if (cVar != null && num != null) {
            StringBuilder sb7 = new StringBuilder();
            sb7.append(num.intValue() + 1);
            sb7.append('|');
            sb7.append(num.intValue() + 1);
            String string = sb7.toString();
            String str2 = cVar.f280682b;
            String strValueOf = String.valueOf(eo.r0.b(str2, ProtocolPackage.ServerEncoding));
            String strValueOf2 = String.valueOf(eo.r0.b(str2, ProtocolPackage.ServerEncoding));
            StringBuilder sb8 = new StringBuilder();
            sb8.append(cVar.f280684d);
            sb8.append('_');
            sb8.append(cVar.f280685e);
            strE0 = ph5.n0.e0(ph5.c0.i(string, strValueOf, "", "1", strValueOf2, sb8.toString(), "", FFmpegMetadataRetriever.METADATA_KEY_TITLE, ""), "|", null, null, 0, null, null, 62, null);
        }
        String str3 = strE0;
        boolean z16 = this.f280747g;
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
        i0Var.O3(i16, itemInfo, str3, z16, ph5.c1.k(new oh5.l("clickId", i0Var.f280727x)));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.rr7);
        if (viewGroup != null) {
            View viewFindViewById = viewGroup.findViewById(R.id.cgz);
            if (viewFindViewById != null) {
                float f16 = 16;
                float f17 = this.f280749i;
                viewFindViewById.setPadding((int) (f16 * f17), (int) (6 * f17), (int) (f16 * f17), (int) (10 * f17));
            }
            ViewGroup viewGroup2 = (ViewGroup) viewGroup.findViewById(R.id.rqv);
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(0);
                View viewFindViewById2 = viewGroup2.findViewById(R.id.f41693rr0);
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setOnClickListener(new g(this));
                }
                View viewFindViewById3 = viewGroup2.findViewById(R.id.rqw);
                if (viewFindViewById3 != null) {
                    viewFindViewById3.setOnClickListener(new h(this, viewGroup2));
                }
                if (viewGroup2.findViewById(R.id.rqz) != null) {
                    viewGroup2.setOnClickListener(new i(this, viewGroup2));
                }
                View viewFindViewById4 = viewGroup2.findViewById(R.id.rqy);
                if (viewFindViewById4 != null) {
                    viewFindViewById4.setOnClickListener(new j(this));
                }
            }
        }
    }
}

package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.wcdb.FileUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class x1 extends UIComponent implements pp2.w4 {

    /* renamed from: d, reason: collision with root package name */
    public final Map f128242d;

    /* renamed from: e, reason: collision with root package name */
    public final Map f128243e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f128242d = new LinkedHashMap();
        this.f128243e = new LinkedHashMap();
    }

    public final void B3(long j16, String step, JSONObject extraData, long j17) {
        kotlin.jvm.internal.o.g(step, "step");
        kotlin.jvm.internal.o.g(extraData, "extraData");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.AdTraceUIC", "recordTrace feedId=" + ah0.v.t(j16) + " step=" + step + " extraData=" + extraData, null);
        Map map = this.f128242d;
        Long lValueOf = Long.valueOf(j16);
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        Object arrayList = linkedHashMap.get(lValueOf);
        if (arrayList == null) {
            arrayList = new ArrayList();
            linkedHashMap.put(lValueOf, arrayList);
        }
        ((List) arrayList).add(new v1(j16, step, extraData, j17));
    }

    public final void C3(long j16) throws JSONException {
        String str;
        List list = (List) this.f128242d.remove(Long.valueOf(j16));
        if (list == null || com.tencent.mm.sdk.platformtools.x8.L0(list)) {
            return;
        }
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        int i16 = 0;
        int i17 = jzVar != null ? jzVar.f126830m : 0;
        JSONObject jSONObject = new JSONObject();
        r1 r1Var = (r1) u1.f127963d.a().f127966a.get(new s1(j16, i17));
        int i18 = r1Var != null ? r1Var.f127591f : 0;
        if (i18 == 0) {
            str = "None";
        } else if (i18 == 1) {
            str = "Dispatched";
        } else if (i18 == 2) {
            str = "Consumed";
        } else if (i18 == 3) {
            str = "Focused";
        } else if (i18 != 4) {
            str = "Unknown#" + i18;
        } else {
            str = "UnFocused";
        }
        jSONObject.put("status", str);
        long j17 = 0;
        for (Object obj : list) {
            int i19 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            v1 v1Var = (v1) obj;
            long j18 = v1Var.f128058d;
            if (j18 != 0) {
                JSONObject jSONObject2 = v1Var.f128057c;
                jSONObject2.put(TPReportKeys.Common.COMMON_STEP, i19);
                jSONObject.put(v1Var.f128056b, jSONObject2);
                j17 = j18;
            }
            i16 = i19;
        }
        r42.b bVar = r42.b.f341954a;
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        r42.b.a(bVar, 2, j16, i17, j17, false, "", 0, 0, false, string, FileUtils.S_IRWXU, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() throws JSONException {
        HashMap map = new HashMap(this.f128242d);
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Long l16 = (Long) ((Map.Entry) it.next()).getKey();
            if (l16 == null || l16.longValue() != 0) {
                kotlin.jvm.internal.o.d(l16);
                C3(l16.longValue());
            }
        }
        map.clear();
    }
}

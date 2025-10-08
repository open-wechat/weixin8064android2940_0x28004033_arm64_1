package com.tencent.mm.plugin.finder.convert;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.recyclerview.widget.GridLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import wq4.af0;

/* loaded from: classes9.dex */
public final class k2 extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final String f98163e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f98164f;

    public k2(String finderUsername, boolean z16) {
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        this.f98163e = finderUsername;
        this.f98164f = z16;
    }

    @Override // c75.r
    public int e() {
        return R.layout.f44891dc3;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        Map linkedHashMap;
        String stringExtra;
        Intent intent;
        sf2.o0 item = (sf2.o0) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.g(item, "item");
        try {
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity == null || (intent = activity.getIntent()) == null || (stringExtra = intent.getStringExtra("key_biz_passthrough_info")) == null) {
                stringExtra = "{}";
            }
            linkedHashMap = zs4.b.e(new JSONObject(stringExtra), j2.f98060d);
        } catch (Exception unused) {
            linkedHashMap = new LinkedHashMap();
        }
        Object obj = linkedHashMap.get("sdkRequestID");
        final String strValueOf = obj instanceof String ? (String) obj : null;
        if (strValueOf == null) {
            strValueOf = String.valueOf(System.currentTimeMillis());
        }
        List list2 = item.f355497d;
        ArrayList arrayList = new ArrayList(ph5.d0.q(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new sf2.n0((af0) it.next()));
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        WxRecyclerView wxRecyclerView = (WxRecyclerView) holder.n(R.id.lqa);
        wxRecyclerView.setAdapter(new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.convert.FinderEmojiSingleSummaryConvert$onBindViewHolder$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                k2 k2Var = this.this$0;
                return new g2(k2Var.f98163e, 56, strValueOf, k2Var.f98164f);
            }
        }, arrayList2, true));
        wxRecyclerView.setLayoutManager(new GridLayoutManager(context, 3));
        wxRecyclerView.addOnAttachStateChangeListener(new i2(item, arrayList2, wxRecyclerView));
    }
}

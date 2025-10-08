package com.tencent.mm.plugin.remittance.ui;

import android.os.Bundle;
import android.view.View;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class r2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.remittance.model.z0 f148612d;

    /* renamed from: e */
    public final /* synthetic */ f3 f148613e;

    /* renamed from: f */
    public final /* synthetic */ l2 f148614f;

    public r2(com.tencent.mm.plugin.remittance.model.z0 z0Var, f3 f3Var, l2 l2Var) {
        this.f148612d = z0Var;
        this.f148613e = f3Var;
        this.f148614f = l2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/remittance/ui/RemittanceDetailReceiveAccountInfoAdapter$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder("itemSubChannelLinearLayout clicked, type: ");
        com.tencent.mm.plugin.remittance.model.z0 z0Var = this.f148612d;
        sb6.append(z0Var.f147750a);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailReceiveAccountInfoAdapter", sb6.toString(), null);
        long j16 = f3.f148392r.a().getLong("TRANS_SELECTED_SHOP_" + z0Var.f147750a, 0L);
        f3 f3Var = this.f148613e;
        int iA = f3Var.A(z0Var, j16);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("confirmBtnText", f3Var.f148394d.getString(R.string.yq));
        jSONObject.put("cancelBtnText", f3Var.f148394d.getString(R.string.sg));
        jSONObject.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, z0Var.f147768s.f147497c);
        ArrayList sub_recv_channel_list = z0Var.f147768s.f147498d;
        kotlin.jvm.internal.o.f(sub_recv_channel_list, "sub_recv_channel_list");
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(sub_recv_channel_list, 10));
        Iterator it = sub_recv_channel_list.iterator();
        while (it.hasNext()) {
            arrayList2.add(((com.tencent.mm.plugin.remittance.model.c1) it.next()).f147491b);
        }
        jSONObject.put("list", new JSONArray((Collection) arrayList2));
        jSONObject.put("preSelectIndex", new JSONArray((Collection) ph5.b0.c(Integer.valueOf(iA))));
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        com.tencent.mm.plugin.lite.s sVar = new com.tencent.mm.plugin.lite.s();
        sVar.f135536d = new p2(f3Var, this.f148614f, z0Var);
        Bundle bundle = new Bundle();
        bundle.putString("appId", "wxalite5902f97ca32a59d74355fc2e32843e79@pay");
        bundle.putString(ConstantsKinda.INTENT_LITEAPP_PATH, "pages/home/home");
        bundle.putString("query", string);
        bundle.putBoolean("isHalfScreen", true);
        bundle.putBoolean("forbidRightGesture", true);
        bundle.putDouble("heightPercent", 0.99d);
        bundle.putBoolean(ConstantsKinda.INTENT_LITEAPP_TRANSPARENT, true);
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Zd(f3Var.f148394d, bundle, true, false, sVar, new q2());
        ie0.a.h(this, "com/tencent/mm/plugin/remittance/ui/RemittanceDetailReceiveAccountInfoAdapter$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

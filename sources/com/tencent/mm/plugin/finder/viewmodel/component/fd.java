package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class fd implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ hd f126350d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f126351e;

    public fd(hd hdVar, di5.l lVar) {
        this.f126350d = hdVar;
        this.f126351e = lVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        di5.l lVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderFeedHotCommentUIC$onBindView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        hd hdVar = this.f126350d;
        FinderCommentInfo finderCommentInfo = hdVar.f126552o;
        if (finderCommentInfo != null && (lVar = this.f126351e) != null) {
            lVar.invoke(Long.valueOf(finderCommentInfo.getCommentId()));
        }
        long j16 = hdVar.f126547g;
        hdVar.getClass();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        Object obj = ((LinkedHashMap) hdVar.f126551n).get(Long.valueOf(j16));
        if (obj == null) {
            obj = 0L;
        }
        nz.r rVar = (nz.r) bv4.n0.c(nz.r.class);
        long j17 = hdVar.f126548h;
        ((mz.m) rVar).getClass();
        jSONObject2.put("cid", fx1.b.s(j17));
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        jSONObject2.put("feedid", fx1.b.s(j16));
        jSONObject2.put("current_play_sec", obj);
        jSONObject2.put("video_duration", hdVar.f126549i);
        jSONObject2.put("expose_start_time", hdVar.f126546f);
        jSONObject2.put(oa.b.CONTENT_TYPE, hdVar.f126554q);
        jSONObject.put("hot_comment", jSONObject2);
        hdVar.T3(jSONObject2);
        Activity context = hdVar.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        fk2.p5.e(fk2.p5.f230556a, jzVar != null ? jzVar.J3() : null, "hot_comment", 1, jSONObject, false, 16, null);
        hdVar.S3(hdVar.f126547g, 2);
        hdVar.f126550m = true;
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderFeedHotCommentUIC$onBindView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

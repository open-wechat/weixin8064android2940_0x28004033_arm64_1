package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;

/* loaded from: classes.dex */
public final class sd extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f98831a;

    public sd(ArrayList arrayList) {
        this.f98831a = arrayList;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            Context context = view.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            al2 al2VarJ3 = ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).J3();
            for (BaseFinderFeed baseFinderFeed : this.f98831a) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("feedid", ah0.v.t(baseFinderFeed.getItemId()));
                fk2.p5.e(fk2.p5.f230556a, al2VarJ3, "video_card_rec", 0, jSONObject, false, 16, null);
            }
        }
    }
}

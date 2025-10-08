package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.yf4;

/* loaded from: classes9.dex */
public final class pr extends h93.h {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pr(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // h93.h
    public void C3(View view, MultiTaskInfo info, yf4 animateData, Object obj) {
        kotlin.jvm.internal.o.g(info, "info");
        kotlin.jvm.internal.o.g(animateData, "animateData");
        com.tencent.mm.plugin.finder.megavideo.multitask.c cVar = com.tencent.mm.plugin.finder.megavideo.multitask.h.B;
        Context context = view != null ? view.getContext() : null;
        cVar.b(info, animateData, true, context instanceof Activity ? (Activity) context : null);
    }

    @Override // h93.h
    public void D3(MultiTaskInfo obj, int i16) throws JSONException {
        kotlin.jvm.internal.o.g(obj, "obj");
        fk2.p5 p5Var = fk2.p5.f230556a;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("feedid", obj.field_id);
        jSONObject.put("feed_index", i16 + 1);
        jSONObject.put("import_time", obj.field_createTime);
        fk2.p5.e(p5Var, null, "float_feed_delete", 1, jSONObject, false, 16, null);
    }

    @Override // h93.h
    public void F3() {
    }

    @Override // h93.b
    public boolean F4(int i16) {
        return i16 == 22 || i16 == 27;
    }

    @Override // h93.h
    public void G3() {
    }

    @Override // h93.h
    public void I3(MultiTaskInfo info, int i16) throws JSONException {
        kotlin.jvm.internal.o.g(info, "info");
        fk2.p5 p5Var = fk2.p5.f230556a;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("feedid", info.field_id);
        jSONObject.put("feed_index", i16 + 1);
        jSONObject.put("import_time", info.field_createTime);
        fk2.p5.e(p5Var, null, "float_feed", 0, jSONObject, false, 16, null);
    }

    @Override // h93.b
    public h93.a K() {
        return h93.a.f260155e;
    }

    @Override // h93.b
    public boolean e6(MultiTaskInfo info, MultiTaskInfo multiTaskInfo) {
        kotlin.jvm.internal.o.g(info, "info");
        return info.field_type == 22;
    }
}

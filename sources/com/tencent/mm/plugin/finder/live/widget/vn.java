package com.tencent.mm.plugin.finder.live.widget;

import android.widget.CheckBox;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class vn extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ao f113457d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vn(ao aoVar) {
        super(1);
        this.f113457d = aoVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        JSONObject it = (JSONObject) obj;
        kotlin.jvm.internal.o.g(it, "it");
        CheckBox checkBox = this.f113457d.R;
        if (checkBox != null) {
            it.put("display_location", checkBox.isChecked() ? 1 : 0);
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("checkBox");
        throw null;
    }
}

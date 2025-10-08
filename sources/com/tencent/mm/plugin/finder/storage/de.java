package com.tencent.mm.plugin.finder.storage;

import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class de extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final de f119537d = new de();

    public de() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        JSONObject jSONObject = new JSONObject(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.c0.clicfg_finder_local_backup_config_andr, "{\"topLoading\":0.3,\"top\":0,\"bottom\":0, \"minCount\":3, \"disableUnread\":false}", true));
        ku kuVar = new ku();
        kuVar.f119939a = jSONObject.optDouble("topLoading", 0.3d);
        kuVar.f119940b = jSONObject.optInt("top");
        kuVar.f119941c = jSONObject.optInt("bottom");
        kuVar.f119942d = jSONObject.optInt("minCount");
        kuVar.f119943e = jSONObject.optBoolean("disableUnread");
        return kuVar;
    }
}

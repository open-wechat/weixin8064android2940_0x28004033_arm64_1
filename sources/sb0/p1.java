package sb0;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class p1 implements i40.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f354359a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f354360b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ di5.l f354361c;

    public p1(kotlin.jvm.internal.h0 h0Var, String str, di5.l lVar) {
        this.f354359a = h0Var;
        this.f354360b = str;
        this.f354361c = lVar;
    }

    @Override // i40.f0
    public void fail() throws JSONException {
        kotlin.jvm.internal.h0 h0Var = this.f354359a;
        ((JSONObject) h0Var.f292782d).put("err_code", -1);
        ((JSONObject) h0Var.f292782d).put("err_msg", "ensureLiteAppStoreAlive:fail createStore failed");
        this.f354361c.invoke(h0Var.f292782d);
    }

    @Override // i40.f0
    public void success() throws JSONException {
        kotlin.jvm.internal.h0 h0Var = this.f354359a;
        ((JSONObject) h0Var.f292782d).put("requestId", this.f354360b);
        ((JSONObject) h0Var.f292782d).put("err_code", 0);
        ((JSONObject) h0Var.f292782d).put("err_msg", "ensureLiteAppStoreAlive:ok");
        this.f354361c.invoke(h0Var.f292782d);
    }
}

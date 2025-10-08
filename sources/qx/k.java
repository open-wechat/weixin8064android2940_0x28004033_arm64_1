package qx;

import bv4.n0;
import com.tencent.mm.plugin.finder.view.fi;
import gf5.m40;
import gf5.n40;
import j11.w0;
import org.json.JSONException;
import org.json.JSONObject;
import v52.d5;
import wq4.vi2;

/* loaded from: classes8.dex */
public final class k implements np.b {

    /* renamed from: a */
    public final /* synthetic */ n40 f340801a;

    /* renamed from: b */
    public final /* synthetic */ vi2 f340802b;

    /* renamed from: c */
    public final /* synthetic */ String f340803c;

    public k(n40 n40Var, vi2 vi2Var, String str) {
        this.f340801a = n40Var;
        this.f340802b = vi2Var;
        this.f340803c = str;
    }

    @Override // np.b
    public void a(Object appBundle) throws JSONException {
        kotlin.jvm.internal.o.g(appBundle, "appBundle");
        if (appBundle instanceof w0) {
            n40 n40Var = this.f340801a;
            if ((n40Var.f242646f[2] ? n40Var.f242645e : new m40()).f242212f == 1 && (n40Var.f242646f[2] ? n40Var.f242645e : new m40()).f242211e == 1) {
                JSONObject jSONObject = new JSONObject();
                vi2 vi2Var = this.f340802b;
                String string = vi2Var.getString(2);
                if (string == null) {
                    string = "";
                }
                jSONObject.putOpt("feedId", string);
                String string2 = vi2Var.getString(3);
                jSONObject.putOpt("nonceId", string2 != null ? string2 : "");
                jSONObject.putOpt("lastGMsgId", this.f340803c);
                String string3 = jSONObject.toString();
                kotlin.jvm.internal.o.f(string3, "toString(...)");
                w0 w0Var = (w0) appBundle;
                ((d5) n0.c(d5.class)).getClass();
                w0Var.U = fi.class;
                w0Var.V = string3;
            }
        }
    }
}

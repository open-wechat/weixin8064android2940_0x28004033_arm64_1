package mh4;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class n0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f305233a;

    /* renamed from: b, reason: collision with root package name */
    public final String f305234b;

    /* renamed from: c, reason: collision with root package name */
    public final String f305235c;

    /* renamed from: d, reason: collision with root package name */
    public final String f305236d;

    /* renamed from: e, reason: collision with root package name */
    public final String f305237e;

    /* renamed from: f, reason: collision with root package name */
    public final String f305238f;

    public n0(String userName, String matchWord, String nickName, String remark, String alias, String desc) {
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(matchWord, "matchWord");
        kotlin.jvm.internal.o.g(nickName, "nickName");
        kotlin.jvm.internal.o.g(remark, "remark");
        kotlin.jvm.internal.o.g(alias, "alias");
        kotlin.jvm.internal.o.g(desc, "desc");
        this.f305233a = userName;
        this.f305234b = matchWord;
        this.f305235c = nickName;
        this.f305236d = remark;
        this.f305237e = alias;
        this.f305238f = desc;
    }

    public final JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("userName", this.f305233a);
        jSONObject.put("matchWord", this.f305234b);
        jSONObject.put("nickName", this.f305235c);
        jSONObject.put("remark", this.f305236d);
        jSONObject.put("alias", this.f305237e);
        jSONObject.put("desc", this.f305238f);
        return jSONObject;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) obj;
        return kotlin.jvm.internal.o.b(this.f305233a, n0Var.f305233a) && kotlin.jvm.internal.o.b(this.f305234b, n0Var.f305234b) && kotlin.jvm.internal.o.b(this.f305235c, n0Var.f305235c) && kotlin.jvm.internal.o.b(this.f305236d, n0Var.f305236d) && kotlin.jvm.internal.o.b(this.f305237e, n0Var.f305237e) && kotlin.jvm.internal.o.b(this.f305238f, n0Var.f305238f);
    }

    public int hashCode() {
        return (((((((((this.f305233a.hashCode() * 31) + this.f305234b.hashCode()) * 31) + this.f305235c.hashCode()) * 31) + this.f305236d.hashCode()) * 31) + this.f305237e.hashCode()) * 31) + this.f305238f.hashCode();
    }

    public String toString() {
        return "FTSMatchUserItem(userName=" + this.f305233a + ", matchWord=" + this.f305234b + ", nickName=" + this.f305235c + ", remark=" + this.f305236d + ", alias=" + this.f305237e + ", desc=" + this.f305238f + ')';
    }
}

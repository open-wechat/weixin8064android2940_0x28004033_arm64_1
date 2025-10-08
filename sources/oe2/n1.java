package oe2;

import com.tencent.mm.plugin.finder.storage.f40;
import wq4.rf4;
import wq4.wf5;

/* loaded from: classes3.dex */
public final class n1 extends a {

    /* renamed from: e, reason: collision with root package name */
    public final String f319013e;

    /* renamed from: f, reason: collision with root package name */
    public final String f319014f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f319015g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f319016h;

    /* renamed from: i, reason: collision with root package name */
    public final rf4 f319017i;

    public n1(String url, String id6, String name, boolean z16, boolean z17, rf4 rf4Var, int i16, kotlin.jvm.internal.i iVar) {
        z16 = (i16 & 8) != 0 ? false : z16;
        z17 = (i16 & 16) != 0 ? false : z17;
        rf4Var = (i16 & 32) != 0 ? null : rf4Var;
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(name, "name");
        this.f319013e = url;
        this.f319014f = id6;
        this.f319015g = z16;
        this.f319016h = z17;
        this.f319017i = rf4Var;
    }

    @Override // oe2.q3
    public String M() {
        return this.f319013e;
    }

    @Override // oe2.q3
    public f40 getMediaType() {
        return this.f319015g ? f40.T : this.f319016h ? f40.U : f40.S;
    }

    @Override // oe2.q3
    public String getPath() {
        return "";
    }

    @Override // oe2.q3
    public String getUrl() {
        return this.f319013e;
    }

    @Override // oe2.q3
    public String h() {
        return "";
    }

    @Override // oe2.q3
    public String i() {
        return "";
    }

    @Override // oe2.q3
    public String l() {
        return "";
    }

    @Override // sj0.c
    public String m() {
        String string;
        String string2;
        String str = this.f319014f;
        rf4 rf4Var = this.f319017i;
        if (rf4Var == null || this.f319015g) {
            return str + '_' + getMediaType();
        }
        String str2 = "";
        if (this.f319016h) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(str);
            sb6.append('_');
            sb6.append(getMediaType());
            sb6.append('_');
            String string3 = rf4Var.getString(0);
            if (string3 == null) {
                string3 = "";
            }
            sb6.append(string3);
            sb6.append('_');
            wf5 wf5Var = (wf5) rf4Var.getCustom(2);
            if (wf5Var != null && (string2 = wf5Var.getString(1)) != null) {
                str2 = string2;
            }
            sb6.append(str2);
            return sb6.toString();
        }
        StringBuilder sb7 = new StringBuilder();
        sb7.append(str);
        sb7.append('_');
        sb7.append(getMediaType());
        sb7.append('_');
        String string4 = rf4Var.getString(0);
        if (string4 == null) {
            string4 = "";
        }
        sb7.append(string4);
        sb7.append('_');
        wf5 wf5Var2 = (wf5) rf4Var.getCustom(1);
        if (wf5Var2 != null && (string = wf5Var2.getString(1)) != null) {
            str2 = string;
        }
        sb7.append(str2);
        return sb7.toString();
    }
}

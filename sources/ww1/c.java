package ww1;

import kw1.i;

/* loaded from: classes8.dex */
public class c {

    /* renamed from: a */
    public String f417774a;

    /* renamed from: b */
    public int f417775b;

    /* renamed from: c */
    public String f417776c;

    /* renamed from: d */
    public String f417777d;

    /* renamed from: e */
    public String f417778e;

    /* renamed from: f */
    public int f417779f;

    /* renamed from: g */
    public String f417780g;

    /* renamed from: h */
    public String f417781h;

    public String toString() {
        StringBuilder sb6 = new StringBuilder("EdgeComputingSqlConfigModel{configID='");
        sb6.append(this.f417774a);
        sb6.append("', reportID=");
        sb6.append(this.f417775b);
        sb6.append(", reportMethod=");
        sb6.append(this.f417779f);
        sb6.append(", dbPath='");
        sb6.append(i.g() ? this.f417778e : "dbPath");
        sb6.append("', sql='");
        sb6.append(i.g() ? this.f417776c : "sql");
        sb6.append("', sqlURL='");
        sb6.append(i.g() ? this.f417777d : "sqlURL");
        sb6.append("', sqlMD5='");
        sb6.append(i.g() ? this.f417781h : "sqlMD5");
        sb6.append("', originalJson='");
        sb6.append(i.g() ? this.f417780g : "originalJson");
        sb6.append("'}");
        return sb6.toString();
    }
}

package com.tencent.mm.ui.report;

import com.tencent.mm.storage.i8;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class k {

    /* renamed from: a */
    public final i8 f196525a;

    /* renamed from: b */
    public final String f196526b;

    /* renamed from: c */
    public final String f196527c;

    /* renamed from: d */
    public d f196528d;

    /* renamed from: e */
    public i f196529e;

    /* renamed from: f */
    public h f196530f;

    /* renamed from: g */
    public j f196531g;

    /* renamed from: h */
    public e f196532h;

    /* renamed from: i */
    public b f196533i;

    /* renamed from: j */
    public boolean f196534j;

    /* renamed from: k */
    public g f196535k;

    /* renamed from: l */
    public j0 f196536l;

    public k(i8 msgInfo, String fileExt, String dataId) {
        o.g(msgInfo, "msgInfo");
        o.g(fileExt, "fileExt");
        o.g(dataId, "dataId");
        this.f196525a = msgInfo;
        this.f196526b = fileExt;
        this.f196527c = dataId;
        this.f196528d = d.f196480e;
        this.f196529e = i.f196512h;
        this.f196530f = h.f196502e;
        this.f196531g = j.f196515e;
        this.f196532h = e.f196489e;
        this.f196533i = b.f196449e;
        this.f196535k = g.f196497h;
        this.f196536l = j0.f196522g;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return o.b(this.f196525a, kVar.f196525a) && o.b(this.f196526b, kVar.f196526b) && o.b(this.f196527c, kVar.f196527c);
    }

    public int hashCode() {
        return (((this.f196525a.hashCode() * 31) + this.f196526b.hashCode()) * 31) + this.f196527c.hashCode();
    }

    public String toString() {
        return "FilePreviewReportParams(msgInfo=" + this.f196525a + ", fileExt=" + this.f196526b + ", dataId=" + this.f196527c + ')';
    }

    public /* synthetic */ k(i8 i8Var, String str, String str2, int i16, kotlin.jvm.internal.i iVar) {
        this(i8Var, str, (i16 & 4) != 0 ? "" : str2);
    }
}

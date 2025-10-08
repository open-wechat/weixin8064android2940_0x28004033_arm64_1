package com.tencent.mm.ui.chatting.viewitems;

/* loaded from: classes7.dex */
public final class vt {

    /* renamed from: a, reason: collision with root package name */
    public final String f192922a;

    /* renamed from: b, reason: collision with root package name */
    public final String f192923b;

    /* renamed from: c, reason: collision with root package name */
    public final int f192924c;

    /* renamed from: d, reason: collision with root package name */
    public final int f192925d;

    /* renamed from: e, reason: collision with root package name */
    public final String f192926e;

    /* renamed from: f, reason: collision with root package name */
    public final nx4.c f192927f;

    public vt(String weapp_usename, String weapp_path, int i16, int i17, String templateId, nx4.c ui6) {
        kotlin.jvm.internal.o.g(weapp_usename, "weapp_usename");
        kotlin.jvm.internal.o.g(weapp_path, "weapp_path");
        kotlin.jvm.internal.o.g(templateId, "templateId");
        kotlin.jvm.internal.o.g(ui6, "ui");
        this.f192922a = weapp_usename;
        this.f192923b = weapp_path;
        this.f192924c = i16;
        this.f192925d = i17;
        this.f192926e = templateId;
        this.f192927f = ui6;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vt)) {
            return false;
        }
        vt vtVar = (vt) obj;
        return kotlin.jvm.internal.o.b(this.f192922a, vtVar.f192922a) && kotlin.jvm.internal.o.b(this.f192923b, vtVar.f192923b) && this.f192924c == vtVar.f192924c && this.f192925d == vtVar.f192925d && kotlin.jvm.internal.o.b(this.f192926e, vtVar.f192926e) && kotlin.jvm.internal.o.b(this.f192927f, vtVar.f192927f);
    }

    public int hashCode() {
        return (((((((((this.f192922a.hashCode() * 31) + this.f192923b.hashCode()) * 31) + Integer.hashCode(this.f192924c)) * 31) + Integer.hashCode(this.f192925d)) * 31) + this.f192926e.hashCode()) * 31) + this.f192927f.hashCode();
    }

    public String toString() {
        return "TemplateWeappWrap(weapp_usename=" + this.f192922a + ", weapp_path=" + this.f192923b + ", weapp_state=" + this.f192924c + ", weapp_version=" + this.f192925d + ", templateId=" + this.f192926e + ", ui=" + this.f192927f + ')';
    }
}

package kk3;

/* loaded from: classes4.dex */
public final class l0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f290951a;

    /* renamed from: b, reason: collision with root package name */
    public final String f290952b;

    /* renamed from: c, reason: collision with root package name */
    public final o0 f290953c;

    /* renamed from: d, reason: collision with root package name */
    public final k0 f290954d;

    /* renamed from: e, reason: collision with root package name */
    public final Integer f290955e;

    public l0(String selectedTemplateId, String str, o0 o0Var, k0 k0Var, Integer num, int i16, kotlin.jvm.internal.i iVar) {
        selectedTemplateId = (i16 & 1) != 0 ? "" : selectedTemplateId;
        str = (i16 & 2) != 0 ? null : str;
        o0Var = (i16 & 4) != 0 ? null : o0Var;
        k0Var = (i16 & 8) != 0 ? null : k0Var;
        num = (i16 & 16) != 0 ? null : num;
        kotlin.jvm.internal.o.g(selectedTemplateId, "selectedTemplateId");
        this.f290951a = selectedTemplateId;
        this.f290952b = str;
        this.f290953c = o0Var;
        this.f290954d = k0Var;
        this.f290955e = num;
    }

    public final String a() {
        StringBuilder sb6 = new StringBuilder();
        o0 o0Var = this.f290953c;
        if (o0Var != null) {
            sb6.append("&launchType=" + o0Var.f290972d);
        }
        String str = this.f290951a;
        if (!kotlin.jvm.internal.o.b(str, "")) {
            sb6.append("&templateId=" + str);
        }
        String str2 = this.f290952b;
        if (!(str2 == null || str2.length() == 0)) {
            sb6.append("&musicKey=" + str2);
        }
        k0 k0Var = this.f290954d;
        if (k0Var != null) {
            sb6.append("&editTabId=" + k0Var.f290949d);
        }
        Integer num = this.f290955e;
        if (num != null) {
            sb6.append("&exportedOpenWX=" + num);
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }
}

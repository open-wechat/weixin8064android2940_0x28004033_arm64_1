package sf2;

import wq4.k04;

/* loaded from: classes2.dex */
public final class n6 {

    /* renamed from: a, reason: collision with root package name */
    public final String f355487a;

    /* renamed from: b, reason: collision with root package name */
    public final String f355488b;

    /* renamed from: c, reason: collision with root package name */
    public int f355489c;

    /* renamed from: d, reason: collision with root package name */
    public int f355490d;

    /* renamed from: e, reason: collision with root package name */
    public final p6 f355491e;

    /* renamed from: f, reason: collision with root package name */
    public final a f355492f;

    /* renamed from: g, reason: collision with root package name */
    public final k f355493g;

    /* renamed from: h, reason: collision with root package name */
    public final int f355494h;

    /* renamed from: i, reason: collision with root package name */
    public final k04 f355495i;

    /* renamed from: j, reason: collision with root package name */
    public final long f355496j;

    public n6(String old, String str, int i16, int i17, p6 textType, a actionType, k contentType, int i18, k04 k04Var, long j16, int i19, kotlin.jvm.internal.i iVar) {
        old = (i19 & 1) != 0 ? "" : old;
        str = (i19 & 2) != 0 ? "" : str;
        i16 = (i19 & 4) != 0 ? 0 : i16;
        i17 = (i19 & 8) != 0 ? 0 : i17;
        actionType = (i19 & 32) != 0 ? a.f355238d : actionType;
        contentType = (i19 & 64) != 0 ? k.f355436d : contentType;
        i18 = (i19 & 128) != 0 ? 0 : i18;
        k04Var = (i19 & 256) != 0 ? null : k04Var;
        j16 = (i19 & 512) != 0 ? System.currentTimeMillis() : j16;
        kotlin.jvm.internal.o.g(old, "old");
        kotlin.jvm.internal.o.g(str, "new");
        kotlin.jvm.internal.o.g(textType, "textType");
        kotlin.jvm.internal.o.g(actionType, "actionType");
        kotlin.jvm.internal.o.g(contentType, "contentType");
        this.f355487a = old;
        this.f355488b = str;
        this.f355489c = i16;
        this.f355490d = i17;
        this.f355491e = textType;
        this.f355492f = actionType;
        this.f355493g = contentType;
        this.f355494h = i18;
        this.f355495i = k04Var;
        this.f355496j = j16;
    }
}

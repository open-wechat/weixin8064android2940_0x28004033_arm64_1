package fk2;

import com.tencent.midas.comm.log.util.APLogFileUtil;

/* loaded from: classes7.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public static final p f230534a = new p();

    /* renamed from: b, reason: collision with root package name */
    public static final o5 f230535b = new o5();

    /* renamed from: c, reason: collision with root package name */
    public static final o5 f230536c = new o5();

    /* renamed from: d, reason: collision with root package name */
    public static final o f230537d = new o();

    /* renamed from: e, reason: collision with root package name */
    public static final l f230538e = new l();

    /* renamed from: f, reason: collision with root package name */
    public static final n f230539f = new n();

    /* renamed from: g, reason: collision with root package name */
    public static final k f230540g = new k();

    public static final void a(p pVar, String str, ql3.a aVar) {
        pVar.getClass();
        StringBuilder sb6 = new StringBuilder("report");
        sb6.append(aVar.g());
        sb6.append(' ');
        String strN = aVar.n();
        kotlin.jvm.internal.o.f(strN, "toShowString(...)");
        sb6.append(wk5.i0.r(strN, APLogFileUtil.SEPARATOR_LINE, " ", false));
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
    }
}

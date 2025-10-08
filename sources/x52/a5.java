package x52;

/* loaded from: classes6.dex */
public final class a5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final a5 f420060d = new a5();

    public a5() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(0, "CGI\u4e0a\u62a5\u76f4\u64adQos\u4fe1\u606f\u9608\u503c", null);
        aVar.a("FINDER_LIVE_CGI_REPORT_QOS_THRESHOLD", ph5.c0.i(0, 5, 10, 20, 50), ph5.c0.i("\u5173", "5\u6761", "10\u6761", "20\u6761", "50\u6761"));
        o32.g.d(aVar, iw1.c0.clicfg_finder_live_cgi_report_qos_threshold, false, 2, null);
        return aVar;
    }
}

package rs2;

import android.content.Context;

/* loaded from: classes9.dex */
public class h1 extends js2.g {

    /* renamed from: q, reason: collision with root package name */
    public fs2.w f349056q;

    /* renamed from: r, reason: collision with root package name */
    public String f349057r;

    /* renamed from: s, reason: collision with root package name */
    public CharSequence f349058s;

    /* renamed from: t, reason: collision with root package name */
    public int f349059t;

    /* renamed from: u, reason: collision with root package name */
    public final g1 f349060u;

    /* renamed from: v, reason: collision with root package name */
    public final f1 f349061v;

    public h1(int i16) {
        super(15, i16);
        this.f349060u = new g1(this);
        this.f349061v = new f1(this);
    }

    @Override // js2.g
    public void a(Context context, js2.e eVar, Object... objArr) {
        this.f349057r = this.f349056q.f233145e;
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        String str = this.f349056q.f233148h;
        float textSize = ((f1) eVar).f349042b.getTextSize();
        ((w90.e) xVar).getClass();
        this.f349058s = com.tencent.mm.pluginsdk.ui.span.a0.n(context, str, textSize);
        Object obj = this.f349056q.f233155o;
        if (obj instanceof Integer) {
            this.f349059t = ((Integer) obj).intValue();
        }
    }

    @Override // js2.g
    public int h() {
        return this.f349056q.f233158r;
    }

    @Override // js2.g
    public js2.f i() {
        return this.f349060u;
    }
}

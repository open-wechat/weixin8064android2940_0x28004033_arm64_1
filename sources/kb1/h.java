package kb1;

import java.util.Locale;

/* loaded from: classes8.dex */
public class h implements e65.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f288060a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f288061b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t f288062c;

    public h(t tVar, String str, String str2) {
        this.f288062c = tVar;
        this.f288060a = str;
        this.f288061b = str2;
    }

    @Override // e65.e
    public void a(Object obj) {
        t.f288088d.e(this.f288060a, this.f288061b);
        r rVar = this.f288062c.f288089a;
        Locale locale = Locale.ENGLISH;
        Object[] objArr = new Object[1];
        objArr[0] = obj == null ? "" : obj.toString();
        rVar.b(String.format(locale, "cgi failed %s", objArr));
    }
}

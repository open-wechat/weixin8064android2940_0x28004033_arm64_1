package kx2;

/* loaded from: classes11.dex */
public class a extends Exception {

    /* renamed from: d, reason: collision with root package name */
    public final j f294467d;

    public a(int i16, String str) {
        j jVar = new j(i16, str);
        super(jVar.f294490b, null);
        this.f294467d = jVar;
    }

    public a(int i16, String str, Exception exc) {
        j jVar = new j(i16, str);
        super(jVar.f294490b, exc);
        this.f294467d = jVar;
    }
}

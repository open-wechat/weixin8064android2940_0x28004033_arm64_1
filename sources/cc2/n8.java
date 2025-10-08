package cc2;

import java.util.regex.Pattern;
import wq4.mm2;

/* loaded from: classes.dex */
public final class n8 implements i62.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p8 f22465a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f22466b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ di5.p f22467c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f22468d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f22469e;

    public n8(p8 p8Var, int i16, di5.p pVar, boolean z16, int i17) {
        this.f22465a = p8Var;
        this.f22466b = i16;
        this.f22467c = pVar;
        this.f22468d = z16;
        this.f22469e = i17;
    }

    @Override // i62.f
    public void a(int i16, int i17, String str, int i18, mm2 mm2Var) {
        boolean z16 = this.f22468d;
        int i19 = this.f22469e;
        int i26 = this.f22466b;
        p8 p8Var = this.f22465a;
        if (z16) {
            zd2.v0 v0Var = (zd2.v0) p8Var.c(zd2.v0.class);
            Pattern pattern = ah0.v.f3296a;
            v0Var.n5(i19 & (~i26));
        } else {
            zd2.v0 v0Var2 = (zd2.v0) p8Var.c(zd2.v0.class);
            Pattern pattern2 = ah0.v.f3296a;
            v0Var2.n5(i19 | i26);
        }
        ld2.g2.f297647a.f("commonAnchorFlagClick failed, flag:" + i26, ((zd2.v0) p8Var.c(zd2.v0.class)).f444195p);
        di5.p pVar = this.f22467c;
        if (pVar != null) {
            pVar.invoke(Boolean.FALSE, mm2Var);
        }
    }

    @Override // i62.f
    public void c(int i16, long j16, mm2 mm2Var) {
        p8 p8Var = this.f22465a;
        ((zd2.v0) p8Var.c(zd2.v0.class)).n5(i16);
        ((zd2.v0) p8Var.c(zd2.v0.class)).Y6(i16);
        ld2.g2.f297647a.f("commonAnchorFlagClick succ, flag:" + this.f22466b, ((zd2.v0) p8Var.c(zd2.v0.class)).f444195p);
        di5.p pVar = this.f22467c;
        if (pVar != null) {
            pVar.invoke(Boolean.TRUE, mm2Var);
        }
    }
}

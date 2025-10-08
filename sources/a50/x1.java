package a50;

import android.os.Bundle;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.Map;
import xp4.l3;

/* loaded from: classes.dex */
public class x1 extends p53.a {

    /* renamed from: e */
    public final /* synthetic */ Map f1197e;

    /* renamed from: f */
    public final /* synthetic */ String f1198f;

    /* renamed from: g */
    public final /* synthetic */ Bundle f1199g;

    /* renamed from: h */
    public final /* synthetic */ WeakReference f1200h;

    /* renamed from: i */
    public final /* synthetic */ String f1201i;

    /* renamed from: m */
    public final /* synthetic */ WeakReference f1202m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(y1 y1Var, int i16, l3 l3Var, Map map, String str, Bundle bundle, WeakReference weakReference, String str2, WeakReference weakReference2) {
        super(i16, l3Var);
        this.f1197e = map;
        this.f1198f = str;
        this.f1199g = bundle;
        this.f1200h = weakReference;
        this.f1201i = str2;
        this.f1202m = weakReference2;
    }

    @Override // p53.a
    public void a(View view) {
        ((o53.r) bv4.n0.c(o53.r.class)).Na(this.f1197e, this.f1198f, this.f1199g, this.f1200h, this.f1201i, true);
        ((a63.e) ((p53.j1) bv4.n0.c(p53.j1.class))).ga("link_succeed_contact", this.f1197e, this.f1199g, this.f1200h, this.f1202m);
    }
}

package mi2;

import com.tencent.mm.ui.MMActivity;
import di5.s;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final MMActivity f305485a;

    /* renamed from: b, reason: collision with root package name */
    public int f305486b;

    /* renamed from: c, reason: collision with root package name */
    public final int f305487c;

    /* renamed from: d, reason: collision with root package name */
    public final s f305488d;

    /* renamed from: e, reason: collision with root package name */
    public final String f305489e;

    /* renamed from: f, reason: collision with root package name */
    public final String f305490f;

    /* renamed from: g, reason: collision with root package name */
    public li2.e f305491g;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f305492h;

    /* renamed from: i, reason: collision with root package name */
    public String f305493i;

    public k(MMActivity activity, int i16, int i17, s callback, String appId) {
        o.g(activity, "activity");
        o.g(callback, "callback");
        o.g(appId, "appId");
        this.f305485a = activity;
        this.f305486b = i16;
        this.f305487c = i17;
        this.f305488d = callback;
        this.f305489e = appId;
        this.f305490f = "Finder.OrderSearchFeedLoader";
        this.f305492h = new ArrayList();
        this.f305493i = "";
    }

    public static final void a(k kVar) {
        kVar.getClass();
        li2.e eVar = new li2.e(kVar.f305493i, kVar.f305486b, kVar.f305487c, false, kVar.f305489e, 8, null);
        kVar.f305491g = eVar;
        ma5.g gVarJ = eVar.j();
        gVarJ.m(kVar.f305485a);
        gVarJ.K(new h(kVar));
    }
}

package mi2;

import com.tencent.mm.ui.MMActivity;
import di5.s;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final MMActivity f305470a;

    /* renamed from: b, reason: collision with root package name */
    public final int f305471b;

    /* renamed from: c, reason: collision with root package name */
    public String f305472c;

    /* renamed from: d, reason: collision with root package name */
    public final int f305473d;

    /* renamed from: e, reason: collision with root package name */
    public final s f305474e;

    /* renamed from: f, reason: collision with root package name */
    public final String f305475f;

    /* renamed from: g, reason: collision with root package name */
    public li2.d f305476g;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f305477h;

    /* renamed from: i, reason: collision with root package name */
    public String f305478i;

    public f(MMActivity activity, int i16, String lastBuffer, int i17, s callback) {
        o.g(activity, "activity");
        o.g(lastBuffer, "lastBuffer");
        o.g(callback, "callback");
        this.f305470a = activity;
        this.f305471b = i16;
        this.f305472c = lastBuffer;
        this.f305473d = i17;
        this.f305474e = callback;
        this.f305475f = "Finder.OrderFeedLoader";
        this.f305477h = new ArrayList();
        this.f305478i = "";
    }

    public static final void a(f fVar) {
        fVar.getClass();
        li2.d dVar = new li2.d(fVar.f305471b, fVar.f305472c, fVar.f305473d, false, fVar.f305478i, 8, null);
        fVar.f305476g = dVar;
        ma5.g gVarJ = dVar.j();
        gVarJ.m(fVar.f305470a);
        gVarJ.K(new c(fVar));
    }
}

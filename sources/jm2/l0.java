package jm2;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import g32.o4;
import wq4.al2;
import wq4.jx0;

/* loaded from: classes2.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderItem f281133d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f281134e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ al2 f281135f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f281136g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f281137h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f281138i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ jx0 f281139m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ di5.l f281140n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(FinderItem finderItem, boolean z16, al2 al2Var, String str, int i16, int i17, jx0 jx0Var, di5.l lVar) {
        super(0);
        this.f281133d = finderItem;
        this.f281134e = z16;
        this.f281135f = al2Var;
        this.f281136g = str;
        this.f281137h = i16;
        this.f281138i = i17;
        this.f281139m = jx0Var;
        this.f281140n = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        FinderItem finderItem = this.f281133d;
        boolean zIsQAFeed = finderItem.isQAFeed();
        di5.l lVar = this.f281140n;
        al2 al2Var = this.f281135f;
        if (zIsQAFeed) {
            int i16 = this.f281134e ? 3 : 103;
            String strF = np2.c.f(al2Var);
            String str = this.f281136g;
            if (str == null) {
                str = "";
            }
            ah0.v.S(new if2.h(i16, strF, str, this.f281133d, "FinderLocal_" + System.nanoTime()).j(), new j0(lVar));
        } else {
            ah0.v.S(new g32.c0(new o4(finderItem.getId(), finderItem.getObjectNonceId(), this.f281134e, this.f281137h, this.f281138i, this.f281136g, this.f281139m), al2Var).j(), new k0(lVar));
        }
        return oh5.f0.f319900a;
    }
}

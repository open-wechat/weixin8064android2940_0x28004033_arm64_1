package iy2;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import java.util.LinkedList;
import wq4.nr4;
import wq4.or4;

/* loaded from: classes9.dex */
public abstract class a extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final o f275086d;

    /* renamed from: e, reason: collision with root package name */
    public u0 f275087e;

    /* renamed from: f, reason: collision with root package name */
    public String f275088f;

    /* renamed from: g, reason: collision with root package name */
    public String f275089g;

    /* renamed from: i, reason: collision with root package name */
    public String f275091i;

    /* renamed from: h, reason: collision with root package name */
    public LinkedList f275090h = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public final LinkedList f275092m = new LinkedList();

    /* renamed from: n, reason: collision with root package name */
    public int f275093n = 0;

    /* renamed from: o, reason: collision with root package name */
    public int f275094o = 0;

    public a() {
        l lVar = new l();
        lVar.f66574a = new nr4();
        lVar.f66575b = new or4();
        lVar.f66576c = "/cgi-bin/micromsg-bin/prconfig";
        lVar.f66577d = 3899;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        this.f275086d = lVar.a();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f275087e = u0Var;
        o oVar = this.f275086d;
        nr4 nr4Var = (nr4) oVar.f66620a.f66594a;
        nr4Var.f405948d = this.f275088f;
        nr4Var.f405949e = this.f275089g;
        nr4Var.f405950f = this.f275090h;
        nr4Var.f405952h = this.f275091i;
        nr4Var.f405953i = this.f275092m;
        nr4Var.f405954m = this.f275093n;
        nr4Var.f405955n = this.f275094o;
        return dispatch(sVar, oVar, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 3899;
    }
}

package e32;

import android.view.View;
import android.widget.PopupWindow;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.widget.dialog.i1;
import sf2.r1;
import tw4.o4;
import wq4.al2;
import wq4.qz0;
import wq4.sm;
import wq4.tm;

/* loaded from: classes2.dex */
public final class q extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMFragmentActivity f218240d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sm f218241e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f218242f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ al2 f218243g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ r1 f218244h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ l0 f218245i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f218246m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f218247n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ View f218248o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ float f218249p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ float f218250q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f218251r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ PopupWindow.OnDismissListener f218252s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ di5.a f218253t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(MMFragmentActivity mMFragmentActivity, sm smVar, boolean z16, al2 al2Var, r1 r1Var, l0 l0Var, boolean z17, c75.s0 s0Var, View view, float f16, float f17, int i16, PopupWindow.OnDismissListener onDismissListener, di5.a aVar) {
        super(1);
        this.f218240d = mMFragmentActivity;
        this.f218241e = smVar;
        this.f218242f = z16;
        this.f218243g = al2Var;
        this.f218244h = r1Var;
        this.f218245i = l0Var;
        this.f218246m = z17;
        this.f218247n = s0Var;
        this.f218248o = view;
        this.f218249p = f16;
        this.f218250q = f17;
        this.f218251r = i16;
        this.f218252s = onDismissListener;
        this.f218253t = aVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean z16;
        o4 o4VarB;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        qp2.f fVar2 = x.f218293e;
        if (fVar2 != null) {
            fVar2.b();
        }
        x.f218293e = null;
        com.tencent.mm.protobuf.f fVar3 = fVar.f66523d;
        qz0 qz0Var = fVar3 instanceof qz0 ? (qz0) fVar3 : null;
        tm tmVar = qz0Var != null ? (tm) qz0Var.getCustom(1) : null;
        StringBuilder sb6 = new StringBuilder("GetBulletCommentUser errType:");
        sb6.append(fVar.f66520a);
        sb6.append(", errCode:");
        sb6.append(fVar.f66521b);
        sb6.append("\uff0c nickname=");
        sb6.append(tmVar != null ? tmVar.getString(1) : null);
        sb6.append(", is_in_black_list=");
        sb6.append(tmVar != null ? Integer.valueOf(tmVar.getInteger(2)) : null);
        m2.j("FinderBulletPopupHelper", sb6.toString(), null);
        int i16 = fVar.f66520a;
        x xVar = x.f218289a;
        if (i16 == 0 && fVar.f66521b == 0) {
            z16 = false;
            o4VarB = x.b(xVar, this.f218240d, this.f218241e, this.f218242f, tmVar != null && tmVar.getInteger(2) == 1, this.f218243g, this.f218244h, this.f218245i, this.f218246m);
        } else {
            z16 = false;
            o4VarB = x.b(xVar, this.f218240d, this.f218241e, this.f218242f, false, this.f218243g, this.f218244h, this.f218245i, this.f218246m);
        }
        i1 i1Var = new i1(this.f218240d, 1, z16);
        i1Var.f198461i = o4VarB;
        i1Var.f198469q = x.c(xVar, this.f218240d, this.f218247n, this.f218248o, this.f218244h, this.f218241e, this.f218249p, this.f218250q, this.f218242f, this.f218243g, this.f218251r, this.f218245i, this.f218246m, this.f218252s, this.f218253t);
        i1Var.f198453d = new p(this.f218252s);
        i1Var.u();
        return oh5.f0.f319900a;
    }
}

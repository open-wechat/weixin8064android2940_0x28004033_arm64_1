package f1;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public final class e4 {

    /* renamed from: a, reason: collision with root package name */
    public final c5 f225012a;

    /* renamed from: b, reason: collision with root package name */
    public final g1.y0 f225013b;

    /* renamed from: c, reason: collision with root package name */
    public final c3.e0 f225014c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f225015d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f225016e;

    /* renamed from: f, reason: collision with root package name */
    public final g1.i1 f225017f;

    /* renamed from: g, reason: collision with root package name */
    public final c3.v f225018g;

    /* renamed from: h, reason: collision with root package name */
    public final h5 f225019h;

    /* renamed from: i, reason: collision with root package name */
    public final a2 f225020i;

    /* renamed from: j, reason: collision with root package name */
    public final di5.l f225021j;

    public e4(c5 state, g1.y0 selectionManager, c3.e0 e0Var, boolean z16, boolean z17, g1.i1 preparedSelectionState, c3.v vVar, h5 h5Var, a2 a2Var, di5.l lVar, int i16, kotlin.jvm.internal.i iVar) {
        c3.v offsetMapping;
        c3.e0 value = (i16 & 4) != 0 ? new c3.e0((String) null, 0L, (w2.m1) null, 7, (kotlin.jvm.internal.i) null) : e0Var;
        boolean z18 = (i16 & 8) != 0 ? true : z16;
        boolean z19 = (i16 & 16) != 0 ? false : z17;
        if ((i16 & 64) != 0) {
            int i17 = c3.v.f19338a;
            offsetMapping = c3.u.f19337a;
        } else {
            offsetMapping = vVar;
        }
        h5 h5Var2 = (i16 & 128) != 0 ? null : h5Var;
        a2 keyMapping = (i16 & 256) != 0 ? f2.f225026a : a2Var;
        di5.l onValueChange = (i16 & 512) != 0 ? w3.f225366d : lVar;
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(selectionManager, "selectionManager");
        kotlin.jvm.internal.o.g(value, "value");
        kotlin.jvm.internal.o.g(preparedSelectionState, "preparedSelectionState");
        kotlin.jvm.internal.o.g(offsetMapping, "offsetMapping");
        kotlin.jvm.internal.o.g(keyMapping, "keyMapping");
        kotlin.jvm.internal.o.g(onValueChange, "onValueChange");
        this.f225012a = state;
        this.f225013b = selectionManager;
        this.f225014c = value;
        this.f225015d = z18;
        this.f225016e = z19;
        this.f225017f = preparedSelectionState;
        this.f225018g = offsetMapping;
        this.f225019h = h5Var2;
        this.f225020i = keyMapping;
        this.f225021j = onValueChange;
    }

    public final void a(List list) {
        c3.e eVar = this.f225012a.f224975c;
        List listT0 = ph5.n0.T0(list);
        ((ArrayList) listT0).add(0, new c3.h());
        this.f225021j.invoke(eVar.a(listT0));
    }
}

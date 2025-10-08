package com.tencent.mm.plugin.finder.uniComments;

import com.tencent.mm.R;
import java.util.List;
import tw4.u7;

/* loaded from: classes2.dex */
public final class y implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o0 f122679a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ fm2.d f122680b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f122681c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pj0.r f122682d;

    public y(o0 o0Var, fm2.d dVar, boolean z16, pj0.r rVar) {
        this.f122679a = o0Var;
        this.f122680b = dVar;
        this.f122681c = z16;
        this.f122682d = rVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        oh5.l lVar = (oh5.l) obj;
        int iIntValue = ((Number) lVar.f319907d).intValue();
        List list = (List) lVar.f319908e;
        fm2.d dVar = this.f122680b;
        o0 o0Var = this.f122679a;
        if (iIntValue == -1) {
            g gVar = o0Var.f122555p;
            if (gVar != null) {
                gVar.a(dVar.f231773d.y0(), dVar.f231773d.field_localCommentId, true);
            }
            u7.makeText(o0Var.f122546d, R.string.f2d, 0).show();
        } else if (iIntValue == 0) {
            o0.b(o0Var, list, dVar, this.f122681c);
        }
        this.f122682d.b(pj0.u.f327774f);
        return oh5.f0.f319900a;
    }
}

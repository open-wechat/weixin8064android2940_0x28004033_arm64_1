package com.tencent.mm.plugin.finder.uniComments;

import com.tencent.mm.R;
import java.util.List;
import tw4.u7;

/* loaded from: classes2.dex */
public final class b3 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q3 f122429a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ fm2.i f122430b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f122431c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pj0.r f122432d;

    public b3(q3 q3Var, fm2.i iVar, boolean z16, pj0.r rVar) {
        this.f122429a = q3Var;
        this.f122430b = iVar;
        this.f122431c = z16;
        this.f122432d = rVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        oh5.l lVar = (oh5.l) obj;
        int iIntValue = ((Number) lVar.f319907d).intValue();
        List list = (List) lVar.f319908e;
        fm2.i iVar = this.f122430b;
        q3 q3Var = this.f122429a;
        if (iIntValue == -1) {
            j2 j2Var = q3Var.f122598n;
            if (j2Var != null) {
                j2Var.a(iVar.f231789d.y0(), iVar.f231789d.field_localCommentId, true);
            }
            u7.makeText(q3Var.f122591d, R.string.f2d, 0).show();
        } else if (iIntValue == 0) {
            q3.f(q3Var, list, iVar, this.f122431c);
        }
        this.f122432d.b(pj0.u.f327774f);
        return oh5.f0.f319900a;
    }
}

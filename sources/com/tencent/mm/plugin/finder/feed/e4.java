package com.tencent.mm.plugin.finder.feed;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import java.util.List;

/* loaded from: classes2.dex */
public final class e4 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b7 f100758a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ sf2.y0 f100759b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f100760c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pj0.r f100761d;

    public e4(b7 b7Var, sf2.y0 y0Var, boolean z16, pj0.r rVar) {
        this.f100758a = b7Var;
        this.f100759b = y0Var;
        this.f100760c = z16;
        this.f100761d = rVar;
    }

    @Override // a65.a
    public Object call(Object obj) throws Resources.NotFoundException {
        FinderItem finderItemH;
        oh5.l lVar = (oh5.l) obj;
        int iIntValue = ((Number) lVar.f319907d).intValue();
        List list = (List) lVar.f319908e;
        b7 b7Var = this.f100758a;
        sf2.y0 y0Var = this.f100759b;
        if (iIntValue == -1) {
            y2 y2Var = b7Var.f100483p;
            if (y2Var != null) {
                y2Var.a(y0Var.f355659d.y0(), y0Var.f355659d.field_localCommentId, true);
            }
            if (y0Var.f355659d.d1() == 0 && (finderItemH = cl2.k.f24702a.h(y0Var.f355659d.field_feedId)) != null) {
                finderItemH.setCommentCount(finderItemH.getCommentCount() - 1);
                if (finderItemH.getCommentCount() < 0) {
                    finderItemH.setCommentCount(0);
                }
                if (y0Var.f355659d.J0() > 0 && y0Var.f355659d.J0() <= finderItemH.getCommentCount()) {
                    finderItemH.setCommentCount(finderItemH.getCommentCount() - y0Var.f355659d.J0());
                }
                j42.v.d(finderItemH);
                b7Var.x0();
            }
            tw4.u7.makeText(b7Var.f100473d, R.string.f2d, 0).show();
        } else if (iIntValue == 0) {
            b7.r(b7Var, list, y0Var, this.f100760c);
            b7.v(b7Var, list);
        }
        this.f100761d.b(pj0.u.f327774f);
        return oh5.f0.f319900a;
    }
}

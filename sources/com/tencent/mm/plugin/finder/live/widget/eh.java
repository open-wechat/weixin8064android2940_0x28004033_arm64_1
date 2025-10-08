package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class eh implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ hh f111700a;

    public eh(hh hhVar) {
        this.f111700a = hhVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        hh hhVar = this.f111700a;
        boolean z16 = true;
        hhVar.d(true);
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            tw4.u7.i(hhVar.getContext(), hhVar.getContext().getResources().getString(R.string.de9), R.raw.icons_filled_done);
        } else {
            int i16 = fVar.f66521b;
            if (i16 == -200143) {
                String str = fVar.f66522c;
                if (str != null && str.length() != 0) {
                    z16 = false;
                }
                tw4.u7.i(hhVar.getContext(), z16 ? hhVar.getContext().getResources().getString(R.string.de7) : fVar.f66522c, R.raw.icons_filled_report_problem);
            } else if (i16 == -200144) {
                tw4.u7.g(hhVar.getContext(), fVar.f66522c);
            } else {
                String str2 = fVar.f66522c;
                if (str2 != null && str2.length() != 0) {
                    z16 = false;
                }
                tw4.u7.g(hhVar.getContext(), z16 ? hhVar.getContext().getResources().getString(R.string.de6) : fVar.f66522c);
            }
        }
        return oh5.f0.f319900a;
    }
}

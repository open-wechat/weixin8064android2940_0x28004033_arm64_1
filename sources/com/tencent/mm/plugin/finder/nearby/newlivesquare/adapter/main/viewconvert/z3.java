package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import org.json.JSONException;
import wq4.jp1;

/* loaded from: classes9.dex */
public final class z3 implements c75.y {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h4 f115104d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ug2.q f115105e;

    public z3(h4 h4Var, ug2.q qVar) {
        this.f115104d = h4Var;
        this.f115105e = qVar;
    }

    @Override // c75.y
    public boolean e(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) throws JSONException, Resources.NotFoundException {
        FinderItem feedObject;
        jp1 liveInfo;
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        h4 h4Var = this.f115104d;
        o55.r rVar = h4Var.f114779g;
        if (rVar != null) {
            rVar.a();
            h4Var.f114779g = null;
        }
        ug2.q qVar = this.f115105e;
        Object obj = qVar.f372871e.get(i16);
        ug2.p pVar = obj instanceof ug2.p ? (ug2.p) obj : null;
        h4Var.o(4, (pVar == null || (feedObject = pVar.getFeedObject()) == null || (liveInfo = feedObject.getLiveInfo()) == null) ? 0L : liveInfo.getLong(0));
        o55.r rVar2 = new o55.r(view.getContext());
        rVar2.C = true;
        rVar2.U = true;
        h4Var.f114779g = rVar2;
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int width = iArr[0] + ((int) (view.getWidth() / 2.0f));
        int iA = iArr[1] + is4.a.a(view.getContext(), 8.0f);
        o55.r rVar3 = h4Var.f114779g;
        if (rVar3 != null) {
            rVar3.f316750x = new g4(i16, qVar, h4Var, adapter);
            rVar3.f316735f = view;
            if (!(view instanceof TextView) && (width == 0 || iA == 0)) {
                rVar3.l();
            }
            rVar3.f316752z.clear();
            tw4.g4 g4Var = rVar3.f316752z;
            if (g4Var != null) {
                g4Var.removeItem(1);
            }
            if (g4Var != null) {
                g4Var.b(1, R.string.dze, R.raw.icons_filled_delete);
            }
            if (width == 0 && iA == 0) {
                rVar3.m();
            } else {
                rVar3.n(width, iA);
            }
        }
        return true;
    }
}

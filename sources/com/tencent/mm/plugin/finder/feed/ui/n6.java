package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class n6 implements c75.x {

    /* renamed from: d */
    public final /* synthetic */ y6 f104557d;

    public n6(y6 y6Var) {
        this.f104557d = y6Var;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) throws JSONException {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        y6 y6Var = this.f104557d;
        y6Var.getClass();
        Intent intent = new Intent();
        j6 j6Var = y6Var.f104913e;
        intent.putExtra("KEY_FAV_QUERY", j6Var.f104437o);
        intent.putExtra("KEY_REQUEST_ID", j6Var.f104438p);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(j6Var.f104439q);
        intent.putExtra("KEY_TAGS", arrayList);
        fz fzVar = jz.f126821y1;
        yo3.l lVar = yo3.l.INSTANCE;
        ArrayList arrayList2 = j6Var.f104440r;
        int i17 = y6Var.f104915g;
        MMFragmentActivity mMFragmentActivity = y6Var.f104912d;
        if (i17 == 2) {
            lVar.b(540999706);
            int iX = i16 - ((c75.n0) adapter).X();
            if (iX < 0 || iX >= arrayList2.size()) {
                return;
            }
            Object obj = arrayList2.get(iX);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            sf2.j5 j5Var = (sf2.j5) obj;
            if (j5Var instanceof BaseFinderFeed) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.InteractionSearchViewCallback", "onClick " + iX + " id:" + ((BaseFinderFeed) j5Var).getFeedObject().getId() + ", pos:" + iX, null);
                j6Var.e(i16, j5Var.getItemId());
                j6Var.f(intent, iX);
                fzVar.c(mMFragmentActivity, intent);
                ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Na(mMFragmentActivity, intent, 10001);
                return;
            }
            return;
        }
        lVar.b(540999705);
        int iX2 = i16 - ((c75.n0) adapter).X();
        if (iX2 < 0 || iX2 >= arrayList2.size()) {
            return;
        }
        Object obj2 = arrayList2.get(iX2);
        kotlin.jvm.internal.o.f(obj2, "get(...)");
        sf2.j5 j5Var2 = (sf2.j5) obj2;
        if (j5Var2 instanceof BaseFinderFeed) {
            j6Var.e(i16, j5Var2.getItemId());
            com.tencent.mm.sdk.platformtools.m2.j("Finder.InteractionSearchViewCallback", "onClick " + iX2 + " id:" + ((BaseFinderFeed) j5Var2).getFeedObject().getId() + ", pos:" + iX2, null);
            j6Var.f(intent, iX2);
            fzVar.c(mMFragmentActivity, intent);
            com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
            Context context = view.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            j0Var.lc(context, intent);
        }
    }
}

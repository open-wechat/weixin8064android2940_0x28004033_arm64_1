package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import java.util.ArrayList;
import wq4.ms0;
import wq4.w92;

/* loaded from: classes2.dex */
public final class r5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w5 f98722d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f98723e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderItem f98724f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f98725g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ pp2.xa f98726h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f98727i;

    public r5(w5 w5Var, Context context, FinderItem finderItem, boolean z16, pp2.xa xaVar, com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        this.f98722d = w5Var;
        this.f98723e = context;
        this.f98724f = finderItem;
        this.f98725g = z16;
        this.f98726h = xaVar;
        this.f98727i = i1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert$setFeedMusicTopicLink$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderItem finderItem = this.f98724f;
        long id6 = finderItem.getId();
        String objectNonceId = finderItem.getObjectNonceId();
        boolean z16 = !this.f98725g;
        this.f98722d.getClass();
        Context context = this.f98723e;
        c65.b bVar = context instanceof c65.b ? (c65.b) context : null;
        if (bVar != null) {
            String string = context.getResources().getString(z16 ? R.string.cpm : R.string.f47234cq1);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            com.tencent.mm.ui.widget.dialog.r3 r3VarP = tw4.e1.P(context, "", string, true, false, null);
            if (r3VarP != null) {
                r3VarP.show();
            }
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            k32.z zVar = k32.z.f286074e;
            o4 o4Var = new o4(r3VarP, this.f98726h, context, z16);
            zVar.getClass();
            kotlin.jvm.internal.o.g(objectNonceId, "objectNonceId");
            w92 w92Var = new w92();
            w92Var.set(0, Long.valueOf(id6));
            w92Var.set(1, 5);
            w92Var.set(2, Integer.valueOf(z16 ? 1 : 0));
            w92Var.set(3, objectNonceId);
            ms0 ms0Var = new ms0();
            ms0Var.set(0, 4);
            ms0Var.set(1, zVar.f(w92Var));
            Context context2 = bVar instanceof Context ? (Context) bVar : null;
            String strF = np2.c.f(context2 != null ? np2.c.d(context2) : null);
            ma5.g gVarJ = new k32.a(strF, ph5.b0.c(ms0Var), false, 0, null, 24, null).j();
            gVarJ.m(bVar);
            gVarJ.K(new k32.s0(zVar, strF, w92Var, o4Var));
        }
        this.f98727i.t();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert$setFeedMusicTopicLink$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

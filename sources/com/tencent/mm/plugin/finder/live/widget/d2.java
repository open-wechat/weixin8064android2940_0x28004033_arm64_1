package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.zo1;

/* loaded from: classes3.dex */
public final class d2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zo1 f111524d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f2 f111525e;

    public d2(zo1 zo1Var, f2 f2Var) {
        this.f111524d = zo1Var;
        this.f111525e = f2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveAdGuideWidget$setInfo$1$1$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
        yc2.r3 r3Var = yc2.r3.f434485f;
        zo1 infoItem = this.f111524d;
        p0Var.Ta(r3Var, infoItem.getInteger(5), infoItem.getString(0));
        f2 f2Var = this.f111525e;
        f2Var.f111747g.h();
        f2Var.getClass();
        kotlin.jvm.internal.o.g(infoItem, "infoItem");
        String string = infoItem.getString(0);
        zo1 zo1Var = f2Var.f111744d;
        boolean zB = kotlin.jvm.internal.o.b(string, zo1Var != null ? zo1Var.getString(0) : null);
        qb2.d4 d4Var = qb2.d4.f334257a;
        Context context = f2Var.f111741a;
        com.tencent.mm.plugin.finder.live.plugin.i iVar = f2Var.f111742b;
        if (zB) {
            if (infoItem.getInteger(5) == 2) {
                String string2 = infoItem.getString(0);
                if (string2 != null) {
                    md2.j4.f304079a.G(string2, ((zd2.v0) iVar.P0(zd2.v0.class)).f444185n, f2Var.f111741a, ((zd2.v0) iVar.P0(zd2.v0.class)).f444144f2, String.valueOf(((zd2.x0) iVar.P0(zd2.x0.class)).f444317q.getLong(0)), 4);
                }
            } else {
                Context context2 = f2Var.f111741a;
                tb2.e eVarS0 = iVar.S0();
                String str = ((zd2.v0) iVar.P0(zd2.v0.class)).f444185n;
                kotlin.jvm.internal.o.g(context, "context");
                d05.z zVar = d05.z.f207384a;
                if (!(context instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                qb2.d4.k(d4Var, context2, eVarS0, true, str, ((com.tencent.mm.plugin.finder.viewmodel.component.jz) ((pp2.k9) zVar.a((AppCompatActivity) context).c(pp2.k9.class))).J3(), true, null, 64, null);
            }
        } else if (infoItem.getInteger(5) == 2) {
            String string3 = infoItem.getString(0);
            if (string3 != null) {
                md2.j4.f304079a.G(string3, "", f2Var.f111741a, ((zd2.v0) iVar.P0(zd2.v0.class)).f444144f2, String.valueOf(((zd2.x0) iVar.P0(zd2.x0.class)).f444317q.getLong(0)), 4);
            }
        } else {
            String string4 = infoItem.getString(0);
            if (string4 != null) {
                Context context3 = f2Var.f111741a;
                tb2.e eVarS02 = iVar.S0();
                kotlin.jvm.internal.o.g(context, "context");
                d05.z zVar2 = d05.z.f207384a;
                if (!(context instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                qb2.d4.k(d4Var, context3, eVarS02, false, string4, ((com.tencent.mm.plugin.finder.viewmodel.component.jz) ((pp2.k9) zVar2.a((AppCompatActivity) context).c(pp2.k9.class))).J3(), true, null, 64, null);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAdGuideWidget$setInfo$1$1$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

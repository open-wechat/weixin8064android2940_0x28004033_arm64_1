package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class ho implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ no f106902d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f106903e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f106904f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f106905g;

    public ho(no noVar, Context context, kotlin.jvm.internal.f0 f0Var, com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        this.f106902d = noVar;
        this.f106903e = context;
        this.f106904f = f0Var;
        this.f106905g = i1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        af4.k kVarN0;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftSendPlugin$showWecoinNotEnoughDialog$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        no noVar = this.f106902d;
        if (noVar.f107594p.getLiveRole() == 0) {
            ((yc2.p0) bv4.n0.c(yc2.p0.class)).Ad(yc2.m4.f434138m, "", 0);
        }
        Context context = this.f106903e;
        if (context instanceof FragmentActivity) {
            qb2.dd ddVarV0 = noVar.V0();
            if (ddVarV0 != null) {
                kotlin.jvm.internal.o.f(context, "$context");
                FragmentActivity fragmentActivity = (FragmentActivity) context;
                int i16 = this.f106904f.f292775d;
                kVarN0 = ((qb2.e4) ddVarV0).n0(fragmentActivity, 2, i16 > 0 ? i16 : 0, new go(noVar));
            } else {
                kVarN0 = null;
            }
            noVar.M = kVarN0;
        }
        this.f106905g.t();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftSendPlugin$showWecoinNotEnoughDialog$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

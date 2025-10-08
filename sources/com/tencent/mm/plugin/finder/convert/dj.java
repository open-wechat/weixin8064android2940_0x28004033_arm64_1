package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.events.FinderFeedUiActionEvent;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.al2;

/* loaded from: classes2.dex */
public final class dj implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c75.s0 f97637d;

    /* renamed from: e */
    public final /* synthetic */ BaseFinderFeed f97638e;

    /* renamed from: f */
    public final /* synthetic */ ej f97639f;

    /* renamed from: g */
    public final /* synthetic */ int f97640g;

    /* renamed from: h */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.j8 f97641h;

    public dj(c75.s0 s0Var, BaseFinderFeed baseFinderFeed, ej ejVar, int i16, com.tencent.mm.plugin.finder.feed.j8 j8Var) {
        this.f97637d = s0Var;
        this.f97638e = baseFinderFeed;
        this.f97639f = ejVar;
        this.f97640g = i16;
        this.f97641h = j8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedSnsAdUIC$refreshAdFollow$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        fk2.p5 p5Var = fk2.p5.f230556a;
        c75.s0 s0Var = this.f97637d;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        BaseFinderFeed baseFinderFeed = this.f97638e;
        p5Var.c(al2VarJ3, "follow", false, baseFinderFeed.getItemId(), (48 & 16) != 0 ? null : null, (48 & 32) != 0 ? "" : null);
        ej.E3(this.f97639f, 3, baseFinderFeed.getFeedObject().getId(), this.f97640g, this.f97637d, 0, 0, 48, null);
        b32.g gVar = b32.h.f11556a;
        String str = baseFinderFeed.getFeedObject().field_username;
        wq4.mj bizInfo = baseFinderFeed.getFeedObject().getBizInfo();
        if (!b32.g.h(gVar, str, bizInfo != null ? bizInfo.getString(0) : null, false, false, 12, null)) {
            com.tencent.mm.plugin.finder.feed.j8.V3(this.f97641h, this.f97638e, true, 0, null, 12, null);
            this.f97639f.D3(this.f97637d, 0, this.f97638e, 2, this.f97641h, null);
            FinderFeedUiActionEvent finderFeedUiActionEvent = new FinderFeedUiActionEvent();
            dl.hb hbVar = finderFeedUiActionEvent.f51623g;
            hbVar.f213017b = 10000;
            hbVar.f213016a = ((BaseFinderFeed) s0Var.f20435i).getItemId();
            finderFeedUiActionEvent.e();
        }
        if (s0Var.getAdapterPosition() == 0) {
            Context context2 = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context2 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            wl2.q qVar = ((wl2.w) zVar.a((AppCompatActivity) context2).a(wl2.w.class)).f393450f;
            if (qVar != null) {
                qVar.a();
                qVar.b("follow");
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedSnsAdUIC$refreshAdFollow$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

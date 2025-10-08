package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.events.FinderTabSelectedEvent;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.al2;

/* loaded from: classes2.dex */
public final class ia implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderHomeTabRedDotTipsBubbleView f124341d;

    public ia(FinderHomeTabRedDotTipsBubbleView finderHomeTabRedDotTipsBubbleView) {
        this.f124341d = finderHomeTabRedDotTipsBubbleView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderHomeTabRedDotTipsBubbleView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ma maVar = FinderHomeTabRedDotTipsBubbleView.f123358h;
        FinderHomeTabRedDotTipsBubbleView finderHomeTabRedDotTipsBubbleView = this.f124341d;
        if (finderHomeTabRedDotTipsBubbleView.c()) {
            ma maVar2 = FinderHomeTabRedDotTipsBubbleView.f123358h;
            FinderHomeTabRedDotTipsBubbleView.f123359i = true;
            FinderTabSelectedEvent finderTabSelectedEvent = new FinderTabSelectedEvent();
            finderTabSelectedEvent.f51675g.f213142a = 3;
            finderTabSelectedEvent.e();
        } else {
            ma maVar3 = FinderHomeTabRedDotTipsBubbleView.f123358h;
            FinderHomeTabRedDotTipsBubbleView.f123360m = true;
            FinderTabSelectedEvent finderTabSelectedEvent2 = new FinderTabSelectedEvent();
            finderTabSelectedEvent2.f51675g.f213142a = 1;
            finderTabSelectedEvent2.e();
        }
        boolean zC = finderHomeTabRedDotTipsBubbleView.c();
        fk2.p5 p5Var = fk2.p5.f230556a;
        if (zC) {
            Context context = finderHomeTabRedDotTipsBubbleView.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            fk2.p5.e(p5Var, ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).K3(3), "followtab_tl_bubble", 1, finderHomeTabRedDotTipsBubbleView.f123365f, false, 16, null);
        } else {
            Context context2 = finderHomeTabRedDotTipsBubbleView.getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            d05.z zVar2 = d05.z.f207384a;
            if (!(context2 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            al2 al2VarK3 = ((jz) zVar2.a((AppCompatActivity) context2).a(jz.class)).K3(1);
            fk2.p5.e(p5Var, al2VarK3, "friendtab_tl_bubble", 1, finderHomeTabRedDotTipsBubbleView.f123365f, false, 16, null);
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Qb("view_clk", null, finderHomeTabRedDotTipsBubbleView.b(Integer.valueOf(al2VarK3.getInteger(5))), 1, false);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderHomeTabRedDotTipsBubbleView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

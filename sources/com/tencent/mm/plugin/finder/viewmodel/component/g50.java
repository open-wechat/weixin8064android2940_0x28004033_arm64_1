package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import java.util.Collections;
import wq4.tb2;

/* loaded from: classes2.dex */
public final class g50 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderSpeedControlUIC f126423d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f126424e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g50(FinderSpeedControlUIC finderSpeedControlUIC, c75.s0 s0Var) {
        super(0);
        this.f126423d = finderSpeedControlUIC;
        this.f126424e = s0Var;
    }

    @Override // di5.a
    public Object invoke() {
        FinderItem feedObject;
        tb2 nativeDramaInfo;
        FinderSpeedControlUIC finderSpeedControlUIC = this.f126423d;
        float f16 = finderSpeedControlUIC.f125643z;
        com.tencent.mm.sdk.platformtools.m2.j("FinderSpeedControlUIC", "lockSpeed", null);
        finderSpeedControlUIC.A = true;
        c75.s0 s0Var = this.f126424e;
        sf2.j5 j5Var = (sf2.j5) s0Var.f20435i;
        BaseFinderFeed baseFinderFeed = j5Var instanceof BaseFinderFeed ? (BaseFinderFeed) j5Var : null;
        if (baseFinderFeed != null && (feedObject = baseFinderFeed.getFeedObject()) != null && (nativeDramaInfo = feedObject.getNativeDramaInfo()) != null) {
            to2.i2 i2Var = (to2.i2) d05.u.f207372a.e(dz0.w6.class).a(to2.i2.class);
            Long lValueOf = Long.valueOf(nativeDramaInfo.getLong(0));
            Activity context = finderSpeedControlUIC.getContext();
            kotlin.jvm.internal.o.g(context, "context");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            i2Var.K3(lValueOf, jzVar != null ? Integer.valueOf(jzVar.J3().getInteger(5)) : null, f16);
        }
        String string = f16 == 1.0f ? finderSpeedControlUIC.getContext().getString(R.string.nsl) : finderSpeedControlUIC.getContext().getString(R.string.nsm, finderSpeedControlUIC.Q3(f16));
        kotlin.jvm.internal.o.d(string);
        o50 o50Var = new o50(f16, finderSpeedControlUIC, s0Var);
        jn2.j jVar = finderSpeedControlUIC.f125640w;
        jVar.getClass();
        jVar.c().removeCallbacks(jVar.f281439g);
        View view = jVar.f281434b;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/video/speed/FinderSpeedTipsAnimateHelper", "lockSpeed", "(Ljava/lang/String;JLkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/video/speed/FinderSpeedTipsAnimateHelper", "lockSpeed", "(Ljava/lang/String;JLkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = jVar.f281434b;
        View viewFindViewById = view2.findViewById(R.id.g3a);
        View viewFindViewById2 = view2.findViewById(R.id.g3b);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/video/speed/FinderSpeedTipsAnimateHelper", "lockSpeed", "(Ljava/lang/String;JLkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/video/speed/FinderSpeedTipsAnimateHelper", "lockSpeed", "(Ljava/lang/String;JLkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/video/speed/FinderSpeedTipsAnimateHelper", "lockSpeed", "(Ljava/lang/String;JLkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/video/speed/FinderSpeedTipsAnimateHelper", "lockSpeed", "(Ljava/lang/String;JLkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        jVar.c().setText(string);
        jVar.f281439g = new jn2.e(viewFindViewById, viewFindViewById2, o50Var);
        jVar.c().postDelayed(jVar.f281439g, 2000L);
        finderSpeedControlUIC.L3(s0Var);
        return oh5.f0.f319900a;
    }
}

package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderSpeedControlUIC;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class xl implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderVideoLayout f99260d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f99261e;

    public xl(FinderVideoLayout finderVideoLayout, c75.s0 s0Var) {
        this.f99260d = finderVideoLayout;
        this.f99261e = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderLongVideoConvert$convertMedia$9$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        xm2.o9 videoView = this.f99260d.getVideoView();
        FinderThumbPlayerProxy finderThumbPlayerProxy = videoView instanceof FinderThumbPlayerProxy ? (FinderThumbPlayerProxy) videoView : null;
        if (finderThumbPlayerProxy != null) {
            Context context = this.f99261e.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ((FinderSpeedControlUIC) zVar.a((AppCompatActivity) context).a(FinderSpeedControlUIC.class)).D3(finderThumbPlayerProxy);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderLongVideoConvert$convertMedia$9$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

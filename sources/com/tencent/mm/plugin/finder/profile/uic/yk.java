package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.plugin.finder.view.FinderViewPager;

/* loaded from: classes2.dex */
public final class yk extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ il f117535d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yk(il ilVar) {
        super(2);
        this.f117535d = ilVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Number) obj2).intValue();
        il ilVar = this.f117535d;
        ilVar.C3().getCommonConfig().f236601c = zBooleanValue;
        ilVar.C3().setNotDispatchToParent(zBooleanValue);
        ilVar.f116950t = zBooleanValue;
        if (zBooleanValue) {
            Activity context = ilVar.getContext();
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ((FinderProfileTabUIC) zVar.a((AppCompatActivity) context).a(FinderProfileTabUIC.class)).l4();
        } else {
            Activity context2 = ilVar.getContext();
            kotlin.jvm.internal.o.g(context2, "context");
            d05.z zVar2 = d05.z.f207384a;
            if (!(context2 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            FinderProfileTabUIC finderProfileTabUIC = (FinderProfileTabUIC) zVar2.a((AppCompatActivity) context2).a(FinderProfileTabUIC.class);
            ViewPager viewPager = finderProfileTabUIC.f125650h;
            if (viewPager instanceof FinderViewPager) {
                ((FinderViewPager) viewPager).setEnableSrollHorizontally(true);
            }
            finderProfileTabUIC.J3();
        }
        return oh5.f0.f319900a;
    }
}

package sj2;

import android.content.res.Resources;
import android.os.Bundle;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.ui.FinderLivePurchaseListUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderLivePurchaseMicListUI;
import com.tencent.mm.plugin.finder.view.FinderViewPager;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes2.dex */
public final class e extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f356797d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bundle f356798e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, Bundle bundle, Continuation continuation) {
        super(2, continuation);
        this.f356797d = fVar;
        this.f356798e = bundle;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f356797d, this.f356798e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, SecurityException, IllegalArgumentException {
        e eVar = (e) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        eVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, SecurityException, IllegalArgumentException {
        TabLayout tabLayout;
        byte[] byteArrayExtra;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        Bundle bundle = this.f356798e;
        f fVar = this.f356797d;
        super/*com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC*/.onCreate(bundle);
        ViewPager viewPager = fVar.f125650h;
        if (viewPager instanceof FinderViewPager) {
            ((FinderViewPager) viewPager).setEnableViewPagerScroll(true);
        }
        ViewPager viewPager2 = fVar.f125650h;
        if (viewPager2 instanceof FinderViewPager) {
            ((FinderViewPager) viewPager2).setEnableViewPagerScroll(true);
        }
        fVar.f125649g = (TabLayout) fVar.findViewById(R.id.nup);
        fVar.f125650h = (ViewPager) fVar.findViewById(R.id.p16);
        f fVar2 = this.f356797d;
        String string = fVar2.getContext().getString(R.string.f0n);
        o.f(string, "getString(...)");
        FinderTabUIC.E3(fVar2, new b(string), new FinderLivePurchaseListUI(), false, 4, null);
        if (fVar.getIntent().getIntExtra("key_purchase_pay_mic_course_count", 0) > 0 && (byteArrayExtra = fVar.getIntent().getByteArrayExtra("KEY_PURCHASE_PAY_MIC_COURSE_JUMP_INTENT")) != null) {
            f fVar3 = this.f356797d;
            FinderJumpInfo finderJumpInfo = new FinderJumpInfo();
            try {
                finderJumpInfo.parseFrom(byteArrayExtra);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
            String string2 = fVar3.getContext().getString(R.string.f47630mn1);
            o.f(string2, "getString(...)");
            FinderTabUIC.E3(fVar3, new b(string2), new FinderLivePurchaseMicListUI(finderJumpInfo), false, 4, null);
        }
        if (fVar.T3().size() <= 1 && (tabLayout = fVar.f125649g) != null) {
            tabLayout.setSelectedTabIndicatorColor(0);
        }
        return f0.f319900a;
    }
}

package ir0;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.widgets.NoScrollViewPager;
import com.tencent.mm.ui.ad;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import ph5.n0;

/* loaded from: classes6.dex */
public final class b extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f272065d;

    /* renamed from: e */
    public Object f272066e;

    /* renamed from: f */
    public int f272067f;

    /* renamed from: g */
    public final /* synthetic */ Context f272068g;

    /* renamed from: h */
    public final /* synthetic */ c f272069h;

    /* renamed from: i */
    public final /* synthetic */ j f272070i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, c cVar, j jVar, Continuation continuation) {
        super(2, continuation);
        this.f272068g = context;
        this.f272069h = cVar;
        this.f272070i = jVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f272068g, this.f272069h, this.f272070i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        ProgressBar progressBar;
        c cVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f272067f;
        Context context = this.f272068g;
        boolean z16 = true;
        c cVar2 = this.f272069h;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            progressBar = new ProgressBar(context);
            progressBar.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            progressBar.setBackgroundColor(0);
            progressBar.setIndeterminateDrawable(progressBar.getResources().getDrawable(R.drawable.avg));
            cVar2.addView(progressBar);
            i iVar = cVar2.f272074e;
            this.f272065d = progressBar;
            this.f272066e = cVar2;
            this.f272067f = 1;
            obj = iVar.b(true, this);
            if (obj == aVar) {
                return aVar;
            }
            cVar = cVar2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cVar = (c) this.f272066e;
            progressBar = (ProgressBar) this.f272065d;
            ResultKt.throwOnFailure(obj);
        }
        cVar.f272078i = n0.T0((Collection) obj);
        List list = cVar2.f272078i;
        if ((list instanceof Collection) && list.isEmpty()) {
            z16 = false;
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((hi3.q) it.next()).f261974d) {
                    break;
                }
            }
            z16 = false;
        }
        cVar2.f272079m = z16;
        cVar2.removeView(progressBar);
        cVar2.getClass();
        TabLayout tabLayout = new TabLayout(context, null);
        tabLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, tabLayout.getResources().getDimensionPixelSize(R.dimen.db)));
        tabLayout.setBackground(null);
        tabLayout.setTabGravity(0);
        tabLayout.setSelectedTabIndicatorColor(tabLayout.getResources().getColor(R.color.BW_0_Alpha_0_9));
        tabLayout.setTabIndicatorFullWidth(false);
        tabLayout.setSelectedTabIndicatorHeight(tabLayout.getResources().getDimensionPixelSize(R.dimen.bh));
        tabLayout.setTabMode(0);
        tabLayout.setTabRippleColor(null);
        cVar2.f272075f = tabLayout;
        cVar2.addView(tabLayout);
        NoScrollViewPager noScrollViewPager = new NoScrollViewPager(context, null, 2, null);
        cVar2.getClass();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 1.0f;
        noScrollViewPager.setLayoutParams(layoutParams);
        cVar2.addView(noScrollViewPager);
        tabLayout.a(new a(cVar2, noScrollViewPager));
        cVar2.f272076g = new f0(cVar2.f272073d, cVar2.f272078i, cVar2.f272074e, this.f272070i);
        noScrollViewPager.setAdapter(cVar2.f272076g);
        noScrollViewPager.setOffscreenPageLimit(3);
        for (hi3.q qVar : cVar2.f272078i) {
            View viewInflate = ad.b(context).inflate(R.layout.dk2, (ViewGroup) null);
            ((TextView) viewInflate.findViewById(R.id.qoy)).setText(qVar.f261972b);
            viewInflate.setTag(new Long(qVar.f261971a));
            ea.i iVarL = tabLayout.l();
            iVarL.f219940f = viewInflate;
            iVarL.g();
            tabLayout.b(iVarL);
        }
        return oh5.f0.f319900a;
    }
}

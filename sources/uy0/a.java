package uy0;

import android.content.Context;
import android.graphics.Typeface;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import com.tencent.mm.R;
import com.tencent.mm.picker.base.view.WheelView;
import wy0.c;
import wy0.d;
import xy0.e;
import xy0.i;

/* loaded from: classes14.dex */
public class a {

    /* renamed from: a */
    public final vy0.a f376848a;

    public a(Context context, d dVar) {
        vy0.a aVar = new vy0.a(1);
        this.f376848a = aVar;
        aVar.f387164k = context;
        aVar.f387154a = dVar;
    }

    public void a(e eVar) {
        eVar.f428309g = this.f376848a;
        eVar.b();
        Context context = eVar.f428306d;
        eVar.f428312m = AnimationUtils.loadAnimation(context, R.anim.cx);
        eVar.f428311i = AnimationUtils.loadAnimation(context, R.anim.cy);
        WheelView wheelView = new WheelView(eVar.f428316q);
        eVar.f428309g.getClass();
        i iVar = eVar.f428315p;
        if (iVar.f428323a == null) {
            iVar.f428323a = wheelView;
        }
        WheelView wheelView2 = iVar.f428323a;
        iVar.f428324b = wheelView2;
        vy0.a aVar = eVar.f428309g;
        c cVar = aVar.f387157d;
        if (cVar != null) {
            iVar.f428326d = cVar;
        }
        wheelView2.setCyclic(aVar.f387159f);
        Typeface typeface = eVar.f428309g.f387166m;
        ViewGroup viewGroup = eVar.f428308f;
        if (viewGroup != null) {
            viewGroup.findViewById(R.id.knb).setOnTouchListener(eVar.f428314o);
        }
        iVar.f428324b.setDividerColor(eVar.f428309g.f387165l);
        vy0.a aVar2 = eVar.f428309g;
        ty0.c cVar2 = aVar2.f387167n;
        WheelView wheelView3 = iVar.f428324b;
        wheelView3.f68208p = false;
        int i16 = aVar2.f387168o;
        if (iVar.f428325c != null) {
            wheelView3.setCurrentItem(i16);
        }
        iVar.f428324b.setDividerColor(eVar.f428309g.f387165l);
    }
}

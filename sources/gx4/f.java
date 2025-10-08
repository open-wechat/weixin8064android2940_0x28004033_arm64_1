package gx4;

import android.content.res.Resources;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.OnLayoutChangedLinearLayout;
import com.tencent.mm.ui.nc;
import java.util.Objects;
import tw4.y8;

/* loaded from: classes9.dex */
public class f implements y8 {

    /* renamed from: a */
    public long f256956a = 0;

    /* renamed from: b */
    public final /* synthetic */ l f256957b;

    public f(l lVar) {
        this.f256957b = lVar;
    }

    @Override // tw4.y8
    public void a() throws Resources.NotFoundException {
        l lVar = this.f256957b;
        if (lVar.f256973h == null) {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(lVar.f256969d, nc.f196245a);
            lVar.f256973h = animationLoadAnimation;
            animationLoadAnimation.setAnimationListener(new d(this));
        }
        lVar.f256974i.setOndispatchDraw(new e(this));
        View view = lVar.f256971f.getView();
        OnLayoutChangedLinearLayout onLayoutChangedLinearLayout = view != null ? (OnLayoutChangedLinearLayout) view.findViewById(R.id.bkb) : null;
        Objects.requireNonNull(onLayoutChangedLinearLayout);
        onLayoutChangedLinearLayout.f186090d = null;
        m2.j("ChattingCompat", "klem CHATTING ONLAYOUT ", null);
    }
}

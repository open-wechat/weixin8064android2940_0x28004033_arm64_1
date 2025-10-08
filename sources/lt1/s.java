package lt1;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.eggspring.ui.SpringLuckyEggActivity;

/* loaded from: classes3.dex */
public final class s implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d */
    public final /* synthetic */ SpringLuckyEggActivity f300381d;

    public s(SpringLuckyEggActivity springLuckyEggActivity) {
        this.f300381d = springLuckyEggActivity;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        SpringLuckyEggActivity springLuckyEggActivity = this.f300381d;
        z zVar = springLuckyEggActivity.f92064g;
        if (zVar == null) {
            kotlin.jvm.internal.o.o("viewBinding");
            throw null;
        }
        zVar.f300388a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        int iA = eo.j0.a(springLuckyEggActivity.getContext(), 0);
        AppCompatActivity context = springLuckyEggActivity.getContext();
        z zVar2 = springLuckyEggActivity.f92064g;
        if (zVar2 == null) {
            kotlin.jvm.internal.o.o("viewBinding");
            throw null;
        }
        int iC = is4.a.c(context, zVar2.f300388a.getMeasuredHeight() + iA);
        if (iC > 812) {
            z zVar3 = springLuckyEggActivity.f92064g;
            if (zVar3 == null) {
                kotlin.jvm.internal.o.o("viewBinding");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams = zVar3.f300398k.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = is4.a.b(springLuckyEggActivity.getContext(), ((iC - c61.l.CTRL_INDEX) / 2) + 128) - iA;
            z zVar4 = springLuckyEggActivity.f92064g;
            if (zVar4 != null) {
                zVar4.f300398k.requestLayout();
            } else {
                kotlin.jvm.internal.o.o("viewBinding");
                throw null;
            }
        }
    }
}

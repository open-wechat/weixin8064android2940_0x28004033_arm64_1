package eh2;

import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.ui.MMActivity;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public abstract class b implements ViewPager.OnPageChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final MMActivity f221326d;

    /* renamed from: e, reason: collision with root package name */
    public final List f221327e;

    /* renamed from: f, reason: collision with root package name */
    public int f221328f;

    /* renamed from: g, reason: collision with root package name */
    public int f221329g;

    public b(MMActivity activity, List fragments) {
        o.g(activity, "activity");
        o.g(fragments, "fragments");
        this.f221326d = activity;
        this.f221327e = fragments;
        this.f221328f = -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0136  */
    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onPageSelected(int r25) {
        /*
            Method dump skipped, instructions count: 427
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: eh2.b.onPageSelected(int):void");
    }
}

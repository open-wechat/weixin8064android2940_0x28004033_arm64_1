package s65;

import com.tencent.mm.view.footer.SelectColorBar;
import java.util.Objects;

/* loaded from: classes13.dex */
public final class g5 implements y5 {

    /* renamed from: a */
    public final /* synthetic */ q5 f352458a;

    /* renamed from: b */
    public final /* synthetic */ SelectColorBar f352459b;

    public g5(q5 q5Var, SelectColorBar selectColorBar) {
        this.f352458a = q5Var;
        this.f352459b = selectColorBar;
    }

    @Override // s65.y5
    public void a(int i16) {
        q5 q5Var = this.f352458a;
        String str = q5Var.f352602x;
        q5Var.f352473u.getCurMode();
        Objects.toString(q5Var.f352473u.getTag());
        SelectColorBar selectColorBar = this.f352459b;
        if (i16 == 3) {
            Object tag = q5Var.f352473u.getTag();
            kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) tag).intValue();
            selectColorBar.setSelectColor(iIntValue);
            q5Var.f352472t.setTextBackground(iIntValue);
        } else {
            q5Var.f352473u.setTag(Integer.valueOf(selectColorBar.getCurColor()));
            q5Var.f352472t.setTextBackground(0);
        }
        q5Var.f352472t.setEnableStoke(i16 == 2);
    }
}

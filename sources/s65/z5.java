package s65;

import com.tencent.mm.view.PhotoEditText;
import com.tencent.mm.view.footer.SelectColorBar;

/* loaded from: classes13.dex */
public final class z5 implements y5 {

    /* renamed from: a */
    public final /* synthetic */ SelectColorBar f352736a;

    /* renamed from: b */
    public final /* synthetic */ f6 f352737b;

    public z5(SelectColorBar selectColorBar, f6 f6Var) {
        this.f352736a = selectColorBar;
        this.f352737b = f6Var;
    }

    @Override // s65.y5
    public void a(int i16) {
        SelectColorBar selectColorBar = this.f352736a;
        f6 f6Var = this.f352737b;
        if (i16 == 3) {
            Object tag = f6Var.f352473u.getTag();
            kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type kotlin.Int");
            selectColorBar.setSelectColor(((Integer) tag).intValue());
            PhotoEditText photoEditText = f6Var.f352472t;
            Object tag2 = f6Var.f352473u.getTag();
            kotlin.jvm.internal.o.e(tag2, "null cannot be cast to non-null type kotlin.Int");
            photoEditText.setTextBackground(((Integer) tag2).intValue());
        } else {
            f6Var.f352473u.setTag(Integer.valueOf(selectColorBar.getCurColor()));
            f6Var.f352472t.setTextBackground(0);
        }
        f6Var.f352472t.setEnableStoke(i16 == 2);
    }
}

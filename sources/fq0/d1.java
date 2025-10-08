package fq0;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public final class d1 extends zo0.a {

    /* renamed from: r1, reason: collision with root package name */
    public final int f232717r1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f232717r1 = js4.m.a(context).getDimensionPixelSize(R.dimen.akc);
    }

    @Override // zo0.t
    public void L() {
        getNextBtn().setVisibility(8);
    }

    @Override // zo0.t
    public boolean N() {
        Boolean bool = (Boolean) j("key_enable_dual_language_edit", Boolean.FALSE);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.y
    public int getEditTextMaxLineOnExpand() {
        return 1;
    }

    @Override // zo0.t
    public int getInputBoxHeight() {
        return this.f232717r1;
    }
}

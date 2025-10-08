package pn2;

import android.content.res.Resources;
import android.view.View;
import c75.s0;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f329058d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s0 f329059e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(View view, s0 s0Var) {
        super(0);
        this.f329058d = view;
        this.f329059e = s0Var;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        f0.e(f0.f329013a, this.f329058d, 0L, 0L, this.f329059e.f20431e.getResources().getDimension(R.dimen.f36506cn), null, 22, null);
        return oh5.f0.f319900a;
    }
}

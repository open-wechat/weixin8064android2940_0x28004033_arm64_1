package rm1;

import android.graphics.Color;
import android.widget.ImageView;
import java.security.NoSuchAlgorithmException;
import wq4.os4;

/* loaded from: classes4.dex */
public final class q1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r1 f347070d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ os4 f347071e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(r1 r1Var, os4 os4Var) {
        super(0);
        this.f347070d = r1Var;
        this.f347071e = os4Var;
    }

    @Override // di5.a
    public Object invoke() throws NoSuchAlgorithmException {
        r1 r1Var = this.f347070d;
        r1Var.h().f90093e = is4.a.b(r1Var.h().getContext(), 32);
        r1Var.h().f90092d = r1Var.f347074d;
        r1Var.h().getLayoutParams().height = r1Var.f347074d;
        r1Var.h().setVisibility(0);
        ImageView imageView = r1Var.f347081n;
        if (imageView == null) {
            kotlin.jvm.internal.o.o("shadowIv");
            throw null;
        }
        imageView.setVisibility(0);
        os4 os4Var = this.f347071e;
        String str = os4Var.f406778n;
        if (str == null || str.length() == 0) {
            String str2 = os4Var.f406777m;
            if (!(str2 == null || str2.length() == 0)) {
                r1Var.h().setImageDrawable(sm1.e.a(Color.parseColor(os4Var.f406777m)));
            }
        } else {
            sm1.e.b(r1Var.h(), os4Var.f406778n, r1Var.f347075e, r1Var.f347074d);
        }
        return oh5.f0.f319900a;
    }
}

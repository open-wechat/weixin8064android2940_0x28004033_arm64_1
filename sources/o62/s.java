package o62;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import ud2.e1;
import ud2.h1;
import ud2.i1;

/* loaded from: classes3.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final s f316863d = new s();

    public s() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        int i16 = i1.f372279f;
        e1 e1Var = new e1();
        int color = a3.f181960a.getResources().getColor(R.color.BW_100_Alpha_0_3);
        h1 h1Var = e1Var.f372224a;
        h1Var.f372251m = color;
        h1Var.f372241c = a3.f181960a.getResources().getColor(R.color.f35393an);
        e1Var.g((int) a3.f181960a.getResources().getDimension(R.dimen.f36600f9));
        e1Var.c((int) a3.f181960a.getResources().getDimension(R.dimen.f36462bl));
        u uVar = u.f316865a;
        String str = (String) ((oh5.n) u.f316868d).getValue();
        kotlin.jvm.internal.o.f(str, "<get-annoucement>(...)");
        e1Var.f(str);
        return e1Var.a();
    }
}

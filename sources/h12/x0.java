package h12;

import android.content.Context;
import android.view.View;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes.dex */
public final class x0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f258040d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b1 f258041e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(Context context, b1 b1Var) {
        super(1);
        this.f258040d = context;
        this.f258041e = b1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean z16;
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        i12.a aVar = i12.b.f266201d;
        int iB = aVar.b(it, R.id.e67);
        CharSequence charSequenceC = aVar.c(it, R.id.f40977e63);
        CharSequence charSequenceC2 = aVar.c(it, R.id.e66);
        CharSequence charSequenceC3 = aVar.c(it, R.id.e69);
        boolean zJ0 = x8.J0(charSequenceC3);
        Context context = this.f258040d;
        if (!zJ0) {
            charSequenceC3 = context.getString(R.string.f47699eb3, charSequenceC3);
            kotlin.jvm.internal.o.f(charSequenceC3, "getString(...)");
        }
        CharSequence charSequenceC4 = aVar.c(it, R.id.f40979e65);
        CharSequence charSequenceC5 = aVar.c(it, R.id.e68);
        this.f258041e.getClass();
        switch (iB) {
            case 10001:
            case 10006:
            case CdnLogic.kMediaTypeFavoriteBigFile /* 10007 */:
            case 10008:
            case 10018:
            case 10019:
            case 20013:
            case 20019:
            case 20020:
            case 100000:
            case 100001:
                z16 = true;
                break;
            default:
                z16 = false;
                break;
        }
        if (z16) {
            String string = context.getString(R.string.d_x, charSequenceC5, charSequenceC4);
            kotlin.jvm.internal.o.d(string);
            return string;
        }
        String string2 = context.getString(R.string.d_u, charSequenceC, charSequenceC2, charSequenceC3, charSequenceC4);
        kotlin.jvm.internal.o.d(string2);
        return string2;
    }
}

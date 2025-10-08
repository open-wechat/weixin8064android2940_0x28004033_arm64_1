package cl2;

import com.tencent.mm.sdk.platformtools.x8;
import wq4.ly0;

/* loaded from: classes2.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f24665d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(String str) {
        super(1);
        this.f24665d = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ly0 ly0Var = (ly0) obj;
        boolean z16 = true;
        String string = ly0Var.getString(1);
        String str = this.f24665d;
        if (!kotlin.jvm.internal.o.b(str, string)) {
            if (!(str.length() == 0) && !x8.K0(ly0Var.getString(1))) {
                z16 = false;
            }
        }
        return Boolean.valueOf(z16);
    }
}

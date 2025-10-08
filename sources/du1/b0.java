package du1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class b0 {

    /* renamed from: a */
    public final String f216059a;

    /* renamed from: b */
    public final int f216060b;

    public b0(String str, int i16) {
        this.f216059a = str;
        this.f216060b = i16;
    }

    public final void a(di5.p callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        int i16 = this.f216060b;
        String str = this.f216059a;
        if (str != null || i16 != 0) {
            new m(str, i16).j().K(new a0(this, callback));
        } else {
            m2.e("MicroMsg.emoji.StoreEmoticonGetDesignerAcctInfoCgi", "No valid request info provided", null);
            callback.invoke(null, str);
        }
    }
}

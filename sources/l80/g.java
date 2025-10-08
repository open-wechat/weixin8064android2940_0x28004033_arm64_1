package l80;

import ah0.v;
import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.vfs.w6;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes.dex */
public final class g extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ String f296556d;

    /* renamed from: e */
    public final /* synthetic */ byte[] f296557e;

    /* renamed from: f */
    public final /* synthetic */ boolean f296558f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(String str, byte[] bArr, boolean z16) {
        super(0);
        this.f296556d = str;
        this.f296557e = bArr;
        this.f296558f = z16;
    }

    @Override // di5.a
    public Object invoke() {
        String str = this.f296556d;
        if (w6.k(str)) {
            w6.h(str);
        }
        int iS = w6.S(str, this.f296557e);
        if (iS == 0) {
            if (this.f296558f) {
                ll3.b bVar = ll3.b.f298699a;
                Context context = a3.f181960a;
                o.f(context, "getContext(...)");
                bVar.a(context, str);
            }
            v.V(e.f296554d);
        } else {
            v.V(new f(iS));
        }
        return f0.f319900a;
    }
}

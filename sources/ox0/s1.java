package ox0;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;

/* loaded from: classes6.dex */
public final class s1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f322960d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t1 f322961e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(String str, t1 t1Var) {
        super(1);
        this.f322960d = str;
        this.f322961e = t1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws UnsupportedEncodingException {
        String str = (String) obj;
        if (str == null || str.length() == 0) {
            m2.e("MicroMsg.OpenIMKefuService", "sendOpenImKfCard getShareCardContent failed", null);
        } else {
            Iterator it = wk5.n0.b0(this.f322960d, new String[]{","}, false, 0, 6, null).iterator();
            while (it.hasNext()) {
                this.f322961e.sa((String) it.next(), str);
            }
        }
        return oh5.f0.f319900a;
    }
}

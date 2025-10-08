package r75;

import android.content.res.XmlResourceParser;
import android.util.Xml;
import com.tencent.mm.R;
import com.tencent.mm.autogen.layout.BootX2CFactory;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final l0 f343053d = new l0();

    public l0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        int next;
        if (q0.f343065c == null) {
            synchronized (q0.f343064b) {
                if (q0.f343065c == null) {
                    try {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        Object objNewInstance = BootX2CFactory.class.newInstance();
                        kotlin.jvm.internal.o.e(objNewInstance, "null cannot be cast to non-null type com.tencent.mm.view.x2c.IViewCreatorFactory");
                        q0.f343065c = (f0) objNewInstance;
                        m2.j("MicroMsg.X2C", "init x2c factory success, cost:" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms", null);
                    } catch (Exception unused) {
                        m2.e("MicroMsg.X2C", "create X2C Factory Fail className:com.tencent.mm.autogen.layout.BootX2CFactory", null);
                    }
                }
                if (q0.f343066d == null) {
                    XmlResourceParser layout = a3.f181960a.getResources().getLayout(R.layout.a8y);
                    kotlin.jvm.internal.o.f(layout, "getLayout(...)");
                    do {
                        next = layout.next();
                        if (next == 2) {
                            break;
                        }
                    } while (next != 1);
                    p0 p0Var = q0.f343063a;
                    q0.f343066d = Xml.asAttributeSet(layout);
                }
                v55.c1.f378898a.n(q0.f343071i);
            }
        }
        v55.c1.f378898a.n(q0.f343071i);
        ah0.v.V(k0.f343048d);
        return oh5.f0.f319900a;
    }
}

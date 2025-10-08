package gd1;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes8.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f237564d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(String str) {
        super(0);
        this.f237564d = str;
    }

    @Override // di5.a
    public Object invoke() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        boolean zM;
        String src = this.f237564d;
        kotlin.jvm.internal.o.g(src, "src");
        int i16 = ed1.e.f220495e;
        ed1.e eVar = (ed1.e) ed1.d.f220494d.invoke(src);
        try {
            try {
                zM = m71.b.f302969a.a(eVar);
                String strB = eVar.b();
                if (strB == null) {
                    strB = src;
                }
                m2.j("MicroMsg.AppBrand.ThumbContainerFormatInferer", "isHls, src: " + src + ", finalUrl: " + strB, null);
                src = strB;
            } finally {
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.AppBrand.ThumbContainerFormatInferer", e16, "judge isHls fail", new Object[0]);
            zM = j71.g.m(src);
        }
        ai5.b.a(eVar, null);
        return new g(zM, src);
    }
}

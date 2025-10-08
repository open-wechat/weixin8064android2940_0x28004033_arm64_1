package gx0;

import com.tencent.mm.sdk.platformtools.m2;
import j23.e0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import p23.r0;

/* loaded from: classes8.dex */
public final class d extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f256760d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f256761e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f256762f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(f fVar, String str, String str2) {
        super(0);
        this.f256760d = fVar;
        this.f256761e = str;
        this.f256762f = str2;
    }

    @Override // di5.a
    public Object invoke() {
        f fVar = this.f256760d;
        e0 e0Var = fVar.f256764d;
        if (e0Var != null) {
            String str = this.f256761e;
            String str2 = this.f256762f;
            synchronized (e0Var) {
                int i16 = 500;
                if (fVar.f256769i) {
                    ((r0) e0Var).o(str, str2);
                    StringBuilder sb6 = new StringBuilder("sendEvent event:");
                    sb6.append(str);
                    sb6.append(" value:");
                    int length = str2.length();
                    if (length <= 500) {
                        i16 = length;
                    }
                    String strSubstring = str2.substring(0, i16);
                    o.f(strSubstring, "substring(...)");
                    sb6.append(strSubstring);
                    m2.j("MicroMsg.AppBrand.MagicNewPlayableBiz", sb6.toString(), null);
                } else {
                    fVar.f256770m.add(new a(str, str2));
                    StringBuilder sb7 = new StringBuilder("sendEvent add PendingEvent key:");
                    sb7.append(str);
                    sb7.append(" value:");
                    int length2 = str2.length();
                    if (length2 <= 500) {
                        i16 = length2;
                    }
                    String strSubstring2 = str2.substring(0, i16);
                    o.f(strSubstring2, "substring(...)");
                    sb7.append(strSubstring2);
                    m2.j("MicroMsg.AppBrand.MagicNewPlayableBiz", sb7.toString(), null);
                }
            }
        }
        return f0.f319900a;
    }
}

package r03;

import com.tencent.mm.plugin.lite.logic.y0;
import com.tencent.mm.plugin.lite.logic.z0;
import oh5.f0;

/* loaded from: classes12.dex */
public final class g extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ String f341297d;

    /* renamed from: e */
    public final /* synthetic */ f f341298e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(String str, f fVar) {
        super(1);
        this.f341297d = str;
        this.f341298e = fVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String url = (String) obj;
        kotlin.jvm.internal.o.g(url, "url");
        if (url.length() == 0) {
            z0.r().l(this.f341297d, true, 2, 0L, null, this.f341298e);
        } else {
            hj1.q qVar = new hj1.q();
            qVar.f262088a = this.f341297d;
            qVar.f262091d = url;
            y0.INSTANCE.b(qVar, "debug", null, null, this.f341298e);
        }
        return f0.f319900a;
    }
}

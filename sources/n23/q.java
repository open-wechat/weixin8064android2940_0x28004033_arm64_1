package n23;

import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;
import java.util.concurrent.ConcurrentHashMap;
import oh5.f0;
import q23.b1;

/* loaded from: classes8.dex */
public final class q extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ t f308359d;

    /* renamed from: e */
    public final /* synthetic */ String f308360e;

    /* renamed from: f */
    public final /* synthetic */ di5.l f308361f;

    /* renamed from: g */
    public final /* synthetic */ String f308362g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(t tVar, String str, di5.l lVar, String str2) {
        super(1);
        this.f308359d = tVar;
        this.f308360e = str;
        this.f308361f = lVar;
        this.f308362g = str2;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        f0 f0Var;
        ByteBuffer byteBuffer = (ByteBuffer) obj;
        ConcurrentHashMap concurrentHashMap = this.f308359d.f308372h;
        String str = this.f308360e;
        o23.d dVar = (o23.d) concurrentHashMap.get(str);
        f0 f0Var2 = f0.f319900a;
        if (dVar != null) {
            ((b1) dVar).P(new p(this.f308361f, byteBuffer));
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.e("MagicBrushServerMgr", "public service " + str + " read from " + this.f308362g + " but lost", null);
        }
        return f0Var2;
    }
}

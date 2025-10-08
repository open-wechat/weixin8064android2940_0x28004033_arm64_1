package ak0;

import com.tencent.pigeon.flutter_magic_brush.MagicSclBizApiResponse;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import l23.x;
import l23.z;
import oh5.f0;

/* loaded from: classes8.dex */
public final class b extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ j23.g f4077d;

    /* renamed from: e */
    public final /* synthetic */ d f4078e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(j23.g gVar, d dVar) {
        super(1);
        this.f4077d = gVar;
        this.f4078e = dVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        z zVar;
        MagicSclBizApiResponse it = (MagicSclBizApiResponse) obj;
        o.g(it, "it");
        int errCode = (int) it.getErrCode();
        String errMsg = it.getErrMsg();
        this.f4078e.getClass();
        if (errCode == 0) {
            zVar = x.f295367a;
        } else {
            zVar = new z(4, "fail:internal errorbizErrCode: " + errCode + ", bizErrCode:" + errMsg);
        }
        j23.g.b(this.f4077d, zVar, null, 2, null);
        return f0.f319900a;
    }
}

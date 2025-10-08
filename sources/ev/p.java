package ev;

import com.tencent.pigeon.flutter_magic_brush.MagicSclBizApiResponse;
import oh5.f0;

/* loaded from: classes8.dex */
public final class p extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.p f224083d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(di5.p pVar) {
        super(1);
        this.f224083d = pVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MagicSclBizApiResponse it = (MagicSclBizApiResponse) obj;
        kotlin.jvm.internal.o.g(it, "it");
        long errCode = it.getErrCode();
        di5.p pVar = this.f224083d;
        if (errCode != 0) {
            pVar.invoke(it.getErrMsg(), null);
        } else {
            pVar.invoke(null, com.tencent.mm.flutter.plugin.proto.p.parseFrom(it.getData()));
        }
        return f0.f319900a;
    }
}

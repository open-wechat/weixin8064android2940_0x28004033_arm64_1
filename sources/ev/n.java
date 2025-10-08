package ev;

import com.tencent.mm.flutter.plugin.proto.b0;
import com.tencent.pigeon.flutter_magic_brush.MagicSclBizApiResponse;
import oh5.f0;

/* loaded from: classes8.dex */
public final class n extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.p f224081d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(di5.p pVar) {
        super(1);
        this.f224081d = pVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MagicSclBizApiResponse it = (MagicSclBizApiResponse) obj;
        kotlin.jvm.internal.o.g(it, "it");
        long errCode = it.getErrCode();
        di5.p pVar = this.f224081d;
        if (errCode != 0) {
            pVar.invoke(it.getErrMsg(), null);
        } else {
            pVar.invoke(null, ((b0) b0.f63954h.parseFrom(it.getData())).g());
        }
        return f0.f319900a;
    }
}

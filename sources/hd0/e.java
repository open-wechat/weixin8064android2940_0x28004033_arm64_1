package hd0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.flutter_voip_status.ProtoBuffer;
import di5.l;
import kotlin.Result;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes4.dex */
public final class e extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f260609d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(l lVar) {
        super(1);
        this.f260609d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.flutter.plugin.proto.e it = (com.tencent.mm.flutter.plugin.proto.e) obj;
        o.g(it, "it");
        m2.j("MicroMsg.FlutterPluginSnsDataSource", "getLatestSns finished size:" + it.f63971e.size(), null);
        byte[] byteArray = it.toByteArray();
        o.f(byteArray, "toByteArray(...)");
        this.f260609d.invoke(Result.m310boximpl(Result.m311constructorimpl(new ProtoBuffer(byteArray))));
        return f0.f319900a;
    }
}

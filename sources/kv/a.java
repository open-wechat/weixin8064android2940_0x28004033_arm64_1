package kv;

import com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiFlutterCardInfo;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes8.dex */
public final class a extends q implements di5.q {

    /* renamed from: d */
    public final /* synthetic */ String f294177d;

    /* renamed from: e */
    public final /* synthetic */ b f294178e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(String str, b bVar) {
        super(3);
        this.f294177d = str;
        this.f294178e = bVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        String str = (String) obj2;
        MagicbrushBrand$MBApiFlutterCardInfo result = (MagicbrushBrand$MBApiFlutterCardInfo) obj3;
        o.g(result, "result");
        m2.j("MicroMsg.MBJsApiBrandGetFrameSetPosition", "MBJsApiBrandGetFrameSetPosition " + this.f294177d + ' ' + iIntValue + ' ' + result, null);
        b bVar = this.f294178e;
        if (iIntValue != 0) {
            bVar.r().invoke(bVar.h(iIntValue, str));
        } else {
            HashMap map = new HashMap();
            map.put("isRecCard", Boolean.valueOf(result.getIsRecCard()));
            map.put("position", Integer.valueOf(result.getPos()));
            map.put("subPosition", Integer.valueOf(result.getSubPos()));
            bVar.r().invoke(bVar.l(map));
        }
        return f0.f319900a;
    }
}

package k40;

import bv4.w;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.util.LinkedList;
import java.util.List;
import l40.h;
import rg0.j1;

@cv4.b
/* loaded from: classes4.dex */
public class e extends w implements h {
    public void aa(List list, l40.e eVar) {
        try {
            j1.d().g(new m40.b(list, eVar));
        } catch (IOException e16) {
            m2.f("MicroMsg.WxPay.LiteAppFeatureService", "construct NetSceneBatchGetPayLiteAppResource fail, exception: %s", e16.toString());
            throw new RuntimeException(e16);
        }
    }

    public void da(String str, String str2, LinkedList linkedList, l40.f fVar) {
        try {
            j1.d().g(new m40.c(str, str2, linkedList, fVar));
        } catch (IOException e16) {
            m2.f("MicroMsg.WxPay.LiteAppFeatureService", "construct NetSceneGetPayLiteAppResource fail, exception: %s", e16.toString());
            throw new RuntimeException(e16);
        }
    }
}

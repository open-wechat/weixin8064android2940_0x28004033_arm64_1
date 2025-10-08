package wk;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import rg0.j1;

/* loaded from: classes3.dex */
public abstract class g0 {
    public static int a(String str, int i16) {
        try {
            return x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d(str), i16);
        } catch (Error unused) {
            m2.e("MicroMsg.RecorderSwitch", "error on parseInt failed, key: " + str, null);
            return i16;
        } catch (Exception unused2) {
            m2.e("MicroMsg.RecorderSwitch", "getIntValFromDynamicConfig parseInt failed, key: " + str, null);
            return i16;
        }
    }
}

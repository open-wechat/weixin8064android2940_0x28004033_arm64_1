package ki4;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import mh4.i2;
import org.json.JSONArray;
import sb0.a2;
import tb0.v0;

/* loaded from: classes.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final h0 f290398d = new h0();

    public h0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        ((a2) ((v0) n0.c(v0.class))).getClass();
        JSONArray jSONArrayOptJSONArray = i2.d("globalEducationHistory").optJSONArray("scenes");
        m2.j("[FTSNativeGlobalTeach] FTSGlobalTeachWebConfig", "get globalEducationHistory scenes " + jSONArrayOptJSONArray, null);
        if (jSONArrayOptJSONArray == null) {
            return new int[0];
        }
        int length = jSONArrayOptJSONArray.length();
        int[] iArr = new int[length];
        for (int i16 = 0; i16 < length; i16++) {
            iArr[i16] = jSONArrayOptJSONArray.optInt(i16);
        }
        ArrayList arrayList = new ArrayList();
        for (int i17 = 0; i17 < length; i17++) {
            int i18 = iArr[i17];
            if (i18 != 0) {
                arrayList.add(Integer.valueOf(i18));
            }
        }
        return ph5.n0.P0(arrayList);
    }
}

package bg0;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes9.dex */
public class y0 implements uf0.b {
    public y0(b1 b1Var) {
    }

    @Override // uf0.b
    public Object getData() {
        Context context = a3.f181960a;
        int i16 = 1;
        if (r4.H(a3.e()).contains("current_text_size_index_key")) {
            i16 = r4.H(a3.e()).getInt("current_text_size_index_key", 1);
        } else if (context != null) {
            i16 = context.getSharedPreferences(a3.e(), 0).getInt("current_text_size_index_key", 1);
            r4.H(a3.e()).putInt("current_text_size_index_key", i16);
            m2.j("MicroMsg.FontUtil", "CURRENT_TEXT_INDEX_KEY put result:%s, currentFont:%s", Boolean.TRUE, Integer.valueOf(i16));
        }
        return Integer.valueOf(i16);
    }
}

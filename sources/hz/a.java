package hz;

import android.content.Context;
import bv4.n0;
import bv4.w;
import com.tencent.mm.feature.emoji.api.m5;
import com.tencent.mm.feature.emoji.api.n5;
import kotlin.jvm.internal.o;
import xu1.v;

@cv4.b
/* loaded from: classes9.dex */
public class a extends w implements n5 {
    public void aa(Context context, String lensIdWithUrl, m5 onResult) {
        ((v) ((su1.g) n0.c(su1.g.class))).getClass();
        o.g(context, "context");
        o.g(lensIdWithUrl, "lensIdWithUrl");
        o.g(onResult, "onResult");
        new xu1.e(context, lensIdWithUrl, onResult);
    }

    public void da(Context context, String url, m5 onResult) {
        ((v) ((su1.g) n0.c(su1.g.class))).getClass();
        o.g(context, "context");
        o.g(url, "url");
        o.g(onResult, "onResult");
        new xu1.l(context, url, onResult);
    }
}

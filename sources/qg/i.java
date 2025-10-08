package qg;

import com.tencent.matrix.backtrace.WeChatBacktraceNative;

/* loaded from: classes11.dex */
public final class i implements n {
    public i(c cVar) {
    }

    @Override // qg.n
    public boolean a(String str, int i16) {
        return WeChatBacktraceNative.warmUp(str, i16, false);
    }
}

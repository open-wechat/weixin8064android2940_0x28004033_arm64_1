package gx1;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.i;

/* loaded from: classes7.dex */
public final class a {
    public a(i iVar) {
    }

    public final void a(int i16, long j16) {
        try {
            String str = "hell_mlprocseq_" + i16;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            c.b().putLong(str, j16);
        } catch (Exception e16) {
            m2.n("HABBYGE-MALI.HellMultiProcessSeqGenerator", e16, "HellMultiProcessSeqGenerator.writeback", new Object[0]);
        }
    }
}

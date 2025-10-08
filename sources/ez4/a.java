package ez4;

import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import sn0.g0;
import y45.z1;

/* loaded from: classes7.dex */
public enum a implements z1 {
    TEXT_CALLBACK;

    public void a(CharSequence charSequence, TextView.BufferType bufferType, long j16, String str) {
        i8 i8VarCh = g0.ch(str, j16);
        if (i8VarCh == null || x8.K0(i8VarCh.V0())) {
            m2.s("MicroMsg.AAChattingHelper", "hy: not retrieving correct msg from db. try use old one. msg id: %d", Long.valueOf(j16));
        } else if ((i8VarCh.F0() & 16) == 0) {
            d.b(charSequence, i8VarCh, 0);
        }
    }
}

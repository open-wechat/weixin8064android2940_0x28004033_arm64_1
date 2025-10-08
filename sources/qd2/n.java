package qd2;

import androidx.recyclerview.widget.RecyclerView;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import wq4.xx2;

/* loaded from: classes3.dex */
public final class n extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.alr;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00d7  */
    @Override // c75.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r17, c75.c r18, int r19, int r20, boolean r21, java.util.List r22) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 476
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qd2.n.h(c75.s0, c75.c, int, int, boolean, java.util.List):void");
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        m2.j("GameTogetherCardConvert", "onCreate, type: " + i16, null);
    }

    public final void n(xx2 xx2Var, pk0.f0 f0Var) throws JSONException {
        m2.j("GameTogetherCardConvert", "updateFrameSetView", null);
        String string = xx2Var.getString(3);
        com.tencent.mm.protobuf.g byteString = xx2Var.getByteString(1);
        String strI = byteString != null ? byteString.i() : null;
        if (string != null && strI != null) {
            if (string.length() > 0) {
                if (strI.length() > 0) {
                    pk0.f0.b(f0Var, strI, string, null, 4, null);
                }
            }
        }
        f0Var.f();
    }
}

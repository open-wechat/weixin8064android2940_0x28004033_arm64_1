package lz1;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class v implements e {

    /* renamed from: a */
    public final /* synthetic */ w f301514a;

    public v(w wVar) {
        this.f301514a = wVar;
    }

    public void a(int i16) {
        synchronized (this.f301514a.f301532r) {
            m2.s("MicroMsg.NumberFaceMotion", "hy: on voice prepare error: %d", Integer.valueOf(i16));
            if (i16 != 11) {
                w wVar = this.f301514a;
                wVar.f301534t = true;
                wVar.f301535u = new g(7, a3.f181964e.getString(R.string.hhn));
            } else {
                this.f301514a.getClass();
            }
        }
    }
}

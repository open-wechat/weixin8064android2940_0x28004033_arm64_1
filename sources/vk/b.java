package vk;

import com.tencent.mm.modelbase.a1;
import com.tencent.mm.ui.chatting.y0;
import java.util.ArrayList;
import wy4.r;

/* loaded from: classes7.dex */
public class b implements wk.g {

    /* renamed from: a */
    public final /* synthetic */ j f383651a;

    public b(j jVar) {
        this.f383651a = jVar;
    }

    public void a(long j16) {
        int i16 = 0;
        while (true) {
            j jVar = this.f383651a;
            if (i16 >= ((ArrayList) jVar.f383671l).size()) {
                return;
            }
            ((y0) ((a1) ((ArrayList) jVar.f383671l).get(i16))).f193311a.f193253x = j16;
            r.f418215c = j16;
            i16++;
        }
    }
}

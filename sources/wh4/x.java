package wh4;

import com.tencent.mm.autogen.events.CheckResUpdateCacheFileEvent;
import com.tencent.mm.plugin.websearch.o1;
import com.tencent.mm.sdk.event.IEvent;
import dl.s2;
import mh4.c3;
import rd5.t0;

/* loaded from: classes6.dex */
public class x extends com.tencent.mm.sdk.event.n {
    public x() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        CheckResUpdateCacheFileEvent checkResUpdateCacheFileEvent = (CheckResUpdateCacheFileEvent) iEvent;
        if (checkResUpdateCacheFileEvent != null) {
            s2 s2Var = checkResUpdateCacheFileEvent.f51400g;
            int i16 = s2Var.f214046a;
            int i17 = 1;
            if (i16 == 27 && s2Var.f214047b == 1) {
                i17 = 0;
            } else if (i16 != 187 || s2Var.f214047b != 1) {
                if (i16 == 62 && s2Var.f214047b == 1) {
                    i17 = 2;
                } else if (i16 == 40 && s2Var.f214047b == 1) {
                    i17 = 3;
                } else if (i16 == 64 && s2Var.f214047b == 1) {
                    i17 = 4;
                } else if (i16 == 66 && s2Var.f214047b == 1) {
                    i17 = 5;
                } else if (i16 == 79 && s2Var.f214047b == 1) {
                    i17 = 6;
                } else if (i16 == 85 && s2Var.f214047b == 1) {
                    i17 = 7;
                } else if (i16 == 84 && s2Var.f214047b == 1) {
                    i17 = 8;
                } else if (i16 == 84 && s2Var.f214047b == 2) {
                    i17 = 11;
                } else if (i16 == 95 && s2Var.f214047b == 1) {
                    i17 = 9;
                } else if (i16 == 79 && s2Var.f214047b == 2) {
                    i17 = 10;
                }
            }
            o1.f(i17).a(s2Var.f214048c);
            ((t0) t0.f344539d).h(new c3(i17), "WebSearchThread");
        }
        return false;
    }
}

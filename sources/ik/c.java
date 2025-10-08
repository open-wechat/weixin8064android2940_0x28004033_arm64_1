package ik;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import di5.l;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import mf1.k;
import nf1.f;

/* loaded from: classes13.dex */
public final class c extends k {

    /* renamed from: k, reason: collision with root package name */
    public final l f270556k;

    /* renamed from: l, reason: collision with root package name */
    public final q3 f270557l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f270558m;

    public c(l onStartRecord) {
        o.g(onStartRecord, "onStartRecord");
        this.f270556k = onStartRecord;
        h();
        f.f310832h.h(this, "record");
        this.f270557l = new q3(new b(this));
    }

    public final void B() {
        this.f270557l.removeCallbacksAndMessages(null);
        if (this.f270558m) {
            p("record");
            this.f270558m = false;
        }
        f.f310832h.m("record");
    }

    @Override // mf1.h
    public void n(int i16) {
        Object next;
        super.n(i16);
        if (i16 == 2 || i16 == 3) {
            this.f270557l.removeCallbacksAndMessages(null);
            Iterator it = this.f304743b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (o.b((String) next, "record")) {
                        break;
                    }
                }
            }
            if (next != null) {
                m2.j("MicroMsg.SceneVoiceRecorderAudioManager", "checkIfSomeRequestAvailable available", null);
                this.f270556k.invoke(Boolean.TRUE);
            }
        }
    }
}

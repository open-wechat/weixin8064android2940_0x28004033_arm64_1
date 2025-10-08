package q24;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.x8;
import dw0.m0;

/* loaded from: classes7.dex */
public class s implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f332716d;

    public s(w wVar) {
        this.f332716d = wVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        w wVar = this.f332716d;
        wVar.f332728g.p("record");
        wVar.f332722a = new m0();
        ot4.d.b(new v(wVar), "VoiceRemindRecorder_record");
        wVar.f332727f = 1;
        wVar.f332729h.c(3000L, 3000L);
        boolean z16 = x8.f182599a;
        SystemClock.elapsedRealtime();
        return null;
    }
}

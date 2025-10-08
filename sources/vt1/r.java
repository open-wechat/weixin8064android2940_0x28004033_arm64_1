package vt1;

import android.util.Range;
import com.tencent.mm.sdk.platformtools.m2;
import ut1.e0;
import ut1.f0;
import y64.v;

/* loaded from: classes10.dex */
public final class r implements e0 {

    /* renamed from: a */
    public final /* synthetic */ s f386048a;

    public r(s sVar) {
        this.f386048a = sVar;
    }

    public void a(int i16, int i17) {
        m2.j("MicroMsg.VideoRenderViewController", "onSlidingStarted, startTime: " + i16 + ", endTime: " + i17, null);
        y64.b player = this.f386048a.f386052j.getPlayer();
        if (player != null) {
            y64.b.h(player, false, false, 3, null);
        }
    }

    public void b(int i16, int i17) {
        m2.j("MicroMsg.VideoRenderViewController", "onSlidingStopped, startTime: " + i16 + ", endTime: " + i17, null);
        Range range = new Range(Integer.valueOf(i16), Integer.valueOf(i17));
        s sVar = this.f386048a;
        sVar.getClass();
        sVar.f386021e = range;
        y64.b player = sVar.f386052j.getPlayer();
        if (player != null) {
            ((v) player).H(i16, i17);
        }
        y64.b player2 = sVar.f386052j.getPlayer();
        if (player2 != null) {
            ((v) player2).O();
        }
    }

    public void c(int i16, int i17, f0 dragSide) {
        y64.b player;
        kotlin.jvm.internal.o.g(dragSide, "dragSide");
        f0 f0Var = f0.f375586f;
        s sVar = this.f386048a;
        if (dragSide == f0Var) {
            y64.b player2 = sVar.f386052j.getPlayer();
            if (player2 != null) {
                y64.b.g(player2, i17, true, null, 4, null);
                return;
            }
            return;
        }
        if (dragSide != f0.f375585e || (player = sVar.f386052j.getPlayer()) == null) {
            return;
        }
        y64.b.g(player, i16, true, null, 4, null);
    }
}

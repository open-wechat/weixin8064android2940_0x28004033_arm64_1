package hd4;

import android.os.HandlerThread;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import kotlin.jvm.internal.q;
import oh5.f0;
import um0.h;
import um0.i;

/* loaded from: classes11.dex */
public final class a extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f260702d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c cVar) {
        super(0);
        this.f260702d = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        c cVar = this.f260702d;
        h hVar = cVar.f260707d;
        if (hVar != null) {
            i.f374260a.s(hVar);
        }
        HandlerThread handlerThread = cVar.f260706c;
        handlerThread.quitSafely();
        q3 q3Var = cVar.f260705b;
        if (q3Var != null) {
            q3Var.quitSafely();
        }
        m2.j("MicroMsg.VoipThread", "release: " + handlerThread.getName(), null);
        return f0.f319900a;
    }
}

package fh4;

import com.tencent.mm.sdk.platformtools.m2;
import nt0.n8;

/* loaded from: classes10.dex */
public class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f229387d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t f229388e;

    public r(t tVar, String str) {
        this.f229388e = tVar;
        this.f229387d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = t.f229393o;
        t tVar = this.f229388e;
        tVar.f229394d = new eh4.c(str, 0, this.f229387d, tVar.f229399i);
        n8.e().a(349, tVar);
        m2.j("MicroMsg.Wear.VoiceToTextServer", "Create NetSceneVoiceInput", null);
    }
}

package vk;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.b6;
import com.tencent.mm.sdk.platformtools.h6;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u5;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.z5;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h f383656d;

    public g(h hVar) {
        this.f383656d = hVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        h hVar = this.f383656d;
        ik.a aVar = hVar.f383657d.f383658a.f383672m;
        aVar.a(aVar.f270553p);
        i iVar = hVar.f383657d;
        j jVar = iVar.f383658a;
        jVar.getClass();
        if (z5.a(jVar.f383661b)) {
            m2.j("MicroMsg.SceneVoicePlayer", "play sound end onCompletion", null);
            if (!iVar.f383658a.b()) {
                Boolean boolValueOf = Boolean.valueOf(iVar.f383658a.f383668i);
                iVar.f383658a.getClass();
                m2.j("MicroMsg.SceneVoicePlayer", "onCompletion() abandon focus, needFocusOnPlay: %s, hasAudioFocus: %s", boolValueOf, Boolean.FALSE);
                m2.j("MicroMsg.SceneVoicePlayer", "onCompletion() continuousPlay:%s", Boolean.valueOf(iVar.f383658a.f383662c));
                j jVar2 = iVar.f383658a;
                jVar2.f383672m.D(jVar2.f383662c);
                iVar.f383658a.f383662c = false;
                m2.j("MicroMsg.SceneVoicePlayer", "onCompletion() resetSpeaker", null);
            }
        } else if (iVar.f383658a.f383660a == null || !js4.d.g()) {
            j jVar3 = iVar.f383658a;
            Context context = jVar3.f383661b;
            boolean z16 = jVar3.f383672m.f270553p;
            u5 u5Var = new u5(new e(this));
            h6 h6Var = h6.f182120a;
            o.g(context, "context");
            h6.e(context, R.string.hje, z16 ? b6.f181990e : b6.f181991f, -1, false, u5Var);
        }
        x3.h(new f(this));
    }
}

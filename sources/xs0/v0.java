package xs0;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.mj_template.album_template.widget.MusicV2State;
import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;

/* loaded from: classes6.dex */
public final class v0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ b2 f427484d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(b2 b2Var) {
        super(0);
        this.f427484d = b2Var;
    }

    @Override // di5.a
    public Object invoke() {
        b2 b2Var = this.f427484d;
        ComponentCallbacks2 context = b2Var.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        androidx.lifecycle.y yVar = (androidx.lifecycle.y) context;
        r0 r0Var = new r0(b2Var);
        Activity context2 = b2Var.getContext();
        kotlin.jvm.internal.o.g(context2, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        MusicV2State musicV2State = new MusicV2State(yVar, r0Var, ((MaasSdkUIC) ((os0.l) zVar.a((AppCompatActivity) context2).c(os0.l.class))).f65683m.f322077c);
        musicV2State.f65657g = new u0(b2Var, musicV2State);
        return musicV2State;
    }
}

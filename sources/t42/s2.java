package t42;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.events.FeedUpdateEvent;
import dl.ka;

/* loaded from: classes2.dex */
public final class s2 {
    public s2(kotlin.jvm.internal.i iVar) {
    }

    public final void a(c75.s0 holder, FeedUpdateEvent event) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(event, "event");
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        androidx.lifecycle.c1 c1VarA = zVar.a((AppCompatActivity) context).a(j7.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        j7 j7Var = (j7) c1VarA;
        ka kaVar = event.f51600g;
        int i16 = kaVar.f213390b;
        if (i16 == 8 && kaVar.f213396h == 2) {
            j7Var.G3(holder, p2.f361154d);
            com.tencent.mm.sdk.platformtools.m2.j("FeedJumperAccountAroundObserver", "updateLivingStatus gone", null);
        } else if (i16 == 38) {
            j7Var.G3(holder, new r2(holder));
            com.tencent.mm.sdk.platformtools.m2.j("FeedJumperAccountAroundObserver", "onFollowBtnShow", null);
        }
    }
}

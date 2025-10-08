package oi1;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.os.Bundle;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import h65.j;
import java.util.Iterator;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class a implements Application.ActivityLifecycleCallbacks {
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        String stringExtra;
        o.g(activity, "activity");
        long jCurrentTimeMillis = System.currentTimeMillis();
        m2.j("MicroMsg.PageLifecycleAdapter", "onActivityCreated, " + activity.getClass().getSimpleName() + ' ' + jCurrentTimeMillis, null);
        Intent intent = activity.getIntent();
        if (intent == null || (stringExtra = intent.getStringExtra("key_extra_info")) == null) {
            stringExtra = "";
        }
        Iterator it = b.f319946a.iterator();
        while (it.hasNext()) {
            ni1.b bVar = (ni1.b) it.next();
            Intent intent2 = new Intent();
            intent2.putExtra("finder_extraInfo_key", stringExtra);
            g gVar = (g) bVar;
            gVar.getClass();
            q3 q3VarN = gVar.n();
            Message messageObtainMessage = gVar.n().obtainMessage();
            messageObtainMessage.what = 10001;
            messageObtainMessage.obj = j.c(g.f319950a.i(activity, jCurrentTimeMillis), intent2);
            q3VarN.sendMessage(messageObtainMessage);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        o.g(activity, "activity");
        long jCurrentTimeMillis = System.currentTimeMillis();
        m2.j("MicroMsg.PageLifecycleAdapter", "onActivityDestroyed, " + activity.getClass().getSimpleName() + ' ' + jCurrentTimeMillis, null);
        Iterator it = b.f319946a.iterator();
        while (it.hasNext()) {
            g gVar = (g) ((ni1.b) it.next());
            gVar.getClass();
            q3 q3VarN = gVar.n();
            Message messageObtainMessage = gVar.n().obtainMessage();
            messageObtainMessage.what = 10009;
            messageObtainMessage.obj = j.c(g.f319950a.i(activity, jCurrentTimeMillis), null);
            q3VarN.sendMessage(messageObtainMessage);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        o.g(activity, "activity");
        long jCurrentTimeMillis = System.currentTimeMillis();
        m2.j("MicroMsg.PageLifecycleAdapter", "onActivityPaused, " + activity.getClass().getSimpleName() + ' ' + jCurrentTimeMillis, null);
        Iterator it = b.f319946a.iterator();
        while (it.hasNext()) {
            g gVar = (g) ((ni1.b) it.next());
            gVar.getClass();
            q3 q3VarN = gVar.n();
            Message messageObtainMessage = gVar.n().obtainMessage();
            messageObtainMessage.what = 10005;
            messageObtainMessage.obj = j.c(g.f319950a.i(activity, jCurrentTimeMillis), null);
            q3VarN.sendMessage(messageObtainMessage);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        String stringExtra;
        o.g(activity, "activity");
        long jCurrentTimeMillis = System.currentTimeMillis();
        m2.j("MicroMsg.PageLifecycleAdapter", "onActivityResumed, " + activity.getClass().getSimpleName() + "  " + jCurrentTimeMillis, null);
        Iterator it = b.f319946a.iterator();
        while (it.hasNext()) {
            ni1.b bVar = (ni1.b) it.next();
            Intent intent = new Intent();
            Intent intent2 = activity.getIntent();
            if (intent2 == null || (stringExtra = intent2.getStringExtra("key_extra_info")) == null) {
                stringExtra = "";
            }
            intent.putExtra("finder_extraInfo_key", stringExtra);
            g gVar = (g) bVar;
            gVar.getClass();
            q3 q3VarN = gVar.n();
            Message messageObtainMessage = gVar.n().obtainMessage();
            messageObtainMessage.what = CodecError.CONFIG_SURFACE_NOT_VALID;
            messageObtainMessage.obj = j.c(g.f319950a.i(activity, jCurrentTimeMillis), intent);
            q3VarN.sendMessage(messageObtainMessage);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        o.g(activity, "activity");
        o.g(outState, "outState");
        long jCurrentTimeMillis = System.currentTimeMillis();
        m2.j("MicroMsg.PageLifecycleAdapter", "onActivitySaveInstanceState, " + activity.getClass().getSimpleName() + ' ' + jCurrentTimeMillis, null);
        Iterator it = b.f319946a.iterator();
        while (it.hasNext()) {
            g gVar = (g) ((ni1.b) it.next());
            gVar.getClass();
            q3 q3VarN = gVar.n();
            Message messageObtainMessage = gVar.n().obtainMessage();
            messageObtainMessage.what = 10008;
            messageObtainMessage.obj = j.c(g.f319950a.i(activity, jCurrentTimeMillis), null);
            q3VarN.sendMessage(messageObtainMessage);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        o.g(activity, "activity");
        long jCurrentTimeMillis = System.currentTimeMillis();
        m2.j("MicroMsg.PageLifecycleAdapter", "onActivityStarted, " + activity.getClass().getSimpleName() + "  " + jCurrentTimeMillis, null);
        Iterator it = b.f319946a.iterator();
        while (it.hasNext()) {
            g gVar = (g) ((ni1.b) it.next());
            gVar.getClass();
            q3 q3VarN = gVar.n();
            Message messageObtainMessage = gVar.n().obtainMessage();
            messageObtainMessage.what = CodecError.CONFIG_SURFACE_NULL;
            messageObtainMessage.obj = j.c(g.f319950a.i(activity, jCurrentTimeMillis), null);
            q3VarN.sendMessage(messageObtainMessage);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        o.g(activity, "activity");
        long jCurrentTimeMillis = System.currentTimeMillis();
        m2.j("MicroMsg.PageLifecycleAdapter", "onActivityStopped, " + activity.getClass().getSimpleName() + ' ' + jCurrentTimeMillis, null);
        Iterator it = b.f319946a.iterator();
        while (it.hasNext()) {
            g gVar = (g) ((ni1.b) it.next());
            gVar.getClass();
            q3 q3VarN = gVar.n();
            Message messageObtainMessage = gVar.n().obtainMessage();
            messageObtainMessage.what = 10006;
            messageObtainMessage.obj = j.c(g.f319950a.i(activity, jCurrentTimeMillis), null);
            q3VarN.sendMessage(messageObtainMessage);
        }
    }
}

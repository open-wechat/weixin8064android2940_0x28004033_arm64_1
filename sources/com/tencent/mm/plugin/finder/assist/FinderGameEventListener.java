package com.tencent.mm.plugin.finder.assist;

import android.app.Activity;
import com.tencent.mm.autogen.events.FinderGamePostEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import dl.jb;
import java.lang.ref.WeakReference;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/plugin/finder/assist/FinderGameEventListener;", "Lcom/tencent/mm/sdk/event/IListener;", "Lcom/tencent/mm/autogen/events/FinderGamePostEvent;", "Ljava/lang/ref/WeakReference;", "Landroid/app/Activity;", EnvConsts.ACTIVITY_MANAGER_SRVNAME, "<init>", "(Ljava/lang/ref/WeakReference;)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderGameEventListener extends IListener<FinderGamePostEvent> {

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f96492d;

    /* renamed from: e, reason: collision with root package name */
    public final String f96493e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderGameEventListener(WeakReference<Activity> activity) {
        super(com.tencent.mm.app.b0.f50648d);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f96492d = activity;
        this.f96493e = "Finder.FinderGameEventListener";
        this.__eventId = -774268078;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        FinderGamePostEvent event = (FinderGamePostEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        jb jbVar = event.f51625g;
        if (!jbVar.f213266a) {
            return false;
        }
        StringBuilder sb6 = new StringBuilder();
        WeakReference weakReference = this.f96492d;
        Activity activity = (Activity) weakReference.get();
        sb6.append(activity != null ? activity.getClass().getName() : null);
        sb6.append(" finish");
        String string = sb6.toString();
        String str = this.f96493e;
        com.tencent.mm.sdk.platformtools.m2.j(str, string, null);
        if (jbVar.f213267b) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "keepGlobalData", null);
            tb2.e eVar = tb2.e.f363001m;
            zd2.v0 v0Var = eVar != null ? (zd2.v0) eVar.a(zd2.v0.class) : null;
            if (v0Var != null) {
                v0Var.T4 = true;
            }
        }
        Activity activity2 = (Activity) weakReference.get();
        if (activity2 != null) {
            activity2.finish();
        }
        dead();
        return false;
    }
}

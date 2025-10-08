package defpackage;

import android.os.Bundle;
import android.util.ArraySet;
import androidx.lifecycle.x;
import com.tencent.mm.app.z;
import com.tencent.mm.autogen.events.ChangeTranslateLanguageEvent;
import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import dl.a2;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"LChangeTranslateLanguageEventListenerProxy;", "Landroidx/lifecycle/x;", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class ChangeTranslateLanguageEventListenerProxy implements x {

    /* renamed from: d */
    public static final ChangeTranslateLanguageEventListenerProxy f7d = new ChangeTranslateLanguageEventListenerProxy();

    /* renamed from: e */
    public static final ArrayList f8e = new ArrayList();

    /* renamed from: f */
    public static final ArraySet f9f = new ArraySet();

    /* renamed from: g */
    public static final IListener f10g;

    @Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"}, d2 = {"ChangeTranslateLanguageEventListenerProxy$1", "Lcom/tencent/mm/sdk/event/IListener;", "Lcom/tencent/mm/autogen/events/ChangeTranslateLanguageEvent;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
    /* renamed from: ChangeTranslateLanguageEventListenerProxy$1 */
    public static final class AnonymousClass1 extends IListener<ChangeTranslateLanguageEvent> {
        public AnonymousClass1(k kVar) {
            super(kVar);
            this.__eventId = -348375692;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            ChangeTranslateLanguageEvent event = (ChangeTranslateLanguageEvent) iEvent;
            o.g(event, "event");
            StringBuilder sb6 = new StringBuilder("changeTranslateLanguageEvent callProcessName:");
            ArraySet arraySet = ChangeTranslateLanguageEventListenerProxy.f9f;
            sb6.append(arraySet);
            m2.j("Luggage.ListenerProxy", sb6.toString(), null);
            Iterator it = arraySet.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                Bundle bundle = new Bundle();
                a2 a2Var = event.f51382g;
                bundle.putString("newLanguageCode", a2Var.f212273b);
                bundle.putString("sessionId", a2Var.f212272a);
                d0.d(str, bundle, b.f10497d.getClass(), c.f18843d);
            }
            return false;
        }
    }

    static {
        if (a3.q()) {
            f10g = new IListener<ChangeTranslateLanguageEvent>(k.f285248d) { // from class: ChangeTranslateLanguageEventListenerProxy.1
                public AnonymousClass1(k kVar) {
                    super(kVar);
                    this.__eventId = -348375692;
                }

                @Override // com.tencent.mm.sdk.event.IListener
                public boolean callback(IEvent iEvent) {
                    ChangeTranslateLanguageEvent event = (ChangeTranslateLanguageEvent) iEvent;
                    o.g(event, "event");
                    StringBuilder sb6 = new StringBuilder("changeTranslateLanguageEvent callProcessName:");
                    ArraySet arraySet = ChangeTranslateLanguageEventListenerProxy.f9f;
                    sb6.append(arraySet);
                    m2.j("Luggage.ListenerProxy", sb6.toString(), null);
                    Iterator it = arraySet.iterator();
                    while (it.hasNext()) {
                        String str = (String) it.next();
                        Bundle bundle = new Bundle();
                        a2 a2Var = event.f51382g;
                        bundle.putString("newLanguageCode", a2Var.f212273b);
                        bundle.putString("sessionId", a2Var.f212272a);
                        d0.d(str, bundle, b.f10497d.getClass(), c.f18843d);
                    }
                    return false;
                }
            };
        }
    }

    private ChangeTranslateLanguageEventListenerProxy() {
    }

    public final synchronized void a(q listener) {
        o.g(listener, "listener");
        m2.j("Luggage.ListenerProxy", "addOnTranslateLanguageChangeListener listener" + listener, null);
        ArrayList arrayList = f8e;
        arrayList.add(listener);
        if (arrayList.size() == 1) {
            String str = a3.f181961b;
            Bundle bundle = new Bundle();
            bundle.putString("processName", z.f51272c);
            d0.d(str, bundle, d.f207306d.getClass(), e.f217638d);
        }
    }

    public final synchronized void b(q listener) {
        o.g(listener, "listener");
        m2.j("Luggage.ListenerProxy", "removeOnTranslateLanguageChangeListener listener" + listener, null);
        ArrayList arrayList = f8e;
        arrayList.remove(listener);
        if (arrayList.size() <= 0) {
            String str = a3.f181961b;
            Bundle bundle = new Bundle();
            bundle.putString("processName", z.f51272c);
            d0.d(str, bundle, f.f224742d.getClass(), g.f234452d);
        }
    }
}

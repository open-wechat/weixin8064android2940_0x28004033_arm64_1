package defpackage;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.i;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import kc1.h;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\t\u001a\u00020\u00062\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u00002*\u0010\u0005\u001a&\u0012\f\u0012\n \u0001*\u0004\u0018\u00010\u00040\u0004 \u0001*\u0012\u0012\f\u0012\n \u0001*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n\u00a2\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Landroid/os/Bundle;", "kotlin.jvm.PlatformType", "data", "Lcom/tencent/mm/ipcinvoker/r;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "call", "Loh5/f0;", "invoke", "(Landroid/os/Bundle;Lcom/tencent/mm/ipcinvoker/r;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes6.dex */
final class b<InputType, ResultType> implements i {

    /* renamed from: d, reason: collision with root package name */
    public static final b f10497d = new b();

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, r rVar) {
        Bundle bundle = (Bundle) obj;
        ChangeTranslateLanguageEventListenerProxy changeTranslateLanguageEventListenerProxy = ChangeTranslateLanguageEventListenerProxy.f7d;
        o.d(bundle);
        synchronized (changeTranslateLanguageEventListenerProxy) {
            m2.j("Luggage.ListenerProxy", "notifyOnTranslateLanguageChangeListener", null);
            Iterator it = ChangeTranslateLanguageEventListenerProxy.f8e.iterator();
            while (it.hasNext()) {
                ((h) ((q) it.next())).a(bundle);
            }
        }
        rVar.a(IPCVoid.f64407d);
    }
}

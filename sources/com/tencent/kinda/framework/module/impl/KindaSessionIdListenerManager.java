package com.tencent.kinda.framework.module.impl;

import com.tencent.kinda.gen.KindaGlobalReporter;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import mq4.m;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/kinda/framework/module/impl/KindaSessionIdListenerManager;", "", "()V", "Companion", "kinda-framework-lib_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class KindaSessionIdListenerManager {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Map<String, KindaSessionIdListenerImpl> listenerMap = new LinkedHashMap();

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\b\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002R \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u000b\u0010\f\u00a8\u0006\u000f"}, d2 = {"Lcom/tencent/kinda/framework/module/impl/KindaSessionIdListenerManager$Companion;", "", "", "uuid", "Lmq4/m;", "callback", "Loh5/f0;", "startListen", "stopListen", "", "Lcom/tencent/kinda/framework/module/impl/KindaSessionIdListenerImpl;", "listenerMap", "Ljava/util/Map;", "<init>", "()V", "kinda-framework-lib_release"}, k = 1, mv = {1, 9, 0})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final void startListen(String str, m mVar) {
            if (str == null || mVar == null) {
                m2.j("KindaSessionIdListenerImpl", "startListen uuid or callback is null", null);
                return;
            }
            m2.j("KindaSessionIdListenerImpl", "startListen uuid: ".concat(str), null);
            stopListen(str);
            KindaGlobalReporter kindaGlobalReporterCreateReporter = KindaGlobalReporter.createReporter();
            if (kindaGlobalReporterCreateReporter == null) {
                m2.e("KindaSessionIdListenerImpl", "reporter is null", null);
                return;
            }
            KindaSessionIdListenerImpl kindaSessionIdListenerImpl = new KindaSessionIdListenerImpl();
            kindaSessionIdListenerImpl.setCallback(mVar);
            KindaSessionIdListenerManager.listenerMap.put(str, kindaSessionIdListenerImpl);
            kindaGlobalReporterCreateReporter.listenSessionId(kindaSessionIdListenerImpl);
            m2.j("KindaSessionIdListenerImpl", "Started listening for uuid: ".concat(str), null);
        }

        public final void stopListen(String str) {
            if (str == null) {
                m2.j("KindaSessionIdListenerImpl", "stopListen uuid is null", null);
                return;
            }
            m2.j("KindaSessionIdListenerImpl", "stopListen uuid: ".concat(str), null);
            KindaGlobalReporter kindaGlobalReporterCreateReporter = KindaGlobalReporter.createReporter();
            if (kindaGlobalReporterCreateReporter == null) {
                m2.e("KindaSessionIdListenerImpl", "reporter is null", null);
                return;
            }
            KindaSessionIdListenerImpl kindaSessionIdListenerImpl = (KindaSessionIdListenerImpl) KindaSessionIdListenerManager.listenerMap.remove(str);
            if (kindaSessionIdListenerImpl == null) {
                m2.j("KindaSessionIdListenerImpl", "No listener found for uuid: ".concat(str), null);
            } else {
                kindaGlobalReporterCreateReporter.unlistenSessionId(kindaSessionIdListenerImpl);
                m2.j("KindaSessionIdListenerImpl", "Stopped listening for uuid: ".concat(str), null);
            }
        }
    }
}

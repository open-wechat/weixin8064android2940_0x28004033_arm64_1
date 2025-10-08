package rq2;

import com.tencent.mm.autogen.events.FlutterIsInitializedEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import io.flutter.Log;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import rq2.x;

/* loaded from: classes12.dex */
public final class x {

    /* renamed from: a */
    public static final x f348616a = new x();

    /* renamed from: b */
    public static q2 f348617b;

    /* renamed from: c */
    public static final x0 f348618c;

    static {
        new HashMap();
        new HashMap();
        f348618c = y0.i(y0.a(p1.f293216c), r3.a(null, 1, null));
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        IListener<FlutterIsInitializedEvent> iListener = new IListener<FlutterIsInitializedEvent>(b0Var) { // from class: com.tencent.mm.plugin.flutter.base.CachedFlutterEngines$checkWarmupListener$1
            {
                this.__eventId = -1350645124;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FlutterIsInitializedEvent event = (FlutterIsInitializedEvent) iEvent;
                o.g(event, "event");
                q2 q2Var = x.f348617b;
                if (q2Var != null) {
                    ((b3) q2Var).Q();
                }
                event.f51688g.getClass();
                return false;
            }
        };
        Log.setLogLevel(Log.VERBOSE);
        Log.setLogDelegate(new h0());
        iListener.alive();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(33:92|94|(2:96|(1:98)(1:99))(0)|100|(1:(1:103)(2:104|105))(30:106|(3:108|(1:110)(1:111)|(2:113|(2:115|(1:117)(1:118))))|120|121|(1:123)(3:124|(3:126|(1:128)|129)|130)|131|(1:133)(3:134|(1:136)|137)|138|(1:140)(3:141|(1:143)|144)|145|(1:148)|149|(1:151)(1:152)|153|(1:155)(1:156)|157|(1:159)|160|178|161|162|180|163|166|(1:167)|169|(1:171)|(1:173)(1:174)|175|176)|119|121|(0)(0)|131|(0)(0)|138|(0)(0)|145|(0)|149|(0)(0)|153|(0)(0)|157|(0)|160|178|161|162|180|163|166|(1:167)|169|(0)|(0)(0)|175|176) */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x027b, code lost:
    
        r7 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:123:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(java.lang.String r27, java.lang.String r28, java.lang.String r29, boolean r30, di5.p r31, kotlin.coroutines.Continuation r32) {
        /*
            Method dump skipped, instructions count: 843
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rq2.x.a(java.lang.String, java.lang.String, java.lang.String, boolean, di5.p, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final synchronized q2 b() {
        q2 q2Var;
        m2.j("MicroMsg.CachedFlutterEngines", "warmUpEngine, warmUpJob:" + f348617b, null);
        if (f348617b == null) {
            f348617b = kotlinx.coroutines.l.d(f348618c, null, null, new w(null), 3, null);
        }
        q2Var = f348617b;
        kotlin.jvm.internal.o.d(q2Var);
        return q2Var;
    }
}

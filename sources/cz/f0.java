package cz;

import android.content.Context;
import com.tencent.mm.autogen.events.BypCommonBizEcsWeShopNotifyEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wcdb.core.Database;
import cz.x;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.o;
import ox.k2;
import rd5.t0;

@cv4.b
/* loaded from: classes8.dex */
public final class f0 extends bv4.w implements k2 {

    /* renamed from: d, reason: collision with root package name */
    public e f206928d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f206929e;

    /* renamed from: f, reason: collision with root package name */
    public s f206930f;

    /* renamed from: g, reason: collision with root package name */
    public i f206931g;

    /* renamed from: h, reason: collision with root package name */
    public IListener f206932h;

    /* renamed from: i, reason: collision with root package name */
    public h0 f206933i;

    /* renamed from: m, reason: collision with root package name */
    public final AtomicInteger f206934m = new AtomicInteger(0);

    /* JADX WARN: Removed duplicated region for block: B:19:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void aa(cz.f0 r11, int r12) {
        /*
            Method dump skipped, instructions count: 241
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cz.f0.aa(cz.f0, int):void");
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountInitialized(context);
        m2.j("EcsWeShopMgr", "onAccountInitialized", null);
        e eVar = new e();
        Database database = eVar.f206922a;
        database.setTag(4704L);
        boolean zCanOpen = database.canOpen();
        m2.j("EcsWeShopDB", "db path: " + database.getPath() + ", canOpenDB: " + zCanOpen, null);
        boolean z16 = false;
        if (zCanOpen) {
            try {
                eVar.f206923b = new f(database);
                try {
                    eVar.f206924c = new t(database);
                    z16 = true;
                } catch (Exception e16) {
                    m2.n("EcsWeShopDB", e16, "create itemStorage failed, db isOpened: " + database.isOpened() + ", error: " + e16.getMessage(), new Object[0]);
                }
            } catch (Exception e17) {
                m2.n("EcsWeShopDB", e17, "create extItemStorage failed, db isOpened: " + database.isOpened() + ", error: " + e17.getMessage(), new Object[0]);
            }
        }
        m2.j("EcsWeShopMgr", "isDBOpen: " + z16, null);
        if (z16) {
            this.f206928d = eVar;
            i iVar = new i(new u(this));
            this.f206931g = iVar;
            iVar.f206948d.alive();
            m2.j("EcsWeShopFetchDataTrigger", "start", null);
            s sVar = new s(eVar);
            this.f206930f = sVar;
            sVar.f206974b = new w(this);
            final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
            IListener<BypCommonBizEcsWeShopNotifyEvent> iListener = new IListener<BypCommonBizEcsWeShopNotifyEvent>(b0Var) { // from class: com.tencent.mm.feature.ecs.weshop.EcsWeShopMgr$doInit$3
                {
                    this.__eventId = 2087722295;
                }

                @Override // com.tencent.mm.sdk.event.IListener
                public boolean callback(IEvent iEvent) {
                    BypCommonBizEcsWeShopNotifyEvent event = (BypCommonBizEcsWeShopNotifyEvent) iEvent;
                    o.g(event, "event");
                    m2.j("EcsWeShopMgr", "on BypCommonBizEcsWeShopNotifyEvent", null);
                    ((t0) t0.f344539d).B(new x(this.f62204d));
                    return true;
                }
            };
            this.f206932h = iListener;
            iListener.alive();
            this.f206933i = new h0(20);
            ((t0) t0.f344539d).B(new y(this));
        }
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountReleased(context);
        m2.j("EcsWeShopMgr", "onAccountReleased", null);
        e eVar = this.f206928d;
        if (eVar != null) {
            Database database = eVar.f206922a;
            if (database.isOpened()) {
                try {
                    database.close();
                } catch (Exception e16) {
                    m2.n("EcsWeShopDB", e16, "close db failed, error: " + e16.getMessage(), new Object[0]);
                }
            }
        }
        this.f206928d = null;
        i iVar = this.f206931g;
        if (iVar != null) {
            iVar.f206948d.dead();
            m2.j("EcsWeShopFetchDataTrigger", "stop", null);
        }
        this.f206931g = null;
        s sVar = this.f206930f;
        if (sVar != null) {
            sVar.f206974b = null;
        }
        this.f206930f = null;
        IListener iListener = this.f206932h;
        if (iListener != null) {
            iListener.dead();
        }
        this.f206932h = null;
        this.f206933i = null;
    }
}

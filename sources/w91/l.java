package w91;

import bv4.n0;
import com.tencent.mm.plugin.appbrand.v6;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.util.Collection;
import java.util.HashMap;
import org.json.JSONObject;
import ph5.c1;
import s65.a1;
import tk0.a0;

/* loaded from: classes8.dex */
public final class l implements ok0.s {

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f389888d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public final i f389889e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p f389890f;

    public l(p pVar) {
        this.f389890f = pVar;
        this.f389889e = new i(pVar, this);
    }

    @Override // ok0.s
    public void A5() {
        StringBuilder sb6 = new StringBuilder("appId[");
        p pVar = this.f389890f;
        sb6.append(pVar.f389899a);
        sb6.append("], notifyDestroyBiz, hasDestroy[");
        sb6.append(pVar.f389904f);
        sb6.append(']');
        m2.j("MagicAdMiniProgramInstaller", sb6.toString(), null);
        HashMap map = this.f389888d;
        Collection<q> collectionValues = map.values();
        kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
        for (q qVar : collectionValues) {
            if (qVar.f389909d) {
                tk0.r rVar = (tk0.r) n0.c(tk0.r.class);
                String str = qVar.f389906a;
                String strA = qVar.f389907b.a();
                String str2 = qVar.f389908c;
                ((a0) rVar).da(str, strA, str2, tk0.a.f365085g, true, str2, c1.j(new oh5.l("appId", pVar.f389899a), new oh5.l(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "destroyBiz")));
            }
        }
        map.clear();
    }

    @Override // ok0.s
    public void C3(String event, HashMap map, di5.q callback) {
        kotlin.jvm.internal.o.g(event, "event");
        kotlin.jvm.internal.o.g(callback, "callback");
        if (kotlin.jvm.internal.o.b("postMessageToWeApp", event) && map != null && kotlin.jvm.internal.o.b(map.get("bizName"), "MagicAdMiniProgram")) {
            ((v6) this.f389890f.f389900b).b(map.get("eventName") != null ? String.valueOf(map.get("eventName")) : null, map.get(StateEvent.Name.MESSAGE) != null ? String.valueOf(map.get(StateEvent.Name.MESSAGE)) : null);
            callback.invoke(pk0.a.f327853d, "", null);
        }
    }

    @Override // ok0.s
    public j23.i G6(String containerTag) {
        kotlin.jvm.internal.o.g(containerTag, "containerTag");
        return this.f389889e;
    }

    @Override // ok0.s
    public void X1(String frameSetId) {
        kotlin.jvm.internal.o.g(frameSetId, "frameSetId");
        StringBuilder sb6 = new StringBuilder("appId[");
        p pVar = this.f389890f;
        sb6.append(pVar.f389899a);
        sb6.append("], notifyFrameSetRemove, frameSetId: ");
        sb6.append(frameSetId);
        m2.j("MagicAdMiniProgramInstaller", sb6.toString(), null);
        ((v6) pVar.f389900b).c();
    }

    @Override // ok0.s
    public void b6() {
        StringBuilder sb6 = new StringBuilder("appId[");
        p pVar = this.f389890f;
        sb6.append(pVar.f389899a);
        sb6.append("], notifyConnException, hasDestroy[");
        sb6.append(pVar.f389904f);
        sb6.append(']');
        m2.j("MagicAdMiniProgramInstaller", sb6.toString(), null);
        ((v6) pVar.f389900b).c();
    }

    @Override // ok0.s
    public void q0(JSONObject data, di5.l callback) {
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(callback, "callback");
        a1.f(new k(this.f389890f, data, this, callback));
    }

    @Override // ok0.s
    public void z4() {
        StringBuilder sb6 = new StringBuilder("appId[");
        p pVar = this.f389890f;
        sb6.append(pVar.f389899a);
        sb6.append("], notifyRecreateBiz, hasDestroy[");
        sb6.append(pVar.f389904f);
        sb6.append(']');
        m2.j("MagicAdMiniProgramInstaller", sb6.toString(), null);
        if (!pVar.f389904f) {
            ((v6) pVar.f389900b).b("mbAd_notifyRecreateBiz", "");
        }
        HashMap map = this.f389888d;
        Collection<q> collectionValues = map.values();
        kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
        for (q qVar : collectionValues) {
            if (qVar.f389909d) {
                tk0.r rVar = (tk0.r) n0.c(tk0.r.class);
                String str = qVar.f389906a;
                String strA = qVar.f389907b.a();
                String str2 = qVar.f389908c;
                ((a0) rVar).da(str, strA, str2, tk0.a.f365085g, true, str2, c1.j(new oh5.l("appId", pVar.f389899a), new oh5.l(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "recreateBiz")));
            }
        }
        map.clear();
        ((v6) pVar.f389900b).c();
    }
}

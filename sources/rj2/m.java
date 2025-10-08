package rj2;

import ah0.v;
import bv4.n0;
import com.tencent.mm.autogen.events.SnsPostInfoEvent;
import com.tencent.mm.autogen.mmdata.rpt.SnsPostSyncFinderPostStruct;
import com.tencent.mm.plugin.finder.publish.FinderPublishFeatureService$snsPostListener$2$1;
import dl.jw;
import fk2.f3;
import java.util.ArrayList;
import java.util.Iterator;
import oh5.f0;

/* loaded from: classes2.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f346587d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SnsPostInfoEvent f346588e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(p pVar, SnsPostInfoEvent snsPostInfoEvent) {
        super(0);
        this.f346587d = pVar;
        this.f346588e = snsPostInfoEvent;
    }

    @Override // di5.a
    public Object invoke() {
        jw jwVar = this.f346588e.f52169g;
        long j16 = jwVar.f213334b;
        long j17 = jwVar.f213333a;
        p pVar = this.f346587d;
        ArrayList arrayList = (ArrayList) ((oh5.n) pVar.f346592e).getValue();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((Number) ((oh5.l) next).f319907d).longValue() == j16) {
                arrayList2.add(next);
            }
        }
        Iterator it5 = arrayList2.iterator();
        while (it5.hasNext()) {
            SnsPostSyncFinderPostStruct snsPostSyncFinderPostStruct = (SnsPostSyncFinderPostStruct) ((oh5.l) it5.next()).f319908e;
            snsPostSyncFinderPostStruct.f57772e = snsPostSyncFinderPostStruct.b("snsfeedid", j17 != 0 ? v.t(j17) : "", true);
            snsPostSyncFinderPostStruct.k();
            ((f3) n0.c(f3.class)).Dg(snsPostSyncFinderPostStruct);
        }
        oh5.g gVar = pVar.f346592e;
        v.a0((ArrayList) ((oh5.n) gVar).getValue(), new f(j16));
        if (((ArrayList) ((oh5.n) gVar).getValue()).isEmpty()) {
            ((FinderPublishFeatureService$snsPostListener$2$1) ((oh5.n) pVar.f346593f).getValue()).dead();
        }
        return f0.f319900a;
    }
}

package bj2;

import bv4.n0;
import com.tencent.mm.autogen.events.FinderShareBackupListReadyEvent;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import dl2.s;
import dl2.t;
import fk2.f3;
import j42.i0;
import j42.w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import oh5.f0;
import ph5.d0;
import wq4.al2;
import wq4.p41;

/* loaded from: classes2.dex */
public final class e extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f16471d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f16472e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f16473f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ al2 f16474g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(m82.h hVar, Continuation continuation, g gVar, long j16, al2 al2Var) {
        super(2, continuation);
        this.f16471d = hVar;
        this.f16472e = gVar;
        this.f16473f = j16;
        this.f16474g = al2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f16471d, continuation, this.f16472e, this.f16473f, this.f16474g);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        e eVar = (e) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        eVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        p41 p41Var = (p41) ((m82.i) this.f16471d).f303345b;
        StringBuilder sb6 = new StringBuilder("requestBackupList success list:");
        LinkedList list = p41Var.getList(1);
        o.f(list, "getObject(...)");
        ArrayList arrayList = new ArrayList(d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(i0.l((FinderObject) it.next()));
        }
        sb6.append(arrayList);
        m2.j("FinderSharePageBackupUIC", sb6.toString(), null);
        LinkedList list2 = p41Var.getList(1);
        o.f(list2, "getObject(...)");
        ArrayList arrayList2 = new ArrayList();
        Iterator it5 = list2.iterator();
        while (true) {
            if (!it5.hasNext()) {
                break;
            }
            Object next = it5.next();
            if (((FinderObject) next).getId() != this.f16473f) {
                arrayList2.add(next);
            }
        }
        s sVar = t.f214868a;
        al2 al2Var = this.f16474g;
        List listJ = sVar.j(arrayList2, 1, al2Var);
        Iterator it6 = listJ.iterator();
        while (it6.hasNext()) {
            ((f3) n0.c(f3.class)).Kg(((FinderItem) it6.next()).getFeedObject(), al2Var);
        }
        LinkedList list3 = p41Var.getList(18);
        g gVar = this.f16472e;
        gVar.f16496e = list3;
        ArrayList arrayList3 = new ArrayList(d0.q(listJ, 10));
        Iterator it7 = listJ.iterator();
        while (it7.hasNext()) {
            BaseFinderFeed baseFinderFeedP = t.f214868a.p((FinderItem) it7.next());
            baseFinderFeedP.H1(true);
            baseFinderFeedP.M0(true);
            arrayList3.add(baseFinderFeedP);
        }
        LinkedList linkedList = new LinkedList(arrayList3);
        gVar.f16495d.clear();
        CopyOnWriteArrayList copyOnWriteArrayList = gVar.f16495d;
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : linkedList) {
            if (obj2 instanceof BaseFinderFeed) {
                arrayList4.add(obj2);
            }
        }
        copyOnWriteArrayList.addAll(arrayList4);
        StringBuilder sb7 = new StringBuilder("requestBackupList backupList:");
        CopyOnWriteArrayList copyOnWriteArrayList2 = gVar.f16495d;
        ArrayList arrayList5 = new ArrayList(d0.q(copyOnWriteArrayList2, 10));
        Iterator it8 = copyOnWriteArrayList2.iterator();
        while (it8.hasNext()) {
            arrayList5.add(w.h((BaseFinderFeed) it8.next(), false, 1, null));
        }
        sb7.append(arrayList5);
        m2.j("FinderSharePageBackupUIC", sb7.toString(), null);
        new FinderShareBackupListReadyEvent().e();
        return f0.f319900a;
    }
}

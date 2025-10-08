package os0;

import com.tencent.maas.model.MJMusicInfo;
import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import ls0.l7;

/* loaded from: classes6.dex */
public final class d2 extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f321839d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MaasSdkUIC f321840e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l7 f321841f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f321842g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(MaasSdkUIC maasSdkUIC, l7 l7Var, boolean z16, Continuation continuation) {
        super(3, continuation);
        this.f321840e = maasSdkUIC;
        this.f321841f = l7Var;
        this.f321842g = z16;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        boolean z16 = this.f321842g;
        d2 d2Var = new d2(this.f321840e, this.f321841f, z16, (Continuation) obj3);
        d2Var.f321839d = (Throwable) obj2;
        oh5.f0 f0Var = oh5.f0.f319900a;
        d2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        MJMusicInfo mJMusicInfo;
        Object next;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        if (((Throwable) this.f321839d) == null) {
            MaasSdkUIC maasSdkUIC = this.f321840e;
            maasSdkUIC.h4();
            MJMusicInfo currentMusicInfo = this.f321841f.f299793a.getCurrentMusicInfo();
            if (currentMusicInfo != null) {
                x xVar = maasSdkUIC.f65683m;
                xVar.getClass();
                StringBuilder sb6 = new StringBuilder("updateMusicInfo: on ");
                sb6.append(Thread.currentThread().getName());
                sb6.append(", replaceLastInsert ");
                boolean z16 = this.f321842g;
                sb6.append(z16);
                sb6.append(", Id=");
                sb6.append(currentMusicInfo.getMusicID());
                com.tencent.mm.sdk.platformtools.m2.j("MaasMultiTemplate.MaasSdkUIC", sb6.toString(), null);
                currentMusicInfo.getSongName();
                currentMusicInfo.getMusicID();
                androidx.lifecycle.g0 g0Var = xVar.f322077c;
                List list = (List) g0Var.getValue();
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext() && !kotlin.jvm.internal.o.b(((MJMusicInfo) it.next()).getMusicID(), currentMusicInfo.getMusicID())) {
                    }
                }
                List list2 = (List) g0Var.getValue();
                if (list2 != null) {
                    Iterator it5 = list2.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it5.next();
                        if (kotlin.jvm.internal.o.b(((MJMusicInfo) next).getMusicID(), currentMusicInfo.getMusicID())) {
                            break;
                        }
                    }
                    mJMusicInfo = (MJMusicInfo) next;
                } else {
                    mJMusicInfo = null;
                }
                if (mJMusicInfo == null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MaasMultiTemplate.MaasSdkUIC", "updateMusicInfo: insert other music", null);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(currentMusicInfo);
                    List list3 = (List) g0Var.getValue();
                    if (list3 != null) {
                        arrayList.addAll(list3);
                    }
                    if (z16) {
                        Iterator it6 = arrayList.iterator();
                        int i16 = 0;
                        while (true) {
                            if (!it6.hasNext()) {
                                i16 = -1;
                                break;
                            }
                            if (kotlin.jvm.internal.o.b(((MJMusicInfo) it6.next()).getMusicID(), xVar.f322081g)) {
                                break;
                            }
                            i16++;
                        }
                        if (i16 > 0) {
                            com.tencent.mm.sdk.platformtools.m2.j("MaasMultiTemplate.MaasSdkUIC", "updateMusicInfo: remove i=" + i16 + " lastInsertMusicId=" + xVar.f322081g, null);
                            arrayList.remove(i16);
                        }
                    }
                    String musicID = currentMusicInfo.getMusicID();
                    kotlin.jvm.internal.o.f(musicID, "getMusicID(...)");
                    xVar.f322081g = musicID;
                    androidx.lifecycle.j0 j0Var = xVar.f322075a;
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it7 = arrayList.iterator();
                    while (it7.hasNext()) {
                        Object next2 = it7.next();
                        if (hashSet.add(((MJMusicInfo) next2).getMusicID())) {
                            arrayList2.add(next2);
                        }
                    }
                    j0Var.postValue(arrayList2);
                }
                xVar.f322076b.postValue(currentMusicInfo);
            }
        }
        return oh5.f0.f319900a;
    }
}

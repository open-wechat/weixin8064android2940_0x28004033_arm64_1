package a02;

import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import oh5.f0;
import wq4.zg;

/* loaded from: classes3.dex */
public final class i extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public Object f87d;

    /* renamed from: e, reason: collision with root package name */
    public int f88e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f89f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f90g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ l f91h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(long j16, int i16, l lVar, Continuation continuation) {
        super(2, continuation);
        this.f89f = j16;
        this.f90g = i16;
        this.f91h = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f89f, this.f90g, this.f91h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String str;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f88e;
        f0 f0Var = f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            StringBuilder sb6 = new StringBuilder("fav_tags_prefix_");
            long j16 = this.f89f;
            sb6.append(j16);
            String string = sb6.toString();
            Set<String> stringSet = l.f95g.getStringSet(string, new HashSet());
            StringBuilder sb7 = new StringBuilder("[restartBindTagTask] localId = ");
            sb7.append(j16);
            sb7.append(", favId = ");
            int i17 = this.f90g;
            sb7.append(i17);
            sb7.append(", tags = ");
            sb7.append(stringSet);
            m2.j("MicroMsg.FavTagsManager", sb7.toString(), null);
            o.d(stringSet);
            if (stringSet.size() == 0) {
                return f0Var;
            }
            LinkedList linkedList = new LinkedList();
            for (String str2 : stringSet) {
                b bVar = b.f63a;
                o.d(str2);
                a aVarF = bVar.f(str2);
                int i18 = aVarF != null ? aVarF.field_id : 0;
                zg zgVar = new zg();
                zgVar.f415998e = i18;
                zgVar.f415999f = str2;
                zgVar.f415997d = i17;
                zgVar.f416000g = 1;
                linkedList.add(zgVar);
                m2.j("MicroMsg.FavTagsManager", "[restartBindTagTask] tag = " + str2 + ", fav id = " + i17 + ", tag id = " + i18, null);
            }
            this.f87d = string;
            this.f88e = 1;
            Object objI3 = this.f91h.I3(linkedList, this);
            if (objI3 == aVar) {
                return aVar;
            }
            str = string;
            obj = objI3;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) this.f87d;
            ResultKt.throwOnFailure(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            l.f95g.remove(str);
        }
        return f0Var;
    }
}

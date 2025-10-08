package y42;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.f71;
import wq4.sp0;
import wq4.tp0;
import wq4.w26;

/* loaded from: classes2.dex */
public final class g0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderItem f429536d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i0 f429537e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f429538f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(FinderItem finderItem, i0 i0Var, int i16, Continuation continuation) {
        super(2, continuation);
        this.f429536d = finderItem;
        this.f429537e = i0Var;
        this.f429538f = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g0(this.f429536d, this.f429537e, this.f429538f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        g0 g0Var = (g0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        g0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        i0 i0Var;
        Object next;
        HashSet hashSet;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        FinderItem finderItem = this.f429536d;
        tp0 attachmentList = finderItem.getFeedObject().getAttachmentList();
        if (attachmentList != null) {
            boolean z16 = false;
            LinkedList list = attachmentList.getList(0);
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    i0Var = this.f429537e;
                    if (!zHasNext) {
                        break;
                    }
                    Object next2 = it.next();
                    sp0 sp0Var = (sp0) next2;
                    kotlin.jvm.internal.o.d(sp0Var);
                    u uVar = i0.f429557v;
                    i0Var.getClass();
                    if (!(sp0Var.getInteger(0) == 1)) {
                        arrayList.add(next2);
                    }
                }
                ArrayList<FinderJumpInfo> arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
                Iterator it5 = arrayList.iterator();
                while (true) {
                    FinderJumpInfo finderJumpInfo = null;
                    if (!it5.hasNext()) {
                        break;
                    }
                    f71 f71Var = (f71) ((sp0) it5.next()).getCustom(3);
                    if (f71Var != null) {
                        finderJumpInfo = (FinderJumpInfo) f71Var.getCustom(0);
                    }
                    arrayList2.add(finderJumpInfo);
                }
                int i16 = this.f429538f;
                long expectId = finderItem.getExpectId();
                u uVar2 = i0.f429557v;
                androidx.lifecycle.j0 j0VarI3 = i0Var.I3(expectId, i16);
                Collection hashSet2 = (Set) j0VarI3.getValue();
                if (hashSet2 == null) {
                    hashSet2 = new HashSet();
                }
                HashSet<t> hashSet3 = new HashSet(hashSet2);
                for (t tVar : hashSet3) {
                    ph5.h0.A(tVar.f429708d, new e0(tVar));
                }
                for (FinderJumpInfo finderJumpInfo2 : arrayList2) {
                    if (finderJumpInfo2 != null) {
                        LinkedList<w26> style = finderJumpInfo2.getStyle();
                        kotlin.jvm.internal.o.f(style, "getStyle(...)");
                        for (w26 w26Var : style) {
                            Iterator it6 = hashSet3.iterator();
                            while (true) {
                                if (!it6.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it6.next();
                                if (((t) next).f429707c == w26Var.getInteger(1) ? true : z16) {
                                    break;
                                }
                            }
                            t tVar2 = (t) next;
                            if (tVar2 == null) {
                                hashSet = hashSet3;
                                tVar2 = new t(i16, finderItem.getExpectId(), w26Var.getInteger(1), new LinkedList(), false, null, 48, null);
                            } else {
                                hashSet = hashSet3;
                            }
                            ph5.h0.A(tVar2.f429708d, new f0(finderJumpInfo2));
                            tVar2.f429708d.add(finderJumpInfo2);
                            tVar2.f429711g.remove(new Integer(finderJumpInfo2.hashCode()));
                            hashSet.remove(tVar2);
                            hashSet.add(tVar2);
                            hashSet3 = hashSet;
                            z16 = false;
                        }
                    }
                    hashSet3 = hashSet3;
                    z16 = false;
                }
                j0VarI3.postValue(hashSet3);
            }
        }
        return oh5.f0.f319900a;
    }
}

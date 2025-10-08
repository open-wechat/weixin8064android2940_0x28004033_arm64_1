package com.tencent.mm.plugin.finder.presenter.contract;

import com.tencent.mm.autogen.mmdata.rpt.FinderMsgUIItemBrowseStruct;
import com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import com.tencent.wcdb.core.Database;
import di5.p;
import gl.dd;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.x0;
import oh5.f0;
import ph5.n0;
import rg0.j1;
import sf2.g;
import uh5.a;
import vh5.f;
import vh5.l;
import wq4.c31;
import zo.y;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\n\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\n\u00a2\u0006\u0004\b\b\u0010\t"}, d2 = {"Lwq4/c31;", "<anonymous parameter 0>", "Ljava/util/LinkedList;", "Lgl/dd;", "newMenList", "Lwq4/x94;", "<anonymous parameter 2>", "Loh5/f0;", "invoke", "(Lwq4/c31;Ljava/util/LinkedList;Lwq4/x94;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes2.dex */
final class FinderMsgContract$MsgPresenter$doScene$1 extends q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x0 f115917d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderMsgContract.MsgPresenter f115918e;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/x0;", "Loh5/f0;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @f(c = "com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract$MsgPresenter$doScene$1$1", f = "FinderMsgContract.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract$MsgPresenter$doScene$1$1, reason: invalid class name */
    final class AnonymousClass1 extends l implements p {

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ LinkedList f115919d;

        /* renamed from: e, reason: collision with root package name */
        public final /* synthetic */ FinderMsgContract.MsgPresenter f115920e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(LinkedList linkedList, FinderMsgContract.MsgPresenter msgPresenter, Continuation continuation) {
            super(2, continuation);
            this.f115919d = linkedList;
            this.f115920e = msgPresenter;
        }

        @Override // vh5.a
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.f115919d, this.f115920e, continuation);
        }

        @Override // di5.p
        public Object invoke(Object obj, Object obj2) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
            AnonymousClass1 anonymousClass1 = (AnonymousClass1) create((x0) obj, (Continuation) obj2);
            f0 f0Var = f0.f319900a;
            anonymousClass1.invokeSuspend(f0Var);
            return f0Var;
        }

        @Override // vh5.a
        public final Object invokeSuspend(Object obj) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
            a aVar = a.f373049d;
            ResultKt.throwOnFailure(obj);
            LinkedList linkedList = this.f115919d;
            dd ddVar = (dd) n0.i0(linkedList);
            long j16 = ddVar != null ? ddVar.field_id : 0L;
            FinderMsgContract.MsgPresenter msgPresenter = this.f115920e;
            m2.j(msgPresenter.f115908g, "newUnreadMention " + j16 + ", unreadMention " + msgPresenter.f115911m, null);
            if (j16 > 0) {
                long j17 = msgPresenter.f115911m;
                if (j17 == 0 || j16 < j17) {
                    msgPresenter.f115911m = j16;
                }
            }
            m2.j(msgPresenter.f115908g, "unreadMention " + msgPresenter.f115911m + " newMenList:" + linkedList.size(), null);
            if (y.f446449t.b()) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    g gVarJ = dl2.y.f214881a.j((dd) it.next());
                    if (gVarJ != null) {
                        arrayList2.add(gVarJ);
                    }
                }
                arrayList.addAll(arrayList2);
                if (msgPresenter.f115910i.size() == 0 && arrayList.size() > 0) {
                    j1.u().d().x(y2.USERINFO_FINDER_LATEST_NOTIFICATION_TIME_LONG_SYNC, new Long(((g) n0.V(arrayList)).f355358d.field_createTime));
                    j1.u().d().x(y2.USERINFO_FINDER_LATEST_NOTIFICATION_BRIEF_STRING_SYNC, ((g) n0.V(arrayList)).f355358d.field_notify.getString(0));
                }
                msgPresenter.getClass();
                FinderMsgContract.MsgViewCallback msgViewCallback = msgPresenter.f115909h;
                if (msgViewCallback != null) {
                    if (msgPresenter.f115905d == 1) {
                        Iterator it5 = arrayList.iterator();
                        while (it5.hasNext()) {
                            dd ddVar2 = ((g) it5.next()).f355358d;
                            long j18 = ddVar2.field_id;
                            long j19 = msgPresenter.f115911m;
                            FinderMsgUIItemBrowseStruct finderMsgUIItemBrowseStruct = msgPresenter.f115914p;
                            if (j18 < j19 || j19 == 0) {
                                int i16 = ddVar2.field_type;
                                if (i16 == 1) {
                                    finderMsgUIItemBrowseStruct.f54599m++;
                                } else if (i16 == 2) {
                                    finderMsgUIItemBrowseStruct.f54600n++;
                                } else if (i16 == 3) {
                                    finderMsgUIItemBrowseStruct.f54601o++;
                                } else if (i16 == 5) {
                                    finderMsgUIItemBrowseStruct.f54602p++;
                                }
                                finderMsgUIItemBrowseStruct.f54594h++;
                            } else {
                                int i17 = ddVar2.field_type;
                                if (i17 == 1) {
                                    finderMsgUIItemBrowseStruct.f54595i++;
                                } else if (i17 == 2) {
                                    finderMsgUIItemBrowseStruct.f54596j++;
                                } else if (i17 == 3) {
                                    finderMsgUIItemBrowseStruct.f54597k++;
                                } else if (i17 == 5) {
                                    finderMsgUIItemBrowseStruct.f54598l++;
                                }
                                finderMsgUIItemBrowseStruct.f54593g++;
                            }
                            finderMsgUIItemBrowseStruct.f54592f++;
                        }
                    }
                    msgViewCallback.o(arrayList, true, msgPresenter.f115910i.size() == 0);
                }
            } else {
                this.f115920e.e(Database.DictDefaultMatchValue, linkedList.size(), true, true);
            }
            return f0.f319900a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderMsgContract$MsgPresenter$doScene$1(x0 x0Var, FinderMsgContract.MsgPresenter msgPresenter) {
        super(3);
        this.f115917d = x0Var;
        this.f115918e = msgPresenter;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        LinkedList newMenList = (LinkedList) obj2;
        o.g((c31) obj, "<anonymous parameter 0>");
        o.g(newMenList, "newMenList");
        x0 x0Var = this.f115917d;
        if (x0Var != null) {
            kotlinx.coroutines.l.d(x0Var, null, null, new AnonymousClass1(newMenList, this.f115918e, null), 3, null);
        }
        return f0.f319900a;
    }
}

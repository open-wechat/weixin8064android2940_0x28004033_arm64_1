package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.plugin.finder.live.plugin.el0;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.a21;
import wq4.q04;

/* loaded from: classes9.dex */
public final class i3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f112048d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderObject f112049e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a21 f112050f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ o3 f112051g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i3(FinderObject finderObject, a21 a21Var, o3 o3Var, Continuation continuation) {
        super(2, continuation);
        this.f112049e = finderObject;
        this.f112050f = a21Var;
        this.f112051g = o3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i3(this.f112049e, this.f112050f, this.f112051g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        a21 a21Var;
        boolean z16;
        LinkedList<FinderMedia> media;
        FinderMedia first;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f112048d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            FinderObject finderObject = this.f112049e;
            o3 o3Var = this.f112051g;
            if (finderObject == null || (a21Var = this.f112050f) == null) {
                View view = o3Var.f112665a;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveAfterReplayWidget$refreshFeed$1$2", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAfterReplayWidget$refreshFeed$1$2", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                View view2 = o3Var.f112665a;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveAfterReplayWidget$refreshFeed$1$2", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAfterReplayWidget$refreshFeed$1$2", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                if (ah0.v.y((int) a21Var.getLong(33), 2)) {
                    x52.nl nlVar = x52.nl.f420402a;
                    z16 = true;
                    if (((Number) ((o32.g) ((oh5.n) x52.nl.f420441e6).getValue()).p()).intValue() == 1) {
                        this.f112048d = 1;
                        if (o3.b(o3Var, finderObject, this) == aVar) {
                            return aVar;
                        }
                    }
                } else {
                    z16 = true;
                }
                View view3 = o3Var.f112671g;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveAfterReplayWidget", "showUIV1", "(Lcom/tencent/mm/protocal/protobuf/FinderObject;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAfterReplayWidget", "showUIV1", "(Lcom/tencent/mm/protocal/protobuf/FinderObject;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view4 = o3Var.f112672h;
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveAfterReplayWidget", "showUIV1", "(Lcom/tencent/mm/protocal/protobuf/FinderObject;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAfterReplayWidget", "showUIV1", "(Lcom/tencent/mm/protocal/protobuf/FinderObject;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                FinderObjectDesc objectDesc = finderObject.getObjectDesc();
                q04 q04VarI = null;
                String description = objectDesc != null ? objectDesc.getDescription() : null;
                if (description != null && description.length() != 0) {
                    z16 = false;
                }
                TextView textView = o3Var.f112669e;
                if (z16) {
                    textView.setVisibility(8);
                } else {
                    textView.setVisibility(0);
                    textView.setText(description);
                }
                FinderObjectDesc objectDesc2 = finderObject.getObjectDesc();
                if (objectDesc2 != null && (media = objectDesc2.getMedia()) != null && (first = media.getFirst()) != null) {
                    q04VarI = cl2.z.i(first);
                }
                q04 q04Var = q04VarI;
                if (q04Var != null) {
                    boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(q04Var.getString(16));
                    oe2.p1 p1Var = oe2.p1.f319052a;
                    ImageView imageView = o3Var.f112668d;
                    if (zK0) {
                        p1Var.e().c(new oe2.l1(q04Var, com.tencent.mm.plugin.finder.storage.f40.f119622f, null, null, 12, null), imageView, p1Var.h(oe2.o1.C));
                    } else {
                        p1Var.e().c(new oe2.a4(q04Var, com.tencent.mm.plugin.finder.storage.f40.f119621e, null, 4, null), imageView, p1Var.h(oe2.o1.C));
                    }
                }
                l3 l3Var = new l3(o3Var, finderObject);
                TextView textView2 = o3Var.f112670f;
                textView2.setOnClickListener(l3Var);
                com.tencent.mm.ui.sj.a(textView2);
                HashMap map = new HashMap();
                el0 el0Var = o3Var.f112666b;
                map.put("finder_username", el0Var.X().f355576a);
                map.put("liveid", String.valueOf(el0Var.X().f355588m.getLong(0)));
                map.put("ref_objectid", String.valueOf(finderObject.getId()));
                bv4.m mVarC = bv4.n0.c(yc2.h0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                pp2.qa qaVar = (pp2.qa) mVarC;
                yc2.r1 r1Var = yc2.r1.f434435j2;
                ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
                String strC = fx1.b.c();
                if (strC == null) {
                    strC = "";
                }
                pp2.qa.w4(qaVar, r1Var, map, strC, "1002", null, null, false, 112, null);
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}

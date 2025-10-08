package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.oj1;

/* loaded from: classes.dex */
public final class x8 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f110385d;

    /* renamed from: e, reason: collision with root package name */
    public Object f110386e;

    /* renamed from: f, reason: collision with root package name */
    public int f110387f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f110388g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ FinderLiveNewFansClubAnnouncementView f110389h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x8(Context context, FinderLiveNewFansClubAnnouncementView finderLiveNewFansClubAnnouncementView, Continuation continuation) {
        super(2, continuation);
        this.f110388g = context;
        this.f110389h = finderLiveNewFansClubAnnouncementView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x8(this.f110388g, this.f110389h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x8) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        oj1 oj1Var;
        Context context;
        FinderLiveNewFansClubAnnouncementView finderLiveNewFansClubAnnouncementView;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f110387f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            zd2.f2 f2Var = (zd2.f2) qb2.nc.f334681a.i(zd2.f2.class);
            if (f2Var != null && (oj1Var = f2Var.f443767g) != null) {
                context = this.f110388g;
                qb2.d4 d4Var = qb2.d4.f334257a;
                this.f110385d = context;
                FinderLiveNewFansClubAnnouncementView finderLiveNewFansClubAnnouncementView2 = this.f110389h;
                this.f110386e = finderLiveNewFansClubAnnouncementView2;
                this.f110387f = 1;
                Object objL = d4Var.l(context, oj1Var, null, true, this);
                if (objL == aVar) {
                    return aVar;
                }
                finderLiveNewFansClubAnnouncementView = finderLiveNewFansClubAnnouncementView2;
                obj = objL;
            }
            return oh5.f0.f319900a;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        finderLiveNewFansClubAnnouncementView = (FinderLiveNewFansClubAnnouncementView) this.f110386e;
        context = (Context) this.f110385d;
        ResultKt.throwOnFailure(obj);
        if (((Boolean) ((oh5.l) obj).f319907d).booleanValue()) {
            View view = finderLiveNewFansClubAnnouncementView.f109689f;
            if (view == null) {
                kotlin.jvm.internal.o.o("announcementContentContainer");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveNewFansClubAnnouncementView$initView$1$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/view/FinderLiveNewFansClubAnnouncementView$initView$1$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            tw4.u7.h(context, context.getResources().getString(R.string.f47425dd5));
        } else {
            MMSwitchBtn mMSwitchBtn = finderLiveNewFansClubAnnouncementView.f109690g;
            if (mMSwitchBtn == null) {
                kotlin.jvm.internal.o.o("showAnnouncementSwitch");
                throw null;
            }
            mMSwitchBtn.setCheck(true);
            tw4.u7.g(context, context.getResources().getString(R.string.f47423dd3));
        }
        return oh5.f0.f319900a;
    }
}

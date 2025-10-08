package com.tencent.mm.plugin.finder.presenter.contract;

import ah0.v;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContractNew;
import com.tencent.mm.plugin.finder.presenter.contract.message.FinderMessageLoaderData;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.ui.ad;
import com.tencent.mm.view.HeadFooterLayout;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.shadow.core.common.HostConstants;
import di5.a;
import di5.l;
import gl.dd;
import hi2.a1;
import hi2.e1;
import hi2.s1;
import hi2.t1;
import hi2.u1;
import hi2.v1;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import nt0.kc;
import of2.c;
import oh5.f0;
import oh5.n;
import ph5.n0;
import sf2.g;
import wq4.i86;
import wq4.u51;
import wq4.yw3;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lhi2/v1;", "Lsf2/g;", "state", "Loh5/f0;", "invoke", "(Lhi2/v1;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes2.dex */
final class FinderNotifyContractNew$NotifyPresenter$observeLoaderState$1 extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ FinderNotifyContractNew.NotifyPresenter f116261d;

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContractNew$NotifyPresenter$observeLoaderState$1$2 */
    final class AnonymousClass2 extends q implements a {

        /* renamed from: d */
        public final /* synthetic */ FinderNotifyContractNew.NotifyPresenter f116262d;

        /* renamed from: e */
        public final /* synthetic */ v1 f116263e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(FinderNotifyContractNew.NotifyPresenter notifyPresenter, v1 v1Var) {
            super(0);
            this.f116262d = notifyPresenter;
            this.f116263e = v1Var;
        }

        @Override // di5.a
        public Object invoke() {
            FinderNotifyContractNew.NotifyViewCallback notifyViewCallback = this.f116262d.f116245v;
            if (notifyViewCallback == null) {
                o.o("viewCallback");
                throw null;
            }
            i86 i86Var = ((FinderMessageLoaderData) ((u1) this.f116263e).f261891a).f116359m;
            if (i86Var != null) {
                if (notifyViewCallback.f116281p == null) {
                    View viewInflate = ad.b(notifyViewCallback.f116277i).inflate(R.layout.e6z, (ViewGroup) null);
                    notifyViewCallback.f116281p = viewInflate;
                    if (viewInflate != null) {
                        viewInflate.setBackgroundColor(viewInflate.getContext().getResources().getColor(R.color.c));
                        View viewFindViewById = viewInflate.findViewById(R.id.t4e);
                        if (viewFindViewById != null) {
                            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                            o.e(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                            layoutParams2.setMarginStart(viewFindViewById.getContext().getResources().getDimensionPixelSize(R.dimen.cn));
                            viewFindViewById.setLayoutParams(layoutParams2);
                        }
                        RefreshLoadMoreLayout refreshLoadMoreLayout = notifyViewCallback.f116275g;
                        if (refreshLoadMoreLayout != null) {
                            HeadFooterLayout.c(refreshLoadMoreLayout, viewInflate, false, 2, null);
                        }
                    }
                }
                View view = notifyViewCallback.f116281p;
                if (view != null) {
                    FinderMsgContract.p(FinderMsgContract.f115902a, view, i86Var, "make_red_envelope_roof_banner", null, null, null, 56, null);
                }
            }
            return f0.f319900a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderNotifyContractNew$NotifyPresenter$observeLoaderState$1(FinderNotifyContractNew.NotifyPresenter notifyPresenter) {
        super(1);
        this.f116261d = notifyPresenter;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        g gVar;
        v1 state = (v1) obj;
        o.g(state, "state");
        if (state instanceof s1) {
            String str = FinderNotifyContractNew.NotifyPresenter.B;
            StringBuilder sb6 = new StringBuilder("observeLoaderState FirstScreenState isNotEmpty:");
            if (this.f116261d.f116243t == null) {
                o.o(HostConstants.LOADER_APPID);
                throw null;
            }
            sb6.append(!((ArrayList) r10.f261755d).isEmpty());
            m2.j(str, sb6.toString(), null);
            if (this.f116261d.f116243t == null) {
                o.o(HostConstants.LOADER_APPID);
                throw null;
            }
            if (!((ArrayList) r2.f261755d).isEmpty()) {
                FinderNotifyContractNew.NotifyViewCallback notifyViewCallback = this.f116261d.f116245v;
                if (notifyViewCallback == null) {
                    o.o("viewCallback");
                    throw null;
                }
                v.V(new FinderNotifyContractNew$NotifyViewCallback$dismissRefreshViewOnError$1(notifyViewCallback));
            }
            FinderNotifyContractNew.NotifyPresenter notifyPresenter = this.f116261d;
            c cVar = notifyPresenter.f116244u;
            if (cVar != null) {
                List data = ((s1) state).f261881a.f261793a;
                int i16 = notifyPresenter.f116234h;
                int i17 = notifyPresenter.f116232f;
                o.g(data, "data");
                a1 a1Var = cVar.f319299b;
                if (a1Var != null) {
                    cVar.a(data, new ArrayList(a1Var.f261755d), i16, i17);
                }
            }
            if (((Number) ((o32.g) ((n) a20.f119094k5).getValue()).p()).intValue() == 1 && (gVar = (g) n0.X(((s1) state).f261881a.f261793a)) != null) {
                dd ddVar = gVar.f355358d;
                ddVar.field_type = 33;
                ddVar.field_content = "\u4e3a\u4f60\u52a0\u4eba\u6c14\uff0c \u628a\u4f60\u63a8\u8350\u7ed9100\u4eba";
                u51 u51Var = new u51();
                FinderJumpInfo finderJumpInfo = new FinderJumpInfo();
                finderJumpInfo.setJumpinfo_type(6);
                yw3 yw3Var = new yw3();
                yw3Var.set(0, "wxalited00aacfb50f5dd1a839f104a56d7e048");
                yw3Var.set(1, "pages/model/index");
                yw3Var.set(7, Boolean.TRUE);
                finderJumpInfo.setLite_app_info(yw3Var);
                u51Var.set(0, finderJumpInfo);
                ddVar.field_help_promotion_info = u51Var;
                ddVar.field_commentId = 0L;
            }
        } else if (state instanceof u1) {
            u1 u1Var = (u1) state;
            e1 e1Var = u1Var.f261891a;
            o.e(e1Var, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.presenter.contract.message.FinderMessageLoaderData");
            FinderMessageLoaderData finderMessageLoaderData = (FinderMessageLoaderData) e1Var;
            long jA = kc.a();
            FinderNotifyContractNew.NotifyPresenter notifyPresenter2 = this.f116261d;
            long j16 = jA - notifyPresenter2.f116241r;
            a1 a1Var2 = notifyPresenter2.f116243t;
            if (a1Var2 == null) {
                o.o(HostConstants.LOADER_APPID);
                throw null;
            }
            boolean zIsEmpty = ((ArrayList) a1Var2.f261755d).isEmpty();
            this.f116261d.f116241r = 0L;
            String str2 = FinderNotifyContractNew.NotifyPresenter.B;
            m2.j(str2, "observeLoaderState errorType:" + finderMessageLoaderData.f261748f + " errorCode:" + finderMessageLoaderData.f261749g, null);
            if (finderMessageLoaderData.f261748f == 0 && finderMessageLoaderData.f261749g == 0) {
                FinderNotifyContractNew.NotifyPresenter notifyPresenter3 = this.f116261d;
                FinderMessageLoaderData finderMessageLoaderData2 = (FinderMessageLoaderData) u1Var.f261891a;
                notifyPresenter3.f116238o = finderMessageLoaderData2.f116357k;
                notifyPresenter3.f116239p = finderMessageLoaderData2.f116358l;
                m2.j(str2, "tabIndex:" + this.f116261d.f116234h + " RefreshedState refreshTime:" + j16 + " isEmpty:" + zIsEmpty + " size:" + u1Var.f261891a.f261793a.size(), null);
                FinderNotifyContractNew.NotifyViewCallback notifyViewCallback2 = this.f116261d.f116245v;
                if (notifyViewCallback2 == null) {
                    o.o("viewCallback");
                    throw null;
                }
                v.T(0L, new FinderNotifyContractNew$NotifyViewCallback$finishRefresh$1(zIsEmpty, notifyViewCallback2));
                v.V(new AnonymousClass2(this.f116261d, state));
            } else if (zIsEmpty) {
                final FinderNotifyContractNew.NotifyViewCallback notifyViewCallback3 = this.f116261d.f116245v;
                if (notifyViewCallback3 == null) {
                    o.o("viewCallback");
                    throw null;
                }
                notifyViewCallback3.f116276h = new Runnable() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContractNew$NotifyViewCallback$showRefreshViewOnError$1
                    @Override // java.lang.Runnable
                    public final void run() {
                        String string = a3.f181960a.getResources().getString(R.string.el4);
                        int color = a3.f181960a.getResources().getColor(R.color.BW_0_Alpha_0_9);
                        String str3 = FinderNotifyContractNew.NotifyViewCallback.f116271t;
                        notifyViewCallback3.l(string, color, true);
                    }
                };
                a20 a20Var = a20.f118939a;
                if (j16 >= ((Number) a20Var.a1().p()).longValue()) {
                    Runnable runnable = notifyViewCallback3.f116276h;
                    if (runnable != null) {
                        ((FinderNotifyContractNew$NotifyViewCallback$showRefreshViewOnError$1) runnable).run();
                    }
                } else {
                    Runnable runnable2 = notifyViewCallback3.f116276h;
                    if (runnable2 != null) {
                        long jLongValue = ((Number) a20Var.a1().p()).longValue() - j16;
                        Pattern pattern = v.f3296a;
                        x3.i(runnable2, jLongValue);
                    }
                }
            }
        } else if (state instanceof t1) {
            long jA2 = kc.a();
            FinderNotifyContractNew.NotifyPresenter notifyPresenter4 = this.f116261d;
            long j17 = jA2 - notifyPresenter4.f116242s;
            notifyPresenter4.f116242s = 0L;
            String str3 = FinderNotifyContractNew.NotifyPresenter.B;
            StringBuilder sb7 = new StringBuilder("tabIndex:");
            sb7.append(this.f116261d.f116234h);
            sb7.append("  LoadedMoreState loadMoreTime:");
            sb7.append(j17);
            sb7.append(" size:");
            t1 t1Var = (t1) state;
            sb7.append(t1Var.f261887a.f261793a.size());
            m2.j(str3, sb7.toString(), null);
            FinderNotifyContractNew.NotifyViewCallback notifyViewCallback4 = this.f116261d.f116245v;
            if (notifyViewCallback4 == null) {
                o.o("viewCallback");
                throw null;
            }
            List msgList = t1Var.f261887a.f261793a;
            o.g(msgList, "msgList");
            ArrayList arrayListC = notifyViewCallback4.f116273e.c();
            m2.j(FinderNotifyContractNew.NotifyViewCallback.f116271t, "finishLoadMore .getData(" + notifyViewCallback4.f116274f + ": " + arrayListC.hashCode() + " --- " + arrayListC + ')', null);
            a20 a20Var2 = a20.f118939a;
            v.T(j17 >= ((Number) a20Var2.a1().p()).longValue() ? 0L : ((Number) a20Var2.a1().p()).longValue() - j17, new FinderNotifyContractNew$NotifyViewCallback$finishLoadMore$1(notifyViewCallback4, msgList));
            FinderNotifyContractNew.NotifyPresenter notifyPresenter5 = this.f116261d;
            c cVar2 = notifyPresenter5.f116244u;
            if (cVar2 != null) {
                List data2 = t1Var.f261887a.f261793a;
                int i18 = notifyPresenter5.f116234h;
                int i19 = notifyPresenter5.f116232f;
                o.g(data2, "data");
                a1 a1Var3 = cVar2.f319299b;
                if (a1Var3 != null) {
                    cVar2.a(data2, new ArrayList(a1Var3.f261755d), i18, i19);
                }
            }
        }
        return f0.f319900a;
    }
}

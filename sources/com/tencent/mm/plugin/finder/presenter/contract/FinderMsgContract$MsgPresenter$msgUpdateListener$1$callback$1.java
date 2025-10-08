package com.tencent.mm.plugin.finder.presenter.contract;

import com.tencent.mm.autogen.events.FinderMentionUpdateEvent;
import com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import di5.a;
import dl.kc;
import gl.dd;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.q;
import oh5.f0;
import ph5.c0;
import sf2.g;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes2.dex */
final class FinderMsgContract$MsgPresenter$msgUpdateListener$1$callback$1 extends q implements a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderMsgContract.MsgPresenter f115928d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f115929e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f115930f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FinderMentionUpdateEvent f115931g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderMsgContract$MsgPresenter$msgUpdateListener$1$callback$1(FinderMsgContract.MsgPresenter msgPresenter, long j16, long j17, FinderMentionUpdateEvent finderMentionUpdateEvent) {
        super(0);
        this.f115928d = msgPresenter;
        this.f115929e = j16;
        this.f115930f = j17;
        this.f115931g = finderMentionUpdateEvent;
    }

    @Override // di5.a
    public Object invoke() {
        WxRecyclerAdapter wxRecyclerAdapter;
        WxRecyclerAdapter wxRecyclerAdapter2;
        FinderMsgContract.MsgPresenter msgPresenter = this.f115928d;
        String str = msgPresenter.f115908g;
        StringBuilder sb6 = new StringBuilder("msgUpdateListener event id ");
        long j16 = this.f115929e;
        sb6.append(j16);
        m2.j(str, sb6.toString(), null);
        ArrayList arrayList = msgPresenter.f115910i;
        Iterator it = arrayList.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            g gVar = (g) next;
            dd ddVar = gVar.f355358d;
            if (ddVar.field_id == j16 || ddVar.field_svrMentionId == this.f115930f) {
                m2.j(msgPresenter.f115908g, "msgUpdateListener event index " + i16, null);
                kc kcVar = this.f115931g.f51651g;
                int i18 = kcVar.f213410d;
                if (i18 == 0) {
                    FinderMsgContract.MsgViewCallback msgViewCallback = msgPresenter.f115909h;
                    if (msgViewCallback != null && (wxRecyclerAdapter = msgViewCallback.f115949q) != null) {
                        wxRecyclerAdapter.notifyItemChanged(i16);
                    }
                } else if (i18 == 1) {
                    gVar.f355358d.F0(kcVar.f213409c);
                    arrayList.set(i16, gVar);
                    FinderMsgContract.MsgViewCallback msgViewCallback2 = msgPresenter.f115909h;
                    if (msgViewCallback2 != null && (wxRecyclerAdapter2 = msgViewCallback2.f115949q) != null) {
                        wxRecyclerAdapter2.notifyItemChanged(i16, 1);
                    }
                }
            }
            i16 = i17;
        }
        return f0.f319900a;
    }
}

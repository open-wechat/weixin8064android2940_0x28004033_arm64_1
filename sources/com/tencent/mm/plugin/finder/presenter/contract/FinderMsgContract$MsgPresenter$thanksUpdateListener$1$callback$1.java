package com.tencent.mm.plugin.finder.presenter.contract;

import com.tencent.mm.autogen.events.FinderThanksUpdateEvent;
import com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import di5.a;
import dl.ld;
import gl.dd;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import ph5.c0;
import sf2.g;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes2.dex */
final class FinderMsgContract$MsgPresenter$thanksUpdateListener$1$callback$1 extends q implements a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderMsgContract.MsgPresenter f115934d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Long f115935e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f115936f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Integer f115937g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ FinderThanksUpdateEvent f115938h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderMsgContract$MsgPresenter$thanksUpdateListener$1$callback$1(FinderMsgContract.MsgPresenter msgPresenter, Long l16, String str, Integer num, FinderThanksUpdateEvent finderThanksUpdateEvent) {
        super(0);
        this.f115934d = msgPresenter;
        this.f115935e = l16;
        this.f115936f = str;
        this.f115937g = num;
        this.f115938h = finderThanksUpdateEvent;
    }

    @Override // di5.a
    public Object invoke() {
        int i16;
        FinderMsgContract.MsgViewCallback msgViewCallback;
        WxRecyclerAdapter wxRecyclerAdapter;
        FinderMsgContract.MsgPresenter msgPresenter = this.f115934d;
        String str = msgPresenter.f115908g;
        StringBuilder sb6 = new StringBuilder("thanksUpdateListener event objectID:");
        Long l16 = this.f115935e;
        sb6.append(l16);
        sb6.append(" wxUsername:");
        String str2 = this.f115936f;
        sb6.append(str2);
        m2.j(str, sb6.toString(), null);
        ArrayList arrayList = msgPresenter.f115910i;
        Iterator it = arrayList.iterator();
        int i17 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i18 = i17 + 1;
            if (i17 < 0) {
                c0.p();
                throw null;
            }
            g gVar = (g) next;
            int i19 = gVar.f355358d.field_type;
            Integer num = this.f115937g;
            boolean z16 = i19 == 2 && num != null && num.intValue() == 2;
            dd ddVar = gVar.f355358d;
            boolean z17 = ddVar.field_type == 15 && num != null && num.intValue() == 3;
            boolean z18 = ddVar.field_type == 33 && num != null && num.intValue() == 5;
            if (z16 || z17 || z18) {
                long j16 = ddVar.field_objectId;
                if (l16 != null && j16 == l16.longValue() && o.b(ddVar.field_contact.getUsername(), str2)) {
                    m2.j(msgPresenter.f115908g, "thanksUpdateListener event index " + i17, null);
                    ld ldVar = this.f115938h.f51678g;
                    if (ldVar != null) {
                        i16 = 1;
                        boolean z19 = ldVar.f213500b;
                        ddVar.F0(z19);
                        arrayList.set(i17, gVar);
                        msgViewCallback = msgPresenter.f115909h;
                        if (msgViewCallback == null && (wxRecyclerAdapter = msgViewCallback.f115949q) != null) {
                            wxRecyclerAdapter.notifyItemChanged(i17, Integer.valueOf(i16));
                        }
                    } else {
                        i16 = 1;
                    }
                    ddVar.F0(z19);
                    arrayList.set(i17, gVar);
                    msgViewCallback = msgPresenter.f115909h;
                    if (msgViewCallback == null) {
                    }
                }
            }
            i17 = i18;
        }
        return f0.f319900a;
    }
}

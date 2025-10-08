package com.tencent.mm.plugin.finder.presenter.contract;

import com.tencent.mm.autogen.events.FinderThanksUpdateEvent;
import com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract;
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
final class FinderNotifyContract$NotifyPresenter$thanksUpdateListener$1$callback$1 extends q implements a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderNotifyContract.NotifyPresenter f116153d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Long f116154e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f116155f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Integer f116156g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ FinderThanksUpdateEvent f116157h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderNotifyContract$NotifyPresenter$thanksUpdateListener$1$callback$1(FinderNotifyContract.NotifyPresenter notifyPresenter, Long l16, String str, Integer num, FinderThanksUpdateEvent finderThanksUpdateEvent) {
        super(0);
        this.f116153d = notifyPresenter;
        this.f116154e = l16;
        this.f116155f = str;
        this.f116156g = num;
        this.f116157h = finderThanksUpdateEvent;
    }

    @Override // di5.a
    public Object invoke() throws Throwable {
        Iterator it;
        Throwable th6;
        int i16;
        FinderNotifyContract.NotifyPresenter notifyPresenter = this.f116153d;
        String str = notifyPresenter.f116086g;
        StringBuilder sb6 = new StringBuilder("thanksUpdateListener event objectID:");
        Long l16 = this.f116154e;
        sb6.append(l16);
        sb6.append(" wxUsername:");
        String str2 = this.f116155f;
        sb6.append(str2);
        Throwable th7 = null;
        m2.j(str, sb6.toString(), null);
        Iterator it5 = notifyPresenter.f116093q.iterator();
        int i17 = 0;
        while (it5.hasNext()) {
            Object next = it5.next();
            int i18 = i17 + 1;
            if (i17 < 0) {
                Throwable th8 = th7;
                c0.p();
                throw th8;
            }
            ArrayList arrayList = (ArrayList) next;
            Iterator it6 = arrayList.iterator();
            int i19 = 0;
            while (true) {
                if (!it6.hasNext()) {
                    it = it5;
                    th6 = th7;
                    i16 = i18;
                    break;
                }
                Object next2 = it6.next();
                int i26 = i19 + 1;
                if (i19 < 0) {
                    c0.p();
                    throw null;
                }
                g gVar = (g) next2;
                int i27 = gVar.f355358d.field_type;
                Integer num = this.f116156g;
                boolean z16 = i27 == 2 && num != null && num.intValue() == 2;
                dd ddVar = gVar.f355358d;
                it = it5;
                boolean z17 = ddVar.field_type == 15 && num != null && num.intValue() == 3;
                i16 = i18;
                boolean z18 = ddVar.field_type == 33 && num != null && num.intValue() == 5;
                if (!z16 && !z17 && !z18) {
                    th6 = null;
                    break;
                }
                long j16 = ddVar.field_objectId;
                if (l16 != null && j16 == l16.longValue() && o.b(ddVar.field_contact.getUsername(), str2)) {
                    m2.j(notifyPresenter.f116086g, "thanksUpdateListener event index " + i19 + " tabIndex" + i17, null);
                    ld ldVar = this.f116157h.f51678g;
                    ddVar.F0(ldVar != null && ldVar.f213500b);
                    ArrayList arrayList2 = notifyPresenter.f116091o;
                    arrayList.set(i19, gVar);
                    WxRecyclerAdapter wxRecyclerAdapter = ((FinderNotifyContract.NotifyViewCallback) arrayList2.get(i17)).f116164m;
                    if (wxRecyclerAdapter != null) {
                        wxRecyclerAdapter.notifyItemChanged(i19, 1);
                    }
                }
                i19 = i26;
                it5 = it;
                i18 = i16;
                th7 = null;
            }
            th7 = th6;
            it5 = it;
            i17 = i16;
        }
        return f0.f319900a;
    }
}

package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import org.json.JSONException;
import wq4.o22;
import wq4.p22;

/* loaded from: classes9.dex */
public final class c0 extends rg2.w2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ug2.e f114673a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x f114674b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f114675c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f114676d;

    public c0(ug2.e eVar, x xVar, kotlin.jvm.internal.h0 h0Var, kotlin.jvm.internal.h0 h0Var2) {
        this.f114673a = eVar;
        this.f114674b = xVar;
        this.f114675c = h0Var;
        this.f114676d = h0Var2;
    }

    @Override // rg2.w2, rg2.x2
    public void a(sf2.j5 whichContainer) throws JSONException {
        kotlin.jvm.internal.o.g(whichContainer, "whichContainer");
        boolean z16 = whichContainer instanceof ug2.e;
        x xVar = this.f114674b;
        if (z16 && ((ug2.e) whichContainer).f372839d.f406996d == this.f114673a.f372839d.f406996d) {
            com.tencent.mm.sdk.platformtools.m2.j("BigBannerListConvert", "caller.checkPlayer is me! turn on check", null);
            fg2.i0 i0Var = xVar.f115061f;
            if (i0Var == null) {
                return;
            }
            i0Var.H(true);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("BigBannerListConvert", "caller.checkPlayer isn't me! turn off check", null);
        fg2.i0 i0Var2 = xVar.f115061f;
        if (i0Var2 == null) {
            return;
        }
        i0Var2.H(false);
    }

    @Override // rg2.w2, rg2.x2
    public void b(long j16) {
        ug2.e eVar = this.f114673a;
        int i16 = 0;
        int i17 = -1;
        for (Object obj : eVar.f372840e) {
            int i18 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            sf2.j5 j5Var = (sf2.j5) obj;
            if ((j5Var instanceof BaseFinderFeed) && ((BaseFinderFeed) j5Var).getFeedObject().getFeedObject().getId() == j16) {
                i17 = i16;
            }
            i16 = i18;
        }
        if (i17 != -1) {
            eVar.f372840e.remove(i17);
            ((tg2.c) this.f114676d.f292782d).notifyItemRemoved(i17);
        }
    }

    @Override // rg2.w2, rg2.x2
    public void c(int i16, long j16) {
        LinkedList linkedList;
        p22 p22Var = this.f114673a.f372839d;
        if (p22Var.f406996d == i16 && (linkedList = p22Var.f407000h) != null) {
            int i17 = 0;
            for (Object obj : linkedList) {
                int i18 = i17 + 1;
                if (i17 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                FinderObject finderObject = (FinderObject) ((o22) obj).getCustom(2);
                if (finderObject != null && finderObject.getId() == j16) {
                    WxRecyclerView wxRecyclerView = (WxRecyclerView) this.f114675c.f292782d;
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(Integer.valueOf(i17));
                    Collections.reverse(arrayList);
                    ie0.a.d(wxRecyclerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/BigBannerListConvert$onBindViewHolder$6", "scrollToLiveIdPosition", "(IJ)V", "Undefined", "smoothScrollToPosition", "(I)V");
                    wxRecyclerView.b1(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(wxRecyclerView, "com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/BigBannerListConvert$onBindViewHolder$6", "scrollToLiveIdPosition", "(IJ)V", "Undefined", "smoothScrollToPosition", "(I)V");
                }
                i17 = i18;
            }
        }
    }

    @Override // rg2.x2
    public void e() throws JSONException {
        fg2.i0 i0Var = this.f114674b.f115061f;
        if (i0Var != null) {
            i0Var.j();
        }
    }
}

package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.autogen.events.FinderShareGuideShowEvent;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public final class zp extends s65.n0 {

    /* renamed from: a */
    public final /* synthetic */ bq f99418a;

    /* renamed from: b */
    public final /* synthetic */ LinearLayout f99419b;

    /* renamed from: c */
    public final /* synthetic */ kotlin.jvm.internal.h0 f99420c;

    /* renamed from: d */
    public final /* synthetic */ kotlin.jvm.internal.f0 f99421d;

    /* renamed from: e */
    public final /* synthetic */ kotlin.jvm.internal.h0 f99422e;

    public zp(bq bqVar, LinearLayout linearLayout, kotlin.jvm.internal.h0 h0Var, kotlin.jvm.internal.f0 f0Var, kotlin.jvm.internal.h0 h0Var2) {
        this.f99418a = bqVar;
        this.f99419b = linearLayout;
        this.f99420c = h0Var;
        this.f99421d = f0Var;
        this.f99422e = h0Var2;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        Object tag = this.f99419b.getTag();
        bq bqVar = this.f99418a;
        bqVar.getClass();
        int iIntValue = (tag == null || !(tag instanceof Integer)) ? -1 : ((Number) tag).intValue();
        if (z16) {
            List list = (List) this.f99420c.f292782d;
            int i16 = 0;
            String str = "";
            if (!(list == null || list.isEmpty())) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    int i17 = i16 + 1;
                    str = str + ah0.v.t(((FinderObject) it.next()).getId());
                    if (i16 < list.size() - 1) {
                        str = str + ';';
                    }
                    i16 = i17;
                }
            }
            fk2.o3.a(fk2.o3.f230525a, bqVar.f97460e, 1, nt0.kc.c(), iIntValue, this.f99421d.f292775d, (String) this.f99422e.f292782d, null, str, 64, null);
        }
        FinderShareGuideShowEvent finderShareGuideShowEvent = new FinderShareGuideShowEvent();
        dl.cd cdVar = finderShareGuideShowEvent.f51669g;
        cdVar.f212486a = iIntValue - 1;
        cdVar.f212487b = z16 ? 1 : 0;
        finderShareGuideShowEvent.e();
    }
}

package ng3;

import android.app.Activity;
import com.tencent.mm.plugin.profile.ui.tab.view.BizProfileTopicFlowView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import ph5.d0;
import wq4.el;

/* loaded from: classes13.dex */
public final class s {

    /* renamed from: a */
    public final Activity f311176a;

    /* renamed from: b */
    public final ArrayList f311177b;

    /* renamed from: c */
    public final String f311178c;

    /* renamed from: d */
    public final ArrayList f311179d;

    /* renamed from: e */
    public BizProfileTopicFlowView f311180e;

    /* renamed from: f */
    public di5.l f311181f;

    /* renamed from: g */
    public di5.l f311182g;

    public s(Activity context, ArrayList outerDataList) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(outerDataList, "outerDataList");
        this.f311176a = context;
        this.f311177b = outerDataList;
        this.f311178c = "BizProfileTopicFlowController";
        this.f311179d = new ArrayList();
    }

    public final void a(ArrayList newDataList) {
        kotlin.jvm.internal.o.g(newDataList, "newDataList");
        ArrayList arrayList = this.f311179d;
        arrayList.clear();
        ArrayList arrayList2 = new ArrayList(d0.q(newDataList, 10));
        Iterator it = newDataList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new hg3.y((el) it.next()));
        }
        arrayList.addAll(arrayList2);
        if (arrayList.isEmpty()) {
            BizProfileTopicFlowView bizProfileTopicFlowView = this.f311180e;
            if (bizProfileTopicFlowView != null) {
                bizProfileTopicFlowView.setVisibility(8);
            }
        } else {
            BizProfileTopicFlowView bizProfileTopicFlowView2 = this.f311180e;
            if (bizProfileTopicFlowView2 != null) {
                bizProfileTopicFlowView2.setVisibility(0);
            }
        }
        BizProfileTopicFlowView bizProfileTopicFlowView3 = this.f311180e;
        if (bizProfileTopicFlowView3 != null) {
            bizProfileTopicFlowView3.c();
        }
        m2.j(this.f311178c, "refresh, dataList size:" + arrayList.size(), null);
    }
}

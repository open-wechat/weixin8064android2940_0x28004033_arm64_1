package uu3;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.fm;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public final class z1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m2 f376101d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f376102e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(m2 m2Var, SnsInfo snsInfo) {
        super(0);
        this.f376101d = m2Var;
        this.f376102e = snsInfo;
    }

    @Override // di5.a
    public Object invoke() {
        d3 d3VarC;
        String string;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onEveryFillItem$3");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onEveryFillItem$3");
        SnsMethodCalculate.markStartTimeMs("access$setNormalStyleText", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
        m2 m2Var = this.f376101d;
        m2Var.getClass();
        SnsMethodCalculate.markStartTimeMs("setNormalStyleText", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
        n2 n2VarB = m2Var.B();
        n2VarB.getClass();
        SnsMethodCalculate.markStartTimeMs("getPopupMenu", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicDependedView");
        SnsMethodCalculate.markEndTimeMs("getPopupMenu", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicDependedView");
        o55.r rVar = n2VarB.f375934i;
        if (rVar == null) {
            SnsMethodCalculate.markEndTimeMs("setNormalStyleText", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
        } else {
            com.tencent.mm.plugin.sns.ui.listener.i iVarF = m2Var.B().f();
            com.tencent.mm.plugin.sns.ui.listener.h1 h1Var = iVarF != null ? iVarF.f159806n : null;
            if (h1Var == null) {
                SnsMethodCalculate.markEndTimeMs("setNormalStyleText", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
            } else {
                com.tencent.mm.plugin.sns.ui.listener.i iVarF2 = m2Var.B().f();
                com.tencent.mm.plugin.sns.ui.listener.c cVar = iVarF2 != null ? iVarF2.f159803k : null;
                if (cVar != null && (d3VarC = m2Var.C()) != null) {
                    SnsMethodCalculate.markStartTimeMs("getNormalStyleText", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
                    List list = d3VarC.I;
                    SnsMethodCalculate.markEndTimeMs("getNormalStyleText", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
                    if (list != null) {
                        Iterator it = ((ArrayList) list).iterator();
                        while (it.hasNext()) {
                            TextView textView = (AppCompatTextView) it.next();
                            if (textView != null) {
                                SnsInfo snsInfo = this.f376102e;
                                fm fmVar = new fm(snsInfo.getSnsId(), snsInfo.getLocalid(), true, false, 2);
                                fmVar.f158582g = true;
                                CharSequence f123717i = textView.getF123717i();
                                if (f123717i == null || (string = f123717i.toString()) == null) {
                                    string = "";
                                }
                                fmVar.f158583h = string;
                                textView.setTag(R.id.r0u, fmVar);
                                rVar.j(textView, h1Var, cVar);
                                Bundle bundle = new Bundle();
                                bundle.putString("key_wxa_short_link_launch_scene", "TIME_LINE");
                                bundle.putInt("ShareScene", 3);
                                StringBuilder sb6 = new StringBuilder();
                                sb6.append(snsInfo.getUserName());
                                sb6.append('#');
                                o55.r rVar2 = rVar;
                                com.tencent.mm.plugin.sns.ui.listener.h1 h1Var2 = h1Var;
                                sb6.append(pw3.x0.t0(snsInfo.field_snsId));
                                bundle.putString("ShareSceneId", sb6.toString());
                                bundle.putLong("CreateTime", snsInfo.field_createTime);
                                d3 d3VarC2 = m2Var.C();
                                if (d3VarC2 != null && d3VarC2.q() == 0) {
                                    bundle.putInt("TimelineEnterSource", 1);
                                } else {
                                    bundle.putInt("TimelineEnterSource", 3);
                                }
                                bundle.putInt("SnsContentType", snsInfo.field_type);
                                bundle.putString("serverMsgID", pw3.x0.t0(snsInfo.field_snsId));
                                bundle.putString("msgUsername", snsInfo.getUserName());
                                bundle.putBoolean("SHOULD_PERFORM_CLICK", true);
                                bundle.putBoolean("SHOULD_PERFORM_LONG_CLICK", true);
                                d3 d3VarC3 = m2Var.C();
                                ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).cb(textView, 2, 2, new f2(new WeakReference(m2Var.F()), snsInfo, d3VarC3 != null ? d3VarC3.q() : 0), 30, bundle);
                                rVar = rVar2;
                                h1Var = h1Var2;
                            }
                        }
                    }
                }
                SnsMethodCalculate.markEndTimeMs("setNormalStyleText", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
            }
        }
        SnsMethodCalculate.markEndTimeMs("access$setNormalStyleText", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onEveryFillItem$3");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onEveryFillItem$3");
        return f0Var;
    }
}

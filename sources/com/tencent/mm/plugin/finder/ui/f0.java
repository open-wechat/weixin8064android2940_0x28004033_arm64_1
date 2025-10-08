package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f121437d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderAggregationSettingUI f121438e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MMSwitchBtn f121439f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(View view, FinderAggregationSettingUI finderAggregationSettingUI, MMSwitchBtn mMSwitchBtn) {
        super(1);
        this.f121437d = view;
        this.f121438e = finderAggregationSettingUI;
        this.f121439f = mMSwitchBtn;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_ACCOUNT_SELF_HISTORY_SETTING_BOOLEAN_SYNC, Boolean.FALSE);
            View view = this.f121437d;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/FinderAggregationSettingUI$onCreate$2$1", "invoke", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/ui/FinderAggregationSettingUI$onCreate$2$1", "invoke", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            this.f121438e.setResult(-1);
        } else {
            this.f121439f.setCheck(true);
        }
        return oh5.f0.f319900a;
    }
}

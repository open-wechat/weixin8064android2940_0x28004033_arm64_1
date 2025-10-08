package com.tencent.mm.plugin.setting.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.plugin.newtips.model.a;
import com.tencent.mm.plugin.newtips.model.q;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.preference.Preference;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import wq4.f96;
import zp3.m;
import zp3.n;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B%\b\u0016\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u00a2\u0006\u0004\b\t\u0010\nB\u001d\b\u0016\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0004\b\t\u0010\u000bB\u0013\b\u0016\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0004\b\t\u0010\f\u00a8\u0006\r"}, d2 = {"Lcom/tencent/mm/plugin/setting/ui/widget/PrivacyUpdatePreference;", "Lcom/tencent/mm/ui/base/preference/Preference;", "Lcom/tencent/mm/plugin/newtips/model/a;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "(Landroid/content/Context;)V", "plugin-setting_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class PrivacyUpdatePreference extends Preference implements a {
    public static boolean Q;
    public View K;
    public View L;
    public f96 M;
    public final g N;
    public final g P;

    public PrivacyUpdatePreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.N = h.a(new n(this));
        this.P = h.a(new m(this));
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        m(true, this.M);
        m2.j("MicroMsg.PrivacyUpdatePreference", "onBindView", null);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        View viewG = super.G(viewGroup);
        this.L = viewG;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewG, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/widget/PrivacyUpdatePreference", "onCreateView", "(Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewG.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewG, "com/tencent/mm/plugin/setting/ui/widget/PrivacyUpdatePreference", "onCreateView", "(Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        m2.j("MicroMsg.PrivacyUpdatePreference", "onCreateView", null);
        View view = this.L;
        o.d(view);
        return view;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public String getPath() {
        return "privacyUpdate";
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public View h() {
        if (this.K == null) {
            this.K = new View(this.f186180d);
        }
        m2.j("MicroMsg.PrivacyUpdatePreference", "getRoot", null);
        View view = this.K;
        o.d(view);
        return view;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean i(boolean z16) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean j(boolean z16) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean k(boolean z16, f96 f96Var) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public void l(boolean z16, q qVar) {
        m2.j("MicroMsg.PrivacyUpdatePreference", "showNewTips", null);
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean m(boolean z16, f96 f96Var) {
        StringBuilder sb6 = new StringBuilder("showRedPointTitle. ");
        sb6.append(f96Var != null ? f96Var.f398895e : null);
        m2.j("MicroMsg.PrivacyUpdatePreference", sb6.toString(), null);
        if (!z16) {
            View view = this.L;
            if (view == null) {
                return true;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/widget/PrivacyUpdatePreference", "showRedPointTitle", "(ZLcom/tencent/mm/protocal/protobuf/TipsInfo;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/setting/ui/widget/PrivacyUpdatePreference", "showRedPointTitle", "(ZLcom/tencent/mm/protocal/protobuf/TipsInfo;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return true;
        }
        if (f96Var != null) {
            TextView textView = (TextView) ((oh5.n) this.N).getValue();
            if (textView != null) {
                textView.setText(f96Var.f398895e);
            }
            ImageView imageView = (ImageView) ((oh5.n) this.P).getValue();
            if (imageView != null) {
                imageView.setVisibility(Q ? 8 : 0);
            }
            View view2 = this.L;
            if (view2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/setting/ui/widget/PrivacyUpdatePreference", "showRedPointTitle", "(ZLcom/tencent/mm/protocal/protobuf/TipsInfo;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/setting/ui/widget/PrivacyUpdatePreference", "showRedPointTitle", "(ZLcom/tencent/mm/protocal/protobuf/TipsInfo;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        this.M = f96Var;
        return true;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean n(boolean z16, f96 f96Var) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean o(boolean z16) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public void p(q qVar, boolean z16) {
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean q(boolean z16, f96 f96Var) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean r() {
        return false;
    }

    public PrivacyUpdatePreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.N = h.a(new n(this));
        this.P = h.a(new m(this));
    }

    public PrivacyUpdatePreference(Context context) {
        super(context);
        this.N = h.a(new n(this));
        this.P = h.a(new m(this));
    }
}

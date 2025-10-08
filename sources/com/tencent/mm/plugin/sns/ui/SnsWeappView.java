package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.Metadata;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\b\r\u0010\u000eB%\b\u0016\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\u0004\b\r\u0010\u0011J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a8\u0006\u0012"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/SnsWeappView;", "Landroid/widget/LinearLayout;", "Lh21/b5;", "attr", "Loh5/f0;", "setAttrNickname", "", gl.d4.COL_USERNAME, "setWeappUsername", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class SnsWeappView extends LinearLayout {

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f157894g = 0;

    /* renamed from: d, reason: collision with root package name */
    public final int f157895d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f157896e;

    /* renamed from: f, reason: collision with root package name */
    public String f157897f;

    public SnsWeappView(Context context) {
        super(context);
        this.f157895d = R.string.f46586a00;
        com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.eci, this);
        View viewFindViewById = findViewById(R.id.u5z);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f157896e = (TextView) viewFindViewById;
    }

    public static final /* synthetic */ void a(SnsWeappView snsWeappView, h21.b5 b5Var) {
        SnsMethodCalculate.markStartTimeMs("access$setAttrNickname", "com.tencent.mm.plugin.sns.ui.SnsWeappView");
        snsWeappView.setAttrNickname(b5Var);
        SnsMethodCalculate.markEndTimeMs("access$setAttrNickname", "com.tencent.mm.plugin.sns.ui.SnsWeappView");
    }

    private final void setAttrNickname(h21.b5 b5Var) {
        SnsMethodCalculate.markStartTimeMs("setAttrNickname", "com.tencent.mm.plugin.sns.ui.SnsWeappView");
        ((rd5.t0) rd5.t0.f344539d).B(new vv(b5Var, this));
        SnsMethodCalculate.markEndTimeMs("setAttrNickname", "com.tencent.mm.plugin.sns.ui.SnsWeappView");
    }

    public final void b() {
        SnsMethodCalculate.markStartTimeMs("setDefaultName", "com.tencent.mm.plugin.sns.ui.SnsWeappView");
        this.f157896e.setText(is4.a.r(getContext(), this.f157895d));
        SnsMethodCalculate.markEndTimeMs("setDefaultName", "com.tencent.mm.plugin.sns.ui.SnsWeappView");
    }

    public final void setWeappUsername(String str) {
        SnsMethodCalculate.markStartTimeMs("setWeappUsername", "com.tencent.mm.plugin.sns.ui.SnsWeappView");
        this.f157897f = str;
        if (TextUtils.isEmpty(str)) {
            b();
        } else {
            h21.b5 b5VarDa = ((h21.m3) ((com.tencent.mm.plugin.appbrand.service.z4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.z4.class))).da(str);
            if (b5VarDa == null) {
                b();
                ((h21.m3) ((com.tencent.mm.plugin.appbrand.service.z4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.z4.class))).fa(str, new wv(this));
            } else {
                setAttrNickname(b5VarDa);
            }
        }
        SnsMethodCalculate.markEndTimeMs("setWeappUsername", "com.tencent.mm.plugin.sns.ui.SnsWeappView");
    }

    public SnsWeappView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f157895d = R.string.f46586a00;
        com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.eci, this);
        View viewFindViewById = findViewById(R.id.u5z);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f157896e = (TextView) viewFindViewById;
    }

    public SnsWeappView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f157895d = R.string.f46586a00;
        com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.eci, this);
        View viewFindViewById = findViewById(R.id.u5z);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f157896e = (TextView) viewFindViewById;
    }
}

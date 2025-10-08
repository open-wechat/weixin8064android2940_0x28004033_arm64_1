package vv3;

import android.view.View;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.w2;
import com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public abstract class d {

    /* renamed from: a */
    public int f386957a;

    /* renamed from: b */
    public int f386958b;

    /* renamed from: c */
    public CardLayoutManager f386959c;

    /* renamed from: d */
    public int f386960d;

    public abstract void a(View view);

    public abstract void b(int i16, float f16, View view, int i17, int i18, int i19);

    public abstract boolean c(w2 w2Var, e3 e3Var, int i16, int i17);

    public abstract float d();

    public CardLayoutManager e() {
        SnsMethodCalculate.markStartTimeMs("getLayoutManager", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager$LayoutHelper");
        CardLayoutManager cardLayoutManager = this.f386959c;
        SnsMethodCalculate.markEndTimeMs("getLayoutManager", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager$LayoutHelper");
        return cardLayoutManager;
    }
}

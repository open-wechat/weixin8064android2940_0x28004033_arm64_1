package com.tencent.mm.ui.anim;

import android.content.res.Resources;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import fw4.u;
import fw4.v;
import fw4.w;
import fw4.x;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/ui/anim/RepairerSharedElementDemo3;", "Lcom/tencent/mm/ui/anim/RepairerSharedElementDemo2;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class RepairerSharedElementDemo3 extends RepairerSharedElementDemo2 {

    /* renamed from: o, reason: collision with root package name */
    public final g f185566o = h.a(new w(this));

    /* renamed from: p, reason: collision with root package name */
    public final g f185567p = h.a(new u(this));

    /* renamed from: q, reason: collision with root package name */
    public final g f185568q = h.a(new v(this));

    @Override // com.tencent.mm.ui.anim.RepairerSharedElementDemo2
    public void N6(List dataList) {
        o.g(dataList, "dataList");
        ((ImageView) ((n) this.f185567p).getValue()).setImageResource(((Number) dataList.get(0)).intValue());
        ((ImageView) ((n) this.f185568q).getValue()).setImageResource(((Number) dataList.get(1)).intValue());
    }

    @Override // com.tencent.mm.ui.anim.RepairerSharedElementDemo2
    public void O6(int i16) {
        List listL6 = L6(2);
        N6(listL6);
        RepairerSharedElementDemo2.f185559n = listL6;
    }

    @Override // com.tencent.mm.ui.anim.RepairerSharedElementDemo2, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bpf;
    }

    @Override // com.tencent.mm.ui.anim.RepairerSharedElementDemo2, com.tencent.mm.ui.MMActivity
    public void initView() {
    }

    @Override // com.tencent.mm.ui.anim.RepairerSharedElementDemo2, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        setMMTitle("SharedElementDemo3");
        O6(2);
        ((LinearLayout) ((n) this.f185566o).getValue()).setOnClickListener(new x(this));
    }
}

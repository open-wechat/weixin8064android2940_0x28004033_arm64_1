package com.tencent.mm.ui.anim;

import android.content.res.Resources;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import fw4.a0;
import fw4.b0;
import fw4.c0;
import fw4.d0;
import fw4.y;
import fw4.z;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/ui/anim/RepairerSharedElementDemo4;", "Lcom/tencent/mm/ui/anim/RepairerSharedElementDemo2;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class RepairerSharedElementDemo4 extends RepairerSharedElementDemo2 {

    /* renamed from: o, reason: collision with root package name */
    public final g f185569o = h.a(new c0(this));

    /* renamed from: p, reason: collision with root package name */
    public final g f185570p = h.a(new y(this));

    /* renamed from: q, reason: collision with root package name */
    public final g f185571q = h.a(new z(this));

    /* renamed from: r, reason: collision with root package name */
    public final g f185572r = h.a(new a0(this));

    /* renamed from: s, reason: collision with root package name */
    public final g f185573s = h.a(new b0(this));

    @Override // com.tencent.mm.ui.anim.RepairerSharedElementDemo2
    public void N6(List dataList) {
        o.g(dataList, "dataList");
        ((ImageView) ((n) this.f185570p).getValue()).setImageResource(((Number) dataList.get(0)).intValue());
        ((ImageView) ((n) this.f185571q).getValue()).setImageResource(((Number) dataList.get(1)).intValue());
        ((ImageView) ((n) this.f185572r).getValue()).setImageResource(((Number) dataList.get(2)).intValue());
        ((ImageView) ((n) this.f185573s).getValue()).setImageResource(((Number) dataList.get(3)).intValue());
    }

    @Override // com.tencent.mm.ui.anim.RepairerSharedElementDemo2
    public void O6(int i16) {
        List listL6 = L6(i16);
        N6(listL6);
        RepairerSharedElementDemo2.f185559n = listL6;
    }

    @Override // com.tencent.mm.ui.anim.RepairerSharedElementDemo2, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bpg;
    }

    @Override // com.tencent.mm.ui.anim.RepairerSharedElementDemo2, com.tencent.mm.ui.MMActivity
    public void initView() {
    }

    @Override // com.tencent.mm.ui.anim.RepairerSharedElementDemo2, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        setMMTitle("SharedElementDemo4");
        O6(4);
        ((LinearLayout) ((n) this.f185569o).getValue()).setOnClickListener(new d0(this));
    }
}

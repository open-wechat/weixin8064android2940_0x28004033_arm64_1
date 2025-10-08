package rq0;

import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes6.dex */
public final class mb implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pb f348154d;

    public mb(pb pbVar) {
        this.f348154d = pbVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Boolean bool = (Boolean) obj;
        gb gbVar = (gb) this.f348154d.N3(gb.class);
        kotlin.jvm.internal.o.d(bool);
        boolean zBooleanValue = bool.booleanValue();
        WeImageView weImageView = gbVar.D;
        if (weImageView == null) {
            kotlin.jvm.internal.o.o("recoverButton");
            throw null;
        }
        weImageView.setEnabled(zBooleanValue);
        WeImageView weImageView2 = gbVar.D;
        if (weImageView2 != null) {
            weImageView2.setIconColor(zBooleanValue ? ((Number) ((oh5.n) gbVar.P).getValue()).intValue() : ((Number) ((oh5.n) gbVar.Q).getValue()).intValue());
        } else {
            kotlin.jvm.internal.o.o("recoverButton");
            throw null;
        }
    }
}

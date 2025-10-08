package j04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ g0 f275376d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(g0 g0Var) {
        super(0);
        this.f275376d = g0Var;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter$mHelper$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter$mHelper$2");
        g0 g0Var = this.f275376d;
        g0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("initSnsAlbumAdapterHelper", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
        z zVar = new z(g0Var);
        String strX = g0Var.x();
        SnsMethodCalculate.markStartTimeMs("isMySelf", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterBase");
        boolean zB = kotlin.jvm.internal.o.b(rg0.j1.u().d().l(2, null), g0Var.x());
        SnsMethodCalculate.markEndTimeMs("isMySelf", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterBase");
        l0 l0Var = new l0(g0Var.f275413f, zVar, strX, zB);
        SnsMethodCalculate.markEndTimeMs("initSnsAlbumAdapterHelper", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter$mHelper$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter$mHelper$2");
        return l0Var;
    }
}

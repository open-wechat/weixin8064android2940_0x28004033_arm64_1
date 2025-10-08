package com.tencent.mm.plugin.luckymoney.ui;

import com.tencent.mm.R;
import com.tencent.mm.ui.vas.VASActivity;
import java.util.Set;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeItemDetailUINew;", "Lcom/tencent/mm/ui/vas/VASActivity;", "<init>", "()V", "plugin-wxpay_release"}, k = 1, mv = {1, 9, 0})
@rg0.a2
@tw4.a(7)
@p55.d(0)
/* loaded from: classes10.dex */
public final class LuckyMoneyPickEnvelopeItemDetailUINew extends VASActivity {

    /* renamed from: e, reason: collision with root package name */
    public boolean f137844e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f137845f;

    /* renamed from: g, reason: collision with root package name */
    public String f137846g;

    /* renamed from: i, reason: collision with root package name */
    public String f137848i;

    /* renamed from: o, reason: collision with root package name */
    public int f137851o;

    /* renamed from: p, reason: collision with root package name */
    public int f137852p;

    /* renamed from: q, reason: collision with root package name */
    public int f137853q;

    /* renamed from: r, reason: collision with root package name */
    public int f137854r;

    /* renamed from: h, reason: collision with root package name */
    public Integer f137847h = 0;

    /* renamed from: m, reason: collision with root package name */
    public int f137849m = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 213);

    /* renamed from: n, reason: collision with root package name */
    public int f137850n = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, com.tencent.mm.plugin.appbrand.jsapi.nfc.t.CTRL_INDEX);

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, R.anim.b_);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f45282bv1;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return ph5.z.y0(new Class[]{ak.class, ok.class, lk.class, pk.class, ek.class});
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0637  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0643  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0936  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x0bb8  */
    /* JADX WARN: Removed duplicated region for block: B:468:0x0c9f A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:489:0x0ccf  */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35, types: [android.view.View$OnTouchListener, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v84 */
    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r38) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 3411
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPickEnvelopeItemDetailUINew.onCreate(android.os.Bundle):void");
    }
}

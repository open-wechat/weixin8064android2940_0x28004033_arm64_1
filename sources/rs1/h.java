package rs1;

import com.tencent.mm.ui.widget.dialog.y0;

/* loaded from: classes9.dex */
public class h implements y0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int[] f348942d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f348943e;

    public h(int[] iArr, k kVar) {
        this.f348942d = iArr;
        this.f348943e = kVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public void onDismiss() {
        k kVar;
        if (this.f348942d[0] == 1 || (kVar = this.f348943e) == null) {
            return;
        }
        kVar.a();
    }
}

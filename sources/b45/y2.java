package b45;

import android.graphics.Bitmap;
import com.tencent.mm.ui.transmit.SelectConversationUI;

/* loaded from: classes7.dex */
public class y2 implements wt0.u {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r7 f12475d;

    public y2(SelectConversationUI selectConversationUI, r7 r7Var) {
        this.f12475d = r7Var;
    }

    @Override // wt0.u
    public void b() {
        this.f12475d.a();
    }

    @Override // wt0.u
    public void d() {
    }

    @Override // wt0.i0
    public String key() {
        return zc1.l0.a(this);
    }

    @Override // wt0.u
    public void onBitmapLoaded(Bitmap bitmap) {
        this.f12475d.a();
    }
}

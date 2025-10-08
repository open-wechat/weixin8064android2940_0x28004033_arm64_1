package le;

import android.widget.EditText;
import com.tencent.mm.plugin.appbrand.widget.input.j2;

/* loaded from: classes12.dex */
public final class g implements j2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f297895d;

    public g(m mVar) {
        this.f297895d = mVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.j2
    public void a(boolean z16) {
        m mVar = this.f297895d;
        e eVarA = mVar.a(null);
        if (eVarA != null) {
            EditText editText = mVar.f297905d;
            if (editText != null) {
                if (z16) {
                    eVarA.h(editText);
                } else {
                    eVarA.f(editText);
                }
            }
            eVarA.d(z16 ? mVar.f297908g : 0);
        }
        mVar.e(null);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.j2
    public void d(int i16) {
        int i17;
        m mVar = this.f297895d;
        boolean z16 = (i16 == 0 || (i17 = mVar.f297908g) == 0 || i16 == i17) ? false : true;
        mVar.f297908g = i16;
        if (z16) {
            mVar.e(null);
        }
        e eVarA = mVar.a(null);
        if (eVarA != null) {
            eVarA.d(i16);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.j2
    public int getHeight() {
        return this.f297895d.f297908g;
    }
}

package mi4;

import ci4.m;
import ci4.q;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import java.lang.ref.WeakReference;
import ki4.c0;
import kotlin.jvm.internal.o;
import li4.j;

/* loaded from: classes9.dex */
public final class b extends q {

    /* renamed from: b */
    public final WeakReference f305559b;

    /* renamed from: c */
    public final j f305560c;

    /* renamed from: d */
    public final c0 f305561d;

    /* renamed from: e */
    public final m f305562e;

    /* JADX WARN: Illegal instructions before constructor call */
    public b(WeakReference settingDelete, j delegate, c0 data) {
        o.g(settingDelete, "settingDelete");
        o.g(delegate, "delegate");
        o.g(data, "data");
        m mVar = m.f23930p;
        super(mVar);
        this.f305559b = settingDelete;
        this.f305560c = delegate;
        this.f305561d = data;
        this.f305562e = mVar;
    }

    @Override // ci4.j
    public int a() {
        return this.f305561d.f290359d ? 1 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00f4  */
    @Override // ci4.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(androidx.recyclerview.widget.h3 r18) {
        /*
            Method dump skipped, instructions count: 341
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: mi4.b.b(androidx.recyclerview.widget.h3):void");
    }

    public final void c(MMSwitchBtn mMSwitchBtn, String str) {
        if (mMSwitchBtn == null) {
            return;
        }
        String string = mMSwitchBtn.f197967x ? mMSwitchBtn.getContext().getString(R.string.jnq) : mMSwitchBtn.getContext().getString(R.string.jo0);
        o.d(string);
        mMSwitchBtn.setContentDescription(str + ' ' + string);
    }

    @Override // ci4.q, ci4.n
    public m getType() {
        return this.f305562e;
    }

    @Override // gi4.g
    public String v() {
        StringBuilder sb6 = new StringBuilder("[setting-item]-");
        c0 c0Var = this.f305561d;
        sb6.append(c0Var.f290358c);
        sb6.append('-');
        sb6.append(c0Var.d());
        return sb6.toString();
    }

    @Override // gi4.g
    public void w() {
        this.f305561d.w();
    }
}

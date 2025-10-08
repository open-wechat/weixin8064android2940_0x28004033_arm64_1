package ko1;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanAllMessagesUI;
import nt0.o7;

/* loaded from: classes.dex */
public final class b0 implements o7 {

    /* renamed from: a */
    public final /* synthetic */ CleanAllMessagesUI f291835a;

    /* renamed from: b */
    public final /* synthetic */ TextView f291836b;

    /* renamed from: c */
    public final /* synthetic */ View f291837c;

    /* renamed from: d */
    public final /* synthetic */ View f291838d;

    /* renamed from: e */
    public final /* synthetic */ View f291839e;

    /* renamed from: f */
    public final /* synthetic */ TextView f291840f;

    /* renamed from: g */
    public final /* synthetic */ TextView f291841g;

    public b0(CleanAllMessagesUI cleanAllMessagesUI, TextView textView, View view, View view2, View view3, TextView textView2, TextView textView3) {
        this.f291835a = cleanAllMessagesUI;
        this.f291836b = textView;
        this.f291837c = view;
        this.f291838d = view2;
        this.f291839e = view3;
        this.f291840f = textView2;
        this.f291841g = textView3;
    }

    @Override // nt0.o7
    public void b(int i16, int i17) throws InterruptedException {
        ho1.l0.f(2, this.f291835a.f90265e);
        if (i17 <= 0) {
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).B(new a0(this.f291836b, this.f291835a, i16, i17));
    }

    @Override // nt0.o7
    public void c(boolean z16) throws InterruptedException {
        if (z16) {
            ho1.l0.g(0, null, 2, null);
        }
        ((rd5.t0) rd5.t0.f344539d).B(new z(this.f291835a, this.f291837c, this.f291838d, this.f291839e, z16, this.f291840f, this.f291841g));
    }
}

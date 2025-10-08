package y42;

import android.graphics.Bitmap;
import android.view.View;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes2.dex */
public final class l2 implements oj0.e {

    /* renamed from: a */
    public final /* synthetic */ View f429637a;

    /* renamed from: b */
    public final /* synthetic */ WeImageView f429638b;

    /* renamed from: c */
    public final /* synthetic */ k0 f429639c;

    /* renamed from: d */
    public final /* synthetic */ int f429640d;

    public l2(View view, WeImageView weImageView, k0 k0Var, int i16) {
        this.f429637a = view;
        this.f429638b = weImageView;
        this.f429639c = k0Var;
        this.f429640d = i16;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        t2 t2Var = t2.f429717a;
        View view = this.f429637a;
        boolean z16 = bitmap != null;
        int i16 = this.f429640d;
        WeImageView iconView = this.f429638b;
        kotlin.jvm.internal.o.g(iconView, "iconView");
        k0 cache = this.f429639c;
        kotlin.jvm.internal.o.g(cache, "cache");
        ah0.v.V(new k1(iconView, z16, i16, view, cache));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.JumperUtils", "loadLinkIcon resource :" + bitmap, null);
    }
}

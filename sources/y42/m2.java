package y42;

import android.view.View;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes2.dex */
public final class m2 implements oj0.a {

    /* renamed from: a */
    public final /* synthetic */ View f429650a;

    /* renamed from: b */
    public final /* synthetic */ WeImageView f429651b;

    /* renamed from: c */
    public final /* synthetic */ k0 f429652c;

    /* renamed from: d */
    public final /* synthetic */ int f429653d;

    public m2(View view, WeImageView weImageView, k0 k0Var, int i16) {
        this.f429650a = view;
        this.f429651b = weImageView;
        this.f429652c = k0Var;
        this.f429653d = i16;
    }

    @Override // oj0.a
    public final void a(boolean z16, Object[] objArr) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.JumperUtils", "loadLinkIcon success :" + z16, null);
        t2 t2Var = t2.f429717a;
        View view = this.f429650a;
        int i16 = this.f429653d;
        WeImageView iconView = this.f429651b;
        kotlin.jvm.internal.o.g(iconView, "iconView");
        k0 cache = this.f429652c;
        kotlin.jvm.internal.o.g(cache, "cache");
        ah0.v.V(new k1(iconView, z16, i16, view, cache));
    }
}

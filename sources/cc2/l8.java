package cc2;

import android.content.res.Resources;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.widget.ji;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class l8 {

    /* renamed from: a */
    public final kotlinx.coroutines.x0 f22421a;

    /* renamed from: b */
    public com.tencent.mm.plugin.finder.live.widget.w3 f22422b;

    /* renamed from: c */
    public ji f22423c;

    /* renamed from: d */
    public i6 f22424d;

    /* renamed from: e */
    public final List f22425e;

    /* renamed from: f */
    public final List f22426f;

    /* renamed from: g */
    public final tw4.t4 f22427g;

    /* renamed from: h */
    public final tw4.t4 f22428h;

    /* renamed from: i */
    public final /* synthetic */ p8 f22429i;

    public l8(p8 p8Var, f8 postDep, kotlinx.coroutines.x0 mainScope) {
        kotlin.jvm.internal.o.g(postDep, "postDep");
        kotlin.jvm.internal.o.g(mainScope, "mainScope");
        this.f22429i = p8Var;
        this.f22421a = mainScope;
        this.f22425e = new ArrayList();
        this.f22426f = new ArrayList();
        this.f22427g = new j8(this);
        this.f22428h = new k8(this);
    }

    public final void a(dc2.g gVar) {
        ((ArrayList) this.f22426f).add(gVar);
        dc2.e eVar = this.f22429i.f22529h;
        if (eVar != null) {
            eVar.a(gVar);
        }
    }

    public final void b() throws Resources.NotFoundException {
        i6 i6Var = this.f22424d;
        p8 p8Var = this.f22429i;
        if (i6Var == null) {
            this.f22424d = new i6(p8Var.f22521d, p8Var.h());
        }
        i6 i6Var2 = this.f22424d;
        if (i6Var2 != null) {
            i6Var2.f22331m.setVisibility(8);
            i6Var2.f22326h.setVisibility(8);
        }
        i6 i6Var3 = this.f22424d;
        if (i6Var3 != null) {
            int color = p8Var.f22521d.getResources().getColor(R.color.Link_100);
            TextView textView = i6Var3.a().f125228u;
            if (textView != null) {
                textView.setTextColor(color);
            }
        }
        i6 i6Var4 = this.f22424d;
        if (i6Var4 != null) {
            i6Var4.f22334p = new g8(this);
        }
        if (i6Var4 != null) {
            i6Var4.f22335q = new h8(this);
        }
        if (i6Var4 != null) {
            i6Var4.f22329k.f22137e = this.f22427g;
        }
        if (i6Var4 != null) {
            i6Var4.f22330l.f22137e = this.f22428h;
        }
        if (i6Var4 != null) {
            i6Var4.a().f125225r = new i8(p8Var, this);
        }
        i6 i6Var5 = this.f22424d;
        if (i6Var5 != null) {
            i6Var5.d();
        }
    }

    public final b32.s1 c() {
        return ((zd2.v0) this.f22429i.f22517b.a(zd2.v0.class)).B4;
    }
}

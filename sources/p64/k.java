package p64;

import android.widget.ImageView;
import com.tencent.mm.R;
import java.lang.ref.WeakReference;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final e64.o1 f325360a;

    /* renamed from: b, reason: collision with root package name */
    public final s44.d f325361b;

    /* renamed from: c, reason: collision with root package name */
    public final s44.b f325362c;

    /* renamed from: d, reason: collision with root package name */
    public final b64.f f325363d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f325364e;

    /* renamed from: f, reason: collision with root package name */
    public final WeakReference f325365f;

    public k(ImageView iv5, e64.o1 o1Var, s44.d iconType, s44.b iconColor, b64.f fVar, boolean z16) {
        kotlin.jvm.internal.o.g(iv5, "iv");
        kotlin.jvm.internal.o.g(iconType, "iconType");
        kotlin.jvm.internal.o.g(iconColor, "iconColor");
        this.f325360a = o1Var;
        this.f325361b = iconType;
        this.f325362c = iconColor;
        this.f325363d = fVar;
        this.f325364e = z16;
        this.f325365f = new WeakReference(iv5);
    }

    public final e64.g0 a() {
        e64.g0 g0VarG;
        e64.o1 o1Var = this.f325360a;
        if (o1Var != null && (g0VarG = g0.g(o1Var)) != null) {
            return g0VarG;
        }
        b64.f fVar = this.f325363d;
        e64.o0 o0VarX = fVar != null ? ja0.i0.x(fVar, false, 1, null) : null;
        if (o0VarX == null) {
            return null;
        }
        if (this.f325364e) {
            e64.x xVarE = b64.c.e(o0VarX);
            if (xVarE != null) {
                return g0.f(xVarE);
            }
            return null;
        }
        LinkedList linkedList = o0VarX.f219269m;
        if (linkedList != null) {
            return g0.h(linkedList);
        }
        return null;
    }

    public final void b(String str, boolean z16) {
        ImageView imageView = (ImageView) this.f325365f.get();
        if (imageView == null) {
            return;
        }
        if (str == null || wk5.n0.K(str)) {
            return;
        }
        imageView.setTag(R.id.nwm, str);
        f0.f325331a.Z(str, new j(this, str, z16));
    }
}

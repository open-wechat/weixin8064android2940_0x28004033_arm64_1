package vj1;

import android.graphics.Bitmap;
import android.util.Pair;
import com.tencent.mm.pluginsdk.ui.p1;
import com.tencent.mm.pluginsdk.ui.q1;
import com.tencent.mm.pluginsdk.ui.t1;
import com.tencent.mm.storage.d3;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import rj1.z0;
import rt.e0;
import uj1.r;
import uj1.t;

/* loaded from: classes9.dex */
public final class g implements p1, q1 {

    /* renamed from: d */
    public final p1 f383371d;

    /* renamed from: e */
    public final List f383372e;

    public g(p1 wxAvatarDrawableLoader) {
        kotlin.jvm.internal.o.g(wxAvatarDrawableLoader, "wxAvatarDrawableLoader");
        this.f383371d = wxAvatarDrawableLoader;
        this.f383372e = new ArrayList();
    }

    @Override // com.tencent.mm.pluginsdk.ui.p1
    public Bitmap A6() {
        Bitmap bitmapA6 = this.f383371d.A6();
        kotlin.jvm.internal.o.f(bitmapA6, "getDefaultBitmap(...)");
        return bitmapA6;
    }

    @Override // com.tencent.mm.pluginsdk.ui.p1
    public void Q4(t1 drawable) {
        kotlin.jvm.internal.o.g(drawable, "drawable");
        if (drawable instanceof e0) {
            String str = drawable.f180886m;
            kotlin.jvm.internal.o.f(str, "getTag(...)");
            Pair pairB = b(str);
            Boolean bool = (Boolean) pairB.second;
            String str2 = (String) pairB.first;
            kotlin.jvm.internal.o.d(bool);
            if (!bool.booleanValue()) {
                drawable.f180888o = new f(str2, drawable);
                this.f383371d.Q4(drawable);
            } else {
                ((ArrayList) this.f383372e).add(new WeakReference(drawable));
            }
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.q1
    public boolean a(String tag) {
        kotlin.jvm.internal.o.g(tag, "tag");
        return !d3.D3(z0.ga().G0(tag));
    }

    public final Pair b(String str) {
        if (d3.D3(str)) {
            return new Pair(str, Boolean.TRUE);
        }
        String strG0 = z0.ga().G0(str);
        return new Pair(strG0, Boolean.valueOf(d3.D3(strG0)));
    }

    @Override // com.tencent.mm.pluginsdk.ui.p1
    public Bitmap e0(String tag) {
        kotlin.jvm.internal.o.g(tag, "tag");
        Pair pairB = b(tag);
        Object second = pairB.second;
        kotlin.jvm.internal.o.f(second, "second");
        if (((Boolean) second).booleanValue()) {
            return e9(tag, 0, 0, 0);
        }
        return this.f383371d.e0((String) pairB.first);
    }

    @Override // com.tencent.mm.pluginsdk.ui.p1
    public Bitmap e9(String tag, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(tag, "tag");
        if (!d3.D3(tag)) {
            return this.f383371d.e9(tag, i16, i17, i18);
        }
        uj1.k kVar = uj1.k.f373408a;
        xj1.a aVarA = kVar.a(tag);
        if (aVarA != null) {
            Bitmap bitmap = (Bitmap) k.f383378a.a(new a(aVarA.field_headImgUrl)).e();
            if (bitmap != null && !bitmap.isRecycled()) {
                return bitmap;
            }
        }
        e eVar = new e(this, tag);
        if (tag.length() == 0) {
            r.b(eVar, false, null, 2, null);
        } else {
            xj1.a aVarA2 = kVar.a(tag);
            if (aVarA2 != null) {
                eVar.a(true, aVarA2);
            } else {
                if (!(tag.length() == 0) && ((t) ((oh5.n) uj1.k.f373409b).getValue()).a(tag, Boolean.TRUE)) {
                    kVar.c().putIfAbsent(tag, eVar);
                } else {
                    r.b(eVar, false, null, 2, null);
                }
            }
        }
        return null;
    }

    @Override // com.tencent.mm.pluginsdk.ui.p1
    public Bitmap loadBitmap(String tag) {
        kotlin.jvm.internal.o.g(tag, "tag");
        Pair pairB = b(tag);
        Object second = pairB.second;
        kotlin.jvm.internal.o.f(second, "second");
        if (((Boolean) second).booleanValue()) {
            return e9(tag, 0, 0, 0);
        }
        return this.f383371d.loadBitmap((String) pairB.first);
    }
}

package ub2;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import com.tencent.mm.pluginsdk.ui.span.d0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import kotlinx.coroutines.flow.p2;
import yj2.l0;
import zd2.b2;

/* loaded from: classes3.dex */
public final class g implements oj0.e {

    /* renamed from: a */
    public final /* synthetic */ l0 f371826a;

    /* renamed from: b */
    public final /* synthetic */ String f371827b;

    /* renamed from: c */
    public final /* synthetic */ d0 f371828c;

    /* renamed from: d */
    public final /* synthetic */ int f371829d;

    /* renamed from: e */
    public final /* synthetic */ boolean f371830e;

    /* renamed from: f */
    public final /* synthetic */ tb2.e f371831f;

    /* renamed from: g */
    public final /* synthetic */ uo.h f371832g;

    public g(l0 l0Var, String str, d0 d0Var, int i16, boolean z16, tb2.e eVar, uo.h hVar) {
        this.f371826a = l0Var;
        this.f371827b = str;
        this.f371828c = d0Var;
        this.f371829d = i16;
        this.f371830e = z16;
        this.f371831f = eVar;
        this.f371832g = hVar;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        l0 l0Var = this.f371826a;
        Object tag = l0Var.f437330d.getTag();
        String str = this.f371827b;
        boolean zB = kotlin.jvm.internal.o.b(tag, str);
        View view = l0Var.f437330d;
        if (!zB) {
            m2.e("DanmakuItemGift", "loadGift error tag:" + view.getTag() + ",request id:" + str, null);
            return;
        }
        if (bitmap == null) {
            m2.j("DanmakuItemGift", "loadGift resource is null!", null);
            return;
        }
        BitmapDrawable bitmapDrawable = new BitmapDrawable(view.getContext().getResources(), bitmap);
        oh5.g gVar = j.f371839a;
        oh5.g gVar2 = j.f371839a;
        bitmapDrawable.setBounds(0, 0, ((Number) ((oh5.n) gVar2).getValue()).intValue(), ((Number) ((oh5.n) gVar2).getValue()).intValue());
        y45.n nVar2 = new y45.n(bitmapDrawable, 1);
        int i16 = this.f371829d;
        d0 d0Var = this.f371828c;
        d0Var.b(nVar2, i16, i16 + 1, 33);
        l0Var.f437334h.setText(d0Var);
        if (this.f371830e) {
            b2 b2Var = (b2) this.f371831f.a(b2.class);
            uo.h obj2 = this.f371832g;
            kotlin.jvm.internal.o.g(obj2, "obj");
            ((p2) b2Var.B).e(obj2);
        }
        String str2 = z.f182616a;
    }
}

package s74;

import android.graphics.Bitmap;
import android.view.View;
import com.tencent.mm.R;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f353546d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f353547e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bitmap f353548f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m0 f353549g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ qa0.r f353550h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(String str, View view, Bitmap bitmap, m0 m0Var, qa0.r rVar) {
        super(0);
        this.f353546d = str;
        this.f353547e = view;
        this.f353548f = bitmap;
        this.f353549g = m0Var;
        this.f353550h = rVar;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16;
        View view = this.f353547e;
        Objects.toString(view != null ? view.getTag(R.id.f43490o93) : null);
        Bitmap bitmap = this.f353548f;
        Objects.toString(bitmap);
        boolean zB = kotlin.jvm.internal.o.b(view != null ? view.getTag(R.id.f43490o93) : null, this.f353546d);
        qa0.r rVar = this.f353550h;
        if (zB) {
            this.f353549g.getClass();
            ah0.v.V(new j0(bitmap, view));
            if (rVar != null) {
                z16 = (bitmap == null || bitmap.isRecycled()) ? false : true;
                di5.l lVar = ((i0) rVar).f353605a;
                if (lVar != null) {
                    lVar.invoke(Boolean.valueOf(z16));
                }
            }
        } else if (rVar != null) {
            z16 = view == null;
            di5.l lVar2 = ((i0) rVar).f353605a;
            if (lVar2 != null) {
                lVar2.invoke(Boolean.valueOf(z16));
            }
        }
        return oh5.f0.f319900a;
    }
}

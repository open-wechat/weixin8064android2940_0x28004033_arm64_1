package mj2;

import com.tencent.mm.ui.widget.imageview.WeImageView;
import kotlin.jvm.internal.q;
import mj0.n;
import oh5.f0;

/* loaded from: classes2.dex */
public final class c extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f305603d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f305604e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(n nVar, int i16) {
        super(0);
        this.f305603d = nVar;
        this.f305604e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        n nVar = this.f305603d;
        Object objA = nVar != null ? nVar.a() : null;
        if (objA instanceof WeImageView) {
            WeImageView weImageView = (WeImageView) objA;
            weImageView.setLayerPaint(null);
            weImageView.setIconColor(this.f305604e);
        }
        return f0.f319900a;
    }
}

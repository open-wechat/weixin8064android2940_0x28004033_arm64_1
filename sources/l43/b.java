package l43;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.EdgeEffect;
import com.tencent.mm.xcompat.recyclerview.widget.RecyclerView;
import com.tencent.mm.xcompat.recyclerview.widget.y1;

/* loaded from: classes12.dex */
public final class b extends EdgeEffect {

    /* renamed from: a */
    public final /* synthetic */ int f295697a;

    /* renamed from: b */
    public final /* synthetic */ c f295698b;

    /* renamed from: c */
    public final /* synthetic */ RecyclerView f295699c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(int i16, c cVar, RecyclerView recyclerView, Context context) {
        super(context);
        this.f295697a = i16;
        this.f295698b = cVar;
        this.f295699c = recyclerView;
    }

    public final void a(float f16) {
        c cVar = this.f295698b;
        cVar.getClass();
        int i16 = this.f295697a == 0 ? 1 : -1;
        ((u) cVar).getClass();
        RecyclerView recyclerView = this.f295699c;
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        float width = recyclerView.getWidth() * f16 * 0.3f * i16;
        int childCount = recyclerView.getChildCount();
        for (int i17 = 0; i17 < childCount; i17++) {
            y1 y1VarJ = recyclerView.J(recyclerView.getChildAt(i17));
            kotlin.jvm.internal.o.e(y1VarJ, "null cannot be cast to non-null type com.tencent.mm.plugin.media.adapter.MediaBaseViewHolder");
            q qVar = (q) y1VarJ;
            View view = qVar.A;
            if (view.isShown()) {
                n4.t tVar = qVar.D;
                if (tVar != null) {
                    tVar.c();
                }
                view.setTranslationX(view.getTranslationX() + width);
            }
        }
    }

    @Override // android.widget.EdgeEffect
    public boolean draw(Canvas canvas) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        setSize(0, 0);
        return super.draw(canvas);
    }

    @Override // android.widget.EdgeEffect
    public void onAbsorb(int i16) {
        super.onAbsorb(i16);
        c cVar = this.f295698b;
        cVar.getClass();
        int i17 = this.f295697a == 0 ? 1 : -1;
        cVar.getClass();
        float f16 = i16 * 0.3f * i17;
        RecyclerView recyclerView = this.f295699c;
        int childCount = recyclerView.getChildCount();
        for (int i18 = 0; i18 < childCount; i18++) {
            y1 y1VarJ = recyclerView.J(recyclerView.getChildAt(i18));
            kotlin.jvm.internal.o.e(y1VarJ, "null cannot be cast to non-null type T of com.tencent.mm.plugin.media.adapter.BaseEdgeEffectFactory");
            n4.t tVar = ((q) ((a) y1VarJ)).D;
            if (tVar != null) {
                tVar.f308622a = f16;
                tVar.d();
            }
        }
    }

    @Override // android.widget.EdgeEffect
    public void onPull(float f16, float f17) {
        super.onPull(f16, f17);
        a(f16);
    }

    @Override // android.widget.EdgeEffect
    public void onRelease() {
        n4.t tVar;
        super.onRelease();
        finish();
        if (isFinished()) {
            RecyclerView recyclerView = this.f295699c;
            int childCount = recyclerView.getChildCount();
            for (int i16 = 0; i16 < childCount; i16++) {
                y1 y1VarJ = recyclerView.J(recyclerView.getChildAt(i16));
                a aVar = y1VarJ instanceof a ? (a) y1VarJ : null;
                if (aVar != null && (tVar = ((q) aVar).D) != null) {
                    tVar.d();
                }
            }
        }
    }

    @Override // android.widget.EdgeEffect
    public void onPull(float f16) {
        super.onPull(f16);
        a(f16);
    }
}

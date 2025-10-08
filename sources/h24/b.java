package h24;

import android.view.View;

/* loaded from: classes4.dex */
public final class b extends e {

    /* renamed from: d */
    public final /* synthetic */ f f258531d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(f fVar, View view) {
        super(fVar, view);
        kotlin.jvm.internal.o.g(view, "view");
        this.f258531d = fVar;
    }

    @Override // h24.e
    public void h(int i16) {
        this.itemView.setOnClickListener(new a(this.f258531d));
    }
}

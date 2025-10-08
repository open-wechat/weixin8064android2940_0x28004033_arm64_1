package wm;

import android.view.View;
import c75.s0;

/* loaded from: classes9.dex */
public class j extends s0 {
    /* JADX WARN: Illegal instructions before constructor call */
    public j(View itemView, q5.a aVar, int i16, kotlin.jvm.internal.i iVar) {
        aVar = (i16 & 2) != 0 ? null : aVar;
        kotlin.jvm.internal.o.g(itemView, "itemView");
        super(itemView, aVar);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(View itemView, q5.a aVar) {
        super(itemView, aVar);
        kotlin.jvm.internal.o.g(itemView, "itemView");
    }
}

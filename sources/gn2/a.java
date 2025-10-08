package gn2;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import kotlin.jvm.internal.q;

/* loaded from: classes2.dex */
public final class a extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ m f254672d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(m mVar) {
        super(0);
        this.f254672d = mVar;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f254672d.f254685a.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        return (AppCompatActivity) context;
    }
}

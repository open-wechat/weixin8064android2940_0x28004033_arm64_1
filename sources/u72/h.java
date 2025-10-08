package u72;

import android.widget.TextView;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes.dex */
public final class h extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f370735d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(TextView textView) {
        super(1);
        this.f370735d = textView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        this.f370735d.setEnabled(((Boolean) obj).booleanValue());
        return f0.f319900a;
    }
}

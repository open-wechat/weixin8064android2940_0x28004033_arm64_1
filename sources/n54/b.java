package n54;

import android.widget.EditText;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes6.dex */
public final class b extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditText f309028d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f309029e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(EditText editText, c cVar) {
        super(0);
        this.f309028d = editText;
        this.f309029e = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        this.f309028d.removeTextChangedListener(this.f309029e);
        return f0.f319900a;
    }
}

package h13;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import kotlin.jvm.internal.o;
import oh5.n;

/* loaded from: classes.dex */
public final class b extends rb3.a {

    /* renamed from: d */
    public final oh5.g f258050d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f258050d = oh5.h.a(new a(this, activity));
    }

    @Override // rb3.a
    public qb3.f I3() {
        return (f13.c) ((n) this.f258050d).getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
    }
}

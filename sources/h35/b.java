package h35;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import qb3.f;
import r25.i;

/* loaded from: classes.dex */
public final class b extends rb3.a {

    /* renamed from: d, reason: collision with root package name */
    public final g f258855d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f258855d = h.a(new a(activity));
    }

    @Override // rb3.a
    public f I3() {
        return (i) ((n) this.f258855d).getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
    }
}

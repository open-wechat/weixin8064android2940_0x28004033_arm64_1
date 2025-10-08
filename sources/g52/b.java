package g52;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.c1;
import com.tencent.mm.ui.component.UIComponent;
import d05.z;
import f52.d;
import kotlin.jvm.internal.o;
import pp2.y4;

/* loaded from: classes2.dex */
public final class b extends UIComponent implements y4 {

    /* renamed from: d, reason: collision with root package name */
    public long f236148d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
    }

    public final d B3() {
        Activity context = getContext();
        o.g(context, "context");
        z zVar = z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        c1 c1VarA = zVar.a((AppCompatActivity) context).a(d.class);
        o.f(c1VarA, "get(...)");
        return (d) c1VarA;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Fragment fragment) {
        super(fragment);
        o.g(fragment, "fragment");
    }
}

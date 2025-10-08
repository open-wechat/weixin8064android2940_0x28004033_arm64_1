package i12;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public abstract class b extends MMBaseAccessibilityConfig {

    /* renamed from: d, reason: collision with root package name */
    public static final a f266201d = new a(null);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
    }
}

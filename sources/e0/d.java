package e0;

import android.content.Context;
import android.content.Intent;
import androidx.activity.result.ActivityResult;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class d extends b {
    @Override // e0.b
    public Intent a(Context context, Object obj) {
        Intent input = (Intent) obj;
        o.g(context, "context");
        o.g(input, "input");
        return input;
    }

    @Override // e0.b
    public Object c(int i16, Intent intent) {
        return new ActivityResult(i16, intent);
    }
}

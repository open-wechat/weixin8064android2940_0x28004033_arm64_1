package com.tencent.mm.ui;

import android.content.Context;
import androidx.window.embedding.SplitController;
import com.tencent.mm.R;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/ui/SplitWindowInitializer;", "Lk5/b;", "Landroidx/window/embedding/SplitController;", "<init>", "()V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class SplitWindowInitializer implements k5.b {
    @Override // k5.b
    public Object c0(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        if (ui.h()) {
            SplitController.INSTANCE.initialize(context, R.xml.f50419b2);
        }
        return SplitController.INSTANCE.getInstance();
    }

    @Override // k5.b
    public List dependencies() {
        return ph5.p0.f327427d;
    }
}

package r75;

import android.content.Context;
import android.view.View;
import com.tencent.mm.ui.widget.imageview.WeImageButton;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes12.dex */
public final class j {
    public j(kotlin.jvm.internal.i iVar) {
    }

    public final void a(Context ctx, View view, String name, int i16) {
        kotlin.jvm.internal.o.g(ctx, "ctx");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(name, "name");
        if (view instanceof WeImageView) {
            ((WeImageView) view).setIconColor(i16);
        } else if (view instanceof WeImageButton) {
            ((WeImageButton) view).setIconColor(i16);
        }
    }
}

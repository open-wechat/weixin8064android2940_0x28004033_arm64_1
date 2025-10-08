package j45;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.ui.vas.VASCommonFragment;

/* loaded from: classes12.dex */
public final class a0 {
    public a0(kotlin.jvm.internal.i iVar) {
    }

    public final VASCommonFragment a(Intent inputIntent, Class cls) {
        kotlin.jvm.internal.o.g(inputIntent, "inputIntent");
        kotlin.jvm.internal.o.g(cls, "cls");
        VASCommonFragment vASCommonFragment = (VASCommonFragment) cls.newInstance();
        Bundle extras = inputIntent.getExtras();
        Bundle bundle = new Bundle();
        if (extras != null) {
            bundle.putAll(extras);
        }
        vASCommonFragment.setArguments(bundle);
        vASCommonFragment.A.setComponent(inputIntent.getComponent());
        return vASCommonFragment;
    }
}

package ky2;

import android.app.Activity;
import android.os.Bundle;
import com.tencent.mm.app.i6;
import java.util.TreeSet;

/* loaded from: classes8.dex */
public final class t extends i6 {

    /* renamed from: d, reason: collision with root package name */
    public static final TreeSet f294571d = new TreeSet();

    @Override // com.tencent.mm.app.i6, com.tencent.mm.app.h6
    public void onActivityCreated(Activity activity, Bundle bundle) {
        f294571d.add(activity.getClass().getName());
    }

    @Override // com.tencent.mm.app.i6, com.tencent.mm.app.h6
    public void onActivityDestroyed(Activity activity) {
        f294571d.remove(activity.getClass().getName());
    }
}

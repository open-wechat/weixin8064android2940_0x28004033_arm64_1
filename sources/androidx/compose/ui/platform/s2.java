package androidx.compose.ui.platform;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public final class s2 implements h5.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s1.s f6413a;

    public s2(s1.s sVar) {
        this.f6413a = sVar;
    }

    @Override // h5.d
    public final Bundle a() {
        Map mapA = this.f6413a.a();
        Bundle bundle = new Bundle();
        for (Map.Entry entry : mapA.entrySet()) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            bundle.putParcelableArrayList(str, list instanceof ArrayList ? (ArrayList) list : new ArrayList<>(list));
        }
        return bundle;
    }
}

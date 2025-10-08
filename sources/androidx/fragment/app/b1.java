package androidx.fragment.app;

import androidx.fragment.app.FragmentManager;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes12.dex */
public class b1 implements androidx.activity.result.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentManager f6938a;

    public b1(FragmentManager fragmentManager) {
        this.f6938a = fragmentManager;
    }

    @Override // androidx.activity.result.b
    public void a(Object obj) {
        Fragment fragmentC;
        Map map = (Map) obj;
        String[] strArr = (String[]) map.keySet().toArray(new String[0]);
        ArrayList arrayList = new ArrayList(map.values());
        int[] iArr = new int[arrayList.size()];
        for (int i16 = 0; i16 < arrayList.size(); i16++) {
            iArr[i16] = ((Boolean) arrayList.get(i16)).booleanValue() ? 0 : -1;
        }
        FragmentManager fragmentManager = this.f6938a;
        FragmentManager.LaunchedFragmentInfo launchedFragmentInfoPollFirst = fragmentManager.mLaunchedFragments.pollFirst();
        if (launchedFragmentInfoPollFirst == null || (fragmentC = fragmentManager.mFragmentStore.c(launchedFragmentInfoPollFirst.f6889d)) == null) {
            return;
        }
        fragmentC.onRequestPermissionsResult(launchedFragmentInfoPollFirst.f6890e, strArr, iArr);
    }
}

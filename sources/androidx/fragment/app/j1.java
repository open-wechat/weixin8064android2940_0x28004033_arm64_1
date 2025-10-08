package androidx.fragment.app;

import androidx.activity.result.ActivityResult;
import androidx.fragment.app.FragmentManager;

/* loaded from: classes12.dex */
public class j1 implements androidx.activity.result.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentManager f7041a;

    public j1(FragmentManager fragmentManager) {
        this.f7041a = fragmentManager;
    }

    @Override // androidx.activity.result.b
    public void a(Object obj) {
        Fragment fragmentC;
        ActivityResult activityResult = (ActivityResult) obj;
        FragmentManager fragmentManager = this.f7041a;
        FragmentManager.LaunchedFragmentInfo launchedFragmentInfoPollFirst = fragmentManager.mLaunchedFragments.pollFirst();
        if (launchedFragmentInfoPollFirst == null || (fragmentC = fragmentManager.mFragmentStore.c(launchedFragmentInfoPollFirst.f6889d)) == null) {
            return;
        }
        fragmentC.onActivityResult(launchedFragmentInfoPollFirst.f6890e, activityResult.f4894d, activityResult.f4895e);
    }
}

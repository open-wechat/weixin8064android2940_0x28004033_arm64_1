package s65;

import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.view.SmileyPanelImpl;

/* loaded from: classes10.dex */
public class z4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FragmentActivity f352734d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SmileyPanelImpl f352735e;

    public z4(SmileyPanelImpl smileyPanelImpl, FragmentActivity fragmentActivity) {
        this.f352735e = smileyPanelImpl;
        this.f352734d = fragmentActivity;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f352734d.getLifecycle().a(this.f352735e);
    }
}

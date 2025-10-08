package i05;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.contact.privacy.TopStorySettingVisibilityDetailUI;
import java.util.HashSet;
import java.util.Iterator;
import rg0.j1;

/* loaded from: classes7.dex */
public class b1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ TopStorySettingVisibilityDetailUI f266016d;

    public b1(TopStorySettingVisibilityDetailUI topStorySettingVisibilityDetailUI) {
        this.f266016d = topStorySettingVisibilityDetailUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.TopStory.TopStorySettingVisibilityDetailUI", "onRemoveContact, cancel.", null);
        TopStorySettingVisibilityDetailUI topStorySettingVisibilityDetailUI = this.f266016d;
        Iterator it = ((HashSet) topStorySettingVisibilityDetailUI.L).iterator();
        int i16 = 0;
        while (it.hasNext()) {
            k94.i iVar = (k94.i) it.next();
            j1.i();
            j1.n().f345592b.g(iVar);
            boolean z16 = true;
            if (i16 != ((HashSet) topStorySettingVisibilityDetailUI.L).size() - 1) {
                z16 = false;
            }
            topStorySettingVisibilityDetailUI.a7(iVar, z16);
            i16++;
        }
    }
}

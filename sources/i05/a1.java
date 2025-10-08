package i05;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.contact.privacy.TopStorySettingVisibilityDetailUI;
import java.util.List;
import rg0.j1;

/* loaded from: classes7.dex */
public class a1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ List f266011d;

    /* renamed from: e */
    public final /* synthetic */ TopStorySettingVisibilityDetailUI f266012e;

    public a1(TopStorySettingVisibilityDetailUI topStorySettingVisibilityDetailUI, List list) {
        this.f266012e = topStorySettingVisibilityDetailUI;
        this.f266011d = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        j1.i();
        String str = (String) j1.u().d().l(2, null);
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        int i16 = 0;
        while (true) {
            List list = this.f266011d;
            int size = list.size();
            TopStorySettingVisibilityDetailUI topStorySettingVisibilityDetailUI = this.f266012e;
            if (i16 >= size) {
                topStorySettingVisibilityDetailUI.B = true;
                topStorySettingVisibilityDetailUI.c7();
                return;
            } else {
                String str2 = (String) list.get(i16);
                if (!x8.K0((String) list.get(i16)) && !str.equals(list.get(i16))) {
                    topStorySettingVisibilityDetailUI.f194159e.remove(str2);
                }
                i16++;
            }
        }
    }
}

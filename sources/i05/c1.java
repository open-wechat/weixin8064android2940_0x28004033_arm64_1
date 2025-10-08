package i05;

import com.tencent.mm.ui.contact.k4;
import com.tencent.mm.ui.contact.privacy.TopStorySettingVisibilityDetailUI;

/* loaded from: classes7.dex */
public class c1 extends y {

    /* renamed from: s */
    public final /* synthetic */ TopStorySettingVisibilityDetailUI f266019s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(TopStorySettingVisibilityDetailUI topStorySettingVisibilityDetailUI, k4 k4Var) {
        super(topStorySettingVisibilityDetailUI, k4Var);
        this.f266019s = topStorySettingVisibilityDetailUI;
    }

    @Override // i05.y
    public String v() {
        return this.f266019s.I == 1 ? "@tophistory.unlike.android" : "@tophistory.black.android";
    }
}

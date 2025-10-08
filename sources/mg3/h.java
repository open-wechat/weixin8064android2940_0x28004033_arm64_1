package mg3;

import com.tencent.mm.plugin.profile.ui.tab.data.BizProfileDataFetcher;
import com.tencent.mm.plugin.profile.ui.tab.ting.BizProfileTabAudioFragment;
import oh5.f0;

/* loaded from: classes13.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ BizProfileTabAudioFragment f304897d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(BizProfileTabAudioFragment bizProfileTabAudioFragment) {
        super(0);
        this.f304897d = bizProfileTabAudioFragment;
    }

    @Override // di5.a
    public Object invoke() {
        String str;
        BizProfileTabAudioFragment bizProfileTabAudioFragment = this.f304897d;
        if (kotlin.jvm.internal.o.b(bizProfileTabAudioFragment.N().f261478c, Boolean.TRUE) && (str = bizProfileTabAudioFragment.f145336d) != null) {
            BizProfileDataFetcher bizProfileDataFetcher = bizProfileTabAudioFragment.f145338f;
            if (bizProfileDataFetcher == null) {
                kotlin.jvm.internal.o.o("mDataFetcher");
                throw null;
            }
            bizProfileDataFetcher.d(str, bizProfileTabAudioFragment.N().f261480e, false);
        }
        return f0.f319900a;
    }
}

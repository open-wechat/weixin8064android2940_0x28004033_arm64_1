package q35;

import com.tencent.mm.ui.search.FTSEditTextView;

/* loaded from: classes13.dex */
public class e implements d55.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FTSEditTextView f332887a;

    public e(FTSEditTextView fTSEditTextView) {
        this.f332887a = fTSEditTextView;
    }

    @Override // d55.c
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        if (i16 != i18) {
            int i26 = FTSEditTextView.I;
            this.f332887a.c();
        }
    }
}

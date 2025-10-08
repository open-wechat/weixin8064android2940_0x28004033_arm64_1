package androidx.compose.ui.platform;

/* loaded from: classes12.dex */
public final class n extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AndroidComposeView f6342d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(AndroidComposeView androidComposeView) {
        super(1);
        this.f6342d = androidComposeView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int i16 = ((h2.a) obj).f258080a;
        boolean zRequestFocusFromTouch = false;
        boolean z16 = i16 == 1;
        AndroidComposeView androidComposeView = this.f6342d;
        if (z16) {
            zRequestFocusFromTouch = androidComposeView.isInTouchMode();
        } else {
            if (i16 == 2) {
                zRequestFocusFromTouch = androidComposeView.isInTouchMode() ? androidComposeView.requestFocusFromTouch() : true;
            }
        }
        return Boolean.valueOf(zRequestFocusFromTouch);
    }
}

package j43;

import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.masssend.ui.MassSendSelectPreviewFinderActivity;

/* loaded from: classes3.dex */
public final class l2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MassSendSelectPreviewFinderActivity f276724d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(MassSendSelectPreviewFinderActivity massSendSelectPreviewFinderActivity) {
        super(0);
        this.f276724d = massSendSelectPreviewFinderActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (ImageView) this.f276724d.findViewById(R.id.hkd);
    }
}

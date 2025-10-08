package j43;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.masssend.ui.MassSendSelectPreviewFinderActivity;

/* loaded from: classes3.dex */
public final class p2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MassSendSelectPreviewFinderActivity f276744d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p2(MassSendSelectPreviewFinderActivity massSendSelectPreviewFinderActivity) {
        super(0);
        this.f276744d = massSendSelectPreviewFinderActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f276744d.findViewById(R.id.ol2);
    }
}

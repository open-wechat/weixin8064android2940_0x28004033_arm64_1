package mi3;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.plugin.cropvideo.EditVideoSeekBarView;

/* loaded from: classes6.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ EditVideoSeekBarView f305554d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(EditVideoSeekBarView editVideoSeekBarView) {
        super(0);
        this.f305554d = editVideoSeekBarView;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f305554d.findViewById(R.id.sph);
    }
}

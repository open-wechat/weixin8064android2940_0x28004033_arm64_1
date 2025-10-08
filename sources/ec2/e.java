package ec2;

import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.multistream.FinderLiveMultiStreamViewLayout;

/* loaded from: classes3.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveMultiStreamViewLayout f220410d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(FinderLiveMultiStreamViewLayout finderLiveMultiStreamViewLayout) {
        super(0);
        this.f220410d = finderLiveMultiStreamViewLayout;
    }

    @Override // di5.a
    public Object invoke() {
        return (ImageView) this.f220410d.findViewById(R.id.agx);
    }
}

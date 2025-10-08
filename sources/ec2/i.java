package ec2;

import android.widget.ProgressBar;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.multistream.FinderLiveMultiStreamViewLayout;

/* loaded from: classes3.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveMultiStreamViewLayout f220417d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(FinderLiveMultiStreamViewLayout finderLiveMultiStreamViewLayout) {
        super(0);
        this.f220417d = finderLiveMultiStreamViewLayout;
    }

    @Override // di5.a
    public Object invoke() {
        return (ProgressBar) this.f220417d.findViewById(R.id.imn);
    }
}

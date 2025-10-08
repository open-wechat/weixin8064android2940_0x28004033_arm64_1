package tc4;

import com.tencent.mm.R;
import com.tencent.mm.plugin.vlog.ui.video.textstatus.RecordTextStatusEditVideoPluginLayout;
import kotlin.jvm.internal.q;

/* loaded from: classes13.dex */
public final class c extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecordTextStatusEditVideoPluginLayout f363604d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(RecordTextStatusEditVideoPluginLayout recordTextStatusEditVideoPluginLayout) {
        super(0);
        this.f363604d = recordTextStatusEditVideoPluginLayout;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f363604d.findViewById(R.id.mwh);
    }
}

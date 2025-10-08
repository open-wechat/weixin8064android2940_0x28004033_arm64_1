package j45;

import android.os.Handler;
import com.tencent.mm.ui.vas.VASActivity;

/* loaded from: classes12.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VASActivity f276823d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(VASActivity vASActivity) {
        super(0);
        this.f276823d = vASActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return new j(this.f276823d, new Handler());
    }
}

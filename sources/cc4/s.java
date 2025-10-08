package cc4;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.vlog.ui.thumb.FrameListView;

/* loaded from: classes7.dex */
public final class s extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FrameListView f22899d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(FrameListView frameListView) {
        super(2);
        this.f22899d = frameListView;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj).longValue();
        this.f22899d.f165949h = (Bitmap) obj2;
        return oh5.f0.f319900a;
    }
}

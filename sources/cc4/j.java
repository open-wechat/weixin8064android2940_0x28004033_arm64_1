package cc4;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.vlog.ui.thumb.EditFrameListView;

/* loaded from: classes10.dex */
public final class j extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditFrameListView f22872d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(EditFrameListView editFrameListView) {
        super(2);
        this.f22872d = editFrameListView;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj).longValue();
        this.f22872d.f165928g = (Bitmap) obj2;
        return oh5.f0.f319900a;
    }
}

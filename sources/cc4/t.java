package cc4;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.vlog.ui.thumb.FrameListView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public final class t extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FrameListView f22900d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f22901e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(FrameListView frameListView, a aVar) {
        super(2);
        this.f22900d = frameListView;
        this.f22901e = aVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        long jLongValue = ((Number) obj).longValue();
        Bitmap bitmap = (Bitmap) obj2;
        FrameListView frameListView = this.f22900d;
        String str = frameListView.f165945d;
        StringBuilder sb6 = new StringBuilder("setTrackInfo: ");
        sb6.append(jLongValue);
        sb6.append(", ");
        l65.k kVar = frameListView.f165962x;
        int i16 = 0;
        sb6.append(kVar != null ? kVar.hashCode() : 0);
        m2.j(str, sb6.toString(), null);
        for (Object obj3 : this.f22901e.f22833g) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            if (((m) obj3).f22880a == jLongValue && i16 >= 0) {
                LinkedList linkedList = frameListView.f165948g;
                if (i16 < linkedList.size()) {
                    linkedList.set(i16, bitmap);
                    frameListView.postInvalidate();
                }
            }
            i16 = i17;
        }
        return oh5.f0.f319900a;
    }
}

package cc4;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.vlog.ui.thumb.EditFrameListView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public final class k extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditFrameListView f22874d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c1 f22875e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(EditFrameListView editFrameListView, c1 c1Var) {
        super(2);
        this.f22874d = editFrameListView;
        this.f22875e = c1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        long jLongValue = ((Number) obj).longValue();
        Bitmap bitmap = (Bitmap) obj2;
        StringBuilder sb6 = new StringBuilder("setTrackInfo: ");
        sb6.append(jLongValue);
        sb6.append(", ");
        EditFrameListView editFrameListView = this.f22874d;
        l65.k kVar = editFrameListView.f165940v;
        int i16 = 0;
        sb6.append(kVar != null ? kVar.hashCode() : 0);
        m2.j("MicroMsg.EditFrameListView", sb6.toString(), null);
        for (Object obj3 : this.f22875e.f22833g) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            if (((m) obj3).f22880a == jLongValue && i16 >= 0) {
                LinkedList linkedList = editFrameListView.f165927f;
                if (i16 < linkedList.size()) {
                    linkedList.set(i16, bitmap);
                    editFrameListView.postInvalidate();
                }
            }
            i16 = i17;
        }
        return oh5.f0.f319900a;
    }
}

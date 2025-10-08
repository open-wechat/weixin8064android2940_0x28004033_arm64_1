package ph1;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.roambackup.ui.component.BackedUpConversationAdapter;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;

/* loaded from: classes7.dex */
public final class h extends l {

    /* renamed from: e, reason: collision with root package name */
    public final String[] f327190e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BackedUpConversationAdapter f327191f;

    public h(Context context, BackedUpConversationAdapter backedUpConversationAdapter) throws Resources.NotFoundException {
        this.f327191f = backedUpConversationAdapter;
        String[] stringArray = context.getResources().getStringArray(R.array.f34864b0);
        kotlin.jvm.internal.o.f(stringArray, "getStringArray(...)");
        this.f327190e = (String[]) ph5.z.i0(stringArray, new ji5.k(2, 3)).toArray(new String[0]);
    }

    @Override // ph1.l
    public String[] a() {
        return this.f327190e;
    }

    @Override // ph1.l
    public void c(int i16, List convList) {
        kotlin.jvm.internal.o.g(convList, "convList");
        if (i16 != 0) {
            if (i16 != 1) {
                m2.e(this.f327191f.TAG, "Invalid position=" + i16, null);
                return;
            }
            if (convList.size() > 1) {
                ph5.g0.t(convList, new f());
            }
        } else if (convList.size() > 1) {
            ph5.g0.t(convList, new g());
        }
        this.f327232d = i16;
    }
}

package ph1;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.roambackup.ui.component.AllConversationAdapter;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;

/* loaded from: classes7.dex */
public final class e extends l {

    /* renamed from: e, reason: collision with root package name */
    public final String[] f327173e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AllConversationAdapter f327174f;

    public e(Context context, AllConversationAdapter allConversationAdapter) throws Resources.NotFoundException {
        this.f327174f = allConversationAdapter;
        String[] stringArray = context.getResources().getStringArray(R.array.f34864b0);
        kotlin.jvm.internal.o.f(stringArray, "getStringArray(...)");
        this.f327173e = allConversationAdapter.getShowSize() ? stringArray : (String[]) ph5.z.k0(stringArray, new ji5.k(0, 1));
    }

    @Override // ph1.l
    public String[] a() {
        return this.f327173e;
    }

    @Override // ph1.l
    public void c(int i16, List convList) {
        kotlin.jvm.internal.o.g(convList, "convList");
        if (i16 != 0) {
            if (i16 != 1) {
                if (i16 != 2) {
                    if (i16 != 3) {
                        m2.e(this.f327174f.TAG, "Invalid position=" + i16, null);
                        return;
                    }
                    if (convList.size() > 1) {
                        ph5.g0.t(convList, new b());
                    }
                } else if (convList.size() > 1) {
                    ph5.g0.t(convList, new d());
                }
            } else if (convList.size() > 1) {
                ph5.g0.t(convList, new a());
            }
        } else if (convList.size() > 1) {
            ph5.g0.t(convList, new c());
        }
        this.f327232d = i16;
    }
}

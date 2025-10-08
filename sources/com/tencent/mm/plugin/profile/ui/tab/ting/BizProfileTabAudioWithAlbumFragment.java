package com.tencent.mm.plugin.profile.ui.tab.ting;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import wq4.ts0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/profile/ui/tab/ting/BizProfileTabAudioWithAlbumFragment;", "Lcom/tencent/mm/plugin/profile/ui/tab/ting/BaseAudioFragment;", "<init>", "()V", "mg3/j", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class BizProfileTabAudioWithAlbumFragment extends BaseAudioFragment {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f145342m = 0;

    /* renamed from: i, reason: collision with root package name */
    public View f145343i;

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i16, int i17, Intent intent) throws Resources.NotFoundException {
        Resources resources;
        if (i17 == -1 && i16 == hashCode()) {
            boolean z16 = false;
            int intExtra = intent != null ? intent.getIntExtra("key_audio_collection_count", 0) : 0;
            if (intExtra > 0) {
                ts0 ts0Var = N().f261482g;
                if (ts0Var != null && intExtra == ts0Var.getInteger(1)) {
                    z16 = true;
                }
                if (z16) {
                    return;
                }
                View view = this.f145343i;
                String string = null;
                if (view == null) {
                    o.o("rootView");
                    throw null;
                }
                TextView textView = (TextView) view.findViewById(R.id.f39594pz);
                Context context = getContext();
                if (context != null && (resources = context.getResources()) != null) {
                    string = resources.getString(R.string.hnm, Integer.valueOf(intExtra));
                }
                textView.setText(string);
                ts0 ts0Var2 = N().f261482g;
                if (ts0Var2 == null) {
                    return;
                }
                ts0Var2.set(1, Integer.valueOf(intExtra));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x01ce  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View onCreateView(android.view.LayoutInflater r12, android.view.ViewGroup r13, android.os.Bundle r14) {
        /*
            Method dump skipped, instructions count: 507
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.profile.ui.tab.ting.BizProfileTabAudioWithAlbumFragment.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }
}

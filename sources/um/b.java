package um;

import android.content.SharedPreferences;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public final class b implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f374164a;

    public b(h hVar) {
        this.f374164a = hVar;
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        if (kotlin.jvm.internal.o.b("room_placed_to_the_top", str) || kotlin.jvm.internal.o.b("room_set_to_conv_box", str)) {
            if (sharedPreferences != null) {
                sharedPreferences.getBoolean(str, false);
            }
            this.f374164a.L3();
            boolean z16 = x8.f182599a;
            c4.b(true);
        }
    }
}

package com.tencent.mm.plugin.finder.profile.uic;

import android.util.ArrayMap;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes2.dex */
public final class od extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final ArrayMap f117200d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public od(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f117200d = new ArrayMap();
    }

    public final boolean B3(sf2.t4 data, di5.l lVar) {
        kotlin.jvm.internal.o.g(data, "data");
        if (!this.f117200d.containsKey(data.K1())) {
            return false;
        }
        kotlinx.coroutines.l.d(getMainScope(), null, null, new nd(data, this, lVar, null), 3, null);
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public od(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f117200d = new ArrayMap();
    }
}

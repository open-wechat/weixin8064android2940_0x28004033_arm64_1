package c75;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes9.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final d f20330a = new d();

    public final String a(View view) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(view, "<this>");
        Object tag = view.getTag(R.id.nwa);
        Integer num = tag instanceof Integer ? (Integer) tag : null;
        if (num == null) {
            return "";
        }
        try {
            String resourceEntryName = a3.f181960a.getResources().getResourceEntryName(num.intValue());
            kotlin.jvm.internal.o.d(resourceEntryName);
            return resourceEntryName;
        } catch (Exception unused) {
            return "";
        }
    }

    public final String b(View view) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(view, "<this>");
        Object tag = view.getTag(R.id.f43405tz3);
        Integer num = tag instanceof Integer ? (Integer) tag : null;
        if (num == null) {
            return "";
        }
        try {
            String resourceEntryName = a3.f181960a.getResources().getResourceEntryName(num.intValue());
            kotlin.jvm.internal.o.d(resourceEntryName);
            return resourceEntryName;
        } catch (Exception unused) {
            return "";
        }
    }
}

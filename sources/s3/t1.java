package s3;

import android.app.RemoteInput;
import android.os.Build;
import android.os.Bundle;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes9.dex */
public final class t1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f351654a;

    /* renamed from: b, reason: collision with root package name */
    public final CharSequence f351655b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f351656c;

    /* renamed from: d, reason: collision with root package name */
    public final Bundle f351657d;

    /* renamed from: e, reason: collision with root package name */
    public final Set f351658e;

    public t1(String str, CharSequence charSequence, CharSequence[] charSequenceArr, boolean z16, int i16, Bundle bundle, Set set) {
        this.f351654a = str;
        this.f351655b = charSequence;
        this.f351656c = z16;
        this.f351657d = bundle;
        this.f351658e = set;
        if (i16 == 2 && !z16) {
            throw new IllegalArgumentException("setEditChoicesBeforeSending requires setAllowFreeFormInput");
        }
    }

    public static RemoteInput a(t1 t1Var) {
        Set set;
        RemoteInput.Builder builderAddExtras = new RemoteInput.Builder(t1Var.f351654a).setLabel(t1Var.f351655b).setChoices(null).setAllowFreeFormInput(t1Var.f351656c).addExtras(t1Var.f351657d);
        if (Build.VERSION.SDK_INT >= 26 && (set = t1Var.f351658e) != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                r1.d(builderAddExtras, (String) it.next(), true);
            }
        }
        if (Build.VERSION.SDK_INT >= 29) {
            s1.b(builderAddExtras, 0);
        }
        return builderAddExtras.build();
    }
}

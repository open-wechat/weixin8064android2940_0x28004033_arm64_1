package sb5;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class d implements k {

    /* renamed from: a, reason: collision with root package name */
    public final String f354639a;

    /* renamed from: b, reason: collision with root package name */
    public View f354640b;

    /* renamed from: c, reason: collision with root package name */
    public String f354641c;

    /* renamed from: d, reason: collision with root package name */
    public long f354642d;

    /* renamed from: e, reason: collision with root package name */
    public String f354643e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f354644f;

    /* renamed from: g, reason: collision with root package name */
    public String f354645g;

    /* renamed from: h, reason: collision with root package name */
    public l f354646h;

    public d(String eventTag) {
        o.g(eventTag, "eventTag");
        this.f354639a = eventTag;
        this.f354643e = "";
        this.f354644f = new LinkedList();
        this.f354645g = "";
    }

    public final void a(String str) {
        if (o.b(str, this.f354645g)) {
            return;
        }
        this.f354644f.add(str);
        this.f354645g = str;
    }

    public void b(View view) {
        this.f354640b = view;
        m2.j(this.f354639a, "bindMiniWindowView: " + view, null);
    }

    public final Activity c(View view) {
        if (view == null) {
            return null;
        }
        if (!(view.getContext() instanceof Activity)) {
            ViewParent parent = view.getParent();
            return c(parent instanceof ViewGroup ? (ViewGroup) parent : null);
        }
        Context context = view.getContext();
        o.e(context, "null cannot be cast to non-null type android.app.Activity");
        return (Activity) context;
    }

    public final String d(Activity activity) {
        if (activity != null) {
            String str = activity.getClass().getSimpleName() + '@' + activity.hashCode();
            if (str != null) {
                return str;
            }
        }
        return "";
    }
}

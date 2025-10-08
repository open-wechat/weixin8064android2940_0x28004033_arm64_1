package vh4;

import android.app.Activity;

/* loaded from: classes.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f381879d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f381880e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(Activity activity, String str) {
        super(0);
        this.f381879d = activity;
        this.f381880e = str;
    }

    @Override // di5.a
    public Object invoke() {
        Activity activity = this.f381879d;
        activity.getIntent().putExtra("isExitForReport", true);
        activity.getIntent().putExtra("docInfoForReport", this.f381880e);
        activity.finish();
        return oh5.f0.f319900a;
    }
}

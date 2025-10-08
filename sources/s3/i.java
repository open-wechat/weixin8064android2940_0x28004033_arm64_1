package s3;

import android.app.ActivityOptions;
import android.os.Bundle;

/* loaded from: classes10.dex */
public class i extends m {

    /* renamed from: a, reason: collision with root package name */
    public final ActivityOptions f351585a;

    public i(ActivityOptions activityOptions) {
        this.f351585a = activityOptions;
    }

    @Override // s3.m
    public Bundle a() {
        return this.f351585a.toBundle();
    }
}

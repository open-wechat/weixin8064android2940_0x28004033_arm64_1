package s3;

import android.content.Intent;
import androidx.core.app.JobIntentService;

/* loaded from: classes11.dex */
public final class u implements v {

    /* renamed from: a, reason: collision with root package name */
    public final Intent f351659a;

    /* renamed from: b, reason: collision with root package name */
    public final int f351660b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ JobIntentService f351661c;

    public u(JobIntentService jobIntentService, Intent intent, int i16) {
        this.f351661c = jobIntentService;
        this.f351659a = intent;
        this.f351660b = i16;
    }

    @Override // s3.v
    public void complete() {
        this.f351661c.stopSelf(this.f351660b);
    }

    @Override // s3.v
    public Intent getIntent() {
        return this.f351659a;
    }
}

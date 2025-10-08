package s3;

import android.app.job.JobParameters;
import android.app.job.JobWorkItem;
import android.os.AsyncTask;
import androidx.core.app.JobIntentService;

/* loaded from: classes11.dex */
public final class r extends AsyncTask {

    /* renamed from: a */
    public final /* synthetic */ JobIntentService f351648a;

    public r(JobIntentService jobIntentService) {
        this.f351648a = jobIntentService;
    }

    @Override // android.os.AsyncTask
    public Object doInBackground(Object[] objArr) {
        v wVar;
        while (true) {
            JobIntentService jobIntentService = this.f351648a;
            s sVar = jobIntentService.f6699d;
            if (sVar != null) {
                x xVar = (x) sVar;
                synchronized (xVar.f351665b) {
                    JobParameters jobParameters = xVar.f351666c;
                    if (jobParameters != null) {
                        JobWorkItem jobWorkItemDequeueWork = jobParameters.dequeueWork();
                        if (jobWorkItemDequeueWork != null) {
                            jobWorkItemDequeueWork.getIntent().setExtrasClassLoader(xVar.f351664a.getClassLoader());
                            wVar = new w(xVar, jobWorkItemDequeueWork);
                        }
                    }
                }
            } else {
                synchronized (jobIntentService.f6703h) {
                    wVar = jobIntentService.f6703h.size() > 0 ? (v) jobIntentService.f6703h.remove(0) : null;
                }
            }
            if (wVar == null) {
                return null;
            }
            this.f351648a.b(wVar.getIntent());
            wVar.complete();
        }
    }

    @Override // android.os.AsyncTask
    public void onCancelled(Object obj) {
        this.f351648a.c();
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(Object obj) {
        this.f351648a.c();
    }
}

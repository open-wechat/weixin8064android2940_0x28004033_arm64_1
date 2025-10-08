package com.tencent.matrix.resource;

import android.app.job.JobParameters;
import android.app.job.JobWorkItem;
import android.os.AsyncTask;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public final class c extends AsyncTask {

    /* renamed from: a */
    public final /* synthetic */ MatrixJobIntentService f34352a;

    public c(MatrixJobIntentService matrixJobIntentService) {
        this.f34352a = matrixJobIntentService;
    }

    @Override // android.os.AsyncTask
    public Object doInBackground(Object[] objArr) {
        g hVar;
        while (true) {
            MatrixJobIntentService matrixJobIntentService = this.f34352a;
            d dVar = matrixJobIntentService.f34341d;
            if (dVar != null) {
                i iVar = (i) dVar;
                synchronized (iVar.f34364b) {
                    JobParameters jobParameters = iVar.f34365c;
                    if (jobParameters != null) {
                        try {
                            JobWorkItem jobWorkItemDequeueWork = jobParameters.dequeueWork();
                            if (jobWorkItemDequeueWork != null && jobWorkItemDequeueWork.getIntent() != null) {
                                jobWorkItemDequeueWork.getIntent().setExtrasClassLoader(iVar.f34363a.getClassLoader());
                                hVar = new h(iVar, jobWorkItemDequeueWork);
                            }
                        } catch (Throwable th6) {
                            vi.j.d("JobServiceEngineImpl", th6, "exception occurred.", new Object[0]);
                        }
                    }
                }
            } else {
                ArrayList arrayList = matrixJobIntentService.f34345h;
                if (arrayList != null) {
                    synchronized (arrayList) {
                        ArrayList arrayList2 = matrixJobIntentService.f34345h;
                        hVar = (arrayList2 == null || arrayList2.isEmpty()) ? null : (g) matrixJobIntentService.f34345h.remove(0);
                    }
                }
            }
            if (hVar == null) {
                return null;
            }
            this.f34352a.d(hVar.getIntent());
            hVar.complete();
        }
    }

    @Override // android.os.AsyncTask
    public void onCancelled(Object obj) {
        this.f34352a.e();
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(Object obj) {
        this.f34352a.e();
    }
}

package com.tencent.mm.plugin.webview.luggage;

import android.content.Context;
import android.graphics.Paint;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.plugin.downloader_app.api.DownloadWidgetTaskInfo;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes12.dex */
public class DownloadProgressImageView extends AppCompatImageView {

    /* renamed from: f */
    public Paint f172069f;

    /* renamed from: g */
    public hx.j1 f172070g;

    /* renamed from: h */
    public List f172071h;

    /* renamed from: i */
    public DownloadTaskInfo f172072i;

    /* renamed from: m */
    public boolean f172073m;

    /* renamed from: n */
    public int f172074n;

    public static class DownloadTaskInfo implements Parcelable {
        public static final Parcelable.Creator<DownloadTaskInfo> CREATOR = new g();

        /* renamed from: d */
        public String f172075d;

        /* renamed from: e */
        public int f172076e;

        /* renamed from: f */
        public int f172077f;

        public DownloadTaskInfo(Parcel parcel, d dVar) {
            this.f172075d = parcel.readString();
            this.f172076e = parcel.readInt();
            this.f172077f = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            return obj != null && (obj instanceof DownloadTaskInfo) && ((DownloadTaskInfo) obj).f172075d.equals(this.f172075d);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeString(this.f172075d);
            parcel.writeInt(this.f172076e);
            parcel.writeInt(this.f172077f);
        }
    }

    public static class GetDownloadWidgeInfoTask extends MainProcessTask {
        public static final Parcelable.Creator<GetDownloadWidgeInfoTask> CREATOR = new h();

        /* renamed from: f */
        public ArrayList f172078f;

        /* renamed from: g */
        public Runnable f172079g;

        public /* synthetic */ GetDownloadWidgeInfoTask(Parcel parcel, d dVar) {
            this(parcel);
        }

        @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
        public void q(Parcel parcel) {
            this.f172078f = parcel.readArrayList(DownloadTaskInfo.class.getClassLoader());
        }

        @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
        public void v() {
            Runnable runnable = this.f172079g;
            if (runnable != null) {
                ((e) runnable).run();
            }
        }

        @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
        public void w() {
            if (bv4.n0.c(ts1.s.class) == null) {
                return;
            }
            LinkedList linkedListDa = ((ss1.q) ((ts1.s) bv4.n0.c(ts1.s.class))).da();
            if (x8.L0(linkedListDa)) {
                c();
                return;
            }
            Iterator it = linkedListDa.iterator();
            while (it.hasNext()) {
                DownloadWidgetTaskInfo downloadWidgetTaskInfo = (DownloadWidgetTaskInfo) it.next();
                DownloadTaskInfo downloadTaskInfo = new DownloadTaskInfo();
                downloadTaskInfo.f172075d = downloadWidgetTaskInfo.f91864d;
                downloadTaskInfo.f172076e = downloadWidgetTaskInfo.f91870m;
                downloadTaskInfo.f172077f = downloadWidgetTaskInfo.f91867g;
                this.f172078f.add(downloadTaskInfo);
            }
            c();
        }

        @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeList(this.f172078f);
        }

        public GetDownloadWidgeInfoTask() {
            this.f172078f = new ArrayList();
        }

        private GetDownloadWidgeInfoTask(Parcel parcel) {
            this.f172078f = new ArrayList();
            q(parcel);
        }
    }

    public DownloadProgressImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f172071h = new CopyOnWriteArrayList();
        this.f172073m = false;
        this.f172074n = 1;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DownloadProgressImageView", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
        this.f172073m = oj.C();
        Paint paint = new Paint();
        this.f172069f = paint;
        paint.setAntiAlias(true);
        this.f172069f.setStyle(Paint.Style.STROKE);
        this.f172070g = new d(this);
        GetDownloadWidgeInfoTask getDownloadWidgeInfoTask = new GetDownloadWidgeInfoTask();
        getDownloadWidgeInfoTask.f172079g = new e(this, getDownloadWidgeInfoTask);
        getDownloadWidgeInfoTask.d();
        setOnClickListener(new f(this));
    }

    public static void p(DownloadProgressImageView downloadProgressImageView) {
        downloadProgressImageView.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DownloadProgressImageView", "updateDownloadState", null);
        downloadProgressImageView.f172072i = null;
        if (x8.L0(downloadProgressImageView.f172071h)) {
            downloadProgressImageView.setImageDrawableWrapper(1);
            return;
        }
        Iterator it = downloadProgressImageView.f172071h.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            DownloadTaskInfo downloadTaskInfo = (DownloadTaskInfo) it.next();
            if (downloadTaskInfo.f172076e == 1) {
                downloadProgressImageView.f172072i = downloadTaskInfo;
                break;
            }
        }
        if (downloadProgressImageView.f172072i != null) {
            downloadProgressImageView.setImageDrawableWrapper(1);
        } else if (((DownloadTaskInfo) downloadProgressImageView.f172071h.get(0)).f172076e == 3) {
            downloadProgressImageView.setImageDrawableWrapper(3);
        } else {
            downloadProgressImageView.setImageDrawableWrapper(2);
        }
    }

    private void setImageDrawableWrapper(int i16) {
        this.f172074n = i16;
        r();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        hx.l1 l1Var = (hx.l1) bv4.n0.c(hx.l1.class);
        hx.j1 j1Var = this.f172070g;
        ((gx.e) l1Var).getClass();
        if (j1Var != null) {
            ((CopyOnWriteArraySet) com.tencent.mm.plugin.downloader.event.c.f91549g).add(j1Var);
        } else {
            com.tencent.mm.plugin.downloader.event.c cVar = com.tencent.mm.plugin.downloader.event.c.f91546d;
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        hx.l1 l1Var = (hx.l1) bv4.n0.c(hx.l1.class);
        hx.j1 j1Var = this.f172070g;
        ((gx.e) l1Var).getClass();
        if (j1Var != null) {
            ((CopyOnWriteArraySet) com.tencent.mm.plugin.downloader.event.c.f91549g).remove(j1Var);
        } else {
            com.tencent.mm.plugin.downloader.event.c cVar = com.tencent.mm.plugin.downloader.event.c.f91546d;
        }
    }

    public final void r() {
        int i16 = this.f172074n;
        int i17 = i16 != 1 ? i16 != 2 ? i16 != 3 ? 0 : this.f172073m ? R.raw.download_install_dark : R.raw.download_install : this.f172073m ? R.raw.download_pause_dark : R.raw.download_pause : this.f172073m ? R.raw.download_default_dark : R.raw.download_default;
        if (i17 != 0) {
            setImageResource(i17);
        }
    }

    public void setDarkMode(boolean z16) {
        this.f172073m = z16;
        r();
    }
}

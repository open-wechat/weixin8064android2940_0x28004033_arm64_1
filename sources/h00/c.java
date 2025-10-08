package h00;

import java.lang.ref.WeakReference;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final qn4.c f257195a;

    /* renamed from: b, reason: collision with root package name */
    public final String f257196b;

    /* renamed from: c, reason: collision with root package name */
    public final String f257197c;

    /* renamed from: d, reason: collision with root package name */
    public final String f257198d;

    /* renamed from: e, reason: collision with root package name */
    public final String f257199e;

    /* renamed from: f, reason: collision with root package name */
    public final String f257200f;

    /* renamed from: g, reason: collision with root package name */
    public WeakReference f257201g;

    /* renamed from: h, reason: collision with root package name */
    public final long f257202h;

    public c(qn4.c fileMsg, String mediaId, String downloadPath, boolean z16, String dataId, int i16, i iVar) {
        dataId = (i16 & 16) != 0 ? "" : dataId;
        o.g(fileMsg, "fileMsg");
        o.g(mediaId, "mediaId");
        o.g(downloadPath, "downloadPath");
        o.g(dataId, "dataId");
        this.f257195a = fileMsg;
        this.f257196b = mediaId;
        this.f257197c = downloadPath;
        this.f257198d = "";
        this.f257199e = "";
        this.f257200f = "";
        this.f257202h = 600000L;
    }
}

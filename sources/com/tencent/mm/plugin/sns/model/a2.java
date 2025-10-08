package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.HashSet;
import java.util.concurrent.ExecutorService;
import wq4.q84;

/* loaded from: classes4.dex */
public class a2 extends f2 {

    /* renamed from: c */
    public final String f154253c;

    /* renamed from: e */
    public final String f154255e;

    /* renamed from: f */
    public final String f154256f;

    /* renamed from: g */
    public final q84 f154257g;

    /* renamed from: h */
    public final int f154258h;

    /* renamed from: j */
    public final /* synthetic */ i1 f154260j;

    /* renamed from: d */
    public com.tencent.mm.memory.r f154254d = null;

    /* renamed from: i */
    public final boolean f154259i = true;

    public a2(i1 i1Var, String str, String str2, String str3, q84 q84Var, int i16) {
        this.f154260j = i1Var;
        this.f154253c = "";
        this.f154258h = 0;
        this.f154253c = str;
        this.f154255e = str2;
        this.f154256f = str3;
        this.f154257g = q84Var;
        this.f154258h = i16;
        SnsMethodCalculate.markStartTimeMs("access$1108", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        i1.f154482y++;
        SnsMethodCalculate.markEndTimeMs("access$1108", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        String str4 = q84Var.f408099d;
        SnsMethodCalculate.markStartTimeMs("access$1100", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        int i17 = i1.f154482y;
        SnsMethodCalculate.markEndTimeMs("access$1100", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.ImageLoader", "create loader for key:%s, media:%s, pendingCount:%s, path:%s", str, str4, Integer.valueOf(i17), str2);
    }

    public static /* synthetic */ String e(a2 a2Var) {
        SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$ImageLoader");
        String str = a2Var.f154253c;
        SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$ImageLoader");
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:183:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03de  */
    @Override // com.tencent.mm.plugin.sns.model.f2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object a(java.lang.Object[] r37) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1039
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.model.a2.a(java.lang.Object[]):java.lang.Object");
    }

    @Override // com.tencent.mm.plugin.sns.model.f2
    public ExecutorService b() {
        SnsMethodCalculate.markStartTimeMs("getExecutor", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$ImageLoader");
        ExecutorService executorServiceIa = l4.Ia();
        SnsMethodCalculate.markEndTimeMs("getExecutor", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$ImageLoader");
        return executorServiceIa;
    }

    @Override // com.tencent.mm.plugin.sns.model.f2
    public void c(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$ImageLoader");
        SnsMethodCalculate.markStartTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$ImageLoader");
        super.c((Boolean) obj);
        SnsMethodCalculate.markStartTimeMs("access$1110", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        i1.f154482y--;
        SnsMethodCalculate.markEndTimeMs("access$1110", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        ((HashSet) this.f154260j.f154506x).remove(this.f154253c);
        if (this.f154257g != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageLoader", "[%s][media:%s] ImageLoader onPostExecute start1", "[image-flow]", g());
            String mediaId = this.f154257g.f408099d;
            int size = i1.d(this.f154260j).size();
            gx3.r0 r0Var = gx3.r0.f256900a;
            SnsMethodCalculate.markStartTimeMs("imageLoaderFinished", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
            kotlin.jvm.internal.o.g(mediaId, "mediaId");
            ah0.v.N("SnsImageLoadReporter", new gx3.c0(mediaId, size));
            SnsMethodCalculate.markEndTimeMs("imageLoaderFinished", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
        } else if (this.f154253c.contains("-")) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageLoader", "[%s][media:%s] ImageLoader onPostExecute start2 key:%s", "[image-flow]", g(), this.f154253c);
            String str = this.f154253c;
            String mediaId2 = str.substring(str.indexOf("-") + 1);
            int size2 = i1.d(this.f154260j).size();
            gx3.r0 r0Var2 = gx3.r0.f256900a;
            SnsMethodCalculate.markStartTimeMs("imageLoaderFinished", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
            kotlin.jvm.internal.o.g(mediaId2, "mediaId");
            ah0.v.N("SnsImageLoadReporter", new gx3.c0(mediaId2, size2));
            SnsMethodCalculate.markEndTimeMs("imageLoaderFinished", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageLoader", "[%s][media:%s] ImageLoader onPostExecute start3 key:%s", "[image-flow]", g(), this.f154253c);
        }
        i1 i1Var = this.f154260j;
        SnsMethodCalculate.markStartTimeMs("access$502", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        i1Var.f154490h = false;
        SnsMethodCalculate.markEndTimeMs("access$502", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        if (this.f154259i) {
            ((rd5.t0) rd5.t0.f344539d).g(new Runnable() { // from class: com.tencent.mm.plugin.sns.model.a2$$a
                @Override // java.lang.Runnable
                public final void run() {
                    a2 a2Var = this.f154261d;
                    a2Var.getClass();
                    SnsMethodCalculate.markStartTimeMs("lambda$onPostExecute$0", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$ImageLoader");
                    String strG = a2Var.g();
                    com.tencent.mm.memory.r rVar = a2Var.f154254d;
                    i1 i1Var2 = a2Var.f154260j;
                    i1Var2.t0(strG, a2Var.f154253c, rVar);
                    SnsMethodCalculate.markStartTimeMs("access$900", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
                    i1Var2.q0();
                    SnsMethodCalculate.markEndTimeMs("access$900", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
                    SnsMethodCalculate.markEndTimeMs("lambda$onPostExecute$0", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$ImageLoader");
                }
            });
        } else {
            this.f154260j.t0(g(), this.f154253c, this.f154254d);
            i1 i1Var2 = this.f154260j;
            SnsMethodCalculate.markStartTimeMs("access$900", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            i1Var2.q0();
            SnsMethodCalculate.markEndTimeMs("access$900", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        }
        SnsMethodCalculate.markEndTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$ImageLoader");
        SnsMethodCalculate.markEndTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$ImageLoader");
    }

    public final void f(String str, String str2, String str3) {
        SnsMethodCalculate.markStartTimeMs("createUserThumb", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$ImageLoader");
        StringBuilder sb6 = new StringBuilder();
        String str4 = this.f154256f;
        sb6.append(str4);
        sb6.append(str3);
        com.tencent.mm.vfs.w6.k(sb6.toString());
        if (!com.tencent.mm.vfs.w6.k(str4 + str)) {
            if (!com.tencent.mm.vfs.w6.k(str4 + str2)) {
                str2 = pw3.x0.Y(this.f154257g);
            }
            boolean zE1 = com.tencent.mm.plugin.sns.storage.h2.e1(str4, str2, str, l4.ob());
            if (!zE1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageLoader", "delete %s", str2);
                com.tencent.mm.vfs.w6.h(str4 + str2);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageLoader", "createUserThumb %s -> %s, result:%b", str4 + str2, str4 + str, Boolean.valueOf(zE1));
        }
        com.tencent.mm.plugin.sns.storage.h2.v1(str4, str, str3, l4.Ra());
        SnsMethodCalculate.markEndTimeMs("createUserThumb", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$ImageLoader");
    }

    public String g() {
        SnsMethodCalculate.markStartTimeMs("getMediaId", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$ImageLoader");
        q84 q84Var = this.f154257g;
        if (q84Var == null) {
            SnsMethodCalculate.markEndTimeMs("getMediaId", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$ImageLoader");
            return "";
        }
        String str = q84Var.f408099d;
        SnsMethodCalculate.markEndTimeMs("getMediaId", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$ImageLoader");
        return str;
    }
}

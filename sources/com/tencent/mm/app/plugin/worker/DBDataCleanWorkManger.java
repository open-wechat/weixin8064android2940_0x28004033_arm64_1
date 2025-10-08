package com.tencent.mm.app.plugin.worker;

import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import ck.i;
import ck.j;
import ck.k;
import ck.l;
import ck.m;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import t5.y;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\t"}, d2 = {"Lcom/tencent/mm/app/plugin/worker/DBDataCleanWorkManger;", "Landroidx/work/Worker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "ck/m", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public class DBDataCleanWorkManger extends Worker {

    /* renamed from: o */
    public static List f51106o;

    /* renamed from: p */
    public static long f51107p;

    /* renamed from: t */
    public static boolean f51111t;

    /* renamed from: m */
    public static final m f51104m = new m(null);

    /* renamed from: n */
    public static final g f51105n = h.a(k.f24391d);

    /* renamed from: q */
    public static final g f51108q = h.a(l.f24392d);

    /* renamed from: r */
    public static final g f51109r = h.a(i.f24389d);

    /* renamed from: s */
    public static final g f51110s = h.a(j.f24390d);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DBDataCleanWorkManger(Context context, WorkerParameters workerParams) {
        super(context, workerParams);
        o.g(context, "context");
        o.g(workerParams, "workerParams");
    }

    @Override // androidx.work.Worker
    public y h() {
        m mVar = f51104m;
        Context context = this.f8140d;
        o.f(context, "getApplicationContext(...)");
        return mVar.b(context);
    }
}

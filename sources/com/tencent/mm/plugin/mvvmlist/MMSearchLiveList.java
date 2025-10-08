package com.tencent.mm.plugin.mvvmlist;

import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.y;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import pb3.d;
import pb3.n0;
import qb3.b;
import qb3.f;
import us4.i;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u0001*\u0004\b\u0001\u0010\u00032\b\u0012\u0004\u0012\u00028\u00000\u0004BQ\u0012$\u0010\b\u001a \u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00070\u0005\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u00a2\u0006\u0004\b\u000f\u0010\u0010\u00a8\u0006\u0011"}, d2 = {"Lcom/tencent/mm/plugin/mvvmlist/MMSearchLiveList;", "Lpb3/d;", ExifInterface.GPS_DIRECTION_TRUE, "Q", "Lcom/tencent/mm/plugin/mvvmlist/MvvmList;", "Lqb3/f;", "Lqb3/c;", "Lqb3/d;", "dataSource", "Lqb3/b;", "searchDataSource", "Lpb3/n0;", "config", "Landroidx/lifecycle/y;", "lifecycleOwner", "<init>", "(Lqb3/f;Lqb3/b;Lpb3/n0;Landroidx/lifecycle/y;)V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public class MMSearchLiveList<T extends d, Q> extends MvvmList<T> {
    public final b A;
    public q2 B;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MMSearchLiveList(f dataSource, b searchDataSource, n0 config, y lifecycleOwner) {
        super(dataSource, config, lifecycleOwner, null, null, 24, null);
        o.g(dataSource, "dataSource");
        o.g(searchDataSource, "searchDataSource");
        o.g(config, "config");
        o.g(lifecycleOwner, "lifecycleOwner");
        this.A = searchDataSource;
    }

    public final void C(Object obj) {
        q2 q2Var;
        q2 q2Var2 = this.B;
        boolean z16 = false;
        if (q2Var2 != null && q2Var2.a()) {
            z16 = true;
        }
        if (z16 && (q2Var = this.B) != null) {
            o2.a(q2Var, null, 1, null);
        }
        this.B = i.d(this.f143234g, null, new pb3.f(this, obj, null), 1, null);
    }
}

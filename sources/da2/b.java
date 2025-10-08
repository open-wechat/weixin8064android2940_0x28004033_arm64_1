package da2;

import com.tencent.mm.plugin.finder.live.plugin.i;
import di5.l;
import kotlin.jvm.internal.o;
import qb2.m;
import qb2.yc;

/* loaded from: classes3.dex */
public interface b {
    i a();

    default void c(m battleData, l lVar) {
        o.g(battleData, "battleData");
    }

    default void d(yc battleData, l lVar) {
        o.g(battleData, "battleData");
    }

    default void onCancel() {
    }
}

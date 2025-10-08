package r62;

import android.app.Activity;
import android.content.Context;
import android.os.ResultReceiver;
import android.view.View;
import com.tencent.mm.plugin.finder.live.view.k0;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import qb2.fd;
import wq4.a72;
import wq4.hz1;
import wq4.jd1;

/* loaded from: classes3.dex */
public interface a {
    default void a(fd msg, int i16) {
        kotlin.jvm.internal.o.g(msg, "msg");
    }

    default List b() {
        return null;
    }

    default void c(String str) {
    }

    default void d(View view, jd1 msgJumpInfo) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(msgJumpInfo, "msgJumpInfo");
    }

    default void e(Activity context, hz1 luckyMoneySendInfo, ResultReceiver resultReceiver, di5.l lVar) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(luckyMoneySendInfo, "luckyMoneySendInfo");
    }

    default void f(boolean z16) {
    }

    default int g() {
        return 0;
    }

    default boolean h(int i16) {
        return false;
    }

    default a72 i() {
        return null;
    }

    default void j(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
    }

    default boolean k(int i16) {
        return false;
    }

    default Set l() {
        return null;
    }

    default void m(boolean z16, int i16) {
    }

    default k0 n() {
        return null;
    }

    boolean o();

    boolean p();

    default void q(Context context, String str) {
        kotlin.jvm.internal.o.g(context, "context");
    }

    boolean r(LinkedList linkedList);

    String s();
}

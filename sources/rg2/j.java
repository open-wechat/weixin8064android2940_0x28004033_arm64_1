package rg2;

import android.os.Bundle;
import android.view.View;
import com.tencent.mm.plugin.finder.nest.FinderParentRecyclerView;
import org.json.JSONObject;
import qb2.y9;
import sf2.j5;
import wq4.ac2;
import wq4.w21;

/* loaded from: classes9.dex */
public interface j {
    void a(int i16, com.tencent.mm.protobuf.g gVar, int i17, di5.l lVar);

    default void b(j5 feed, int i16, JSONObject jsonObject) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(jsonObject, "jsonObject");
    }

    default FinderParentRecyclerView c() {
        return null;
    }

    default void d(Bundle chnlExtraBundle, j5 j5Var) {
        kotlin.jvm.internal.o.g(chnlExtraBundle, "chnlExtraBundle");
    }

    int e();

    com.tencent.mm.protobuf.g f();

    default ac2 g() {
        return null;
    }

    default void h(y9 option, int i16, ug2.f0 item) {
        kotlin.jvm.internal.o.g(option, "option");
        kotlin.jvm.internal.o.g(item, "item");
    }

    default boolean i() {
        return false;
    }

    default void j(boolean z16) {
    }

    default boolean k() {
        return false;
    }

    w21 l();

    default JSONObject m(View view, int i16, j5 feed) {
        kotlin.jvm.internal.o.g(feed, "feed");
        return new JSONObject();
    }
}

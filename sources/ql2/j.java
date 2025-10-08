package ql2;

import android.app.Activity;
import android.content.Intent;
import bv4.n0;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.ArrayList;
import oh5.f0;
import tw4.u7;

/* loaded from: classes2.dex */
public final class j extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final j f338012d = new j();

    public j() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Activity activity = (Activity) obj;
        if (activity == null) {
            u7.makeText(a3.f181960a, "\u9000\u51fa\u9875\u9762\u518d\u91cd\u8bd5\u4e0b", 0).show();
        } else {
            Intent intent = new Intent();
            intent.putExtra("TITLE", "\u901a\u7528\u9009\u62e9\u5668");
            intent.putExtra("BIZ_SCENE", 1);
            byte[] bytes = "{\"status_id\":\"1000\",\"status_tags\":[\"1888\"],\"status_word\":\"\u7f8e\u6ecb\u6ecb\",\"status_description\":\"#1888\"}".getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            intent.putExtra("EXT_BUFF", bytes);
            ArrayList<Integer> arrayList = new ArrayList<>();
            arrayList.add(1);
            arrayList.add(2);
            arrayList.add(3);
            arrayList.add(4);
            arrayList.add(5);
            intent.putIntegerArrayListExtra("TAB_LIST", arrayList);
            ((j0) n0.c(j0.class)).Qb(activity, intent, 0);
        }
        return f0.f319900a;
    }
}

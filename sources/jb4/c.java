package jb4;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import lf0.g;

/* loaded from: classes13.dex */
public final class c {

    /* renamed from: a */
    public final LinkedList f279045a = new LinkedList();

    /* renamed from: b */
    public final LinkedList f279046b = new LinkedList();

    public c() throws IOException {
        try {
            InputStream inputStreamOpen = a3.f181960a.getAssets().open("pag/magic/pag_magic.json");
            o.f(inputStreamOpen, "open(...)");
            String strN1 = x8.N1(inputStreamOpen);
            m2.j("MicroMsg.MagicListData", "initVideoTemplates config:" + strN1, null);
            lf0.e eVarF = new g(strN1).f("magicList");
            int length = eVarF.length();
            for (int i16 = 0; i16 < length; i16++) {
                g jSONObject = eVarF.getJSONObject(i16);
                if (jSONObject.optInt("use", 0) == 1) {
                    this.f279046b.add(new a("pag/magic/" + jSONObject.optString("pag"), "pag/magic/" + jSONObject.optString("cover")));
                }
            }
        } catch (Exception unused) {
            m2.e("MicroMsg.MagicListData", "parse magic config error", null);
        }
    }

    public final List a() {
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = this.f279045a;
        if (linkedList2.size() > 0) {
            String string = a3.f181960a.getString(R.string.gpf);
            o.f(string, "getString(...)");
            linkedList.add(new f(string));
            linkedList.addAll(linkedList2);
        }
        String string2 = a3.f181960a.getString(R.string.gpg);
        o.f(string2, "getString(...)");
        linkedList.add(new f(string2));
        Iterator it = this.f279046b.iterator();
        while (it.hasNext()) {
            linkedList.add(new d((a) it.next()));
        }
        return linkedList;
    }
}

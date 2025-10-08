package gg5;

import android.content.Context;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes6.dex */
public class e3 implements wf5.j {
    @Override // wf5.j
    public wf5.a a(Context context, Uri uri, wf5.l lVar) {
        Iterator it = ((ArrayList) hg5.m.b()).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ((hg5.h) it.next()).u(-1, true);
        }
        String strL = t3.l();
        return !(strL.isEmpty() ? true : v.h(strL)) ? wf5.a.a() : wf5.a.b();
    }
}
